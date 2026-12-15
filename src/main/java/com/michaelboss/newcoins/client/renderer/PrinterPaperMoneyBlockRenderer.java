package com.michaelboss.newcoins.client.renderer;

import com.michaelboss.newcoins.block.PrinterPaperMoneyLeftBlock;
import com.michaelboss.newcoins.blockentity.PrinterPaperMoneyBlockEntity;
import com.michaelboss.newcoins.client.geckolib.PrinterPaperMoneyGeoModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class PrinterPaperMoneyBlockRenderer extends GeoBlockRenderer<PrinterPaperMoneyBlockEntity> {
    public PrinterPaperMoneyBlockRenderer() {
        super(new PrinterPaperMoneyGeoModel());
    }

    @Override
    protected void rotateBlock(Direction facing, PoseStack poseStack) {
        super.rotateBlock(facing, poseStack);
        poseStack.translate(0.0D, 0.0D, 0.0D);
    }

    @Override
    public @NotNull AABB getRenderBoundingBox(PrinterPaperMoneyBlockEntity blockEntity) {
        BlockPos mainPos = blockEntity.getBlockPos();
        BlockState state = blockEntity.getBlockState();
        BlockPos rightPos = mainPos.relative(state.getValue(PrinterPaperMoneyLeftBlock.FACING).getClockWise());

        return new AABB(mainPos)
                .minmax(new AABB(rightPos))
                .expandTowards(0.0D, 1.0D, 0.0D)
                .inflate(0.5D);
    }
}
