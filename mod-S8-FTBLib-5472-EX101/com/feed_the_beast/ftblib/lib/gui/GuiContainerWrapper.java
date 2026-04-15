// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import net.minecraft.inventory.Slot;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import java.util.ArrayList;
import net.minecraft.inventory.Container;
import java.util.List;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiContainerWrapper extends GuiContainer implements IGuiWrapper
{
    private GuiBase wrappedGui;
    private boolean drawSlots;
    private List<String> tempTextList;
    
    public GuiContainerWrapper(final GuiBase g, final Container c) {
        super(c);
        this.drawSlots = true;
        this.tempTextList = new ArrayList<String>();
        this.wrappedGui = g;
    }
    
    public GuiContainerWrapper disableSlotDrawing() {
        this.drawSlots = false;
        return this;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.wrappedGui.initGui();
        this.field_147003_i = this.wrappedGui.getX();
        this.field_147009_r = this.wrappedGui.getY();
        this.field_146999_f = this.wrappedGui.width;
        this.field_147000_g = this.wrappedGui.height;
    }
    
    public boolean func_73868_f() {
        return this.wrappedGui.doesGuiPauseGame();
    }
    
    protected final void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
        this.wrappedGui.updateMouseOver(mouseX, mouseY);
        if (button == MouseButton.BACK.id) {
            this.wrappedGui.onBack();
        }
        else if (!this.wrappedGui.mousePressed(MouseButton.get(button))) {
            super.func_73864_a(mouseX, mouseY, button);
        }
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int button) {
        this.wrappedGui.updateMouseOver(mouseX, mouseY);
        this.wrappedGui.mouseReleased(MouseButton.get(button));
        super.func_146286_b(mouseX, mouseY, button);
    }
    
    protected void func_73869_a(final char keyChar, final int key) throws IOException {
        if (this.wrappedGui.keyPressed(key, keyChar)) {
            return;
        }
        if (key == 14) {
            this.wrappedGui.onBack();
            return;
        }
        if (this.wrappedGui.onClosedByKey(key)) {
            this.wrappedGui.closeGui(false);
            return;
        }
        super.func_73869_a(keyChar, key);
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        final int scroll = Mouse.getEventDWheel();
        if (scroll != 0) {
            this.wrappedGui.mouseScrolled(scroll / 120);
        }
    }
    
    public void func_146282_l() throws IOException {
        if ((Keyboard.getEventKey() != 0 || Keyboard.getEventCharacter() < ' ') && !Keyboard.getEventKeyState()) {
            this.wrappedGui.keyReleased(Keyboard.getEventKey());
        }
        else {
            super.func_146282_l();
        }
    }
    
    protected void func_146976_a(final float f, final int mx, final int my) {
        if (this.wrappedGui.fixUnicode) {
            GuiHelper.setFixUnicode(true);
        }
        final Theme theme = this.wrappedGui.getTheme();
        GuiHelper.setupDrawing();
        this.func_146276_q_();
        GuiHelper.setupDrawing();
        this.wrappedGui.draw(theme, this.field_147003_i, this.field_147009_r, this.field_146999_f, this.field_147000_g);
        if (this.drawSlots) {
            GuiHelper.setupDrawing();
            for (final Slot slot : this.field_147002_h.field_75151_b) {
                theme.drawContainerSlot(this.field_147003_i + slot.field_75223_e, this.field_147009_r + slot.field_75221_f, 16, 16);
            }
        }
        if (this.wrappedGui.fixUnicode) {
            GuiHelper.setFixUnicode(false);
        }
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        if (this.wrappedGui.fixUnicode) {
            GuiHelper.setFixUnicode(true);
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b((double)(-this.field_147003_i), (double)(-this.field_147009_r), 0.0);
        GuiHelper.setupDrawing();
        final Theme theme = this.wrappedGui.getTheme();
        this.wrappedGui.drawForeground(theme, this.field_147003_i, this.field_147009_r, this.field_146999_f, this.field_147000_g);
        if (this.wrappedGui.contextMenu != null) {
            this.wrappedGui.contextMenu.addMouseOverText(this.tempTextList);
        }
        else {
            this.wrappedGui.addMouseOverText(this.tempTextList);
        }
        if (this.tempTextList.isEmpty()) {
            final Object object = this.wrappedGui.getIngredientUnderMouse();
            if (object instanceof WrappedIngredient && ((WrappedIngredient)object).tooltip) {
                final Object ingredient = WrappedIngredient.unwrap(object);
                if (ingredient instanceof ItemStack && !((ItemStack)ingredient).func_190926_b()) {
                    this.func_146285_a((ItemStack)ingredient, mouseX, mouseY);
                }
            }
        }
        else {
            GuiUtils.drawHoveringText((List)this.tempTextList, mouseX, Math.max(mouseY, 18), this.wrappedGui.getScreen().func_78326_a(), this.wrappedGui.getScreen().func_78328_b(), 0, theme.getFont());
        }
        this.tempTextList.clear();
        if (this.wrappedGui.contextMenu == null) {
            this.func_191948_b(mouseX, mouseY);
        }
        GlStateManager.func_179121_F();
        if (this.wrappedGui.fixUnicode) {
            GuiHelper.setFixUnicode(false);
        }
    }
    
    public void func_146276_q_() {
        if (this.wrappedGui.drawDefaultBackground()) {
            super.func_146276_q_();
        }
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.wrappedGui.updateGui(mouseX, mouseY, partialTicks);
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.wrappedGui.tick();
    }
    
    public GuiBase getGui() {
        return this.wrappedGui;
    }
}
