// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.client.gui;

import io.github.phantamanta44.libnine.util.render.GuiUtils;
import net.minecraft.client.renderer.GlStateManager;
import appeng.util.ReadableNumberConverter;
import appeng.container.slot.SlotFake;
import net.minecraft.inventory.Slot;
import net.minecraft.client.resources.I18n;
import io.github.phantamanta44.threng.tile.TileLevelMaintainer;
import io.github.phantamanta44.libnine.client.gui.component.GuiComponent;
import java.util.function.LongConsumer;
import io.github.phantamanta44.libnine.gui.L9Container;
import io.github.phantamanta44.threng.constant.ResConst;
import io.github.phantamanta44.libnine.client.gui.component.impl.GuiComponentTextInput;
import io.github.phantamanta44.threng.inventory.ContainerLevelMaintainer;
import io.github.phantamanta44.libnine.client.gui.L9GuiContainer;

public class GuiLevelMaintainer extends L9GuiContainer
{
    public static final int GUI_HEIGHT = 214;
    private final ContainerLevelMaintainer cont;
    private final GuiComponentTextInput[] qtyInputs;
    private final GuiComponentTextInput[] batchInputs;
    
    public GuiLevelMaintainer(final ContainerLevelMaintainer cont) {
        super((L9Container)cont, ResConst.GUI_LEVEL_MAINTAINER.getTexture(), 176, 214);
        this.qtyInputs = new GuiComponentTextInput[5];
        this.batchInputs = new GuiComponentTextInput[5];
        this.cont = cont;
        for (int i = 0; i < 5; ++i) {
            final int index = i;
            this.qtyInputs[i] = this.createTextBox(38, 21 + 20 * i, cont.getRequestQuantity(i), "threng.misc.tooltip.request_size", q -> cont.updateRequestQuantity(index, q));
            this.batchInputs[i] = this.createTextBox(101, 21 + 20 * i, cont.getBatchSize(i), "threng.misc.tooltip.batch_size", q -> cont.updateBatchSize(index, q));
        }
    }
    
    private GuiComponentTextInput createTextBox(final int x, final int y, final long initial, final String tooltipKey, final LongConsumer callback) {
        final GuiComponentTextInput comp = new GuiComponentTextInput(x, y, 41, 6, ResConst.GUI_COMP_SUBMIT_NORMAL, ResConst.GUI_COMP_SUBMIT_HOVERED, ResConst.GUI_COMP_SUBMIT_DISABLED, 16777215, 14488853, s -> {
            try {
                return Long.parseLong(s) >= 0L;
            }
            catch (final NumberFormatException e) {
                return false;
            }
        }, s -> callback.accept(Long.parseLong(s)), Long.toString(initial), tooltipKey);
        this.addComponent((GuiComponent)comp);
        return comp;
    }
    
    public void updateTextBoxes(final TileLevelMaintainer.InventoryRequest requests) {
        for (int i = 0; i < 5; ++i) {
            if (!this.qtyInputs[i].isFocused()) {
                this.qtyInputs[i].setValue(Long.toString(requests.getQuantity(i)));
            }
            if (!this.batchInputs[i].isFocused()) {
                this.batchInputs[i].setValue(Long.toString(requests.getBatchSize(i)));
            }
        }
    }
    
    public void drawForeground(final float partialTicks, final int mX, final int mY) {
        super.drawForeground(partialTicks, mX, mY);
        this.drawContainerName(I18n.func_135052_a("threng.container.level_maintainer", new Object[0]));
    }
    
    public void func_146977_a(final Slot slot) {
        super.func_146977_a(slot);
        if (slot instanceof SlotFake) {
            final long count = this.cont.getRequestQuantity(slot.getSlotIndex());
            if (count > 0L) {
                final String countStr = ReadableNumberConverter.INSTANCE.toSlimReadableForm(count);
                GlStateManager.func_179094_E();
                GlStateManager.func_179097_i();
                GlStateManager.func_179152_a(0.75f, 0.75f, 0.75f);
                this.drawString(countStr, (int)Math.floor((slot.field_75223_e + 16 - GuiUtils.getStringWidth(countStr) * 0.375f) * 1.333f), (int)Math.floor((slot.field_75221_f + 16 - GuiUtils.getFontHeight() * 0.375f) * 1.333f), 16777215, true);
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.func_179126_j();
                GlStateManager.func_179121_F();
            }
        }
    }
}
