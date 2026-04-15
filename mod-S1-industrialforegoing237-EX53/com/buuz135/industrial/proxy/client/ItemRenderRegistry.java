// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client;

import com.buuz135.industrial.proxy.ItemRegistry;

public class ItemRenderRegistry
{
    public static void registerRender() {
        ItemRegistry.meatFeederItem.registerRender();
        ItemRegistry.mobImprisonmentToolItem.registerRender();
        ItemRegistry.tinyDryRubber.registerRender();
        ItemRegistry.dryRubber.registerRender();
        ItemRegistry.plastic.registerRender();
        ItemRegistry.strawItem.registerRender();
        ItemRegistry.conveyorUpgradeItem.registerRender();
        ItemRegistry.fertilizer.registerRender();
        ItemRegistry.laserLensItem.registerRender();
        ItemRegistry.laserLensItem_inverted.registerRender();
        ItemRegistry.pinkSlime.registerRender();
        ItemRegistry.pinkSlimeIngot.registerRender();
        ItemRegistry.energyFieldAddon.registerRenderer();
        ItemRegistry.bookManualItem.registerRender();
        ItemRegistry.itemInfinityDrill.registerRender();
        if (ItemRegistry.artificalDye != null) {
            ItemRegistry.artificalDye.registerRender();
        }
        ItemRegistry.adultFilterAddomItem.registerRenderer();
        ItemRegistry.rangeAddonItem.registerRenderer();
        ItemRegistry.leafShearingAddonItem.registerRenderer();
        ItemRegistry.itemStackTransferAddonPull.registerRenderer();
        ItemRegistry.itemStackTransferAddonPush.registerRenderer();
        ItemRegistry.fluidTransferAddonPull.registerRenderer();
        ItemRegistry.fluidTransferAddonPush.registerRenderer();
        ItemRegistry.fortuneAddonItem.registerRenderer();
    }
}
