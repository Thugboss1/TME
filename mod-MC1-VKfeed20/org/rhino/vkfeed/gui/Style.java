// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.vkfeed.gui;

import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class Style
{
    private final String name;
    private final ResourceLocation form;
    private final ResourceLocation btnMoreInfo;
    private final ResourceLocation btnClose;
    private final ResourceLocation btnIgnore;
    
    public Style(final String name) {
        this.name = name;
        this.form = new ResourceLocation("vk_feed:textures/gui/style/" + name + "/feed-form.png");
        this.btnMoreInfo = new ResourceLocation("vk_feed:textures/gui/style/" + name + "/feed-btn-more-info.png");
        this.btnClose = new ResourceLocation("vk_feed:textures/gui/style/" + name + "/feed-btn-close.png");
        this.btnIgnore = new ResourceLocation("vk_feed:textures/gui/style/" + name + "/feed-checkbox-ignore.png");
    }
    
    public boolean isValid() {
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        return this.isTextureValid(textureManager, this.form) && this.isTextureValid(textureManager, this.btnMoreInfo) && this.isTextureValid(textureManager, this.btnClose) && this.isTextureValid(textureManager, this.btnIgnore);
    }
    
    private boolean isTextureValid(final TextureManager manager, final ResourceLocation resourceLocation) {
        try {
            Minecraft.func_71410_x().func_110442_L().func_110536_a(resourceLocation).func_110527_b();
            return true;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public String getName() {
        return this.name;
    }
    
    public ResourceLocation getForm() {
        return this.form;
    }
    
    public ResourceLocation getBtnMoreInfo() {
        return this.btnMoreInfo;
    }
    
    public ResourceLocation getBtnClose() {
        return this.btnClose;
    }
    
    public ResourceLocation getBtnIgnore() {
        return this.btnIgnore;
    }
}
