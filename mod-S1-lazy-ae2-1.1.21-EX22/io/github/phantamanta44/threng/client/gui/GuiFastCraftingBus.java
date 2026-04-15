// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.client.gui;

import net.minecraft.client.resources.I18n;
import io.github.phantamanta44.libnine.client.gui.component.GuiComponent;
import io.github.phantamanta44.threng.util.SlotType;
import io.github.phantamanta44.libnine.util.world.IAllocableSides;
import io.github.phantamanta44.threng.client.gui.component.GuiComponentSidedIo;
import net.minecraft.client.Minecraft;
import io.github.phantamanta44.libnine.gui.L9Container;
import io.github.phantamanta44.threng.constant.ResConst;
import io.github.phantamanta44.threng.inventory.ContainerFastCraftingBus;
import io.github.phantamanta44.libnine.client.gui.L9GuiContainer;

public class GuiFastCraftingBus extends L9GuiContainer
{
    public GuiFastCraftingBus(final ContainerFastCraftingBus cont) {
        super((L9Container)cont, ResConst.GUI_FAST_CRAFTER.getTexture());
        this.addComponent((GuiComponent)new GuiComponentSidedIo((IAllocableSides<SlotType.BasicIO>)cont, 7, 11 + Minecraft.func_71410_x().field_71466_p.field_78288_b));
    }
    
    public void drawForeground(final float partialTicks, final int mX, final int mY) {
        this.drawContainerName(I18n.func_135052_a("threng.container.fast_crafter", new Object[0]));
    }
}
