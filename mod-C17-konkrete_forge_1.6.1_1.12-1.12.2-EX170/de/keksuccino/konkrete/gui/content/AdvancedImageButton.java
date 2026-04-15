// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.gui.content;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class AdvancedImageButton extends AdvancedButton
{
    private ResourceLocation image;
    
    public AdvancedImageButton(final int x, final int y, final int widthIn, final int heightIn, final ResourceLocation image, final boolean handleClick, final IPressable onPress) {
        super(x, y, widthIn, heightIn, "", handleClick, onPress);
        this.image = image;
    }
    
    public AdvancedImageButton(final int x, final int y, final int widthIn, final int heightIn, final ResourceLocation image, final IPressable onPress) {
        super(x, y, widthIn, heightIn, "", onPress);
        this.image = image;
    }
    
    @Override
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        super.func_191745_a(mc, mouseX, mouseY, partialTicks);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.image);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        func_146110_a(this.field_146128_h, this.field_146129_i, 0.0f, 0.0f, this.field_146120_f, this.field_146121_g, (float)this.field_146120_f, (float)this.field_146121_g);
    }
    
    public void setImage(final ResourceLocation image) {
        this.image = image;
    }
}
