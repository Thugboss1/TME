// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui;

import java.io.IOException;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;

public abstract class ModularGuiScreen extends GuiScreen implements IModularGui<ModularGuiScreen>
{
    protected int xSize;
    protected int ySize;
    protected GuiElementManager manager;
    protected int field_73735_i;
    
    public ModularGuiScreen() {
        this(0, 0);
    }
    
    public ModularGuiScreen(final int xSize, final int ySize) {
        this.manager = new GuiElementManager(this);
        this.field_73735_i = 0;
        this.xSize = xSize;
        this.ySize = ySize;
        this.field_146297_k = Minecraft.func_71410_x();
        final ScaledResolution scaledresolution = new ScaledResolution(this.field_146297_k);
        this.field_146296_j = this.field_146297_k.func_175599_af();
        this.field_146289_q = this.field_146297_k.field_71466_p;
        this.field_146294_l = scaledresolution.func_78326_a();
        this.field_146295_m = scaledresolution.func_78328_b();
        this.manager.setWorldAndResolution(this.field_146297_k, this.field_146294_l, this.field_146295_m);
    }
    
    public final void func_73866_w_() {
        super.func_73866_w_();
        this.manager.onGuiInit(this.field_146297_k, this.field_146294_l, this.field_146295_m);
        this.reloadGui();
    }
    
    public void reloadGui() {
        this.manager.reloadElements();
    }
    
    public ModularGuiScreen getScreen() {
        return this;
    }
    
    public int xSize() {
        return this.xSize;
    }
    
    public int ySize() {
        return this.ySize;
    }
    
    public void setUISize(final int xSize, final int ySize) {
        this.xSize = xSize;
        this.ySize = ySize;
    }
    
    public int guiLeft() {
        return (this.field_146294_l - this.xSize) / 2;
    }
    
    public int guiTop() {
        return (this.field_146295_m - this.ySize) / 2;
    }
    
    public GuiElementManager getManager() {
        return this.manager;
    }
    
    public void setZLevel(final int zLevel) {
        this.field_73735_i = zLevel;
    }
    
    public int getZLevel() {
        return this.field_73735_i;
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.manager.mouseClicked(mouseX, mouseY, mouseButton)) {
            return;
        }
        super.func_73864_a(mouseX, mouseY, mouseButton);
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int state) {
        if (this.manager.mouseReleased(mouseX, mouseY, state)) {
            return;
        }
        super.func_146286_b(mouseX, mouseY, state);
    }
    
    protected void func_146273_a(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        if (this.manager.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick)) {
            return;
        }
        super.func_146273_a(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (this.manager.keyTyped(typedChar, keyCode)) {
            return;
        }
        if (keyCode == 1) {
            this.field_146297_k.field_71439_g.func_71053_j();
            this.field_146297_k.func_147108_a((GuiScreen)null);
            if (this.field_146297_k.field_71462_r == null) {
                this.field_146297_k.func_71381_h();
            }
        }
    }
    
    public void func_146274_d() throws IOException {
        if (this.manager.handleMouseInput()) {
            return;
        }
        super.func_146274_d();
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.renderElements(mouseX, mouseY, partialTicks);
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.renderOverlayLayer(mouseX, mouseY, partialTicks);
    }
    
    public void renderElements(final int mouseX, final int mouseY, final float partialTicks) {
        this.manager.renderElements(this.field_146297_k, mouseX, mouseY, partialTicks);
    }
    
    public void renderOverlayLayer(final int mouseX, final int mouseY, final float partialTicks) {
        this.manager.renderOverlayLayer(this.field_146297_k, mouseX, mouseY, partialTicks);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.manager.onUpdate();
    }
    
    public void func_146280_a(final Minecraft mc, final int width, final int height) {
        super.func_146280_a(mc, width, height);
        this.manager.setWorldAndResolution(mc, width, height);
    }
    
    public boolean func_73868_f() {
        return false;
    }
}
