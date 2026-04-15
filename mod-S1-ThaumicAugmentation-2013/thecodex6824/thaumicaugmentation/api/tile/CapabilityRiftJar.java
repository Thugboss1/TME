// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.tile;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public final class CapabilityRiftJar
{
    @CapabilityInject(IRiftJar.class)
    public static Capability<IRiftJar> RIFT_JAR;
    
    private CapabilityRiftJar() {
    }
    
    static {
        CapabilityRiftJar.RIFT_JAR = null;
    }
}
