// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy;

import java.awt.Color;
import com.buuz135.industrial.fluid.IFOreFluid;
import com.buuz135.industrial.fluid.IFCustomFluid;

public class FluidsRegistry
{
    public static IFCustomFluid ESSENCE;
    public static IFCustomFluid MILK;
    public static IFCustomFluid MEAT;
    public static IFCustomFluid LATEX;
    public static IFCustomFluid SEWAGE;
    public static IFCustomFluid SLUDGE;
    public static IFCustomFluid BIOFUEL;
    public static IFCustomFluid PINK_SLIME;
    public static IFCustomFluid PROTEIN;
    public static IFOreFluid ORE_FLUID_RAW;
    public static IFOreFluid ORE_FLUID_FERMENTED;
    
    public static void registerFluids() {
        (FluidsRegistry.ESSENCE = (IFCustomFluid)new IFCustomFluid("essence", 300, Color.decode("0x408000")).setLuminosity(15)).register();
        (FluidsRegistry.MILK = new IFCustomFluid("milk", 300, Color.WHITE)).register();
        (FluidsRegistry.MEAT = new IFCustomFluid("meat", 375, Color.decode("0x996633"))).register();
        (FluidsRegistry.LATEX = new IFCustomFluid("latex", 375, Color.decode("0xc2c2a3"))).register();
        (FluidsRegistry.SEWAGE = new IFCustomFluid("sewage", 300, Color.decode("0x993300"))).register();
        (FluidsRegistry.SLUDGE = new IFCustomFluid("sludge", 600, Color.decode("0x330033"))).register();
        (FluidsRegistry.BIOFUEL = new IFCustomFluid("biofuel", 600, Color.decode("0x993399"))).register();
        (FluidsRegistry.PINK_SLIME = new IFCustomFluid("if.pink_slime", 300, Color.decode("0xff66cc"))).register();
        (FluidsRegistry.PROTEIN = new IFCustomFluid("if.protein", 600, Color.decode("0xff5050"))).register();
        (FluidsRegistry.ORE_FLUID_RAW = new IFOreFluid("raw")).register();
        (FluidsRegistry.ORE_FLUID_FERMENTED = new IFOreFluid("fermented")).register();
    }
}
