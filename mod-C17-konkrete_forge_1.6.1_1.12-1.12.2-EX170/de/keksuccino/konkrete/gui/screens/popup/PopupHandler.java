// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.gui.screens.popup;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import de.keksuccino.konkrete.rendering.RenderUtils;
import de.keksuccino.konkrete.input.MouseInput;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;

public class PopupHandler
{
    private static Popup popup;
    private static boolean initDone;
    
    public static void init() {
        if (!PopupHandler.initDone) {
            MinecraftForge.EVENT_BUS.register((Object)PopupHandler.class);
            PopupHandler.initDone = true;
        }
    }
    
    @SubscribeEvent
    public static void onRender(final GuiScreenEvent.DrawScreenEvent.Post e) {
        if (PopupHandler.popup != null && PopupHandler.popup.isDisplayed()) {
            MouseInput.blockVanillaInput("popupgui");
            RenderUtils.setZLevelPre(500);
            PopupHandler.popup.render(e.getMouseX(), e.getMouseY(), e.getGui());
            RenderUtils.setZLevelPost();
        }
        else {
            MouseInput.unblockVanillaInput("popupgui");
        }
    }
    
    public static boolean isPopupActive() {
        return PopupHandler.popup != null && PopupHandler.popup.isDisplayed();
    }
    
    public static Popup getCurrentPopup() {
        return PopupHandler.popup;
    }
    
    public static void displayPopup(final Popup p) {
        if (PopupHandler.popup != null) {
            PopupHandler.popup.setDisplayed(false);
        }
        (PopupHandler.popup = p).setDisplayed(true);
    }
    
    static {
        PopupHandler.initDone = false;
    }
}
