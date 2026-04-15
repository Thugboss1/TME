// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.core;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.jaquadro.minecraft.chameleon.resources.ModelRegistry;
import com.jaquadro.minecraft.storagedrawers.client.model.CustomTrimModel;
import com.jaquadro.minecraft.storagedrawers.client.model.CustomDrawerModel;
import com.jaquadro.minecraft.storagedrawers.client.model.FramingTableModel;
import com.jaquadro.minecraft.storagedrawers.client.model.CompDrawerModel;
import com.jaquadro.minecraft.chameleon.resources.register.IUnifiedRegister;
import com.jaquadro.minecraft.storagedrawers.client.model.BasicDrawerModel;
import com.jaquadro.minecraft.chameleon.Chameleon;
import com.jaquadro.minecraft.storagedrawers.client.renderer.TileEntityFramingRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.jaquadro.minecraft.storagedrawers.client.renderer.TileEntityDrawersRenderer;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraft.init.Blocks;
import net.minecraft.block.BlockPlanks;
import net.minecraft.item.crafting.IRecipe;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import com.jaquadro.minecraft.storagedrawers.api.storage.EnumBasicDrawer;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.storagedrawers.item.ItemCustomTrim;
import com.jaquadro.minecraft.storagedrawers.item.ItemCustomDrawers;
import com.jaquadro.minecraft.storagedrawers.item.ItemFramingTable;
import com.jaquadro.minecraft.storagedrawers.item.ItemTrim;
import net.minecraft.item.ItemBlock;
import com.jaquadro.minecraft.storagedrawers.item.ItemController;
import com.jaquadro.minecraft.storagedrawers.item.ItemCompDrawers;
import com.jaquadro.minecraft.storagedrawers.item.ItemKeyButton;
import com.jaquadro.minecraft.storagedrawers.item.ItemBasicDrawers;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.jaquadro.minecraft.storagedrawers.config.ConfigManager;
import net.minecraftforge.registries.IForgeRegistry;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityTrim;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityFramingTable;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntitySlave;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityController;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawersComp;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityKeyButton;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawersStandard;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.jaquadro.minecraft.storagedrawers.block.BlockVariantDrawers;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Mod;
import com.jaquadro.minecraft.storagedrawers.block.BlockKeyButton;
import com.jaquadro.minecraft.storagedrawers.block.BlockTrimCustom;
import com.jaquadro.minecraft.storagedrawers.block.BlockDrawersCustom;
import com.jaquadro.minecraft.storagedrawers.block.BlockFramingTable;
import com.jaquadro.minecraft.storagedrawers.block.BlockTrim;
import com.jaquadro.minecraft.storagedrawers.block.BlockSlave;
import com.jaquadro.minecraft.storagedrawers.block.BlockController;
import com.jaquadro.minecraft.storagedrawers.block.BlockCompDrawers;
import net.minecraftforge.fml.common.registry.GameRegistry;
import com.jaquadro.minecraft.storagedrawers.block.BlockDrawers;

public class ModBlocks
{
    @GameRegistry.ObjectHolder("storagedrawers:basicdrawers")
    public static BlockDrawers basicDrawers;
    @GameRegistry.ObjectHolder("storagedrawers:compdrawers")
    public static BlockCompDrawers compDrawers;
    @GameRegistry.ObjectHolder("storagedrawers:controller")
    public static BlockController controller;
    @GameRegistry.ObjectHolder("storagedrawers:controllerslave")
    public static BlockSlave controllerSlave;
    @GameRegistry.ObjectHolder("storagedrawers:trim")
    public static BlockTrim trim;
    @GameRegistry.ObjectHolder("storagedrawers:framingtable")
    public static BlockFramingTable framingTable;
    @GameRegistry.ObjectHolder("storagedrawers:customdrawers")
    public static BlockDrawersCustom customDrawers;
    @GameRegistry.ObjectHolder("storagedrawers:customtrim")
    public static BlockTrimCustom customTrim;
    @GameRegistry.ObjectHolder("storagedrawers:keybutton")
    public static BlockKeyButton keyButton;
    
    @Mod.EventBusSubscriber(modid = "storagedrawers")
    public static class Registration
    {
        private static final ResourceLocation EMPTY_GROUP;
        
