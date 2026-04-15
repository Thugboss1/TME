// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.errors;

import forestry.api.core.ForestryAPI;
import java.util.Iterator;
import net.minecraft.network.PacketBuffer;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.HashSet;
import forestry.api.core.IErrorState;
import java.util.Set;
import forestry.api.core.IErrorLogic;

public class ErrorLogic implements IErrorLogic
{
    private final Set<IErrorState> errorStates;
    
    public ErrorLogic() {
        this.errorStates = new HashSet<IErrorState>();
    }
    
    @Override
    public final boolean setCondition(final boolean condition, final IErrorState errorState) {
        if (errorState == null) {
            return false;
        }
        if (condition) {
            this.errorStates.add(errorState);
        }
        else {
            this.errorStates.remove(errorState);
        }
        return condition;
    }
    
    @Override
    public final boolean contains(final IErrorState state) {
        return this.errorStates.contains(state);
    }
    
    @Override
    public final boolean hasErrors() {
        return !this.errorStates.isEmpty();
    }
    
    @Override
    public final ImmutableSet<IErrorState> getErrorStates() {
        return (ImmutableSet<IErrorState>)ImmutableSet.copyOf((Collection)this.errorStates);
    }
    
    @Override
    public void clearErrors() {
        this.errorStates.clear();
    }
    
    @Override
    public void writeData(final PacketBuffer data) {
        data.writeShort(this.errorStates.size());
        for (final IErrorState errorState : this.errorStates) {
            data.writeShort((int)errorState.getID());
        }
    }
    
    @Override
    public void readData(final PacketBuffer data) {
        this.clearErrors();
        final short errorStateCount = data.readShort();
        for (int i = 0; i < errorStateCount; ++i) {
            final short errorStateId = data.readShort();
            final IErrorState errorState = ForestryAPI.errorStateRegistry.getErrorState(errorStateId);
            if (errorState != null) {
                this.errorStates.add(errorState);
            }
        }
    }
}
