// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.vkfeed.config;

import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class MutablePropertyString extends MutableProperty<String>
{
    public MutablePropertyString(final Configuration config, final String name, final String category, final String def, final String desc) {
        super(config, name, category, def, desc);
    }
    
    @Override
    public String get() {
        return this.getConfig().getString(this.getName(), this.getCategory(), (String)this.getDef(), this.getDesc());
    }
    
    @Override
    public boolean set(final String value) {
        if (value != null && !value.equals(this.get())) {
            this.getConfig().get(this.getCategory(), this.getName(), (String)this.getDef(), this.getDesc()).set(value);
            return true;
        }
        return false;
    }
}