        @SubscribeEvent
        public static void registerBlocks(final RegistryEvent.Register<Block> event) {
            final IForgeRegistry<Block> registry = (IForgeRegistry<Block>)event.getRegistry();
            final ConfigManager config = StorageDrawers.config;
            registry.registerAll((IForgeRegistryEntry[])new Block[] { (Block)new BlockVariantDrawers("basicdrawers", "storagedrawers.basicDrawers"), new BlockKeyButton("keybutton", "storagedrawers.keyButton") });
            GameRegistry.registerTileEntity((Class)TileEntityDrawersStandard.Legacy.class, "storagedrawers:basicdrawers");
            GameRegistry.registerTileEntity((Class)TileEntityDrawersStandard.Slot1.class, "storagedrawers:basicdrawers.1");
            GameRegistry.registerTileEntity((Class)TileEntityDrawersStandard.Slot2.class, "storagedrawers:basicdrawers.2");
            GameRegistry.registerTileEntity((Class)TileEntityDrawersStandard.Slot4.class, "storagedrawers:basicdrawers.4");
            GameRegistry.registerTileEntity((Class)TileEntityKeyButton.class, "storagedrawers:keybutton");
            if (config.isBlockEnabled("compdrawers")) {
                registry.register((IForgeRegistryEntry)new BlockCompDrawers("compdrawers", "storagedrawers.compDrawers"));
                GameRegistry.registerTileEntity((Class)TileEntityDrawersComp.class, "storagedrawers:compdrawers");
            }
            if (config.isBlockEnabled("controller")) {
                registry.register((IForgeRegistryEntry)new BlockController("controller", "storagedrawers.controller"));
                GameRegistry.registerTileEntity((Class)TileEntityController.class, "storagedrawers:controller");
            }
            if (config.isBlockEnabled("controllerSlave")) {
                registry.register((IForgeRegistryEntry)new BlockSlave("controllerslave", "storagedrawers.controllerSlave"));
                GameRegistry.registerTileEntity((Class)TileEntitySlave.class, "storagedrawers:controllerslave");
            }
            if (config.isBlockEnabled("trim")) {
                registry.register((IForgeRegistryEntry)new BlockTrim("trim", "storagedrawers.trim"));
            }
            if (config.cache.enableFramedDrawers) {
                registry.registerAll((IForgeRegistryEntry[])new Block[] { (Block)new BlockFramingTable("framingtable", "storagedrawers.framingTable"), (Block)new BlockDrawersCustom("customdrawers", "storagedrawers.customDrawers"), new BlockTrimCustom("customtrim", "storagedrawers.customTrim") });
                GameRegistry.registerTileEntity((Class)TileEntityFramingTable.class, "storagedrawers:framingtable");
                GameRegistry.registerTileEntity((Class)TileEntityTrim.class, "storagedrawers:trim");
            }
        }
        
        @SubscribeEvent
        public static void registerItems(final RegistryEvent.Register<Item> event) {
            final IForgeRegistry<Item> registry = (IForgeRegistry<Item>)event.getRegistry();
            final ConfigManager config = StorageDrawers.config;
            registry.registerAll((IForgeRegistryEntry[])new Item[] { (Item)new ItemBasicDrawers((Block)ModBlocks.basicDrawers).setRegistryName(ModBlocks.basicDrawers.getRegistryName()), (Item)new ItemKeyButton(ModBlocks.keyButton).setRegistryName(ModBlocks.keyButton.getRegistryName()) });
            if (config.isBlockEnabled("compdrawers")) {
                registry.register(new ItemCompDrawers((Block)ModBlocks.compDrawers).setRegistryName(ModBlocks.compDrawers.getRegistryName()));
            }
            if (config.isBlockEnabled("controller")) {
                registry.register(new ItemController((Block)ModBlocks.controller).setRegistryName(ModBlocks.controller.getRegistryName()));
            }
            if (config.isBlockEnabled("controllerSlave")) {
                registry.register(new ItemBlock((Block)ModBlocks.controllerSlave).setRegistryName(ModBlocks.controllerSlave.getRegistryName()));
            }
            if (config.isBlockEnabled("trim")) {
                registry.register(new ItemTrim(ModBlocks.trim).setRegistryName(ModBlocks.trim.getRegistryName()));
            }
            if (config.cache.enableFramedDrawers) {
                registry.registerAll((IForgeRegistryEntry[])new Item[] { (Item)new ItemFramingTable((Block)ModBlocks.framingTable).setRegistryName(ModBlocks.framingTable.getRegistryName()), (Item)new ItemCustomDrawers((Block)ModBlocks.customDrawers).setRegistryName(ModBlocks.customDrawers.getRegistryName()), (Item)new ItemCustomTrim(ModBlocks.customTrim).setRegistryName(ModBlocks.customTrim.getRegistryName()) });
            }
            for (final String key : new String[] { "drawerBasic" }) {
                OreDictionary.registerOre(key, new ItemStack((Block)ModBlocks.basicDrawers, 1, 32767));
            }
            for (final String key : new String[] { "drawerTrim" }) {
                OreDictionary.registerOre(key, new ItemStack((Block)ModBlocks.trim, 1, 32767));
            }
        }
        
