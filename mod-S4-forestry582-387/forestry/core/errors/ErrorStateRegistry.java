// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.errors;

import java.util.Collections;
import java.util.HashMap;
import com.google.common.collect.HashBiMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import forestry.api.core.IErrorLogic;
import java.util.Set;
import java.util.Map;
import forestry.api.core.IErrorState;
import com.google.common.collect.BiMap;
import forestry.api.core.IErrorStateRegistry;

public class ErrorStateRegistry implements IErrorStateRegistry
{
    private static final BiMap<Short, IErrorState> states;
    private static final Map<String, IErrorState> stateNames;
    private static final Set<IErrorState> stateView;
    
    @Override
    public void registerErrorState(final IErrorState state) {
        if (ErrorStateRegistry.states.containsKey((Object)state.getID())) {
            throw new RuntimeException("Forestry Error State does not possess a unique id.");
        }
        ErrorStateRegistry.states.put((Object)state.getID(), (Object)state);
        addStateName(state, state.getUniqueName());
    }
    
    @Override
    public void addAlias(final IErrorState state, final String name) {
        if (!ErrorStateRegistry.states.values().contains(state)) {
            throw new RuntimeException("Forestry Error State did not exist while trying to register alias.");
        }
        addStateName(state, name);
    }
    
    private static void addStateName(final IErrorState state, final String name) {
        if (!name.contains(":")) {
            throw new RuntimeException("Forestry Error State name must be in the format <modid>:<name>.");
        }
        if (ErrorStateRegistry.stateNames.containsKey(name)) {
            throw new RuntimeException("Forestry Error State does not possess a unique name.");
        }
        ErrorStateRegistry.stateNames.put(name, state);
    }
    
    @Override
    public IErrorState getErrorState(final short id) {
        return (IErrorState)ErrorStateRegistry.states.get((Object)id);
    }
    
    @Override
    public IErrorState getErrorState(final String name) {
        return ErrorStateRegistry.stateNames.get(name);
    }
    
    @Override
    public Set<IErrorState> getErrorStates() {
        return ErrorStateRegistry.stateView;
    }
    
    @Override
    public IErrorLogic createErrorLogic() {
        return new ErrorLogic();
    }
    
    @SideOnly(Side.CLIENT)
    public static void initSprites() {
        for (final IErrorState code : ErrorStateRegistry.states.values()) {
            code.registerSprite();
        }
    }
    
    static {
        states = (BiMap)HashBiMap.create();
        stateNames = new HashMap<String, IErrorState>();
        stateView = Collections.unmodifiableSet((Set<? extends IErrorState>)ErrorStateRegistry.states.inverse().keySet());
    }
}
