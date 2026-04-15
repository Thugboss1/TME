// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.errors;

import com.google.common.collect.ImmutableSet;
import net.minecraft.network.PacketBuffer;
import forestry.api.core.IErrorState;
import forestry.api.core.IErrorLogic;

public class FakeErrorLogic implements IErrorLogic
{
    public static final FakeErrorLogic instance;
    
    private FakeErrorLogic() {
    }
    
    @Override
    public boolean setCondition(final boolean condition, final IErrorState errorState) {
        return false;
    }
    
    @Override
    public boolean contains(final IErrorState state) {
        return false;
    }
    
    @Override
    public boolean hasErrors() {
        return true;
    }
    
    @Override
    public void clearErrors() {
    }
    
    @Override
    public void writeData(final PacketBuffer data) {
    }
    
    @Override
    public void readData(final PacketBuffer data) {
    }
    
    @Override
    public ImmutableSet<IErrorState> getErrorStates() {
        return (ImmutableSet<IErrorState>)ImmutableSet.of();
    }
    
    static {
        instance = new FakeErrorLogic();
    }
}
