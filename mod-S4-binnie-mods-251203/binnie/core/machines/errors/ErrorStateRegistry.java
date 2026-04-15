// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.errors;

import java.util.HashMap;
import java.util.Map;

public class ErrorStateRegistry
{
    private static final Map<String, IErrorStateDefinition> states;
    
    public static void registerErrorState(final IErrorStateDefinition state) {
        final String uid = state.getUID();
        if (!uid.contains(":")) {
            throw new RuntimeException("Binnie Error State name must be in the format <modid>:<name>.");
        }
        if (ErrorStateRegistry.states.containsKey(uid)) {
            throw new RuntimeException("Binnie Error State does not possess a unique name.");
        }
        ErrorStateRegistry.states.put(uid, state);
    }
    
    public static IErrorStateDefinition getErrorState(final String name) {
        if (name == null || name.isEmpty()) {
            return CoreErrorCode.UNKNOWN;
        }
        return ErrorStateRegistry.states.get(name);
    }
    
    static {
        states = new HashMap<String, IErrorStateDefinition>();
    }
}
