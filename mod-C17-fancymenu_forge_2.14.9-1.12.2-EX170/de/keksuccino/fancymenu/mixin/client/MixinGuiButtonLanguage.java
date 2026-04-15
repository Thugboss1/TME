// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.mixin.client;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.events.RenderWidgetBackgroundEvent;
import de.keksuccino.konkrete.input.MouseInput;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import de.keksuccino.fancymenu.events.RenderWidgetEvent;
import net.minecraft.client.gui.GuiButton;
import de.keksuccino.fancymenu.FancyMenu;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiButtonLanguage;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ GuiButtonLanguage.class })
public class MixinGuiButtonLanguage
{
    private static final ResourceLocation BUTTON_TEXTURES;
    
    @Inject(at = { @At("HEAD") }, method = { "drawButton" }, cancellable = true)
    private void onRenderButton(final CallbackInfo info) {
        if (!FancyMenu.isKonkreteLoaded()) {
            return;
        }
        info.cancel();
        try {
            final RenderWidgetEvent.Pre ep = new RenderWidgetEvent.Pre((GuiButton)this, 1.0f);
            MinecraftForge.EVENT_BUS.post((Event)ep);
            if (ep.isCanceled()) {
                return;
            }
            final GuiButtonLanguage b = (GuiButtonLanguage)this;
            final int mouseX = MouseInput.getMouseX();
            final int mouseY = MouseInput.getMouseY();
            final boolean hovered = mouseX >= b.field_146128_h && mouseY >= b.field_146129_i && mouseX < b.field_146128_h + b.field_146120_f && mouseY < b.field_146129_i + b.field_146121_g;
            final RenderWidgetBackgroundEvent.Pre e = new RenderWidgetBackgroundEvent.Pre((GuiButton)this, ep.getAlpha());
            MinecraftForge.EVENT_BUS.post((Event)e);
            if (!e.isCanceled() && b.field_146125_m) {
                Minecraft.func_71410_x().func_110434_K().func_110577_a(MixinGuiButtonLanguage.BUTTON_TEXTURES);
                GlStateManager.func_179147_l();
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, e.getAlpha());
                int i = 106;
                if (hovered) {
                    i += b.field_146121_g;
                }
                b.func_73729_b(b.field_146128_h, b.field_146129_i, 0, i, b.field_146120_f, b.field_146121_g);
            }
            final RenderWidgetBackgroundEvent.Post e2 = new RenderWidgetBackgroundEvent.Post((GuiButton)this, e.getAlpha());
            MinecraftForge.EVENT_BUS.post((Event)e2);
        }
        catch (final Exception e3) {
            e3.printStackTrace();
        }
    }
    
    static {
        BUTTON_TEXTURES = new ResourceLocation("textures/gui/widgets.png");
    }
}
