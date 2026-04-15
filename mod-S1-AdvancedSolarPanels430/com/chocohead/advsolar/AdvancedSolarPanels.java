// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.advsolar;

import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraft.init.Items;
import ic2.core.util.ReflectionUtil;
import net.minecraft.client.renderer.color.ItemColors;
import java.util.Map;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.client.event.ColorHandlerEvent;
import com.chocohead.advsolar.gui.ProgressBars;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.chocohead.advsolar.renders.PrettyMolecularTransformerTESR;
import com.chocohead.advsolar.tiles.TileEntityMolecularAssembler;
import ic2.core.block.ITeBlock;
import net.minecraftforge.oredict.OreDictionary;
import com.chocohead.advsolar.items.ItemCraftingThings;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.material.Material;
import ic2.core.block.TeBlockRegistry;
import com.chocohead.advsolar.tiles.TEs;
import ic2.api.event.TeBlockFinalCallEvent;
import ic2.core.block.BlockTileEntity;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
@Mod(modid = "advanced_solar_panels", name = "Advanced Solar Panels", dependencies = "required-after:ic2@[2.8.74,);", version = "4.3.0", acceptedMinecraftVersions = "[1.12,1.12.2]")
public final class AdvancedSolarPanels
{
    public static final String MODID = "advanced_solar_panels";
    public static Logger log;
    public static BlockTileEntity machines;
    
    @SubscribeEvent
    public static void register(final TeBlockFinalCallEvent event) {
        TeBlockRegistry.addAll((Class)TEs.class, TEs.IDENTITY);
        TeBlockRegistry.setDefaultMaterial(TEs.IDENTITY, Material.field_151573_f);
    }
    
    @Mod.EventHandler
    public void load(final FMLPreInitializationEvent event) {
        AdvancedSolarPanels.log = event.getModLog();
        Configs.loadConfig(event.getSuggestedConfigurationFile(), event.getSide().isClient());
        AdvancedSolarPanels.machines = TeBlockRegistry.get(TEs.IDENTITY);
        if (event.getSide().isClient()) {
            setupRenderingGuf();
        }
        ASP_Items.buildItems(event.getSide());
        OreDictionary.registerOre("ingotUranium", ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.URANIUM_INGOT));
        OreDictionary.registerOre("ingotIridium", ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.IRIDIUM_INGOT));
        OreDictionary.registerOre("craftingSolarPanelHV", AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.ultimate_solar_panel));
        OreDictionary.registerOre("craftingSunnariumPart", ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.SUNNARIUM_PART));
        OreDictionary.registerOre("craftingSunnarium", ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.SUNNARIUM));
        OreDictionary.registerOre("craftingMTCore", ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.MT_CORE));
        OreDictionary.registerOre("craftingMolecularTransformer", AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.molecular_transformer));
    }
    
    @SideOnly(Side.CLIENT)
    private static void setupRenderingGuf() {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityMolecularAssembler.class, (TileEntitySpecialRenderer)new PrettyMolecularTransformerTESR());
        ForgeHooksClient.registerTESRItemStack((Item)AdvancedSolarPanels.machines.getItem(), TEs.molecular_transformer.getId(), (Class)TEs.molecular_transformer.getTeClass());
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        Recipes.addCraftingRecipes();
        Recipes.addMachineRecipes();
        Recipes.addMolecularTransformerRecipes();
        TEs.buildDummies();
        ProgressBars.addStyles();
        TileEntityMolecularAssembler.MolecularOutput.registerNetwork();
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void doColourThings(final ColorHandlerEvent.Item event) {
        final ItemColors colours = event.getItemColors();
        final IItemColor armourColouring = ((Map)ReflectionUtil.getFieldValue(ReflectionUtil.getField((Class)ItemColors.class, (Class)Map.class), (Object)colours)).get(Items.field_151021_T.delegate);
        colours.func_186730_a(armourColouring, new Item[] { ASP_Items.HYBRID_SOLAR_HELMET.getInstance(), ASP_Items.ULTIMATE_HYBRID_SOLAR_HELMET.getInstance() });
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
    }
}
