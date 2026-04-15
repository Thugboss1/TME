// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import java.util.Set;
import com.google.common.collect.ImmutableSet;

public class TileEntityTransformerHV extends TileEntityTransformer
{
    public TileEntityTransformerHV() {
        this.acceptableLowerWires = (Set<String>)ImmutableSet.of((Object)"LV", (Object)"MV");
    }
    
    @Override
    protected boolean canTakeHV() {
        return true;
    }
    
    @Override
    protected float getLowerOffset() {
        return super.getHigherOffset();
    }
    
    @Override
    protected float getHigherOffset() {
        return 0.75f;
    }
    
    @Override
    public String getHigherWiretype() {
        return "HV";
    }
}
