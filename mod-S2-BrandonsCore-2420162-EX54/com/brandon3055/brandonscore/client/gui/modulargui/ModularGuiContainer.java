// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.client.event.GuiContainerEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.inventory.Slot;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.gui.GuiLabel;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.Container;

public abstract class ModularGuiContainer<T extends Container> extends GuiContainer implements IModularGui<ModularGuiContainer>
{
    protected GuiElementManager manager;
    protected int field_73735_i;
    protected T container;
    protected boolean itemTooltipsEnabled;
    
    public ModularGuiContainer(final T container) {
        super((Container)container);
        this.manager = new GuiElementManager(this);
        this.field_73735_i = 0;
        this.itemTooltipsEnabled = true;
        this.container = container;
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
    
    public ModularGuiContainer getScreen() {
        return this;
    }
    
    public int xSize() {
        return this.field_146999_f;
    }
    
    public int ySize() {
        return this.field_147000_g;
    }
    
    public void setUISize(final int xSize, final int ySize) {
        this.field_146999_f = xSize;
        this.field_147000_g = ySize;
    }
    
    public int guiLeft() {
        return this.field_147003_i;
    }
    
    public int guiTop() {
        return this.field_147009_r;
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
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.drawSuperScreen(mouseX, mouseY, partialTicks);
        this.renderOverlayLayer(mouseX, mouseY, partialTicks);
        if (this.itemTooltipsEnabled) {
            this.func_191948_b(mouseX, mouseY);
        }
    }
    
    public void renderBackgroundLayer(final int mouseX, final int mouseY, final float partialTicks) {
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
    
    public void drawSuperScreen(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        final int i = this.field_147003_i;
        final int j = this.field_147009_r;
        this.func_146976_a(partialTicks, mouseX, mouseY);
        GlStateManager.func_179101_C();
        RenderHelper.func_74518_a();
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        for (int bi = 0; bi < this.field_146292_n.size(); ++bi) {
            this.field_146292_n.get(bi).func_191745_a(this.field_146297_k, mouseX, mouseY, partialTicks);
        }
        for (int lj = 0; lj < this.field_146293_o.size(); ++lj) {
            this.field_146293_o.get(lj).func_146159_a(this.field_146297_k, mouseX, mouseY);
        }
        RenderHelper.func_74520_c();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)i, (float)j, 0.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179091_B();
        this.field_147006_u = null;
        final int k = 240;
        final int l = 240;
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0f, 240.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        for (int i2 = 0; i2 < this.field_147002_h.field_75151_b.size(); ++i2) {
            final Slot slot = this.field_147002_h.field_75151_b.get(i2);
            if (slot.func_111238_b()) {
                this.func_146977_a(slot);
            }
            final int slotXPos = slot.field_75223_e;
            final int slotYPos = slot.field_75221_f;
            if (this.func_146981_a(slot, mouseX, mouseY) && slot.func_111238_b() && !this.manager.isAreaUnderElement(slotXPos + this.guiLeft(), slotYPos + this.guiTop(), 16, 16, 100)) {
                this.field_147006_u = slot;
                GlStateManager.func_179140_f();
                GlStateManager.func_179097_i();
                final int j2 = slot.field_75223_e;
                final int k2 = slot.field_75221_f;
                GlStateManager.func_179135_a(true, true, true, false);
                this.func_73733_a(j2, k2, j2 + 16, k2 + 16, -2130706433, -2130706433);
                GlStateManager.func_179135_a(true, true, true, true);
                GlStateManager.func_179145_e();
                GlStateManager.func_179126_j();
            }
        }
        RenderHelper.func_74518_a();
        this.func_146979_b(mouseX, mouseY);
        RenderHelper.func_74520_c();
        MinecraftForge.EVENT_BUS.post((Event)new GuiContainerEvent.DrawForeground((GuiContainer)this, mouseX, mouseY));
        final InventoryPlayer inventoryplayer = this.field_146297_k.field_71439_g.field_71071_by;
        ItemStack itemstack = this.field_147012_x.func_190926_b() ? inventoryplayer.func_70445_o() : this.field_147012_x;
        if (!itemstack.func_190926_b()) {
            final int j3 = 8;
            final int k3 = this.field_147012_x.func_190926_b() ? 8 : 16;
            String s = null;
            if (!this.field_147012_x.func_190926_b() && this.field_147004_w) {
                itemstack = itemstack.func_77946_l();
                itemstack.func_190920_e(MathHelper.func_76123_f(itemstack.func_190916_E() / 2.0f));
            }
            else if (this.field_147007_t && this.field_147008_s.size() > 1) {
                itemstack = itemstack.func_77946_l();
                itemstack.func_190920_e(this.field_146996_I);
                if (itemstack.func_190926_b()) {
                    s = "" + TextFormatting.YELLOW + "0";
                }
            }
            this.func_146982_a(itemstack, mouseX - i - 8, mouseY - j - k3, s);
        }
        if (!this.field_146991_C.func_190926_b()) {
            float f = (Minecraft.func_71386_F() - this.field_146990_B) / 100.0f;
            if (f >= 1.0f) {
                f = 1.0f;
                this.field_146991_C = ItemStack.field_190927_a;
            }
            final int l2 = this.field_146989_A.field_75223_e - this.field_147011_y;
            final int i3 = this.field_146989_A.field_75221_f - this.field_147010_z;
            final int l3 = this.field_147011_y + (int)(l2 * f);
            final int i4 = this.field_147010_z + (int)(i3 * f);
            this.func_146982_a(this.field_146991_C, l3, i4, (String)null);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
        RenderHelper.func_74519_b();
    }
    
    public void func_146977_a(final Slot slotIn) {
        final int xPos = slotIn.field_75223_e;
        final int yPos = slotIn.field_75221_f;
        ItemStack itemstack = slotIn.func_75211_c();
        boolean flag = false;
        boolean flag2 = slotIn == this.field_147005_v && !this.field_147012_x.func_190926_b() && !this.field_147004_w;
        final ItemStack itemstack2 = this.field_146297_k.field_71439_g.field_71071_by.func_70445_o();
        String s = null;
        if (this.manager.isAreaUnderElement(xPos + this.guiLeft(), yPos + this.guiTop(), 16, 16, 100)) {
            return;
        }
        if (slotIn == this.field_147005_v && !this.field_147012_x.func_190926_b() && this.field_147004_w && !itemstack.func_190926_b()) {
            itemstack = itemstack.func_77946_l();
            itemstack.func_190920_e(itemstack.func_190916_E() / 2);
        }
        else if (this.field_147007_t && this.field_147008_s.contains(slotIn) && !itemstack2.func_190926_b()) {
            if (this.field_147008_s.size() == 1) {
                return;
            }
            if (Container.func_94527_a(slotIn, itemstack2, true) && this.field_147002_h.func_94531_b(slotIn)) {
                itemstack = itemstack2.func_77946_l();
                flag = true;
                Container.func_94525_a(this.field_147008_s, this.field_146987_F, itemstack, slotIn.func_75211_c().func_190926_b() ? 0 : slotIn.func_75211_c().func_190916_E());
                final int k = Math.min(itemstack.func_77976_d(), slotIn.func_178170_b(itemstack));
                if (itemstack.func_190916_E() > k) {
                    s = TextFormatting.YELLOW.toString() + k;
                    itemstack.func_190920_e(k);
                }
            }
            else {
                this.field_147008_s.remove(slotIn);
                this.func_146980_g();
            }
        }
        super.field_73735_i = 100.0f;
        this.field_146296_j.field_77023_b = 100.0f;
        if (itemstack.func_190926_b() && slotIn.func_111238_b()) {
            final TextureAtlasSprite textureatlassprite = slotIn.getBackgroundSprite();
            if (textureatlassprite != null) {
                GlStateManager.func_179140_f();
                this.field_146297_k.func_110434_K().func_110577_a(slotIn.getBackgroundLocation());
                this.func_175175_a(xPos, yPos, textureatlassprite, 16, 16);
                GlStateManager.func_179145_e();
                flag2 = true;
            }
        }
        if (!flag2) {
            if (flag) {
                func_73734_a(xPos, yPos, xPos + 16, yPos + 16, -2130706433);
            }
            GlStateManager.func_179126_j();
            this.field_146296_j.func_184391_a((EntityLivingBase)this.field_146297_k.field_71439_g, itemstack, xPos, yPos);
            this.field_146296_j.func_180453_a(this.field_146289_q, itemstack, xPos, yPos, s);
            if (!this.manager.isAreaUnderElement(xPos + this.field_147003_i, yPos + this.field_147009_r, 18, 18, 100)) {
                this.field_146296_j.func_184391_a((EntityLivingBase)this.field_146297_k.field_71439_g, itemstack, xPos, yPos);
                this.field_146296_j.func_180453_a(this.field_146289_q, itemstack, xPos, yPos, s);
            }
        }
        this.field_146296_j.field_77023_b = 0.0f;
        super.field_73735_i = 0.0f;
    }
}
