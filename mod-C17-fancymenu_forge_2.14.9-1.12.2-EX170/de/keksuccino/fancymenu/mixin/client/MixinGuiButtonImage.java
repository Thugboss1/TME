// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.mixin.client;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import net.minecraft.client.renderer.GlStateManager;
import de.keksuccino.fancymenu.events.RenderWidgetBackgroundEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import de.keksuccino.fancymenu.events.RenderWidgetEvent;
import net.minecraft.client.gui.GuiButton;
import de.keksuccino.fancymenu.FancyMenu;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.Shadow;
import net.minecraft.client.gui.GuiButtonImage;
import org.spongepowered.asm.mixin.Mixin;
import net.minecraft.client.gui.Gui;

@Mixin({ GuiButtonImage.class })
public abstract class MixinGuiButtonImage extends Gui
{
    @Shadow
    private int field_191747_p;
    @Shadow
    private int field_191748_q;
    @Shadow
    private int field_191749_r;
    
    @Inject(at = { @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/GlStateManager;disableDepth()V", ordinal = 0, shift = At.Shift.AFTER) }, method = { "drawButton" }, cancellable = true)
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
            final GuiButtonImage b = (GuiButtonImage)this;
            final RenderWidgetBackgroundEvent.Pre e = new RenderWidgetBackgroundEvent.Pre((GuiButton)this, ep.getAlpha());
            MinecraftForge.EVENT_BUS.post((Event)e);
            GlStateManager.func_179147_l();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, e.getAlpha());
            if (!e.isCanceled()) {
                final int i = this.field_191747_p;
                int j = this.field_191748_q;
                if (b.func_146115_a()) {
                    j += this.field_191749_r;
                }
                this.func_73729_b(b.field_146128_h, b.field_146129_i, i, j, b.field_146120_f, b.field_146121_g);
            }
            final RenderWidgetBackgroundEvent.Post e2 = new RenderWidgetBackgroundEvent.Post((GuiButton)this, e.getAlpha());
            MinecraftForge.EVENT_BUS.post((Event)e2);
            GlStateManager.func_179126_j();
        }
        catch (final Exception e3) {
            e3.printStackTrace();
        }
    }
}
