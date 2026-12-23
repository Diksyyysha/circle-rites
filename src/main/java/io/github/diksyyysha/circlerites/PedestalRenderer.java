package io.github.diksyyysha.circlerites;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class PedestalRenderer implements BlockEntityRenderer<PedestalBlockEntity> {
    private final ItemRenderer itemRenderer;

    public PedestalRenderer(BlockEntityRendererProvider.Context context) {
        itemRenderer = context.getItemRenderer();
    }

    @Override
    public void render(PedestalBlockEntity pedestal, float partialTick, PoseStack poseStack,
                       MultiBufferSource buffer, int light, int overlay) {
        ItemStack stack = pedestal.getItem();
        Level level = pedestal.getLevel();
        if (stack.isEmpty() || level == null) return;

        poseStack.pushPose();
        poseStack.translate(0.5, 1.25, 0.5);
        poseStack.scale(0.5f, 0.5f, 0.5f);
        poseStack.mulPose(Axis.YP.rotationDegrees((level.getGameTime() + partialTick) * 2));
        itemRenderer.renderStatic(stack, ItemDisplayContext.FIXED,
                LevelRenderer.getLightColor(level, pedestal.getBlockPos().above()),
                overlay, poseStack, buffer, level, 0);
        poseStack.popPose();
    }
}