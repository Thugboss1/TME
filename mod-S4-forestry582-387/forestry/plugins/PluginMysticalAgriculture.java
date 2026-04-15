// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import forestry.core.utils.Log;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.fluids.FluidStack;
import forestry.api.farming.IFarmRegistry;
import com.google.common.collect.ImmutableList;
import net.minecraft.block.properties.IProperty;
import forestry.farming.logic.farmables.FarmableAgingCrop;
import net.minecraft.block.BlockCrops;
import forestry.api.farming.IFarmable;
import forestry.api.recipes.RecipeManagers;
import forestry.core.fluids.Fluids;
import forestry.api.core.ForestryAPI;
import forestry.modules.ModuleHelper;
import forestry.api.modules.ForestryModule;

@ForestryModule(containerID = "forestry_compat", moduleID = "mysticalagriculture", name = "Mystical Agriculture", author = "Nedelosk", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.mysticalagriculture.description")
public class PluginMysticalAgriculture extends CompatPlugin
{
    private static final String MAGICAL_AGRICULTURE = "mysticalagriculture";
    
    public PluginMysticalAgriculture() {
        super("Mystical Agriculture", "mysticalagriculture");
    }
    
    @Override
    public void registerRecipes() {
        if (ModuleHelper.isEnabled("farming")) {
            final ImmutableList<String> cropNames = this.getCropNames();
            if (cropNames.isEmpty()) {
                return;
            }
            final IFarmRegistry farmRegistry = ForestryAPI.farmRegistry;
            final int seedAmount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.seed");
            final FluidStack seedOil = Fluids.SEED_OIL.getFluid(seedAmount);
            for (final String cropName : cropNames) {
                final ItemStack seeds = this.getItemStack(cropName + "_seeds");
                final Block block = this.getBlock(cropName + "_crop");
                if (seeds != null && seedOil != null) {
                    RecipeManagers.squeezerManager.addRecipe(10, seeds, seedOil);
                }
                if (seeds != null && block != null) {
                    farmRegistry.registerFarmables("farmCrops", new FarmableAgingCrop(seeds, block, (IProperty<Integer>)BlockCrops.field_176488_a, 7, 0));
                }
            }
            for (int i = 1; i <= 5; ++i) {
                final ItemStack seeds2 = this.getItemStack("tier" + i + "_inferium_seeds");
                final Block block2 = this.getBlock("tier" + i + "_inferium_crop");
                if (seeds2 != null && seedOil != null) {
                    RecipeManagers.squeezerManager.addRecipe(10, seeds2, seedOil);
                }
                if (seeds2 != null && block2 != null) {
                    farmRegistry.registerFarmables("farmCrops", new FarmableAgingCrop(seeds2, block2, (IProperty<Integer>)BlockCrops.field_176488_a, 7, 0));
                }
            }
        }
    }
    
    private ImmutableList<String> getCropNames() {
        try {
            final Class<?> typeEnum = Class.forName("com.blakebr0.mysticalagriculture.lib.CropType$Type");
            if (typeEnum.getEnumConstants() == null) {
                return (ImmutableList<String>)ImmutableList.of();
            }
            final ImmutableList.Builder<String> builder = (ImmutableList.Builder<String>)new ImmutableList.Builder();
            for (final Object obj : typeEnum.getEnumConstants()) {
                if (obj instanceof IStringSerializable) {
                    builder.add((Object)((IStringSerializable)obj).func_176610_l());
                }
            }
            return (ImmutableList<String>)builder.build();
        }
        catch (final ClassNotFoundException e) {
            Log.error("Failed to find the class ('com.blakebr0.mysticalagriculture.lib.CropType$Type') that contains the crop types of 'Mystical Agriculture'.", new Object[0]);
            return (ImmutableList<String>)ImmutableList.of();
        }
    }
}
