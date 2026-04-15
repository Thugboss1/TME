// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.compat;

import org.lwjgl.input.Keyboard;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.client.gui.GuiScreen;

public class Screen extends GuiScreen
{
    public ITextComponent title;
    public Minecraft minecraft;
    public FontRenderer font;
    
    public Screen(final ITextComponent title) {
        this.minecraft = Minecraft.func_71410_x();
        this.font = Minecraft.func_71410_x().field_71466_p;
        this.title = title;
    }
    
    protected void init() {
    }
    
    @Deprecated
    public final void func_73866_w_() {
        this.init();
    }
    
    public void render(final int mouseX, final int mouseY, final float partial) {
        super.func_73863_a(mouseX, mouseY, partial);
    }
    
    @Deprecated
    public final void func_73863_a(final int mouseX, final int mouseY, final float partial) {
        this.render(mouseX, mouseY, partial);
    }
    
    public void tick() {
    }
    
    @Deprecated
    public final void func_73876_c() {
        this.tick();
    }
    
    public boolean charTyped(final char character, final int modifiers) {
        return false;
    }
    
    protected boolean keyPressed(final int button, final int i2, final int i3) {
        if (button == 1 && this.shouldCloseOnEsc()) {
            this.onClose();
            return true;
        }
        return false;
    }
    
    public boolean keyReleased(final int button, final int i2, final int i3) {
        return false;
    }
    
    @Deprecated
    protected final void func_73869_a(final char typedChar, final int keyCode) {
        this.keyPressed(keyCode, 0, 0);
        this.charTyped(typedChar, keyCode);
    }
    
    @Deprecated
    public final void func_146282_l() {
        final char typedChar = Keyboard.getEventCharacter();
        final int keyCode = Keyboard.getEventKey();
        if ((keyCode == 0 && typedChar >= ' ') || Keyboard.getEventKeyState()) {
            this.keyPressed(keyCode, 0, 0);
            this.charTyped(typedChar, keyCode);
        }
        else if (!Keyboard.getEventKeyState()) {
            this.keyReleased(keyCode, 0, 0);
        }
        this.field_146297_k.func_152348_aa();
    }
    
    public boolean mouseClicked(final double mouseX, final double mouseY, final int button) {
        try {
            super.func_73864_a((int)mouseX, (int)mouseY, button);
            return true;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Deprecated
    protected final void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) {
        this.mouseClicked(mouseX, mouseY, mouseButton);
    }
    
    public boolean shouldCloseOnEsc() {
        return true;
    }
    
    public void onClose() {
        this.field_146297_k.func_147108_a((GuiScreen)null);
        if (this.field_146297_k.field_71462_r == null) {
            this.field_146297_k.func_71381_h();
        }
    }
    
    public static void fill(final int left, final int top, final int right, final int bottom, final int color) {
        func_73734_a(left, top, right, bottom, color);
    }
    
    public void drawString(final FontRenderer fontRendererIn, final ITextComponent text, final int x, final int y, final int color) {
        fontRendererIn.func_175063_a(text.func_150254_d(), (float)x, (float)y, color);
    }
    
    public static boolean hasControlDown() {
        return func_146271_m();
    }
    
    public static boolean hasShiftDown() {
        return func_146272_n();
    }
    
    public static boolean hasAltDown() {
        return func_175283_s();
    }
    
    public static boolean isCut(final int p_231166_0_) {
        return func_175277_d(p_231166_0_);
    }
    
    public static boolean isPaste(final int p_231168_0_) {
        return func_175279_e(p_231168_0_);
    }
    
    public static boolean isCopy(final int p_231169_0_) {
        return func_175280_f(p_231169_0_);
    }
    
    public static boolean isSelectAll(final int p_231170_0_) {
        return func_175278_g(p_231170_0_);
    }
}
