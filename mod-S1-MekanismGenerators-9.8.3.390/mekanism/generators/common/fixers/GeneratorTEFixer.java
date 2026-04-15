// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.fixers;

import mekanism.common.fixers.MekanismDataFixers;
import mekanism.common.fixers.TEFixer;

public class GeneratorTEFixer extends TEFixer
{
    public GeneratorTEFixer(final MekanismDataFixers.MekFixers fixer) {
        super("mekanismgenerators", fixer);
        this.putEntry("AdvancedSolarGenerator", "advanced_solar_generator");
        this.putEntry("BioGenerator", "bio_generator");
        this.putEntry("ElectromagneticCoil", "electromagnetic_coil");
        this.putEntry("GasGenerator", "gas_generator");
        this.putEntry("HeatGenerator", "heat_generator");
        this.putEntry("ReactorController", "reactor_controller");
        this.putEntry("ReactorFrame", "reactor_frame");
        this.putEntry("ReactorGlass", "reactor_glass");
        this.putEntry("ReactorLaserFocus", "reactor_laser_focus");
        this.putEntry("ReactorLogicAdapter", "reactor_logic_adapter");
        this.putEntry("ReactorPort", "reactor_port");
        this.putEntry("RotationalComplex", "rotational_complex");
        this.putEntry("SaturatingCondenser", "saturating_condenser");
        this.putEntry("SolarGenerator", "solar_generator");
        this.putEntry("TurbineCasing", "turbine_casing");
        this.putEntry("TurbineRod", "turbine_rod");
        this.putEntry("TurbineValve", "turbine_valve");
        this.putEntry("TurbineVent", "turbine_vent");
        this.putEntry("WindTurbine", "wind_turbine");
    }
}
