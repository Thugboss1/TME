// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core;

import java.util.ArrayList;
import binnie.core.resource.ManagerResource;
import binnie.core.machines.ManagerMachine;
import binnie.core.liquid.ManagerLiquid;
import binnie.core.config.ManagerConfig;
import binnie.core.genetics.ManagerGenetics;
import java.util.List;

public final class Binnie
{
    public static final List<ManagerBase> MANAGERS;
    public static final ManagerGenetics GENETICS;
    public static final ManagerConfig CONFIGURATION;
    public static final ManagerLiquid LIQUID;
    public static final ManagerMachine MACHINE;
    public static final ManagerResource RESOURCE;
    
    static {
        MANAGERS = new ArrayList<ManagerBase>();
        GENETICS = new ManagerGenetics();
        CONFIGURATION = new ManagerConfig();
        LIQUID = new ManagerLiquid();
        MACHINE = new ManagerMachine();
        RESOURCE = new ManagerResource();
    }
}
