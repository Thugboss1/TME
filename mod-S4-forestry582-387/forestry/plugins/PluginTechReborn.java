// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import forestry.api.circuits.ICircuitLayout;
import forestry.apiculture.items.ItemRegistryApiculture;
import forestry.farming.logic.farmables.FarmableSapling;
import forestry.api.farming.IFarmable;
import forestry.api.circuits.ChipsetManager;
import forestry.core.recipes.RecipeUtil;
import net.minecraft.init.Blocks;
import forestry.core.blocks.BlockBogEarth;
import forestry.api.core.ForestryAPI;
import forestry.core.utils.Log;
import java.util.Map;
import com.google.common.collect.ImmutableMap;
import forestry.apiculture.items.EnumPropolis;
import forestry.apiculture.ModuleApiculture;
import forestry.core.items.EnumElectronTube;
import forestry.core.ModuleCore;
import forestry.core.fluids.Fluids;
import forestry.api.recipes.RecipeManagers;
import forestry.core.utils.ModUtil;
import forestry.modules.ModuleHelper;
import net.minecraftforge.fml.common.Optional;
import techreborn.api.ISubItemRetriever;
import techreborn.api.TechRebornAPI;
import forestry.core.circuits.Circuits;
import forestry.farming.circuits.CircuitFarmLogic;
import forestry.api.farming.IFarmLogic;
import forestry.api.farming.IFarmProperties;
import java.util.function.BiFunction;
import forestry.farming.logic.FarmLogicRubber;
import forestry.farming.FarmRegistry;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.item.ItemStack;
import forestry.api.modules.ForestryModule;

@ForestryModule(containerID = "forestry_compat", moduleID = "techreborn", name = "TechReborn", author = "temp1011", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.techreborn.description")
public class PluginTechReborn extends CompatPlugin
{
    public static final String MOD_ID = "techreborn";
    @GameRegistry.ItemStackHolder("techreborn:rubber_log")
    @Nullable
    public static ItemStack RUBBER_WOOD;
    @GameRegistry.ItemStackHolder("techreborn:rubber_sapling")
    @Nullable
    public static final ItemStack RUBBER_SAPLING;
    public static ItemStack sap;
    public static ItemStack rubber;
    
    public PluginTechReborn() {
        super("TechReborn", "techreborn");
    }
    
    @Override
    public void preInit() {
        final IFarmProperties rubberFarm = FarmRegistry.getInstance().registerLogic("farmRubber", (BiFunction<IFarmProperties, Boolean, IFarmLogic>)FarmLogicRubber::new, new String[0]);
        Circuits.farmRubberManual = new CircuitFarmLogic("manualRubber", rubberFarm, true);
    }
    
    @Optional.Method(modid = "techreborn")
    @Override
    public void doInit() {
        final ISubItemRetriever getItem = TechRebornAPI.subItemRetriever;
        PluginTechReborn.sap = getItem.getPartByName("rubberSap");
        PluginTechReborn.rubber = getItem.getPartByName("rubber");
    }
    
    @Optional.Method(modid = "techreborn")
    @Override
    public void registerCrates() {
        final ItemStack scrap = TechRebornAPI.subItemRetriever.getPartByName("scrap");
        final ItemStack uuMatter = this.getItemStack("uumatter");
        ModuleHelper.registerCrate(PluginTechReborn.sap);
        ModuleHelper.registerCrate(scrap);
        ModuleHelper.registerCrate(uuMatter);
        ModuleHelper.registerCrate("ingotLead");
        ModuleHelper.registerCrate("ingotAluminum");
        ModuleHelper.registerCrate("ingotBrass");
        ModuleHelper.registerCrate("ingotNickel");
        if (!ModUtil.isModLoaded("ic2")) {
            ModuleHelper.registerCrate("ingotSilver");
            ModuleHelper.registerCrate("itemRubber");
        }
    }
    
    @Override
    public void registerBackpackItems() {
        ModuleHelper.addItemToBackpack("forestry.forester", PluginTechReborn.sap);
    }
    
    @Optional.Method(modid = "techreborn")
    @Override
    public void registerRecipes() {
        RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, Fluids.GLASS.getFluid(500), ModuleCore.items.tubes.get(EnumElectronTube.RUBBER, 4), new Object[] { " X ", "#X#", "XXX", '#', "dustRedstone", 'X', "itemRubber" });
        if (ModuleHelper.isEnabled("apiculture")) {
            final ItemRegistryApiculture beeItems = ModuleApiculture.getItems();
            if (!ModUtil.isModLoaded("ic2")) {
                RecipeManagers.centrifugeManager.addRecipe(20, beeItems.propolis.get(EnumPropolis.NORMAL, 1), (Map<ItemStack, Float>)ImmutableMap.of((Object)PluginTechReborn.sap, (Object)1.0f));
            }
            else {
                Log.info("Using ic2 Propolis recipe rather than Tech Reborn", new Object[0]);
            }
        }
        final int bogEarthOutputCan = ForestryAPI.activeMode.getIntegerSetting("recipe.output.bogearth.can");
        if (bogEarthOutputCan > 0) {
            final ItemStack waterCell = TechRebornAPI.subItemRetriever.getCellByName("water");
            final ItemStack bogEarthCan = ModuleCore.getBlocks().bogEarth.get(BlockBogEarth.SoilType.BOG_EARTH, bogEarthOutputCan);
            RecipeUtil.addRecipe("techreborn_bog_earth_can", bogEarthCan, "#Y#", "YXY", "#Y#", '#', Blocks.field_150346_d, 'X', waterCell, 'Y', "sand");
        }
        if (ModuleHelper.isEnabled("farming")) {
            final ICircuitLayout layoutManual = ChipsetManager.circuitRegistry.getLayout("forestry.farms.manual");
            ChipsetManager.solderManager.addRecipe(layoutManual, ModuleCore.items.tubes.get(EnumElectronTube.RUBBER, 1), Circuits.farmRubberManual);
            ForestryAPI.farmRegistry.registerFarmables("rubberTreeFarm", new FarmableSapling(PluginTechReborn.RUBBER_SAPLING, new ItemStack[0]));
        }
    }
    
    public static boolean rubberItemsSuccess() {
        final IForgeRegistry<Item> registry = (IForgeRegistry<Item>)ForgeRegistries.ITEMS;
        return registry.containsKey(new ResourceLocation("techreborn", "rubber_wood")) && registry.containsKey(new ResourceLocation("techreborn", "part"));
    }
    
    static {
        PluginTechReborn.RUBBER_WOOD = null;
        RUBBER_SAPLING = null;
    }
}
