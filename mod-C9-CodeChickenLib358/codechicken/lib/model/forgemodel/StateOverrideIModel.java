// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.forgemodel;

import net.minecraftforge.client.model.IModel;
import net.minecraftforge.common.model.IModelState;

public class StateOverrideIModel extends WrappedIModel
{
    private final IModelState wrappedState;
    
    public StateOverrideIModel(final IModel wrapped, final IModelState wrappedState) {
        super(wrapped);
        this.wrappedState = wrappedState;
    }
    
    @Override
    public IModelState getDefaultState() {
        return this.wrappedState;
    }
}
