// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.state.IBlockState;
import com.google.common.base.Optional;
import java.util.stream.Stream;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmRegistry;
import forestry.api.fuels.FuelManager;
import forestry.api.fuels.GeneratorFuel;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import forestry.api.recipes.RecipeManagers;
import forestry.core.fluids.Fluids;
import forestry.farming.logic.farmables.FarmableDoubleCrop;
import forestry.api.farming.IFarmable;
import net.minecraft.init.Blocks;
import java.util.function.Supplier;
import net.minecraft.block.properties.IProperty;
import forestry.api.core.ForestryAPI;
import forestry.api.modules.ForestryModule;

@ForestryModule(containerID = "forestry_compat", moduleID = "immersiveengineering", name = "ImmersiveEngineering", author = "marcin212", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.immersiveengineering.description")
public class PluginImmersiveEngineering extends CompatPlugin
{
    public PluginImmersiveEngineering() {
        super("ImmersiveEngineering", "immersiveengineering");
    }
    
    @Override
    public void postInit() {
        final IFarmRegistry farmRegistry = ForestryAPI.farmRegistry;
        final ItemStack hempSeed = this.getItemStack("seed");
        final Block hempCrop = this.getBlock("hemp");
        if (hempCrop != null) {
            final int seedAmount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.seed");
            final Stream<IProperty<?>> propertyStream = hempCrop.func_176194_O().func_177623_d().stream();
            final IProperty age = propertyStream.filter(p -> p.func_177701_a().equals("type")).findAny().orElseGet(null);
            if (hempSeed != null && hempCrop != Blocks.field_150350_a && age != null) {
                final Optional bottom0 = age.func_185929_b("bottom0");
                final Optional bottom2 = age.func_185929_b("bottom4");
                final Optional top0 = age.func_185929_b("top0");
                if (bottom0.isPresent() && top0.isPresent()) {
                    final IBlockState defaultState = hempCrop.func_176223_P();
                    final IBlockState planted = defaultState.func_177226_a(age, (Comparable)bottom0.get());
                    final IBlockState mature = defaultState.func_177226_a(age, (Comparable)bottom2.get());
                    final IBlockState topMature = defaultState.func_177226_a(age, (Comparable)top0.get());
                    farmRegistry.registerFarmables("farmCrops", new FarmableDoubleCrop(hempSeed, planted, mature, topMature, true));
                    final FluidStack seedOil = Fluids.SEED_OIL.getFluid(seedAmount);
                    if (seedOil != null) {
                        RecipeManagers.squeezerManager.addRecipe(10, hempSeed, seedOil);
                    }
                }
            }
        }
        final Fluid ethanol = FluidRegistry.getFluid("ethanol");
        if (ethanol != null) {
            final GeneratorFuel ethanolFuel = new GeneratorFuel(new FluidStack(ethanol, 1), (int)(32.0f * ForestryAPI.activeMode.getFloatSetting("fuel.ethanol.generator")), 4);
            FuelManager.generatorFuel.put(ethanol, ethanolFuel);
        }
    }
}
