// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.holder;

import com.creativemd.creativecore.common.config.sync.ConfigSynchronization;
import com.google.gson.JsonObject;
import net.minecraftforge.fml.relauncher.Side;
import java.util.Collection;

public interface ICreativeConfigHolder
{
    ICreativeConfigHolder parent();
    
    default String getName() {
        return this.path()[this.path().length - 1];
    }
    
    String[] path();
    
    Collection<? extends ConfigKey> fields();
    
    Collection<String> names();
    
    Object get(final String p0);
    
    ConfigKey getField(final String p0);
    
    boolean isDefault(final Side p0);
    
    void restoreDefault(final Side p0, final boolean p1);
    
    void load(final boolean p0, final boolean p1, final JsonObject p2, final Side p3);
    
    JsonObject save(final boolean p0, final boolean p1, final Side p2);
    
    boolean isEmpty(final Side p0);
    
    boolean isEmptyWithoutForce(final Side p0);
    
    ConfigSynchronization synchronization();
}