        @Nonnull
        public static ItemStack makeBasicDrawerItemStack(final EnumBasicDrawer info, final String material, final int count) {
            final ItemStack stack = new ItemStack((Block)ModBlocks.basicDrawers, count, info.getMetadata());
            final NBTTagCompound data = new NBTTagCompound();
            data.func_74778_a("material", material);
            stack.func_77982_d(data);
            return stack;
        }
        
        @SubscribeEvent
        public static void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
            final IForgeRegistry<IRecipe> registry = (IForgeRegistry<IRecipe>)event.getRegistry();
            final ConfigManager config = StorageDrawers.config;
            for (final BlockPlanks.EnumType material : BlockPlanks.EnumType.values()) {
                final ItemStack pl = new ItemStack(Blocks.field_150344_f, 1, material.func_176839_a());
                final ItemStack sl = new ItemStack((Block)Blocks.field_150376_bx, 1, material.func_176839_a());
                if (config.isBlockEnabled(EnumBasicDrawer.FULL1.getUnlocalizedName())) {
                    final ItemStack result = makeBasicDrawerItemStack(EnumBasicDrawer.FULL1, material.func_176610_l(), config.getBlockRecipeOutput(EnumBasicDrawer.FULL1.getUnlocalizedName()));
                    registry.register(new ShapedOreRecipe(Registration.EMPTY_GROUP, result, new Object[] { "xxx", " y ", "xxx", 'x', new ItemStack(Blocks.field_150344_f, 1, material.func_176839_a()), 'y', "chestWood" }).setRegistryName(result.func_77973_b().getRegistryName() + "_" + EnumBasicDrawer.FULL1.getUnlocalizedName() + "_" + material.toString()));
                }
                if (config.isBlockEnabled(EnumBasicDrawer.FULL2.getUnlocalizedName())) {
                    final ItemStack result = makeBasicDrawerItemStack(EnumBasicDrawer.FULL2, material.func_176610_l(), config.getBlockRecipeOutput(EnumBasicDrawer.FULL2.getUnlocalizedName()));
                    registry.register(new ShapedOreRecipe(Registration.EMPTY_GROUP, result, new Object[] { "xyx", "xxx", "xyx", 'x', new ItemStack(Blocks.field_150344_f, 1, material.func_176839_a()), 'y', "chestWood" }).setRegistryName(result.func_77973_b().getRegistryName() + "_" + EnumBasicDrawer.FULL2.getUnlocalizedName() + "_" + material.toString()));
                }
                if (config.isBlockEnabled(EnumBasicDrawer.FULL4.getUnlocalizedName())) {
                    final ItemStack result = makeBasicDrawerItemStack(EnumBasicDrawer.FULL4, material.func_176610_l(), config.getBlockRecipeOutput(EnumBasicDrawer.FULL4.getUnlocalizedName()));
                    registry.register(new ShapedOreRecipe(Registration.EMPTY_GROUP, result, new Object[] { "yxy", "xxx", "yxy", 'x', new ItemStack(Blocks.field_150344_f, 1, material.func_176839_a()), 'y', "chestWood" }).setRegistryName(result.func_77973_b().getRegistryName() + "_" + EnumBasicDrawer.FULL4.getUnlocalizedName() + "_" + material.toString()));
                }
                if (config.isBlockEnabled(EnumBasicDrawer.HALF2.getUnlocalizedName())) {
                    final ItemStack result = makeBasicDrawerItemStack(EnumBasicDrawer.HALF2, material.func_176610_l(), config.getBlockRecipeOutput(EnumBasicDrawer.HALF2.getUnlocalizedName()));
                    registry.register(new ShapedOreRecipe(Registration.EMPTY_GROUP, result, new Object[] { "xyx", "xxx", "xyx", 'x', new ItemStack((Block)Blocks.field_150376_bx, 1, material.func_176839_a()), 'y', "chestWood" }).setRegistryName(result.func_77973_b().getRegistryName() + "_" + EnumBasicDrawer.HALF2.getUnlocalizedName() + "_" + material.toString()));
                }
                if (config.isBlockEnabled(EnumBasicDrawer.HALF4.getUnlocalizedName())) {
                    final ItemStack result = makeBasicDrawerItemStack(EnumBasicDrawer.HALF4, material.func_176610_l(), config.getBlockRecipeOutput(EnumBasicDrawer.HALF4.getUnlocalizedName()));
                    registry.register(new ShapedOreRecipe(Registration.EMPTY_GROUP, result, new Object[] { "yxy", "xxx", "yxy", 'x', new ItemStack((Block)Blocks.field_150376_bx, 1, material.func_176839_a()), 'y', "chestWood" }).setRegistryName(result.func_77973_b().getRegistryName() + "_" + EnumBasicDrawer.HALF4.getUnlocalizedName() + "_" + material.toString()));
                }
                if (config.isBlockEnabled("trim")) {
                    final ItemStack result = new ItemStack((Block)ModBlocks.trim, config.getBlockRecipeOutput("trim"), material.func_176839_a());
                    registry.register(new ShapedOreRecipe(Registration.EMPTY_GROUP, result, new Object[] { "xyx", "yyy", "xyx", 'x', "stickWood", 'y', new ItemStack(Blocks.field_150344_f, 1, material.func_176839_a()) }).setRegistryName(result.func_77973_b().getRegistryName() + "_" + material.toString()));
                }
            }
        }
        
