package ru.niklen.love.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.PaintingRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.decoration.Painting;
import net.minecraft.world.entity.decoration.PaintingVariant;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import ru.niklen.love.LoveMod;

/**
 * Ванильный рендер картин + для картины "love":
 *  1) лицевая сторона перерисовывается на полной яркости — фото видно даже в темноте;
 *  2) поверх — светящийся слой гирлянды (RenderType.eyes, складывается по яркости).
 */
public class LovePaintingRenderer extends PaintingRenderer {
    private static final ResourceLocation GLOW =
            new ResourceLocation(LoveMod.MOD_ID, "textures/entity/love_glow.png");
    private static final int FRAMES = 4;       // кадров в love_glow.png (сверху вниз)
    private static final int FRAME_TICKS = 12; // тиков на кадр (20 тиков = 1 секунда)

    public LovePaintingRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(Painting painting, float entityYaw, float partialTicks,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        super.render(painting, entityYaw, partialTicks, poseStack, buffer, packedLight);

        PaintingVariant variant = painting.getVariant().value();
        if (variant != LoveMod.LOVE_VARIANT.get()) return;

        poseStack.pushPose();
        // те же преобразования, что делает ванильный PaintingRenderer
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - entityYaw));
        poseStack.scale(0.0625F, 0.0625F, 0.0625F);

        float x0 = -variant.getWidth() / 2.0F;
        float x1 = variant.getWidth() / 2.0F;
        float y0 = -variant.getHeight() / 2.0F;
        float y1 = variant.getHeight() / 2.0F;
        PoseStack.Pose last = poseStack.last();
        Matrix4f pose = last.pose();
        Matrix3f normal = last.normal();

        // 1) фото на полной яркости, чуть впереди ванильной лицевой стороны (она на z = -0.5)
        TextureAtlasSprite sprite = Minecraft.getInstance().getPaintingTextures().get(variant);
        VertexConsumer photo = buffer.getBuffer(RenderType.entitySolid(sprite.atlasLocation()));
        float pz = -0.505F;
        float u0 = sprite.getU0(), u1 = sprite.getU1(), pv0 = sprite.getV0(), pv1 = sprite.getV1();
        vertex(photo, pose, normal, x1, y0, pz, u0, pv1);
        vertex(photo, pose, normal, x0, y0, pz, u1, pv1);
        vertex(photo, pose, normal, x0, y1, pz, u1, pv0);
        vertex(photo, pose, normal, x1, y1, pz, u0, pv0);

        // 2) гирлянда
        float z = -0.51F;

        int frame = (int) ((painting.level().getGameTime() / FRAME_TICKS) % FRAMES);
        float v0 = frame / (float) FRAMES;
        float v1 = (frame + 1) / (float) FRAMES;

        VertexConsumer vc = buffer.getBuffer(RenderType.eyes(GLOW));

        // тот же порядок вершин и UV, что у лицевой стороны ванильной картины
        vertex(vc, pose, normal, x1, y0, z, 0.0F, v1);
        vertex(vc, pose, normal, x0, y0, z, 1.0F, v1);
        vertex(vc, pose, normal, x0, y1, z, 1.0F, v0);
        vertex(vc, pose, normal, x1, y1, z, 0.0F, v0);

        poseStack.popPose();
    }

    private static void vertex(VertexConsumer vc, Matrix4f pose, Matrix3f normal,
                               float x, float y, float z, float u, float v) {
        vc.vertex(pose, x, y, z)
          .color(255, 255, 255, 255)
          .uv(u, v)
          .overlayCoords(OverlayTexture.NO_OVERLAY)
          .uv2(LightTexture.FULL_BRIGHT)
          .normal(normal, 0.0F, 0.0F, -1.0F)
          .endVertex();
    }
}
