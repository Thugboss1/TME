// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.gameintro;

import de.keksuccino.konkrete.input.KeyboardData;
import java.awt.Color;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import net.minecraft.client.renderer.GlStateManager;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.konkrete.input.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiMainMenu;
import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;
import net.minecraft.client.gui.GuiScreen;

public class GameIntroScreen extends GuiScreen
{
    private IAnimationRenderer renderer;
    private GuiMainMenu main;
    private boolean pre;
    private boolean loop;
    private boolean stretched;
    private boolean skipable;
    private int keypress;
    
    public GameIntroScreen(final IAnimationRenderer intro, final GuiMainMenu main) {
        this.skipable = false;
        this.renderer = intro;
        this.main = main;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.pre = false;
        this.loop = false;
        this.keypress = KeyboardHandler.addKeyPressedListener(c -> {
            if (Minecraft.func_71410_x().field_71462_r == this && this.skipable && c.keycode == 57) {
                this.renderer.setLooped(this.loop);
                this.renderer.setStretchImageToScreensize(this.stretched);
                this.renderer.resetAnimation();
                GameIntroHandler.introDisplayed = true;
                Minecraft.func_71410_x().func_147108_a((GuiScreen)this.main);
                KeyboardHandler.removeKeyPressedListener(this.keypress);
            }
        });
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
        if (this.renderer != null) {
            if (!this.renderer.isReady()) {
                this.renderer.prepareAnimation();
            }
            if (!this.pre) {
                this.renderer.resetAnimation();
                this.loop = this.renderer.isGettingLooped();
                this.stretched = this.renderer.isStretchedToStreensize();
                this.renderer.setStretchImageToScreensize(true);
                this.renderer.setLooped(false);
                this.pre = true;
            }
            if (!this.renderer.isFinished()) {
                this.renderer.render();
                if (FancyMenu.config.getOrDefault("allowgameintroskip", (Object)true)) {
                    this.skipable = true;
                }
            }
            else {
                this.renderer.setLooped(this.loop);
                this.renderer.setStretchImageToScreensize(this.stretched);
                this.renderer.resetAnimation();
                GameIntroHandler.introDisplayed = true;
                Minecraft.func_71410_x().func_147108_a((GuiScreen)this.main);
            }
        }
        if (this.skipable) {
            GlStateManager.func_179147_l();
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(1.05f, 1.05f, 1.05f);
            String text = Locals.localize("gameintro.skip", new String[0]);
            final String customtext = StringUtils.convertFormatCodes((String)FancyMenu.config.getOrDefault("customgameintroskiptext", (Object)""), "&", "§");
            if (customtext != null && !customtext.equals("")) {
                text = customtext;
            }
            this.func_73732_a(Minecraft.func_71410_x().field_71466_p, text, (int)(this.field_146294_l / 2 / 1.05), (int)((this.field_146295_m - 30) / 1.05), new Color(255, 255, 255, 180).getRGB());
            GlStateManager.func_179121_F();
        }
    }
}
