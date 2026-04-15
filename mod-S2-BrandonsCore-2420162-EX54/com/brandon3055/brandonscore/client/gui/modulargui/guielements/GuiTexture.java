// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.guielements;

import java.util.Iterator;
import com.brandon3055.brandonscore.client.ResourceHelperBC;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import java.util.function.Supplier;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

public class GuiTexture extends MGuiElementBase<GuiTexture>
{
    public int texU;
    public int texV;
    public int textSheetSizeX;
    public int textSheetSizeY;
    private int texUSize;
    private int texVSize;
    private boolean texSizeOverride;
    private Supplier<Integer> texXGetter;
    private Supplier<Integer> texYGetter;
    public ResourceLocation texture;
    public Supplier<ResourceLocation> textureSupplier;
    
    public GuiTexture(final int xPos, final int yPos, final int textureX, final int textureY, final int xSize, final int ySize, final ResourceLocation texture) {
        super(xPos, yPos, xSize, ySize);
        this.textSheetSizeX = 256;
        this.textSheetSizeY = 256;
        this.texUSize = 0;
        this.texVSize = 0;
        this.texSizeOverride = false;
        this.texXGetter = null;
        this.texYGetter = null;
        this.texU = textureX;
        this.texV = textureY;
        this.texture = texture;
    }
    
    public GuiTexture(final int textureX, final int textureY, final int xSize, final int ySize, final ResourceLocation texture) {
        super(0, 0, xSize, ySize);
        this.textSheetSizeX = 256;
        this.textSheetSizeY = 256;
        this.texUSize = 0;
        this.texVSize = 0;
        this.texSizeOverride = false;
        this.texXGetter = null;
        this.texYGetter = null;
        this.texU = textureX;
        this.texV = textureY;
        this.texture = texture;
    }
    
    public GuiTexture(final int xSize, final int ySize, final ResourceLocation texture) {
        super(0, 0, xSize, ySize);
        this.textSheetSizeX = 256;
        this.textSheetSizeY = 256;
        this.texUSize = 0;
        this.texVSize = 0;
        this.texSizeOverride = false;
        this.texXGetter = null;
        this.texYGetter = null;
        this.texture = texture;
    }
    
    public GuiTexture(final Supplier<ResourceLocation> textureSupplier) {
        super(0, 0);
        this.textSheetSizeX = 256;
        this.textSheetSizeY = 256;
        this.texUSize = 0;
        this.texVSize = 0;
        this.texSizeOverride = false;
        this.texXGetter = null;
        this.texYGetter = null;
        this.textureSupplier = textureSupplier;
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        this.bindTexture(this.getTexture());
        if (this.preDrawCallback == null) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        if (this.texSizeOverride) {
            this.drawScaledCustomSizeModalRect(this.xPos(), this.yPos(), this.getTexU(), this.getTexV(), this.texUSize, this.texVSize, this.xSize(), this.ySize(), this.textSheetSizeX, this.textSheetSizeY);
        }
        else {
            this.drawModalRectWithCustomSizedTexture(this.xPos(), this.yPos(), this.getTexU(), this.getTexV(), this.xSize(), this.ySize(), this.textSheetSizeX, this.textSheetSizeY);
        }
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public GuiTexture setTexturePos(final int textureX, final int textureY) {
        this.texU = textureX;
        this.texV = textureY;
        return this;
    }
    
    public GuiTexture setTexture(final ResourceLocation texture) {
        this.texture = texture;
        return this;
    }
    
    public void setTextureSupplier(final Supplier<ResourceLocation> textureSupplier) {
        this.textureSupplier = textureSupplier;
    }
    
    public ResourceLocation getTexture() {
        return (this.textureSupplier == null) ? this.texture : this.textureSupplier.get();
    }
    
    public GuiTexture setTexture(final String texture) {
        this.texture = ResourceHelperBC.getResourceRAW(texture);
        return this;
    }
    
    public GuiTexture setTexSizeOverride(final int texXOverride, final int texYOverride) {
        this.texUSize = texXOverride;
        this.texVSize = texYOverride;
        this.texSizeOverride = true;
        return this;
    }
    
    public GuiTexture setTexSheetSize(final int textureSizeX, final int textureSizeY) {
        this.textSheetSizeX = textureSizeX;
        this.textSheetSizeY = textureSizeY;
        return this;
    }
    
    public GuiTexture setTexSheetSize(final int textureSize) {
        return this.setTexSheetSize(textureSize, textureSize);
    }
    
    public GuiTexture setTexXGetter(final Supplier<Integer> texXGetter) {
        this.texXGetter = texXGetter;
        return this;
    }
    
    public GuiTexture setTexYGetter(final Supplier<Integer> texYGetter) {
        this.texYGetter = texYGetter;
        return this;
    }
    
    public int getTexU() {
        return (this.texXGetter == null) ? this.texU : this.texXGetter.get();
    }
    
    public int getTexV() {
        return (this.texYGetter == null) ? this.texV : this.texYGetter.get();
    }
    
    public static GuiTexture newBCTexture(final int xSize, final int ySize) {
        return new GuiTexture(0, 0, xSize, ySize, ResourceHelperBC.getResourceRAW("brandonscore:textures/gui/base_gui.png")) {
            @Override
            public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
                ResourceHelperBC.bindTexture(this.texture);
                this.drawTexturedModalRect(this.xPos(), this.yPos(), 0, 0, this.xSize() / 2, this.ySize() / 2);
                this.drawTexturedModalRect(this.xPos() + this.xSize() / 2, this.yPos(), 256 - this.xSize() / 2, 0, this.xSize() / 2, this.ySize() / 2);
                this.drawTexturedModalRect(this.xPos(), this.yPos() + this.ySize() / 2, 0, 256 - this.ySize() / 2, this.xSize() / 2, this.ySize() / 2);
                this.drawTexturedModalRect(this.xPos() + this.xSize() / 2, this.yPos() + this.ySize() / 2, 256 - this.xSize() / 2, 256 - this.ySize() / 2, this.xSize() / 2, this.ySize() / 2);
                for (final MGuiElementBase element : this.childElements) {
                    if (element.isEnabled()) {
                        element.renderElement(minecraft, mouseX, mouseY, partialTicks);
                    }
                }
            }
        };
    }
    
    public static GuiTexture newVanillaGuiTexture(final int xSize, final int ySize) {
        return new GuiTexture(0, 0, xSize, ySize, ResourceHelperBC.getResourceRAW("brandonscore:textures/gui/base_vanilla_gui.png")) {
            @Override
            public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
                ResourceHelperBC.bindTexture(this.texture);
                this.drawTexturedModalRect(this.xPos(), this.yPos(), 0, 0, this.xSize() / 2, this.ySize() / 2);
                this.drawTexturedModalRect(this.xPos() + this.xSize() / 2, this.yPos(), 256 - this.xSize() / 2, 0, this.xSize() / 2, this.ySize() / 2);
                this.drawTexturedModalRect(this.xPos(), this.yPos() + this.ySize() / 2, 0, 256 - this.ySize() / 2, this.xSize() / 2, this.ySize() / 2);
                this.drawTexturedModalRect(this.xPos() + this.xSize() / 2, this.yPos() + this.ySize() / 2, 256 - this.xSize() / 2, 256 - this.ySize() / 2, this.xSize() / 2, this.ySize() / 2);
                for (final MGuiElementBase element : this.childElements) {
                    if (element.isEnabled()) {
                        element.renderElement(minecraft, mouseX, mouseY, partialTicks);
                    }
                }
            }
        };
    }
}
