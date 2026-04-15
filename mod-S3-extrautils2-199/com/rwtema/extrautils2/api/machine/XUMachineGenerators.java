// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.machine;

public class XUMachineGenerators
{
    public static final MachineSlotItem INPUT_ITEM;
    public static final MachineSlotFluid INPUT_FLUID;
    public static Machine FURNACE_GENERATOR;
    public static Machine SURVIVALIST_GENERATOR;
    public static Machine CULINARY_GENERATOR;
    public static Machine POTION_GENERATOR;
    public static Machine TNT_GENERATOR;
    public static Machine LAVA_GENERATOR;
    public static Machine PINK_GENERATOR;
    public static Machine NETHERSTAR_GENERATOR;
    public static Machine ENDER_GENERATOR;
    public static Machine REDSTONE_GENERATOR;
    public static Machine OVERCLOCK_GENERATOR;
    public static Machine DRAGON_GENERATOR;
    public static Machine ICE_GENERATOR;
    public static Machine DEATH_GENERATOR;
    public static Machine ENCHANT_GENERATOR;
    public static Machine SLIME_GENERATOR;
    
    static {
        INPUT_ITEM = new MachineSlotItem("input");
        INPUT_FLUID = new MachineSlotFluid("input_lava", 4000);
    }
}
