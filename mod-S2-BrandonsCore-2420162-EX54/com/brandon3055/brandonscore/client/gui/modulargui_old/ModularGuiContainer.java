// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old;

import net.minecraft.inventory.Slot;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.Container;

@Deprecated
public abstract class ModularGuiContainer<T extends Container> extends GuiContainer implements IModularGui<ModularGuiContainer>
{
    protected ModuleManager manager;
    protected int field_73735_i;
    protected T container;
    protected boolean slotsHidden;
    protected boolean drawDefaultBackground;
    
    public ModularGuiContainer(final T container) {
        super((Container)container);
        this.manager = new ModuleManager(this);
        this.field_73735_i = 0;
        this.slotsHidden = false;
        this.drawDefaultBackground = true;
        this.container = container;
    }
    
    public ModularGuiContainer getScreen() {
        return this;
    }
    
    public int xSize() {
        return this.field_146999_f;
    }
    
    public int ySize() {
        return this.field_147000_g;
    }
    
    public int guiLeft() {
        return this.field_147003_i;
    }
    
    public int guiTop() {
        return this.field_147009_r;
    }
    
    public int screenWidth() {
        return this.field_146294_l;
    }
    
    public int screenHeight() {
        return this.field_146295_m;
    }
    
    public Minecraft getMinecraft() {
        return this.field_146297_k;
    }
    
    public ModuleManager getManager() {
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
        super.func_73869_a(typedChar, keyCode);
    }
    
    public void func_146274_d() throws IOException {
        if (this.manager.handleMouseInput()) {
            return;
        }
        super.func_146274_d();
    }
    
    public int getMouseX() {
        return Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c;
    }
    
    public int getMouseY() {
        return this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1;
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        this.renderBackgroundLayer(mouseX, mouseY, partialTicks);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(-this.guiLeft()), (float)(-this.guiTop()), 0.0f);
        this.renderForegroundLayer(mouseX, mouseY, this.field_146297_k.func_184121_ak());
        GlStateManager.func_179121_F();
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        if (this.drawDefaultBackground) {
            this.func_146276_q_();
        }
        else {
            MinecraftForge.EVENT_BUS.post((Event)new GuiScreenEvent.BackgroundDrawnEvent((GuiScreen)this));
        }
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.renderOverlayLayer(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    public void renderBackgroundLayer(final int mouseX, final int mouseY, final float partialTicks) {
        this.manager.renderBackgroundLayer(this.field_146297_k, mouseX, mouseY, partialTicks);
    }
    
    public void renderForegroundLayer(final int mouseX, final int mouseY, final float partialTicks) {
        this.manager.renderForegroundLayer(this.field_146297_k, mouseX, mouseY, partialTicks);
    }
    
    public void renderOverlayLayer(final int mouseX, final int mouseY, final float partialTicks) {
        this.manager.renderOverlayLayer(this.field_146297_k, mouseX, mouseY, partialTicks);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.manager.onUpdate();
    }
    
    public boolean func_146981_a(final Slot slotIn, final int mouseX, final int mouseY) {
        return super.func_146981_a(slotIn, mouseX, mouseY) && !this.manager.isAreaUnderElement(slotIn.field_75223_e + this.guiLeft(), slotIn.field_75221_f + this.guiTop(), 16, 16, 100);
    }
    
    public void func_146977_a(final Slot slotIn) {
        if (this.manager.isAreaUnderElement(slotIn.field_75223_e + this.guiLeft(), slotIn.field_75221_f + this.guiTop(), 16, 16, 100)) {
            return;
        }
        super.func_146977_a(slotIn);
    }
    
    public void func_146280_a(final Minecraft mc, final int width, final int height) {
        super.func_146280_a(mc, width, height);
        this.manager.setWorldAndResolution(mc, width, height);
    }
}
