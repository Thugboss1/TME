// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalfoundation.item.ItemMaterial;
import net.minecraftforge.fluids.FluidRegistry;

public class PluginImmersiveEngineering extends PluginTEBase
{
    public static final String MOD_ID = "immersiveengineering";
    public static final String MOD_NAME = "Immersive Engineering";
    
    public PluginImmersiveEngineering() {
        super("immersiveengineering", "Immersive Engineering");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack treatedWood = this.getItemStack("treated_wood", 1, 0);
        final Fluid creosote = FluidRegistry.getFluid("creosote");
        final Fluid plant_oil = FluidRegistry.getFluid("plantoil");
        if (plant_oil != null) {
            TransposerManager.addFillRecipe(800, ItemMaterial.dustBiomass, ItemMaterial.dustBiomassRich, new FluidStack(plant_oil, 160), false);
            TransposerManager.addFillRecipe(800, ItemMaterial.dustBioblend, ItemMaterial.dustBioblendRich, new FluidStack(plant_oil, 160), false);
        }
    }
}
