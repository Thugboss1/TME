// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.init;

import com.zuxelus.energycontrol.recipes.StorageArrayRecipe;
import net.minecraft.item.crafting.IRecipe;
import com.zuxelus.energycontrol.tileentities.TileEntityTimer;
import com.zuxelus.energycontrol.tileentities.TileEntityKitAssembler;
import com.zuxelus.energycontrol.tileentities.TileEntityEnergyCounter;
import com.zuxelus.energycontrol.tileentities.TileEntityAverageCounter;
import com.zuxelus.energycontrol.tileentities.TileEntityRangeTrigger;
import com.zuxelus.energycontrol.tileentities.TileEntityHoloPanelExtender;
import com.zuxelus.energycontrol.tileentities.TileEntityHoloPanel;
import com.zuxelus.energycontrol.tileentities.TileEntityAdvancedInfoPanelExtender;
import com.zuxelus.energycontrol.tileentities.TileEntityAdvancedInfoPanel;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanelExtender;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import com.zuxelus.energycontrol.tileentities.TileEntityRemoteThermalMonitor;
import com.zuxelus.energycontrol.tileentities.TileEntityThermalMonitor;
import com.zuxelus.energycontrol.tileentities.TileEntityIndustrialAlarm;
import net.minecraftforge.fml.common.registry.GameRegistry;
import com.zuxelus.energycontrol.tileentities.TileEntityHowlerAlarm;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.items.ItemComponent;
import com.zuxelus.energycontrol.items.cards.ItemCardHolder;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import com.zuxelus.energycontrol.items.kits.ItemKitMain;
import com.zuxelus.energycontrol.items.ItemPanelToolkit;
import com.zuxelus.energycontrol.items.ItemPortablePanel;
import com.zuxelus.energycontrol.items.ItemThermometer;
import com.zuxelus.energycontrol.items.ItemUpgrade;
import net.minecraft.item.ItemBlock;
import com.zuxelus.energycontrol.items.ItemLight;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import com.zuxelus.energycontrol.blocks.TimerBlock;
import com.zuxelus.energycontrol.blocks.KitAssembler;
import com.zuxelus.energycontrol.blocks.EnergyCounter;
import com.zuxelus.energycontrol.blocks.AverageCounter;
import net.minecraftforge.fml.common.Loader;
import com.zuxelus.energycontrol.blocks.RemoteThermalMonitor;
import com.zuxelus.energycontrol.blocks.RangeTrigger;
import com.zuxelus.energycontrol.blocks.HoloPanelExtender;
import com.zuxelus.energycontrol.blocks.HoloPanel;
import com.zuxelus.energycontrol.blocks.AdvancedInfoPanelExtender;
import com.zuxelus.energycontrol.blocks.AdvancedInfoPanel;
import com.zuxelus.energycontrol.blocks.InfoPanelExtender;
import com.zuxelus.energycontrol.blocks.InfoPanel;
import com.zuxelus.energycontrol.blocks.ThermalMonitor;
import com.zuxelus.energycontrol.blocks.IndustrialAlarm;
import com.zuxelus.energycontrol.blocks.HowlerAlarm;
import com.zuxelus.energycontrol.blocks.BlockLight;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class ModItems
{
    public static Block blockLight;
    public static Block blockHowlerAlarm;
    public static Block blockIndustrialAlarm;
    public static Block blockThermalMonitor;
    public static Block blockInfoPanel;
    public static Block blockInfoPanelExtender;
    public static Block blockInfoPanelAdvanced;
    public static Block blockInfoPanelAdvancedExtender;
    public static Block blockHoloPanel;
    public static Block blockHoloPanelExtender;
    public static Block blockRangeTrigger;
    public static Block blockRemoteThermo;
    public static Block blockAverageCounter;
    public static Block blockEnergyCounter;
    public static Block blockKitAssembler;
    public static Block blockAfsu;
    public static Block blockIc2Cable;
    public static Block blockSeedAnalyzer;
    public static Block blockSeedLibrary;
    public static Block blockTimer;
    public static Item itemKit;
    public static Item itemCard;
    public static Item itemUpgrade;
    public static Item itemThermometer;
    public static Item itemThermometerDigital;
    public static Item itemPortablePanel;
    public static Item itemCardHolder;
    public static Item itemComponent;
    public static Item itemAFB;
    public static Item itemAFSUUpgradeKit;
    public static Item itemPanelToolkit;
    
    @SubscribeEvent
    public static void onBlockRegistry(final RegistryEvent.Register<Block> event) {
        ModItems.blockLight = register(event, new BlockLight(), "block_light");
        ModItems.blockHowlerAlarm = register(event, (Block)new HowlerAlarm(), "howler_alarm");
        ModItems.blockIndustrialAlarm = register(event, (Block)new IndustrialAlarm(), "industrial_alarm");
        ModItems.blockThermalMonitor = register(event, (Block)new ThermalMonitor(), "thermal_monitor");
        ModItems.blockInfoPanel = register(event, (Block)new InfoPanel(), "info_panel");
        ModItems.blockInfoPanelExtender = register(event, (Block)new InfoPanelExtender(), "info_panel_extender");
        ModItems.blockInfoPanelAdvanced = register(event, (Block)new AdvancedInfoPanel(), "info_panel_advanced");
        ModItems.blockInfoPanelAdvancedExtender = register(event, (Block)new AdvancedInfoPanelExtender(), "info_panel_advanced_extender");
        ModItems.blockHoloPanel = register(event, (Block)new HoloPanel(), "holo_panel");
        ModItems.blockHoloPanelExtender = register(event, (Block)new HoloPanelExtender(), "holo_panel_extender");
        ModItems.blockRangeTrigger = register(event, (Block)new RangeTrigger(), "range_trigger");
        ModItems.blockRemoteThermo = register(event, (Block)new RemoteThermalMonitor(), "remote_thermo");
        if (Loader.isModLoaded("ic2")) {
            ModItems.blockAverageCounter = register(event, (Block)new AverageCounter(), "average_counter");
            ModItems.blockEnergyCounter = register(event, (Block)new EnergyCounter(), "energy_counter");
        }
        ModItems.blockKitAssembler = register(event, (Block)new KitAssembler(), "kit_assembler");
        ModItems.blockTimer = register(event, (Block)new TimerBlock(), "timer");
        CrossModLoader.registerBlocks(event);
    }
    
    @SubscribeEvent
    public static void onItemRegistry(final RegistryEvent.Register<Item> event) {
        event.getRegistry().register(new ItemLight(ModItems.blockLight).setRegistryName("block_light"));
        event.getRegistry().register(new ItemBlock(ModItems.blockHowlerAlarm).setRegistryName("howler_alarm"));
        event.getRegistry().register(new ItemBlock(ModItems.blockIndustrialAlarm).setRegistryName("industrial_alarm"));
        event.getRegistry().register(new ItemBlock(ModItems.blockThermalMonitor).setRegistryName("thermal_monitor"));
        event.getRegistry().register(new ItemBlock(ModItems.blockInfoPanel).setRegistryName("info_panel"));
        event.getRegistry().register(new ItemBlock(ModItems.blockInfoPanelExtender).setRegistryName("info_panel_extender"));
        event.getRegistry().register(new ItemBlock(ModItems.blockHoloPanel).setRegistryName("holo_panel"));
        event.getRegistry().register(new ItemBlock(ModItems.blockHoloPanelExtender).setRegistryName("holo_panel_extender"));
        event.getRegistry().register(new ItemBlock(ModItems.blockInfoPanelAdvanced).setRegistryName("info_panel_advanced"));
        event.getRegistry().register(new ItemBlock(ModItems.blockInfoPanelAdvancedExtender).setRegistryName("info_panel_advanced_extender"));
        event.getRegistry().register(new ItemBlock(ModItems.blockRangeTrigger).setRegistryName("range_trigger"));
        event.getRegistry().register(new ItemBlock(ModItems.blockRemoteThermo).setRegistryName("remote_thermo"));
        if (Loader.isModLoaded("ic2")) {
            event.getRegistry().register(new ItemBlock(ModItems.blockAverageCounter).setRegistryName("average_counter"));
            event.getRegistry().register(new ItemBlock(ModItems.blockEnergyCounter).setRegistryName("energy_counter"));
        }
        event.getRegistry().register(new ItemBlock(ModItems.blockKitAssembler).setRegistryName("kit_assembler"));
        event.getRegistry().register(new ItemBlock(ModItems.blockTimer).setRegistryName("timer"));
        ModItems.itemUpgrade = register(event, new ItemUpgrade(), "item_upgrade");
        ModItems.itemThermometer = register(event, new ItemThermometer(), "thermometer");
        ModItems.itemPortablePanel = register(event, new ItemPortablePanel(), "portable_panel");
        ModItems.itemPanelToolkit = register(event, new ItemPanelToolkit(), "panel_toolkit");
        ModItems.itemKit = new ItemKitMain();
        ((ItemKitMain)ModItems.itemKit).registerKits();
        register(event, ModItems.itemKit, "item_kit");
        ModItems.itemCard = new ItemCardMain();
        ((ItemCardMain)ModItems.itemCard).registerCards();
        register(event, ModItems.itemCard, "item_card");
        ModItems.itemCardHolder = register(event, new ItemCardHolder(), "card_holder");
        ModItems.itemComponent = register(event, new ItemComponent(), "item_component");
        OreDictionary.registerOre("circuitBasic", new ItemStack(ModItems.itemComponent, 1, 1));
        OreDictionary.registerOre("circuitAdvanced", new ItemStack(ModItems.itemComponent, 1, 0));
        CrossModLoader.registerItems(event);
    }
    
    public static Block register(final RegistryEvent.Register<Block> event, final Block block, final String name) {
        block.func_149663_c(name);
        block.setRegistryName(name);
        event.getRegistry().register((IForgeRegistryEntry)block);
        return block;
    }
    
    public static Item register(final RegistryEvent.Register<Item> event, final Item item, final String name) {
        item.func_77655_b(name);
        item.setRegistryName(name);
        event.getRegistry().register((IForgeRegistryEntry)item);
        return item;
    }
    
    @SubscribeEvent
    public static void onModelRegister(final ModelRegistryEvent event) {
        registerBlockModel(ModItems.blockLight, 0, "lamp0");
        registerBlockModel(ModItems.blockLight, 1, "lamp1");
        registerBlockModel(ModItems.blockLight, 2, "lamp2");
        registerBlockModel(ModItems.blockLight, 3, "lamp3");
        registerBlockModel(ModItems.blockHowlerAlarm, 0, "howler_alarm");
        registerBlockModel(ModItems.blockIndustrialAlarm, 0, "industrial_alarm");
        registerBlockModel(ModItems.blockThermalMonitor, 0, "thermal_monitor");
        registerBlockModel(ModItems.blockRemoteThermo, 0, "remote_thermo");
        if (Loader.isModLoaded("ic2")) {
            registerBlockModel(ModItems.blockAverageCounter, 0, "average_counter");
            registerBlockModel(ModItems.blockEnergyCounter, 0, "energy_counter");
        }
        registerBlockModel(ModItems.blockInfoPanel, 0, "info_panel");
        registerBlockModel(ModItems.blockInfoPanelExtender, 0, "info_panel_extender");
        registerBlockModel(ModItems.blockInfoPanelAdvanced, 0, "info_panel_advanced");
        registerBlockModel(ModItems.blockInfoPanelAdvancedExtender, 0, "info_panel_advanced_extender");
        registerBlockModel(ModItems.blockHoloPanel, 0, "holo_panel");
        registerBlockModel(ModItems.blockHoloPanelExtender, 0, "holo_panel_extender");
        registerBlockModel(ModItems.blockRangeTrigger, 0, "range_trigger");
        registerBlockModel(ModItems.blockKitAssembler, 0, "kit_assembler");
        registerBlockModel(ModItems.blockTimer, 0, "timer");
        ItemKitMain.registerModels();
        ItemKitMain.registerExtendedModels();
        ItemCardMain.registerModels();
        ItemCardMain.registerExtendedModels();
        registerItemModel(ModItems.itemUpgrade, 0, "upgrade_range");
        registerItemModel(ModItems.itemUpgrade, 1, "upgrade_color");
        registerItemModel(ModItems.itemUpgrade, 2, "upgrade_touch");
        registerItemModel(ModItems.itemUpgrade, 3, "upgrade_web");
        registerItemModel(ModItems.itemThermometer, 0, "thermometer");
        registerItemModel(ModItems.itemPortablePanel, 0, "portable_panel");
        registerItemModel(ModItems.itemCardHolder, 0, "card_holder");
        registerItemModel(ModItems.itemPanelToolkit, 0, "panel_toolkit");
        registerItemModel(ModItems.itemComponent, 0, "advanced_circuit");
        registerItemModel(ModItems.itemComponent, 1, "basic_circuit");
        registerItemModel(ModItems.itemComponent, 2, "machine_casing");
        registerItemModel(ModItems.itemComponent, 3, "radio_transmitter");
        registerItemModel(ModItems.itemComponent, 4, "strong_string");
        CrossModLoader.registerModels(event);
    }
    
    public static void registerItemModel(final Item item, final int meta, final String name) {
        ModelLoader.setCustomModelResourceLocation(item, meta, new ModelResourceLocation("energycontrol:" + name, "inventory"));
    }
    
    public static void registerExternalItemModel(final Item item, final int meta, final String name) {
        ModelLoader.setCustomModelResourceLocation(item, meta, new ModelResourceLocation(name, "inventory"));
    }
    
    public static void registerBlockModel(final Block block, final int meta, final String name) {
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(block), meta, new ModelResourceLocation("energycontrol:" + name, "inventory"));
    }
    
    public static void registerTileEntities() {
        GameRegistry.registerTileEntity((Class)TileEntityHowlerAlarm.class, "energycontrol:howler_alarm");
        GameRegistry.registerTileEntity((Class)TileEntityIndustrialAlarm.class, "energycontrol:industrial_alarm");
        GameRegistry.registerTileEntity((Class)TileEntityThermalMonitor.class, "energycontrol:thermo");
        GameRegistry.registerTileEntity((Class)TileEntityRemoteThermalMonitor.class, "energycontrol:remote_thermo");
        GameRegistry.registerTileEntity((Class)TileEntityInfoPanel.class, "energycontrol:info_panel");
        GameRegistry.registerTileEntity((Class)TileEntityInfoPanelExtender.class, "energycontrol:info_panel_extender");
        GameRegistry.registerTileEntity((Class)TileEntityAdvancedInfoPanel.class, "energycontrol:info_panel_advanced");
        GameRegistry.registerTileEntity((Class)TileEntityAdvancedInfoPanelExtender.class, "energycontrol:info_panel_advanced_extender");
        GameRegistry.registerTileEntity((Class)TileEntityHoloPanel.class, "energycontrol:holo_panel");
        GameRegistry.registerTileEntity((Class)TileEntityHoloPanelExtender.class, "energycontrol:holo_panel_extender");
        GameRegistry.registerTileEntity((Class)TileEntityRangeTrigger.class, "energycontrol:range_trigger");
        GameRegistry.registerTileEntity((Class)TileEntityAverageCounter.class, "energycontrol:average_counter");
        GameRegistry.registerTileEntity((Class)TileEntityEnergyCounter.class, "energycontrol:energy_counter");
        GameRegistry.registerTileEntity((Class)TileEntityKitAssembler.class, "energycontrol:kit_assembler");
        GameRegistry.registerTileEntity((Class)TileEntityTimer.class, "energycontrol:timer");
        CrossModLoader.registerTileEntities();
    }
    
    @SubscribeEvent
    public static void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        event.getRegistry().register(new StorageArrayRecipe().setRegistryName("array_card_recipe"));
    }
}
