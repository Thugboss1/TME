// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client;

import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.registries.IForgeRegistryEntry;
import me.paulf.wings.util.Util;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import me.paulf.wings.server.block.WingsBlocks;
import me.paulf.wings.server.item.WingsItems;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "wings")
public final class WingsModels
{
    private WingsModels() {
    }
    
    @SubscribeEvent
    public static void onRegister(final ModelRegistryEvent event) {
        bindAll(WingsItems.ANGEL_WINGS);
        bindAll(WingsItems.SLIME_WINGS);
        bindAll(WingsItems.BLUE_BUTTERFLY_WINGS);
        bindAll(WingsItems.MONARCH_BUTTERFLY_WINGS);
        bindAll(WingsItems.FIRE_WINGS);
        bindAll(WingsItems.BAT_WINGS);
        bindAll(WingsItems.FAIRY_WINGS);
        bindAll(WingsItems.EVIL_WINGS);
        bindAll(WingsItems.DRAGON_WINGS);
        bindOne(WingsBlocks.FAIRY_DUST_ORE);
        bindOne(WingsBlocks.AMETHYST_ORE);
        bindOne(WingsItems.FAIRY_DUST);
        bindOne(WingsItems.AMETHYST);
        bindOne(WingsItems.BAT_BLOOD);
    }
    
    private static void bindOne(final Block block) {
        bindOne((Item)ForgeRegistries.ITEMS.getValue(Util.getName((IForgeRegistryEntry<?>)block)));
    }
    
    private static void bindAll(final Item item) {
        final ModelResourceLocation location = createInventoryLocation(item);
        ModelLoader.setCustomMeshDefinition(item, stack -> location);
    }
    
    private static void bindOne(final Item item) {
        bind(item, 0, createInventoryLocation(item));
    }
    
    private static void bind(final Item item, final int meta, final ModelResourceLocation location) {
        ModelLoader.setCustomModelResourceLocation(item, meta, location);
    }
    
    private static ModelResourceLocation createInventoryLocation(final Item item) {
        return new ModelResourceLocation(Util.getName((IForgeRegistryEntry<?>)item), "inventory");
    }
}
