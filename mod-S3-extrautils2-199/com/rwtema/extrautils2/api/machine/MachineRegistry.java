// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.machine;

import org.apache.logging.log4j.LogManager;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import javax.annotation.Nonnull;
import org.apache.logging.log4j.Logger;
import java.util.LinkedHashMap;

public class MachineRegistry
{
    private static final LinkedHashMap<String, Machine> machines;
    private static Logger logger;
    
    public static Machine register(@Nonnull final Machine machine) {
        return register(machine, Loader.instance().activeModContainer());
    }
    
    public static Machine register(@Nonnull final Machine machine, final ModContainer modContainer) {
        machine.container = modContainer;
        MachineRegistry.logger.trace("Registering " + machine.name + " from " + machine.container);
        registerMachineDo(machine);
        return machine;
    }
    
    private static void registerMachineDo(@Nonnull final Machine machine) {
        if (MachineRegistry.machines.containsKey(machine.name)) {
            throw new RuntimeException(machine.name + " already registered.");
        }
        MachineRegistry.machines.put(machine.name, machine);
    }
    
    public static boolean deregister(final Machine machine) {
        MachineRegistry.logger.trace(machine.name + " was deregistered by " + machine.container);
        return MachineRegistry.machines.remove(machine.name) == machine;
    }
    
    @Nullable
    public static Machine getMachine(final String machine) {
        return MachineRegistry.machines.get(machine);
    }
    
    public static Set<Machine> getMachineValues() {
        return (Set<Machine>)ImmutableSet.copyOf((Collection)MachineRegistry.machines.values());
    }
    
    static {
        machines = new LinkedHashMap<String, Machine>();
        MachineRegistry.logger = LogManager.getLogger("ExtraMachinaAPI");
    }
}
