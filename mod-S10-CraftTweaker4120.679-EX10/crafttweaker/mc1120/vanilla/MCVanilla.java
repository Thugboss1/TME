// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.vanilla;

import crafttweaker.api.vanilla.ISeedRegistry;
import crafttweaker.api.vanilla.IVanilla;

public class MCVanilla implements IVanilla
{
    private final MCSeedRegistry seedRegistry;
    
    public MCVanilla() {
        this.seedRegistry = new MCSeedRegistry();
    }
    
    @Override
    public ISeedRegistry getSeeds() {
        return this.seedRegistry;
    }
}
