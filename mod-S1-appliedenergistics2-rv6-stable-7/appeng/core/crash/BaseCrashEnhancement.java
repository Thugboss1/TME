// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.crash;

import net.minecraftforge.fml.common.ICrashCallable;

abstract class BaseCrashEnhancement implements ICrashCallable
{
    private final String name;
    private final String value;
    
    public BaseCrashEnhancement(final String name, final String value) {
        this.name = name;
        this.value = value;
    }
    
    public final String call() throws Exception {
        return this.value;
    }
    
    public final String getLabel() {
        return this.name;
    }
}
