// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.render;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class TextureResource
{
    private final ResourceLocation texture;
    private final int width;
    private final int height;
    private final TextureRegion fullRegion;
    
    public TextureResource(final ResourceLocation texture, final int width, final int height) {
        this.texture = texture;
        this.width = width;
        this.height = height;
        this.fullRegion = new TextureRegion(this);
    }
    
    public ResourceLocation getTexture() {
        return this.texture;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    @SideOnly(Side.CLIENT)
    public void bind() {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.texture);
    }
    
    public TextureRegion getRegion(final int x, final int y, final int width, final int height) {
        return new TextureRegion(this, x, y, width, height);
    }
    
    public TextureRegion asRegion() {
        return this.fullRegion;
    }
}
