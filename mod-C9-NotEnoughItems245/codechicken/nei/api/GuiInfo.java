// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.api;

import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiContainer;
import java.util.HashSet;
import java.util.LinkedList;

public class GuiInfo
{
    public static LinkedList<INEIGuiHandler> guiHandlers;
    public static HashSet<Class<? extends GuiContainer>> customSlotGuis;
    
    public static void load() {
        GuiInfo.customSlotGuis.add((Class<? extends GuiContainer>)GuiContainerCreative.class);
    }
    
    public static void clearGuiHandlers() {
        GuiInfo.guiHandlers.removeIf(ineiGuiHandler -> ineiGuiHandler instanceof GuiContainer);
    }
    
    public static boolean hasCustomSlots(final GuiContainer gui) {
        return GuiInfo.customSlotGuis.contains(gui.getClass());
    }
    
    static {
        GuiInfo.guiHandlers = new LinkedList<INEIGuiHandler>();
        GuiInfo.customSlotGuis = new HashSet<Class<? extends GuiContainer>>();
    }
}
