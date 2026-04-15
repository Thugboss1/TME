// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import java.util.Locale;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;
import net.minecraft.util.IStringSerializable;

public enum BlockTypes_Connector implements IStringSerializable, BlockIEBase.IBlockEnum
{
    CONNECTOR_LV, 
    RELAY_LV, 
    CONNECTOR_MV, 
    RELAY_MV, 
    CONNECTOR_HV, 
    RELAY_HV, 
    CONNECTOR_STRUCTURAL, 
    TRANSFORMER, 
    TRANSFORMER_HV, 
    BREAKERSWITCH, 
    REDSTONE_BREAKER, 
    ENERGY_METER, 
    CONNECTOR_REDSTONE, 
    CONNECTOR_PROBE, 
    FEEDTHROUGH;
    
    public String func_176610_l() {
        return this.toString().toLowerCase(Locale.ENGLISH);
    }
    
    public int getMeta() {
        return this.ordinal();
    }
    
    public boolean listForCreative() {
        return this != BlockTypes_Connector.FEEDTHROUGH;
    }
}
