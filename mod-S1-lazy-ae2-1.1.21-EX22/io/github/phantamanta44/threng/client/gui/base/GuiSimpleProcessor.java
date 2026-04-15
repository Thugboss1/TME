// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.client.gui.base;

import io.github.phantamanta44.libnine.client.gui.component.GuiComponent;
import io.github.phantamanta44.threng.util.SlotType;
import io.github.phantamanta44.libnine.util.world.IAllocableSides;
import io.github.phantamanta44.threng.client.gui.component.GuiComponentSidedIo;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import io.github.phantamanta44.threng.inventory.base.ContainerSimpleProcessor;

public abstract class GuiSimpleProcessor<T extends ContainerSimpleProcessor<?>> extends GuiEnergized<T>
{
    public GuiSimpleProcessor(final T cont, @Nullable final ResourceLocation bg) {
        super(cont, bg);
        this.addComponent((GuiComponent)new GuiComponentSidedIo((IAllocableSides<SlotType.BasicIO>)cont));
    }
}
