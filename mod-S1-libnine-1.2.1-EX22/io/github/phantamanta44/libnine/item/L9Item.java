// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.item;

import io.github.phantamanta44.libnine.LibNine;
import net.minecraft.item.Item;

public class L9Item extends Item
{
    private final String internalName;
    
    public L9Item(final String name) {
        this.internalName = name;
        this.initName();
        this.initRegistration();
    }
    
    public void postInit() {
        this.initModel();
        this.initCreativeTab();
    }
    
    protected void initName() {
        this.func_77655_b(LibNine.PROXY.getRegistrar().getBound().prefix(this.getInternalName()));
    }
    
    protected void initRegistration() {
        this.setRegistryName(LibNine.PROXY.getRegistrar().getBound().newResourceLocation(this.getInternalName()));
        LibNine.PROXY.getRegistrar().queueItemReg(this);
    }
    
    protected void initModel() {
        LibNine.PROXY.getRegistrar().queueItemModelReg(this, this.getInternalName());
    }
    
    protected void initCreativeTab() {
        LibNine.PROXY.getRegistrar().getBound().setCreativeTabFor(this);
    }
    
    public String getInternalName() {
        return this.internalName;
    }
}
