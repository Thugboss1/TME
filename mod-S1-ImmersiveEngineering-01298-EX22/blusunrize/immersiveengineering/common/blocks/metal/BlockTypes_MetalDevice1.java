// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import java.util.Locale;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;
import net.minecraft.util.IStringSerializable;

public enum BlockTypes_MetalDevice1 implements IStringSerializable, BlockIEBase.IBlockEnum
{
    BLAST_FURNACE_PREHEATER, 
    FURNACE_HEATER, 
    DYNAMO, 
    THERMOELECTRIC_GEN, 
    ELECTRIC_LANTERN, 
    CHARGING_STATION, 
    FLUID_PIPE, 
    SAMPLE_DRILL, 
    TESLA_COIL, 
    FLOODLIGHT, 
    TURRET_CHEM, 
    TURRET_GUN, 
    TURRET_RAIL, 
    BELLJAR;
    
    public String func_176610_l() {
        return this.toString().toLowerCase(Locale.ENGLISH);
    }
    
    public int getMeta() {
        return this.ordinal();
    }
    
    public boolean listForCreative() {
        return this.ordinal() != 12;
    }
}
