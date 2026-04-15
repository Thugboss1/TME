// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.gameintro;

import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.animation.AnimationHandler;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraftforge.client.event.GuiScreenEvent;

public class GameIntroEvents
{
    private static boolean titleScreenDisplayed;
    
    @SubscribeEvent
    public void onScreenInitPre(final GuiScreenEvent.InitGuiEvent.Pre e) {
        if (e.getGui() instanceof GuiMainMenu) {
            GameIntroEvents.titleScreenDisplayed = true;
        }
        else if (GameIntroEvents.titleScreenDisplayed && MenuCustomization.isValidScreen(e.getGui())) {
            GameIntroHandler.introDisplayed = true;
        }
        if (e.getGui() instanceof GuiMainMenu && AnimationHandler.isReady() && !GameIntroHandler.introDisplayed) {
            final IAnimationRenderer intro = GameIntroHandler.getGameIntroAnimation();
            if (intro != null) {
                Minecraft.func_71410_x().func_147108_a((GuiScreen)new GameIntroScreen(intro, (GuiMainMenu)e.getGui()));
            }
            else {
                GameIntroHandler.introDisplayed = true;
            }
        }
    }
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent e) {
        if (!GameIntroHandler.introDisplayed && Minecraft.func_71410_x().field_71441_e != null) {
            GameIntroHandler.introDisplayed = true;
        }
    }
    
    static {
        GameIntroEvents.titleScreenDisplayed = false;
    }
}
