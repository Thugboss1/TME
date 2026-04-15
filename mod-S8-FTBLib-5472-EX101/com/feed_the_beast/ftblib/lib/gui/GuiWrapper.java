// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraft.item.ItemStack;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import com.feed_the_beast.ftblib.integration.FTBLibJEIIntegration;
import net.minecraftforge.fml.common.Loader;
import java.io.IOException;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;

public class GuiWrapper extends GuiScreen implements IGuiWrapper
{
    private GuiBase wrappedGui;
    private List<String> tempTextList;
    
    public GuiWrapper(final GuiBase g) {
        this.tempTextList = new ArrayList<String>();
        this.wrappedGui = g;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.wrappedGui.initGui();
    }
    
    public boolean func_73868_f() {
        return this.wrappedGui.doesGuiPauseGame();
    }
    
    protected final void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
        this.wrappedGui.updateMouseOver(mouseX, mouseY);
        if (button == MouseButton.BACK.id) {
            this.wrappedGui.onBack();
        }
        else {
            this.wrappedGui.mousePressed(MouseButton.get(button));
            super.func_73864_a(mouseX, mouseY, button);
        }
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int button) {
        this.wrappedGui.updateMouseOver(mouseX, mouseY);
        this.wrappedGui.mouseReleased(MouseButton.get(button));
        super.func_146286_b(mouseX, mouseY, button);
    }
    
    protected void func_73869_a(final char keyChar, final int key) {
        if (!this.wrappedGui.keyPressed(key, keyChar)) {
            if (key == 14) {
                this.wrappedGui.onBack();
            }
            else if (this.wrappedGui.onClosedByKey(key)) {
                this.wrappedGui.closeGui(false);
            }
            else if (Loader.isModLoaded("jei")) {
                final Object object = WrappedIngredient.unwrap(this.wrappedGui.getIngredientUnderMouse());
                if (object != null) {
                    this.handleIngredientKey(key, object);
                }
            }
        }
    }
    
    private void handleIngredientKey(final int key, final Object object) {
        FTBLibJEIIntegration.handleIngredientKey(key, object);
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
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        if (this.wrappedGui.fixUnicode) {
            GuiHelper.setFixUnicode(true);
        }
        this.wrappedGui.updateGui(mouseX, mouseY, partialTicks);
        this.func_146276_q_();
        GuiHelper.setupDrawing();
        final int x = this.wrappedGui.getX();
        final int y = this.wrappedGui.getY();
        final int w = this.wrappedGui.width;
        final int h = this.wrappedGui.height;
        final Theme theme = this.wrappedGui.getTheme();
        this.wrappedGui.draw(theme, x, y, w, h);
        this.wrappedGui.drawForeground(theme, x, y, w, h);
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
        if (this.wrappedGui.fixUnicode) {
            GuiHelper.setFixUnicode(false);
        }
    }
    
    public void func_146276_q_() {
        if (this.wrappedGui.drawDefaultBackground()) {
            super.func_146276_q_();
        }
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.wrappedGui.tick();
    }
    
    public GuiBase getGui() {
        return this.wrappedGui;
    }
}
