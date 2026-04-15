// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.button;

import java.io.IOException;
import de.keksuccino.konkrete.resources.ExternalTextureResourceLocation;
import net.minecraft.util.ResourceLocation;
import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;
import java.awt.Color;
import de.keksuccino.fancymenu.menu.animation.AdvancedAnimation;
import de.keksuccino.konkrete.rendering.RenderUtils;
import de.keksuccino.konkrete.resources.TextureHandler;
import net.minecraft.client.Minecraft;
import java.io.File;
import de.keksuccino.fancymenu.menu.animation.AnimationHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerBase;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;

public class LayoutButtonDummyCustomizationItem extends CustomizationItemBase
{
    protected MenuHandlerBase.ButtonCustomizationContainer button;
    
    public LayoutButtonDummyCustomizationItem(final MenuHandlerBase.ButtonCustomizationContainer button, final String label, final int width, final int height, final int x, final int y) {
        super(new PropertiesSection("customization"));
        this.value = label;
        this.action = "handlelayoutbutton";
        this.setWidth(width);
        this.setHeight(height);
        this.posX = x;
        this.posY = y;
        this.button = button;
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        GlStateManager.func_179147_l();
        IAnimationRenderer animation = null;
        ResourceLocation texture = null;
        if (this.button.normalBackground != null) {
            if (this.button.normalBackground.startsWith("animation:")) {
                final String aniName = this.button.normalBackground.split("[:]", 2)[1];
                if (AnimationHandler.animationExists(aniName)) {
                    animation = AnimationHandler.getAnimation(aniName);
                    if (!animation.isReady()) {
                        animation.prepareAnimation();
                    }
                }
            }
            else {
                File f = new File(this.button.normalBackground);
                if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                    f = new File(Minecraft.func_71410_x().field_71412_D, this.button.normalBackground);
                }
                if (f.isFile()) {
                    if (f.getPath().toLowerCase().endsWith(".gif")) {
                        animation = (IAnimationRenderer)TextureHandler.getGifResource(f.getPath());
                    }
                    else if (f.getPath().toLowerCase().endsWith(".jpg") || f.getPath().toLowerCase().endsWith(".jpeg") || f.getPath().toLowerCase().endsWith(".png")) {
                        final ExternalTextureResourceLocation exTex = TextureHandler.getResource(f.getPath());
                        if (exTex != null) {
                            if (!exTex.isReady()) {
                                exTex.loadTexture();
                            }
                            texture = exTex.getResourceLocation();
                        }
                    }
                }
            }
        }
        if (texture != null) {
            RenderUtils.bindTexture(texture);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            func_146110_a(this.getPosX(menu), this.getPosY(menu), 0.0f, 0.0f, this.getWidth(), this.getHeight(), (float)this.getWidth(), (float)this.getHeight());
        }
        else if (animation != null) {
            final int aniX = animation.getPosX();
            final int aniY = animation.getPosY();
            final int aniWidth = animation.getWidth();
            final int aniHeight = animation.getHeight();
            final boolean aniLoop = animation.isGettingLooped();
            animation.setPosX(this.getPosX(menu));
            animation.setPosY(this.getPosY(menu));
            animation.setWidth(this.getWidth());
            animation.setHeight(this.getHeight());
            animation.setLooped(this.button.loopAnimation);
            if (animation instanceof AdvancedAnimation) {
                ((AdvancedAnimation)animation).setMuteAudio(true);
            }
            animation.render();
            animation.setPosX(aniX);
            animation.setPosY(aniY);
            animation.setWidth(aniWidth);
            animation.setHeight(aniHeight);
            animation.setLooped(aniLoop);
            if (animation instanceof AdvancedAnimation) {
                ((AdvancedAnimation)animation).setMuteAudio(false);
            }
        }
        else {
            func_73734_a(this.getPosX(menu), this.getPosY(menu), this.getPosX(menu) + this.getWidth(), this.getPosY(menu) + this.getHeight(), new Color(138, 138, 138, 255).getRGB());
        }
        this.func_73732_a(Minecraft.func_71410_x().field_71466_p, this.value, this.getPosX(menu) + this.getWidth() / 2, this.getPosY(menu) + (this.getHeight() - 8) / 2, -1);
        GlStateManager.func_179084_k();
    }
}