        @SubscribeEvent
        @SideOnly(Side.CLIENT)
        public static void registerModels(final ModelRegistryEvent event) {
            if (ModBlocks.basicDrawers != null) {
                ModBlocks.basicDrawers.initDynamic();
            }
            if (ModBlocks.compDrawers != null) {
                ModBlocks.compDrawers.initDynamic();
            }
            if (ModBlocks.customDrawers != null) {
                ModBlocks.customDrawers.initDynamic();
            }
            ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityDrawersStandard.class, (TileEntitySpecialRenderer)new TileEntityDrawersRenderer());
            ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityDrawersComp.class, (TileEntitySpecialRenderer)new TileEntityDrawersRenderer());
            ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityFramingTable.class, (TileEntitySpecialRenderer)new TileEntityFramingRenderer());
            final ModelRegistry modelRegistry = Chameleon.instance.modelRegistry;
            if (ModBlocks.basicDrawers != null) {
                modelRegistry.registerModel((IUnifiedRegister)new BasicDrawerModel.Register());
            }
            if (ModBlocks.compDrawers != null) {
                modelRegistry.registerModel((IUnifiedRegister)new CompDrawerModel.Register());
            }
            if (ModBlocks.customDrawers != null) {
                modelRegistry.registerModel((IUnifiedRegister)new FramingTableModel.Register());
                modelRegistry.registerModel((IUnifiedRegister)new CustomDrawerModel.Register());
                modelRegistry.registerModel((IUnifiedRegister)new CustomTrimModel.Register());
            }
            modelRegistry.registerItemVariants((Block)ModBlocks.trim);
            modelRegistry.registerItemVariants((Block)ModBlocks.controller);
            modelRegistry.registerItemVariants((Block)ModBlocks.controllerSlave);
            modelRegistry.registerItemVariants((Block)ModBlocks.keyButton);
        }
        
        static {
            EMPTY_GROUP = new ResourceLocation("", "");
        }
    }
}
