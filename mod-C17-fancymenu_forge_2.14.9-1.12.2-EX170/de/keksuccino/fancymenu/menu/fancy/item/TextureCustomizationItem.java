// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item;

import java.io.IOException;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.resources.TextureHandler;
import net.minecraft.client.Minecraft;
import java.io.File;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.konkrete.rendering.animation.ExternalGifAnimationRenderer;
import de.keksuccino.konkrete.resources.ExternalTextureResourceLocation;

public class TextureCustomizationItem extends CustomizationItemBase
{
    public ExternalTextureResourceLocation texture;
    public ExternalGifAnimationRenderer gif;
    
    public TextureCustomizationItem(final PropertiesSection item) {
        super(item);
        if (this.action != null && this.action.equalsIgnoreCase("addtexture")) {
            this.value = CustomizationItemBase.fixBackslashPath(item.getEntryValue("path"));
            if (this.value != null) {
                this.value = this.value.replace("\\", "/");
                File f = new File(this.value);
                String finalValue = this.value;
                if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                    finalValue = Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + this.value;
                    f = new File(finalValue);
                }
                if (f.exists() && f.isFile()) {
                    if (!f.getName().endsWith(".png") && !f.getName().endsWith(".jpg") && !f.getName().endsWith(".jpeg")) {
                        if (!f.getName().endsWith(".gif")) {
                            return;
                        }
                    }
                    try {
                        int w = 0;
                        int h = 0;
                        if (f.getName().endsWith(".gif")) {
                            this.gif = TextureHandler.getGifResource(finalValue);
                            if (this.gif != null) {
                                w = this.gif.getWidth();
                                h = this.gif.getHeight();
                            }
                        }
                        else {
                            this.texture = TextureHandler.getResource(finalValue);
                            if (this.texture != null) {
                                w = this.texture.getWidth();
                                h = this.texture.getHeight();
                            }
                        }
                        final double ratio = w / (double)h;
                        if (this.getWidth() < 0 && this.getHeight() >= 0) {
                            this.setWidth((int)(this.getHeight() * ratio));
                        }
                        if (this.getHeight() < 0 && this.getWidth() >= 0) {
                            this.setHeight((int)(this.getWidth() / ratio));
                        }
                    }
                    catch (final Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        if (this.shouldRender()) {
            final int x = this.getPosX(menu);
            final int y = this.getPosY(menu);
            if (this.gif != null) {
                final int w = this.gif.getWidth();
                final int h = this.gif.getHeight();
                final int x2 = this.gif.getPosX();
                final int y2 = this.gif.getPosY();
                GlStateManager.func_179147_l();
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, this.opacity);
                this.gif.setPosX(x);
                this.gif.setPosY(y);
                this.gif.setWidth(this.getWidth());
                this.gif.setHeight(this.getHeight());
                this.gif.setOpacity(this.opacity);
                this.gif.render();
                this.gif.setPosX(x2);
                this.gif.setPosY(y2);
                this.gif.setWidth(w);
                this.gif.setHeight(h);
                GlStateManager.func_179084_k();
            }
            else if (this.texture != null) {
                Minecraft.func_71410_x().func_110434_K().func_110577_a(this.texture.getResourceLocation());
                GlStateManager.func_179147_l();
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, this.opacity);
                GuiScreen.func_146110_a(x, y, 0.0f, 0.0f, this.getWidth(), this.getHeight(), (float)this.getWidth(), (float)this.getHeight());
                GlStateManager.func_179084_k();
            }
        }
    }
    
    @Override
    public boolean shouldRender() {
        return (this.texture != null || this.gif != null) && this.getWidth() >= 0 && this.getHeight() >= 0 && super.shouldRender();
    }
}
