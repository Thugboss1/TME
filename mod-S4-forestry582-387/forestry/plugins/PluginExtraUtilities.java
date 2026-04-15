// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import forestry.api.farming.IFarmRegistry;
import forestry.farming.logic.farmables.FarmableAgingCrop;
import forestry.api.farming.IFarmable;
import net.minecraft.block.properties.IProperty;
import java.util.Collection;
import java.util.Collections;
import forestry.core.utils.Log;
import forestry.core.utils.BlockUtil;
import forestry.api.circuits.ICircuitLayout;
import forestry.core.items.EnumElectronTube;
import forestry.core.ModuleCore;
import forestry.api.circuits.ChipsetManager;
import com.google.common.collect.ImmutableSet;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import net.minecraft.block.Block;
import forestry.core.circuits.Circuits;
import forestry.farming.circuits.CircuitFarmLogic;
import net.minecraft.init.Blocks;
import forestry.api.farming.IFarmLogic;
import forestry.api.farming.IFarmProperties;
import java.util.function.BiFunction;
import forestry.farming.logic.FarmLogicRedOrchid;
import forestry.farming.FarmRegistry;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import forestry.core.config.Config;
import net.minecraft.item.ItemStack;
import forestry.api.modules.ForestryModule;

@ForestryModule(containerID = "forestry_compat", moduleID = "extra.utilities", name = "Extra Utilities", author = "Nirek", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.extrautilities.description")
public class PluginExtraUtilities extends CompatPlugin
{
    public static ItemStack orchidStack;
    
    public PluginExtraUtilities() {
        super("Extra Utilities", "extrautils2");
    }
    
    @Override
    public void doInit() {
        final Block redOrchid = this.getBlock("redorchid");
        final Block enderLilly = this.getBlock("enderlilly");
        if (Config.isExUtilRedOrchidEnabled() && redOrchid != null) {
            final Item item = Item.func_150898_a(redOrchid);
            this.registerFarmable(redOrchid, item, new ItemStack(Items.field_151137_ax), "farmOrchid");
            final IFarmProperties orchidFarm = FarmRegistry.getInstance().registerLogic("farmOrchid", (BiFunction<IFarmProperties, Boolean, IFarmLogic>)FarmLogicRedOrchid::new, new String[0]);
            orchidFarm.registerSoil(new ItemStack(Blocks.field_150450_ax), Blocks.field_150450_ax.func_176223_P());
            orchidFarm.registerSoil(new ItemStack(Blocks.field_150439_ay), Blocks.field_150439_ay.func_176223_P());
            Circuits.farmOrchidManaged = new CircuitFarmLogic("managedOrchid", orchidFarm, false);
            Circuits.farmOrchidManual = new CircuitFarmLogic("manualOrchid", orchidFarm, true);
            PluginExtraUtilities.orchidStack = new ItemStack(item);
        }
        if (Config.isExUtilEnderLilyEnabled() && enderLilly != null) {
            final Item item = Item.func_150898_a(enderLilly);
            this.registerFarmable(enderLilly, item, new ItemStack(Items.field_151079_bi), "farmEnder");
        }
    }
    
    @Override
    public Set<ResourceLocation> getDependencyUids() {
        return (Set<ResourceLocation>)ImmutableSet.of((Object)new ResourceLocation("forestry", "farming"));
    }
    
    @Override
    public void registerRecipes() {
        if (Circuits.farmOrchidManaged != null) {
            final ICircuitLayout layoutManaged = ChipsetManager.circuitRegistry.getLayout("forestry.farms.managed");
            final ICircuitLayout layoutManual = ChipsetManager.circuitRegistry.getLayout("forestry.farms.manual");
            if (layoutManaged == null || layoutManual == null) {
                return;
            }
            ChipsetManager.solderManager.addRecipe(layoutManaged, ModuleCore.getItems().tubes.get(EnumElectronTube.ORCHID, 1), Circuits.farmOrchidManaged);
            ChipsetManager.solderManager.addRecipe(layoutManual, ModuleCore.getItems().tubes.get(EnumElectronTube.ORCHID, 1), Circuits.farmOrchidManual);
        }
    }
    
    private void registerFarmable(final Block plantBlock, final Item plantItem, final ItemStack product, final String identifier) {
        final IProperty<Integer> growthProperty = BlockUtil.getProperty(plantBlock, "growth", Integer.class);
        if (growthProperty == null) {
            Log.error("Could not find the growth property of {}.", plantBlock.func_149732_F());
        }
        else {
            final IFarmRegistry registry = FarmRegistry.getInstance();
            final int harvestAge = Collections.max((Collection<? extends Integer>)growthProperty.func_177700_c());
            final int replantAge = (int)plantBlock.func_176223_P().func_177229_b((IProperty)growthProperty);
            registry.registerFarmables(identifier, new FarmableAgingCrop(new ItemStack(plantItem), plantBlock, product, growthProperty, harvestAge, replantAge));
        }
    }
    
    static {
        PluginExtraUtilities.orchidStack = ItemStack.field_190927_a;
    }
}
