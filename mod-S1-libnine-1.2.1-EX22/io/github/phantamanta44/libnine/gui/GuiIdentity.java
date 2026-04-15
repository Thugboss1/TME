// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.gui;

import javax.annotation.Nullable;
import net.minecraft.inventory.Container;

public class GuiIdentity<S extends Container, C>
{
    private final String name;
    @Nullable
    private final Class<? extends L9Container> containerClass;
    
    public GuiIdentity(final String name, @Nullable final Class<? extends L9Container> containerClass) {
        this.name = name;
        this.containerClass = containerClass;
    }
    
    public String getName() {
        return this.name;
    }
    
    @Nullable
    public Class<? extends L9Container> getContainerClass() {
        return this.containerClass;
    }
    
    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof GuiIdentity && ((GuiIdentity)o).name.equals(this.name);
    }
}
