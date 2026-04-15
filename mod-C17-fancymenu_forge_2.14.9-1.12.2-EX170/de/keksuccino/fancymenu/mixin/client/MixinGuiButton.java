// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.mixin.client;

import de.keksuccino.konkrete.input.MouseInput;
import net.minecraft.client.gui.GuiButtonLanguage;
import net.minecraft.client.gui.GuiButtonImage;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import de.keksuccino.fancymenu.events.PlayWidgetClickSoundEvent;
import net.minecraft.client.audio.SoundHandler;
import de.keksuccino.fancymenu.events.RenderWidgetEvent;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.math.MathHelper;
import de.keksuccino.fancymenu.events.RenderWidgetLabelEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import de.keksuccino.fancymenu.events.RenderWidgetBackgroundEvent;
import net.minecraft.client.renderer.GlStateManager;
import de.keksuccino.fancymenu.FancyMenu;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Shadow;
import net.minecraft.client.gui.GuiButton;
import org.spongepowered.asm.mixin.Mixin;
import net.minecraft.client.gui.Gui;

@Mixin({ GuiButton.class })
public abstract class MixinGuiButton extends Gui
{
    protected float alpha;
    @Shadow
    protected boolean field_146123_n;
    
    public MixinGuiButton() {
        this.alpha = 1.0f;
    }
    
    @Inject(at = { @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/GlStateManager;enableBlend()V", ordinal = 0, shift = At.Shift.AFTER) }, method = { "drawButton" }, cancellable = true)
    private void onRenderButton(final Minecraft mc, final int mouseX, final int mouseY, final float partial, final CallbackInfo info) {
        if (!FancyMenu.isKonkreteLoaded()) {
            return;
        }
        info.cancel();
        try {
            final FontRenderer font = mc.field_71466_p;
            final GuiButton b = (GuiButton)this;
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, this.alpha);
            final RenderWidgetBackgroundEvent.Pre e = new RenderWidgetBackgroundEvent.Pre(b, this.alpha);
            MinecraftForge.EVENT_BUS.post((Event)e);
            this.alpha = e.getAlpha();
            if (!e.isCanceled()) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, this.alpha);
                final int i = this.func_146114_a(b.func_146115_a());
                this.func_73729_b(b.field_146128_h, b.field_146129_i, 0, 46 + i * 20, b.field_146120_f / 2, b.field_146121_g);
                this.func_73729_b(b.field_146128_h + b.field_146120_f / 2, b.field_146129_i, 200 - b.field_146120_f / 2, 46 + i * 20, b.field_146120_f / 2, b.field_146121_g);
            }
            final RenderWidgetBackgroundEvent.Post e2 = new RenderWidgetBackgroundEvent.Post(b, this.alpha);
            MinecraftForge.EVENT_BUS.post((Event)e2);
            this.func_146119_b(mc, mouseX, mouseY);
            final RenderWidgetLabelEvent.Pre e3 = new RenderWidgetLabelEvent.Pre(b, this.alpha);
            MinecraftForge.EVENT_BUS.post((Event)e3);
            this.alpha = e3.getAlpha();
            if (!e3.isCanceled()) {
                int j = 14737632;
                if (b.packedFGColour != 0) {
                    j = b.packedFGColour;
                }
                else if (!b.field_146124_l) {
                    j = 10526880;
                }
                else if (b.func_146115_a()) {
                    j = 16777120;
                }
                this.func_73732_a(font, b.field_146126_j, b.field_146128_h + b.field_146120_f / 2, b.field_146129_i + (b.field_146121_g - 8) / 2, j | MathHelper.func_76123_f(this.alpha * 255.0f) << 24);
            }
            final RenderWidgetLabelEvent.Post e4 = new RenderWidgetLabelEvent.Post(b, this.alpha);
            MinecraftForge.EVENT_BUS.post((Event)e4);
        }
        catch (final Exception e5) {
            e5.printStackTrace();
        }
    }
    
    @Inject(at = { @At("HEAD") }, method = { "drawButton" }, cancellable = true)
    private void onRenderPre(final Minecraft mc, final int mouseX, final int mouseY, final float partial, final CallbackInfo info) {
        if (!FancyMenu.isKonkreteLoaded()) {
            return;
        }
        try {
            final RenderWidgetEvent.Pre e = new RenderWidgetEvent.Pre((GuiButton)this, this.alpha);
            MinecraftForge.EVENT_BUS.post((Event)e);
            this.alpha = e.getAlpha();
            if (e.isCanceled()) {
                info.cancel();
            }
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
    }
    
    @Inject(at = { @At("TAIL") }, method = { "drawButton" }, cancellable = true)
    private void onRenderPost(final Minecraft mc, final int mouseX, final int mouseY, final float partial, final CallbackInfo info) {
        if (!FancyMenu.isKonkreteLoaded()) {
            return;
        }
        try {
            final RenderWidgetEvent.Post e = new RenderWidgetEvent.Post((GuiButton)this, this.alpha);
            MinecraftForge.EVENT_BUS.post((Event)e);
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
    }
    
    @Inject(at = { @At("HEAD") }, method = { "playPressSound" }, cancellable = true)
    private void onButtonClickSoundPre(final SoundHandler handler, final CallbackInfo info) {
        if (!FancyMenu.isKonkreteLoaded()) {
            return;
        }
        try {
            final PlayWidgetClickSoundEvent.Pre e = new PlayWidgetClickSoundEvent.Pre((GuiButton)this);
            MinecraftForge.EVENT_BUS.post((Event)e);
            if (e.isCanceled()) {
                info.cancel();
            }
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
    }
    
    @Inject(at = { @At("TAIL") }, method = { "playPressSound" }, cancellable = true)
    private void onButtonClickSoundPost(final SoundHandler handler, final CallbackInfo info) {
        if (!FancyMenu.isKonkreteLoaded()) {
            return;
        }
        try {
            final PlayWidgetClickSoundEvent.Post e = new PlayWidgetClickSoundEvent.Post((GuiButton)this);
            MinecraftForge.EVENT_BUS.post((Event)e);
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
    }
    
    @Inject(at = { @At("HEAD") }, method = { "isMouseOver" }, cancellable = true)
    protected void onIsMouseOver(final CallbackInfoReturnable info) {
        if (!FancyMenu.isKonkreteLoaded()) {
            return;
        }
        try {
            final GuiButton b = (GuiButton)this;
            if (b instanceof GuiButtonImage || b instanceof GuiButtonLanguage) {
                final boolean hovered = MouseInput.getMouseX() >= b.field_146128_h && MouseInput.getMouseY() >= b.field_146129_i && MouseInput.getMouseX() < b.field_146128_h + b.field_146120_f && MouseInput.getMouseY() < b.field_146129_i + b.field_146121_g;
                this.field_146123_n = hovered;
                info.setReturnValue((Object)hovered);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    @Shadow
    protected abstract void func_146119_b(final Minecraft p0, final int p1, final int p2);
    
    @Shadow
    protected abstract int func_146114_a(final boolean p0);
}
