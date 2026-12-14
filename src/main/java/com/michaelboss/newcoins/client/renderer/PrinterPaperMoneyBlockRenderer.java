package com.michaelboss.newcoins.client.renderer;

import com.michaelboss.newcoins.blockentity.PrinterPaperMoneyBlockEntity;
import com.michaelboss.newcoins.client.geckolib.CoinageBlockGeoModel;
import com.michaelboss.newcoins.client.geckolib.PrinterPaperMoneyGeoModel;
import net.minecraft.world.level.block.entity.BlockEntityType;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class PrinterPaperMoneyBlockRenderer extends GeoBlockRenderer<PrinterPaperMoneyBlockEntity> {
    public PrinterPaperMoneyBlockRenderer() {
        super(new PrinterPaperMoneyGeoModel());
    }
}
