// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.vkfeed.config;

import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class MutableProperty<T>
{
    private final Configuration config;
    private final String name;
    private final String category;
    private final String desc;
    private final T def;
    
    public MutableProperty(final Configuration config, final String name, final String category, final T def, final String desc) {
        this.config = config;
        this.name = name;
        this.category = category;
        this.def = def;
        this.desc = desc;
        this.get();
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getCategory() {
        return this.category;
    }
    
    public String getDesc() {
        return this.desc;
    }
    
    public T getDef() {
        return this.def;
    }
    
    protected Configuration getConfig() {
        return this.config;
    }
    
    public abstract T get();
    
    public abstract boolean set(final T p0);
}
