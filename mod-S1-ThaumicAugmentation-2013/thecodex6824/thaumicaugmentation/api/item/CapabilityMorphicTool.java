// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.item;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public final class CapabilityMorphicTool
{
    @CapabilityInject(IMorphicTool.class)
    public static final Capability<IMorphicTool> MORPHIC_TOOL;
    
    private CapabilityMorphicTool() {
    }
    
    static {
        MORPHIC_TOOL = null;
    }
}
