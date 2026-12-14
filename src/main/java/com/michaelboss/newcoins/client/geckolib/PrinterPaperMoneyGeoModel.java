package com.michaelboss.newcoins.client.geckolib;

import com.michaelboss.newcoins.NewCoins;
import com.michaelboss.newcoins.blockentity.PrinterPaperMoneyBlockEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PrinterPaperMoneyGeoModel extends GeoModel<PrinterPaperMoneyBlockEntity> {
    @Override
    public ResourceLocation getModelResource(PrinterPaperMoneyBlockEntity animatable) {
        return (NewCoins.id("geo/printer_paper_money_block.geo.json"));
    }

    @Override
    public ResourceLocation getTextureResource(PrinterPaperMoneyBlockEntity animatable) {
        return (NewCoins.id("textures/block/printer_paper_money.png"));
    }

    @Override
    public ResourceLocation getAnimationResource(PrinterPaperMoneyBlockEntity animatable) {
        return null;
    }
}
