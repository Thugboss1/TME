// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays;

import at.feldim2425.moreoverlays.api.itemsearch.IOverrideSlotPos;
import at.feldim2425.moreoverlays.itemsearch.integration.MantleGuiModuleOverride;
import at.feldim2425.moreoverlays.api.itemsearch.SlotHandler;
import at.feldim2425.moreoverlays.itemsearch.GuiHandler;
import at.feldim2425.moreoverlays.chunkbounds.ChunkBoundsHandler;
import at.feldim2425.moreoverlays.lightoverlay.LightOverlayHandler;
import net.minecraftforge.fml.common.Loader;

public class Proxy
{
    private static boolean enable_jei;
    
    public void preInit() {
        Proxy.enable_jei = Loader.isModLoaded("jei");
        KeyBindings.init();
        LightOverlayHandler.init();
        ChunkBoundsHandler.init();
        GuiHandler.init();
    }
    
    public void init() {
    }
    
    public void postInit() {
        if (Proxy.enable_jei && Loader.isModLoaded("mantle")) {
            SlotHandler.INSTANCE.addPositionOverride(new MantleGuiModuleOverride());
        }
    }
    
    public static boolean isJeiInstalled() {
        return Proxy.enable_jei;
    }
    
    static {
        Proxy.enable_jei = false;
    }
}
