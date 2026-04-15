// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.block;

import java.util.Objects;
import net.minecraft.block.material.EnumPushReaction;
import crafttweaker.api.block.IMobilityFlag;

public class MCMobilityFlag implements IMobilityFlag
{
    private final EnumPushReaction mobilityFlag;
    
    public MCMobilityFlag(final EnumPushReaction mobilityFlag) {
        this.mobilityFlag = mobilityFlag;
    }
    
    @Override
    public boolean matches(final IMobilityFlag other) {
        return this.mobilityFlag.equals(other.getInternal());
    }
    
    @Override
    public EnumPushReaction getInternal() {
        return this.mobilityFlag;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCMobilityFlag that = (MCMobilityFlag)o;
        return this.mobilityFlag == that.mobilityFlag;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.mobilityFlag);
    }
}
