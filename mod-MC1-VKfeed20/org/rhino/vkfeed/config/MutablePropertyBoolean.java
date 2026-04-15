// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.vkfeed.config;

import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class MutablePropertyBoolean extends MutableProperty<Boolean>
{
    public MutablePropertyBoolean(final Configuration config, final String name, final String category, final Boolean def, final String desc) {
        super(config, name, category, def, desc);
    }
    
    @Override
    public Boolean get() {
        return this.getConfig().getBoolean(this.getName(), this.getCategory(), (boolean)this.getDef(), this.getDesc());
    }
    
    @Override
    public boolean set(final Boolean value) {
        if (value != null && value != this.get()) {
            this.getConfig().get(this.getCategory(), this.getName(), (boolean)this.getDef(), this.getDesc()).set((boolean)value);
            return true;
        }
        return false;
    }
}
