// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api;

import net.minecraftforge.fluids.FluidStack;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasStack;
import mekanism.api.infuse.InfuseType;
import net.minecraft.item.ItemStack;

public interface MekanismRecipeHelper
{
    void addEnrichmentChamberRecipe(final ItemStack p0, final ItemStack p1);
    
    void addOsmiumCompressorRecipe(final ItemStack p0, final ItemStack p1);
    
    @Deprecated
    void addCombinerRecipe(final ItemStack p0, final ItemStack p1);
    
    void addCombinerRecipe(final ItemStack p0, final ItemStack p1, final ItemStack p2);
    
    void addCrusherRecipe(final ItemStack p0, final ItemStack p1);
    
    void addPurificationChamberRecipe(final ItemStack p0, final ItemStack p1);
    
    void addMetallurgicInfuserRecipe(final InfuseType p0, final int p1, final ItemStack p2, final ItemStack p3);
    
    void addChemicalInfuserRecipe(final GasStack p0, final GasStack p1, final GasStack p2);
    
    void addChemicalOxidizerRecipe(final ItemStack p0, final GasStack p1);
    
    void addChemicalInjectionChamberRecipe(final ItemStack p0, final Gas p1, final ItemStack p2);
    
    void addElectrolyticSeparatorRecipe(final FluidStack p0, final double p1, final GasStack p2, final GasStack p3);
    
    void addPrecisionSawmillRecipe(final ItemStack p0, final ItemStack p1, final ItemStack p2, final double p3);
    
    void addPrecisionSawmillRecipe(final ItemStack p0, final ItemStack p1);
    
    void addChemicalDissolutionChamberRecipe(final ItemStack p0, final GasStack p1);
    
    void addChemicalWasherRecipe(final GasStack p0, final GasStack p1);
    
    void addChemicalCrystallizerRecipe(final GasStack p0, final ItemStack p1);
    
    void addPRCRecipe(final ItemStack p0, final FluidStack p1, final GasStack p2, final ItemStack p3, final GasStack p4, final double p5, final int p6);
    
    void addThermalEvaporationRecipe(final FluidStack p0, final FluidStack p1);
    
    void addSolarNeutronRecipe(final GasStack p0, final GasStack p1);
}
