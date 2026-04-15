// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.client.gui.base;

import io.github.phantamanta44.libnine.client.gui.component.GuiComponent;
import io.github.phantamanta44.threng.client.gui.component.GuiComponentEnergyBar;
import io.github.phantamanta44.libnine.gui.L9Container;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import io.github.phantamanta44.libnine.client.gui.L9GuiContainer;
import io.github.phantamanta44.threng.inventory.base.ContainerEnergized;

public abstract class GuiEnergized<T extends ContainerEnergized<?>> extends L9GuiContainer
{
    protected final T cont;
    
    public GuiEnergized(final T cont, @Nullable final ResourceLocation bg) {
        super((L9Container)cont, bg);
        this.cont = cont;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.addComponent((GuiComponent)new GuiComponentEnergyBar(this.cont.getEnergyStorage()));
    }
}
