// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.animation;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.Iterator;
import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraft.client.gui.GuiScreen;

public class AnimationHandlerEvents
{
    private boolean idle;
    private GuiScreen lastScreen;
    
    public AnimationHandlerEvents() {
        this.idle = false;
    }
    
    @SubscribeEvent
    public void onGuiOpen(final GuiOpenEvent e) {
        if (e.getGui() instanceof GuiMainMenu) {
            AnimationHandler.preloadAnimations();
        }
    }
    
    @SubscribeEvent
    public void onInitPre(final GuiScreenEvent.InitGuiEvent.Pre e) {
        if (MenuCustomization.isValidScreen(e.getGui())) {
            if (AnimationHandler.isReady() && this.lastScreen != e.getGui() && !LayoutEditorScreen.isActive) {
                for (final IAnimationRenderer r : AnimationHandler.getAnimations()) {
                    if (r instanceof AdvancedAnimation) {
                        ((AdvancedAnimation)r).stopAudio();
                        if (!((AdvancedAnimation)r).replayIntro()) {
                            continue;
                        }
                        r.resetAnimation();
                    }
                }
            }
            this.lastScreen = e.getGui();
        }
        this.idle = false;
    }
    
    @SubscribeEvent
    public void onTick(final TickEvent.ClientTickEvent e) {
        if (Minecraft.func_71410_x().field_71462_r == null && AnimationHandler.isReady() && !this.idle) {
            for (final IAnimationRenderer r : AnimationHandler.getAnimations()) {
                if (r instanceof AdvancedAnimation) {
                    ((AdvancedAnimation)r).stopAudio();
                }
            }
            this.idle = true;
        }
    }
}
