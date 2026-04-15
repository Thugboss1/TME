// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.jei;

import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawable;

public class BackgroundDrawable implements IDrawable
{
    private final int width;
    private final int height;
    private final ResourceLocation resource;
    private static final int PADDING = 5;
    
    public BackgroundDrawable(final String resource, final int width, final int height) {
        this.resource = new ResourceLocation("jeresources", resource);
        this.width = width;
        this.height = height;
    }
    
    public int getWidth() {
        return this.width + 10;
    }
    
    public int getHeight() {
        return this.height + 10;
    }
    
    public void draw(@Nonnull final Minecraft minecraft) {
        this.draw(minecraft, 0, 0);
    }
    
    public void draw(@Nonnull final Minecraft minecraft, final int xOffset, final int yOffset) {
        GlStateManager.func_179117_G();
        minecraft.func_110434_K().func_110577_a(this.resource);
        GuiUtils.drawTexturedModalRect(xOffset + 5, yOffset + 5, 0, 0, this.width, this.height, 0.0f);
    }
    
    public ResourceLocation getResource() {
        return this.resource;
    }
}
