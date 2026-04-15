// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.core;

import java.util.Iterator;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import cpw.mods.ironchest.common.items.chest.ItemIronChest;
import cpw.mods.ironchest.common.lib.BlockLists;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import cpw.mods.ironchest.common.blocks.shulker.IronShulkerBoxType;
import cpw.mods.ironchest.common.util.BlockNames;
import net.minecraft.item.EnumDyeColor;
import cpw.mods.ironchest.common.blocks.chest.IronChestType;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import cpw.mods.ironchest.common.items.shulker.ItemIronShulkerBox;
import cpw.mods.ironchest.common.blocks.shulker.BlockIronShulkerBox;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cpw.mods.ironchest.common.blocks.chest.BlockIronChest;

public class IronChestBlocks
{
    @GameRegistry.ObjectHolder("ironchest:iron_chest")
    public static BlockIronChest ironChestBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_chest")
    public static Item ironChestItemBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_white")
    public static BlockIronShulkerBox ironShulkerBoxWhiteBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_orange")
    public static BlockIronShulkerBox ironShulkerBoxOrangeBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_magenta")
    public static BlockIronShulkerBox ironShulkerBoxMagentaBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_light_blue")
    public static BlockIronShulkerBox ironShulkerBoxLightBlueBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_yellow")
    public static BlockIronShulkerBox ironShulkerBoxYellowBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_lime")
    public static BlockIronShulkerBox ironShulkerBoxLimeBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_pink")
    public static BlockIronShulkerBox ironShulkerBoxPinkBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_gray")
    public static BlockIronShulkerBox ironShulkerBoxGrayBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_silver")
    public static BlockIronShulkerBox ironShulkerBoxSilverBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_cyan")
    public static BlockIronShulkerBox ironShulkerBoxCyanBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_purple")
    public static BlockIronShulkerBox ironShulkerBoxPurpleBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_blue")
    public static BlockIronShulkerBox ironShulkerBoxBlueBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_brown")
    public static BlockIronShulkerBox ironShulkerBoxBrownBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_green")
    public static BlockIronShulkerBox ironShulkerBoxGreenBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_red")
    public static BlockIronShulkerBox ironShulkerBoxRedBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_black")
    public static BlockIronShulkerBox ironShulkerBoxBlackBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_white")
    public static ItemIronShulkerBox ironShulkerBoxWhiteItemBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_orange")
    public static ItemIronShulkerBox ironShulkerBoxOrangeItemBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_magenta")
    public static ItemIronShulkerBox ironShulkerBoxMagentaItemBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_light_blue")
    public static ItemIronShulkerBox ironShulkerBoxLightBlueItemBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_yellow")
    public static ItemIronShulkerBox ironShulkerBoxYellowItemBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_lime")
    public static ItemIronShulkerBox ironShulkerBoxLimeItemBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_pink")
    public static ItemIronShulkerBox ironShulkerBoxPinkItemBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_gray")
    public static ItemIronShulkerBox ironShulkerBoxGrayItemBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_silver")
    public static ItemIronShulkerBox ironShulkerBoxSilverItemBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_cyan")
    public static ItemIronShulkerBox ironShulkerBoxCyanItemBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_purple")
    public static ItemIronShulkerBox ironShulkerBoxPurpleItemBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_blue")
    public static ItemIronShulkerBox ironShulkerBoxBlueItemBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_brown")
    public static ItemIronShulkerBox ironShulkerBoxBrownItemBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_green")
    public static ItemIronShulkerBox ironShulkerBoxGreenItemBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_red")
    public static ItemIronShulkerBox ironShulkerBoxRedItemBlock;
    @GameRegistry.ObjectHolder("ironchest:iron_shulker_box_black")
    public static ItemIronShulkerBox ironShulkerBoxBlackItemBlock;
    
    @Mod.EventBusSubscriber(modid = "ironchest")
    public static class Registration
    {
        @SubscribeEvent
        public static void registerBlocks(final RegistryEvent.Register<Block> event) {
            final IForgeRegistry<Block> blockRegistry = (IForgeRegistry<Block>)event.getRegistry();
            blockRegistry.register((IForgeRegistryEntry)new BlockIronChest());
            for (final IronChestType typ : IronChestType.VALUES) {
                if (typ.clazz != null) {
                    GameRegistry.registerTileEntity((Class)typ.clazz, "IronChest." + typ.name());
                }
            }
            for (final EnumDyeColor color : EnumDyeColor.values()) {
                blockRegistry.register((IForgeRegistryEntry)new BlockIronShulkerBox(color, BlockNames.SHULKER_NAMES[color.func_176765_a()]));
            }
            for (final IronShulkerBoxType typ2 : IronShulkerBoxType.VALUES) {
                if (typ2.clazz != null) {
                    GameRegistry.registerTileEntity((Class)typ2.clazz, "IronShulkerBox." + typ2.name());
                }
            }
        }
        
        @SubscribeEvent
        public static void registerItems(final RegistryEvent.Register<Item> event) {
            BlockLists.createIronShulkerBlockList();
            final IForgeRegistry<Item> itemRegistry = (IForgeRegistry<Item>)event.getRegistry();
            itemRegistry.register((IForgeRegistryEntry)new ItemIronChest(IronChestBlocks.ironChestBlock));
            for (final EnumDyeColor color : EnumDyeColor.values()) {
                itemRegistry.register((IForgeRegistryEntry)new ItemIronShulkerBox(BlockLists.SHULKER_BLOCKS.get(color.func_176765_a()), color));
            }
        }
        
        @SubscribeEvent
        public static void registerModels(final ModelRegistryEvent event) {
            final Item chestItem = Item.func_150898_a((Block)IronChestBlocks.ironChestBlock);
            for (final IronChestType type : IronChestType.values()) {
                if (type != IronChestType.WOOD) {
                    ModelLoader.setCustomModelResourceLocation(chestItem, type.ordinal(), new ModelResourceLocation(chestItem.getRegistryName(), "variant=" + type.func_176610_l()));
                }
            }
            for (final Block shulker : BlockLists.SHULKER_BLOCKS) {
                final Item shulkerBoxItem = Item.func_150898_a(shulker);
                for (final IronShulkerBoxType type2 : IronShulkerBoxType.values()) {
                    if (type2 != IronShulkerBoxType.VANILLA) {
                        ModelLoader.setCustomModelResourceLocation(shulkerBoxItem, type2.ordinal(), new ModelResourceLocation(shulkerBoxItem.getRegistryName(), "variant=" + type2.func_176610_l()));
                    }
                }
            }
        }
    }
}
