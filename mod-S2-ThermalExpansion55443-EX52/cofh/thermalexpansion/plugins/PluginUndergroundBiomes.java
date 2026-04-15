// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import cofh.thermalexpansion.util.managers.machine.ExtruderManager;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.thermalexpansion.ThermalExpansion;

public class PluginUndergroundBiomes extends PluginTEBase
{
    public static final String MOD_ID = "undergroundbiomes";
    public static final String MOD_NAME = "Underground Biomes";
    public int igneousEnergy;
    public int igneousLava;
    public int igneousWater;
    public int metamorphicEnergy;
    public int metamorphicLava;
    public int metamorphicWater;
    public int sedimentaryEnergy;
    public int sedimentaryLava;
    public int sedimentaryWater;
    
    public PluginUndergroundBiomes() {
        super("undergroundbiomes", "Underground Biomes");
        this.igneousEnergy = 1600;
        this.igneousLava = 0;
        this.igneousWater = 1000;
        this.metamorphicEnergy = 3200;
        this.metamorphicLava = 0;
        this.metamorphicWater = 2000;
        this.sedimentaryEnergy = 1600;
        this.sedimentaryLava = 0;
        this.sedimentaryWater = 1500;
    }
    
    @Override
    public void preInitDelegate() {
        final String category = "Plugins.Underground Biomes";
        String comment = "RF required to make Igneous stone.";
        this.igneousEnergy = ThermalExpansion.CONFIG.getConfiguration().getInt("IgneousEnergy", category, this.igneousEnergy, 800, 80000, comment);
        comment = "Lava required to make Igneous stone.";
        this.igneousLava = ThermalExpansion.CONFIG.getConfiguration().getInt("IgneousLava", category, this.igneousLava, 0, 4000, comment);
        comment = "Water required to make Igneous stone.";
        this.igneousWater = ThermalExpansion.CONFIG.getConfiguration().getInt("IgneousWater", category, this.igneousWater, 0, 4000, comment);
        comment = "RF required to make Metamorphic stone.";
        this.metamorphicEnergy = ThermalExpansion.CONFIG.getConfiguration().getInt("MetamorphicEnergy", category, this.metamorphicEnergy, 800, 80000, comment);
        comment = "Lava required to make Metamorphic stone.";
        this.metamorphicLava = ThermalExpansion.CONFIG.getConfiguration().getInt("MetamorphicLava", category, this.metamorphicLava, 0, 4000, comment);
        comment = "Water required to make Metamorphic stone.";
        this.metamorphicWater = ThermalExpansion.CONFIG.getConfiguration().getInt("MetamorphicWater", category, this.metamorphicWater, 0, 4000, comment);
        comment = "RF required to make Sedimentary stone.";
        this.sedimentaryEnergy = ThermalExpansion.CONFIG.getConfiguration().getInt("SedimentaryEnergy", category, this.sedimentaryEnergy, 800, 80000, comment);
        comment = "Lava required to make Sedimentary stone.";
        this.sedimentaryLava = ThermalExpansion.CONFIG.getConfiguration().getInt("SedimentaryLava", category, this.sedimentaryLava, 0, 4000, comment);
        comment = "Water required to make Sedimentary stone.";
        this.sedimentaryWater = ThermalExpansion.CONFIG.getConfiguration().getInt("SedimentaryWater", category, this.sedimentaryWater, 0, 4000, comment);
    }
    
    @Override
    public void initializeDelegate() {
        for (int i = 0; i < 8; ++i) {
            ExtruderManager.addRecipeIgneous(this.igneousEnergy, this.getItemStack("igneous_stone", 1, i), new FluidStack(FluidRegistry.LAVA, this.igneousLava), new FluidStack(FluidRegistry.WATER, this.igneousWater));
            ExtruderManager.addRecipeIgneous(this.metamorphicEnergy, this.getItemStack("metamorphic_stone", 1, i), new FluidStack(FluidRegistry.LAVA, this.metamorphicLava), new FluidStack(FluidRegistry.WATER, this.metamorphicWater));
            ExtruderManager.addRecipeSedimentary(this.sedimentaryEnergy, this.getItemStack("sedimentary_stone", 1, i), new FluidStack(FluidRegistry.LAVA, this.sedimentaryLava), new FluidStack(FluidRegistry.WATER, this.sedimentaryWater));
        }
    }
}
