// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import net.minecraft.util.ResourceLocation;
import mekanism.api.gas.OreGas;
import java.util.Locale;
import net.minecraftforge.fluids.FluidRegistry;
import mekanism.api.gas.GasRegistry;
import net.minecraftforge.fluids.Fluid;
import mekanism.api.gas.Gas;

public class MekanismFluids
{
    public static final Gas Hydrogen;
    public static final Gas Oxygen;
    public static final Gas Water;
    public static final Gas Chlorine;
    public static final Gas SulfurDioxide;
    public static final Gas SulfurTrioxide;
    public static final Gas SulfuricAcid;
    public static final Gas HydrogenChloride;
    public static final Fluid HeavyWater;
    public static final Fluid Steam;
    public static final Gas LiquidOsmium;
    public static final Gas Ethene;
    public static final Gas Sodium;
    public static final Gas Brine;
    public static final Gas Deuterium;
    public static final Gas Tritium;
    public static final Gas FusionFuel;
    public static final Gas Lithium;
    
    public static void register() {
        GasRegistry.register(MekanismFluids.Hydrogen).registerFluid("liquidhydrogen");
        GasRegistry.register(MekanismFluids.Oxygen).registerFluid("liquidoxygen");
        GasRegistry.register(MekanismFluids.Water).registerFluid();
        GasRegistry.register(MekanismFluids.Chlorine).registerFluid("liquidchlorine");
        GasRegistry.register(MekanismFluids.SulfurDioxide).registerFluid("liquidsulfurdioxide");
        GasRegistry.register(MekanismFluids.SulfurTrioxide).registerFluid("liquidsulfurtrioxide");
        GasRegistry.register(MekanismFluids.SulfuricAcid).registerFluid();
        GasRegistry.register(MekanismFluids.HydrogenChloride).registerFluid("liquidhydrogenchloride");
        GasRegistry.register(MekanismFluids.Ethene).registerFluid("liquidethene");
        GasRegistry.register(MekanismFluids.Sodium).registerFluid("liquidsodium");
        GasRegistry.register(MekanismFluids.Brine).registerFluid();
        GasRegistry.register(MekanismFluids.Deuterium).registerFluid("liquiddeuterium");
        GasRegistry.register(MekanismFluids.Tritium).registerFluid("liquidtritium");
        GasRegistry.register(MekanismFluids.FusionFuel).registerFluid("liquidfusionfuel");
        GasRegistry.register(MekanismFluids.Lithium).registerFluid("liquidlithium");
        GasRegistry.register(MekanismFluids.LiquidOsmium).setVisible(false);
        FluidRegistry.registerFluid(MekanismFluids.HeavyWater);
        FluidRegistry.registerFluid(MekanismFluids.Steam);
        for (final Resource resource : Resource.values()) {
            final String name = resource.getName();
            final String nameLower = name.toLowerCase(Locale.ROOT);
            final OreGas clean = new OreGas("clean" + name, "oregas." + nameLower, resource.tint);
            GasRegistry.register(clean);
            GasRegistry.register(new OreGas(nameLower, "oregas." + nameLower, resource.tint, clean));
        }
        FluidRegistry.enableUniversalBucket();
        FluidRegistry.addBucketForFluid(MekanismFluids.HeavyWater);
        FluidRegistry.addBucketForFluid(MekanismFluids.Brine.getFluid());
        FluidRegistry.addBucketForFluid(MekanismFluids.Lithium.getFluid());
    }
    
    static {
        Hydrogen = new Gas("hydrogen", 16777215);
        Oxygen = new Gas("oxygen", 7135999);
        Water = new Gas("water", "mekanism:blocks/liquid/LiquidSteam");
        Chlorine = new Gas("chlorine", 13625344);
        SulfurDioxide = new Gas("sulfurdioxide", 11115920);
        SulfurTrioxide = new Gas("sulfurtrioxide", 13528172);
        SulfuricAcid = new Gas("sulfuricacid", 8552491);
        HydrogenChloride = new Gas("hydrogenchloride", 11071977);
        HeavyWater = new Fluid("heavywater", new ResourceLocation("mekanism", "blocks/liquid/LiquidHeavyWater"), new ResourceLocation("mekanism", "blocks/liquid/LiquidHeavyWater"));
        Steam = new Fluid("steam", new ResourceLocation("mekanism", "blocks/liquid/LiquidSteam"), new ResourceLocation("mekanism", "blocks/liquid/LiquidSteam")).setGaseous(true);
        LiquidOsmium = new Gas("liquidosmium", 5422538);
        Ethene = new Gas("ethene", 15387897);
        Sodium = new Gas("sodium", 15335156);
        Brine = new Gas("brine", 16707484);
        Deuterium = new Gas("deuterium", 16724530);
        Tritium = new Gas("tritium", 6618992);
        FusionFuel = new Gas("fusionfuel", 8257661);
        Lithium = new Gas("lithium", 15442944);
    }
}
