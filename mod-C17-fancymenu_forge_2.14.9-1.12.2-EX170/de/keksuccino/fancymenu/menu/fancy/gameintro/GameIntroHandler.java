// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.gameintro;

import de.keksuccino.fancymenu.menu.animation.AnimationHandler;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;
import net.minecraftforge.common.MinecraftForge;

public class GameIntroHandler
{
    public static boolean introDisplayed;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new GameIntroEvents());
    }
    
    public static IAnimationRenderer getGameIntroAnimation() {
        if (!FancyMenu.config.valueExists("gameintroanimation")) {
            return null;
        }
        final String name = (String)FancyMenu.config.getOrDefault("gameintroanimation", (Object)"");
        if (AnimationHandler.animationExists(name)) {
            return AnimationHandler.getAnimation(name);
        }
        return null;
    }
    
    static {
        GameIntroHandler.introDisplayed = false;
    }
}
