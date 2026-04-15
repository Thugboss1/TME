// 
// Decompiled by Procyon v0.6.0
// 

package com.github.mrnerdy42.keywizard.gui;

import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import com.github.mrnerdy42.keywizard.util.KeyHelper;
import java.util.Iterator;
import net.minecraft.client.renderer.GlStateManager;
import java.util.List;
import net.minecraftforge.fml.client.config.GuiUtils;
import com.github.mrnerdy42.keywizard.util.KeybindUtils;
import net.minecraft.client.Minecraft;
import java.util.HashMap;

public class GuiKeyboard extends FloatGui
{
    public double anchorX;
    public double anchorY;
    public GuiKeyWizard parent;
    protected HashMap<Integer, GuiKeyboardKey> keyList;
    private double scaleFactor;
    
    public GuiKeyboard(final GuiKeyWizard parent, final double anchorX, final double anchorY) {
        this.keyList = new HashMap<Integer, GuiKeyboardKey>();
        this.parent = parent;
        this.anchorX = anchorX;
        this.anchorY = anchorY;
    }
    
    public void draw(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        for (final GuiKeyboardKey k : this.keyList.values()) {
            k.drawKey(mc, mouseX, mouseY, partialTicks);
        }
        for (final GuiKeyboardKey k : this.keyList.values()) {
            if (k.hovered && !this.parent.getCategoryListExtended()) {
                GuiUtils.drawHoveringText((List)KeybindUtils.getBindingNamesAndCategories(k.keyCode, this.parent.getActiveModifier()), mouseX, mouseY, this.parent.field_146294_l, this.parent.field_146295_m, -1, this.parent.getFontRenderer());
                GlStateManager.func_179140_f();
                GlStateManager.func_179097_i();
            }
        }
    }
    
    public void mouseClicked(final Minecraft mc, final int mouseX, final int mouseY, final int button) {
        for (final GuiKeyboardKey k : this.keyList.values()) {
            k.mouseClicked(mc, mouseX, mouseY, button);
        }
    }
    
    public void addKey(final double xIn, final double yIn, final double width, final double height, final int keyCode) {
        this.keyList.put(new Integer(keyCode), new GuiKeyboardKey(this, xIn, yIn, width, height, keyCode));
    }
    
    public void disableKey(final int keyCode) {
        if (this.HasKey(keyCode)) {
            this.keyList.get(keyCode).enabled = false;
        }
    }
    
    public void enableKey(final int keyCode) {
        if (this.HasKey(keyCode)) {
            this.keyList.get(keyCode).enabled = true;
        }
    }
    
    public double width() {
        double width = 0.0;
        for (final GuiKeyboardKey k : this.keyList.values()) {
            if (k.absX() + k.width > width) {
                width = k.absX() + k.width;
            }
        }
        return width;
    }
    
    public double getScaleFactor() {
        return this.scaleFactor;
    }
    
    public void setScaleFactor(final double scaleFactor) {
        this.scaleFactor = scaleFactor;
        for (final GuiKeyboardKey k : this.keyList.values()) {
            k.width *= scaleFactor;
            k.height *= scaleFactor;
            k.x *= scaleFactor;
            k.y *= scaleFactor;
        }
    }
    
    public void setZLevel(final float zLevel) {
        this.zLevel = zLevel;
        for (final GuiKeyboardKey k : this.keyList.values()) {
            k.zLevel = this.zLevel;
        }
    }
    
    public boolean HasKey(final int keyCode) {
        return this.keyList.containsKey(keyCode);
    }
    
    private class GuiKeyboardKey extends FloatGui
    {
        public GuiKeyboard keyboard;
        public double x;
        public double y;
        public double width;
        public double height;
        public boolean enabled;
        public int keyCode;
        public String displayString;
        protected boolean hovered;
        
        public GuiKeyboardKey(final GuiKeyboard keyboard, final double x, final double y, final double width, final double height, final int keyCode) {
            this.enabled = true;
            this.keyboard = keyboard;
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.keyCode = keyCode;
            this.displayString = KeyHelper.translateKey(this.keyCode);
        }
        
        public void drawKey(final Minecraft mc, final double mouseX, final double mouseY, final float partialTicks) {
            this.hovered = (mouseX >= this.absX() && mouseY >= this.absY() && mouseX < this.absX() + this.width && mouseY < this.absY() + this.height);
            final int modifiedBindings = KeybindUtils.getNumBindings(this.keyCode, GuiKeyboard.this.parent.getActiveModifier());
            int color = 0;
            if (this.enabled) {
                if (this.hovered && !GuiKeyboard.this.parent.getCategoryListExtended()) {
                    color = -5592406;
                    if (modifiedBindings == 1) {
                        color = -16733696;
                    }
                    else if (modifiedBindings > 1) {
                        color = -5636096;
                    }
                }
                else {
                    color = -1;
                    if (modifiedBindings == 1) {
                        color = -16711936;
                    }
                    else if (modifiedBindings > 1) {
                        color = -65536;
                    }
                }
            }
            else {
                color = -11184811;
            }
            this.drawNoFillRect(this.absX(), this.absY(), this.absX() + this.width, this.absY() + this.height, color);
            this.drawCenteredString(this.keyboard.parent.getFontRenderer(), this.displayString, (float)(this.absX() + (this.width + 2.0) / 2.0), (float)(this.absY() + (this.height - 6.0) / 2.0), color & 0xFFFFFF);
        }
        
        public void mouseClicked(final Minecraft mc, final int mouseX, final int mouseY, final int button) {
            if (this.hovered && this.enabled && !GuiKeyboard.this.parent.getCategoryListExtended() && button == 0) {
                mc.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
                if (GuiScreen.func_146272_n()) {
                    GuiKeyboard.this.parent.setSearchText("@" + Keyboard.getKeyName(this.keyCode));
                }
                else {
                    GuiKeyboard.this.parent.getSelectedKeybind().setKeyModifierAndCode(GuiKeyboard.this.parent.getActiveModifier(), this.keyCode);
                    mc.field_71474_y.func_151440_a(GuiKeyboard.this.parent.getSelectedKeybind(), this.keyCode);
                    KeyBinding.func_74508_b();
                }
            }
        }
        
        public double absX() {
            return this.keyboard.anchorX + this.x;
        }
        
        public double absY() {
            return this.keyboard.anchorY + this.y;
        }
    }
}
