// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.holder;

import com.creativemd.creativecore.CreativeCore;
import net.minecraftforge.fml.relauncher.Side;
import com.creativemd.creativecore.common.config.sync.ConfigSynchronization;

public class CreativeConfigRegistry extends ConfigHolderDynamic
{
    public static final CreativeConfigRegistry ROOT;
    
    @Override
    public ConfigHolderDynamic registerValue(final String key, final Object defaultValue) {
        return this.registerValue(key, defaultValue, ConfigSynchronization.UNIVERSAL, false);
    }
    
    @Override
    public ConfigHolderDynamic registerValue(final String key, final Object defaultValue, final ConfigSynchronization synchronization, final boolean requiresRestart) {
        return super.registerValue(key, defaultValue, synchronization, requiresRestart);
    }
    
    public ICreativeConfigHolder followPath(final String[] path) {
        ICreativeConfigHolder current = this;
        for (int i = 0; i < path.length; ++i) {
            final Object object = current.get(path[i]);
            if (!(object instanceof ICreativeConfigHolder)) {
                return null;
            }
            current = (ICreativeConfigHolder)object;
        }
        return this;
    }
    
    public boolean removeField(final String modid) {
        return this.fields.removeKey(modid);
    }
    
    public static void load(final String modid, final Side side) {
        CreativeCore.configHandler.load(modid, side);
    }
    
    static {
        ROOT = new CreativeConfigRegistry();
    }
}
