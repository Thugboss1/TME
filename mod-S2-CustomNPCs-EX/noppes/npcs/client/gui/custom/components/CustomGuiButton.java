// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.custom.components;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import noppes.npcs.api.gui.ICustomGuiComponent;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import noppes.npcs.api.wrapper.gui.CustomGuiButtonWrapper;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.client.gui.custom.GuiCustom;
import noppes.npcs.client.gui.custom.interfaces.IClickListener;
import net.minecraft.client.gui.GuiButton;

public class CustomGuiButton extends GuiButton implements IClickListener
{
    GuiCustom parent;
    ResourceLocation texture;
    public int textureX;
    public int textureY;
    boolean field_146123_n;
    String label;
    int colour;
    String[] hoverText;
    
    public CustomGuiButton(final int id, final String buttonText, final int x, final int y) {
        super(id, GuiCustom.guiLeft + x, GuiCustom.guiTop + y, buttonText);
        this.colour = 16777215;
    }
    
    public CustomGuiButton(final int id, final String buttonText, final int x, final int y, final int width, final int height) {
        super(id, GuiCustom.guiLeft + x, GuiCustom.guiTop + y, width, height, buttonText);
        this.colour = 16777215;
    }
    
    public CustomGuiButton(final int buttonId, final String buttonText, final int x, final int y, final int width, final int height, final String texture) {
        this(buttonId, buttonText, x, y, width, height, texture, 0, 0);
    }
    
    public CustomGuiButton(final int buttonId, final String buttonText, final int x, final int y, final int width, final int height, final String texture, final int textureX, final int textureY) {
        this(buttonId, buttonText, x, y, width, height);
        this.textureX = textureX;
        this.textureY = textureY;
        this.label = buttonText;
        this.texture = new ResourceLocation(texture);
    }
    
    public void setParent(final GuiCustom parent) {
        this.parent = parent;
    }
    
    public static CustomGuiButton fromComponent(final CustomGuiButtonWrapper component) {
        CustomGuiButton btn;
        if (component.hasTexture()) {
            if (component.getTextureX() >= 0 && component.getTextureY() >= 0) {
                btn = new CustomGuiButton(component.getID(), component.getLabel(), component.getPosX(), component.getPosY(), component.getWidth(), component.getHeight(), component.getTexture(), component.getTextureX(), component.getTextureY());
            }
            else {
                btn = new CustomGuiButton(component.getID(), component.getLabel(), component.getPosX(), component.getPosY(), component.getWidth(), component.getHeight(), component.getTexture());
            }
        }
        else if (component.getWidth() >= 0 && component.getHeight() >= 0) {
            btn = new CustomGuiButton(component.getID(), component.getLabel(), component.getPosX(), component.getPosY(), component.getWidth(), component.getHeight());
        }
        else {
            btn = new CustomGuiButton(component.getID(), component.getLabel(), component.getPosX(), component.getPosY());
        }
        if (component.hasHoverText()) {
            btn.hoverText = component.getHoverText();
        }
        return btn;
    }
    
    public int getID() {
        return this.field_146127_k;
    }
    
    public void onRender(final Minecraft mc, final int mouseX, final int mouseY, final int mouseWheel, final float partialTicks) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, 0.0f, (float)this.field_146127_k);
        final FontRenderer fontRenderer = mc.field_71466_p;
        if (this.texture == null) {
            mc.func_110434_K().func_110577_a(CustomGuiButton.field_146122_a);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            final int i = this.func_146114_a(this.field_146123_n);
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            this.func_73729_b(this.field_146128_h, this.field_146129_i, 0, 46 + i * 20, this.field_146120_f / 2, this.field_146121_g);
            this.func_73729_b(this.field_146128_h + this.field_146120_f / 2, this.field_146129_i, 200 - this.field_146120_f / 2, 46 + i * 20, this.field_146120_f / 2, this.field_146121_g);
            this.func_146119_b(mc, mouseX, mouseY);
            int j = 14737632;
            if (this.packedFGColour != 0) {
                j = this.packedFGColour;
            }
            else if (!this.field_146124_l) {
                j = 10526880;
            }
            else if (this.field_146123_n) {
                j = 16777120;
            }
            GlStateManager.func_179137_b(0.0, 0.0, 0.1);
            this.func_73732_a(fontRenderer, this.field_146126_j, this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + (this.field_146121_g - 8) / 2, j);
        }
        else {
            mc.func_110434_K().func_110577_a(this.texture);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            final int i = this.hoverState(this.field_146123_n);
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            this.func_73729_b(this.field_146128_h, this.field_146129_i, this.textureX, this.textureY + i * this.field_146121_g, this.field_146120_f, this.field_146121_g);
            this.func_73732_a(fontRenderer, this.label, this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + (this.field_146121_g - 8) / 2, this.colour);
            if (this.field_146123_n && this.hoverText != null && this.hoverText.length > 0) {
                this.parent.hoverText = this.hoverText;
            }
        }
        GlStateManager.func_179121_F();
    }
    
    public ICustomGuiComponent toComponent() {
        final CustomGuiButtonWrapper component = new CustomGuiButtonWrapper(this.field_146127_k, this.label, this.field_146128_h, this.field_146129_i, this.field_146120_f, this.field_146121_g, this.texture.toString(), this.textureX, this.textureY);
        component.setHoverText(this.hoverText);
        return component;
    }
    
    public void setColour(final int colour) {
        this.colour = colour;
    }
    
    protected int hoverState(final boolean mouseOver) {
        int i = 0;
        if (mouseOver) {
            i = 1;
        }
        return i;
    }
    
    public boolean mouseClicked(final GuiCustom gui, final int mouseX, final int mouseY, final int mouseButton) {
        if (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g) {
            Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
            gui.buttonClick(this);
            return true;
        }
        return false;
    }
}
