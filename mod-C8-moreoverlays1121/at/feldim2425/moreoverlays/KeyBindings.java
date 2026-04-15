// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays;

import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.client.settings.KeyConflictContext;
import java.lang.reflect.Field;
import net.minecraft.client.gui.GuiTextField;
import at.feldim2425.moreoverlays.itemsearch.JeiModule;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import at.feldim2425.moreoverlays.chunkbounds.ChunkBoundsHandler;
import at.feldim2425.moreoverlays.lightoverlay.LightOverlayHandler;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraft.client.settings.KeyBinding;

public class KeyBindings
{
    public static KeyBinding lightOverlay;
    public static KeyBinding chunkBounds;
    
    public static void init() {
        ClientRegistry.registerKeyBinding(KeyBindings.lightOverlay);
        ClientRegistry.registerKeyBinding(KeyBindings.chunkBounds);
        MinecraftForge.EVENT_BUS.register((Object)new KeyBindings());
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent(receiveCanceled = true)
    public void onKeyEvent(final InputEvent.KeyInputEvent event) {
        if (KeyBindings.lightOverlay.func_151468_f()) {
            LightOverlayHandler.toggleMode();
        }
        if (KeyBindings.chunkBounds.func_151468_f()) {
            ChunkBoundsHandler.toggleMode();
        }
    }
    
    private static boolean checkFocus(final GuiScreen gui) {
        if (Proxy.isJeiInstalled() && JeiModule.hasJEIFocus()) {
            return true;
        }
        final Field[] declaredFields;
        final Field[] fields = declaredFields = gui.getClass().getDeclaredFields();
        for (final Field field : declaredFields) {
            if (GuiTextField.class.isAssignableFrom(field.getType())) {
                try {
                    field.setAccessible(true);
                    final Object textField = field.get(gui);
                    if (textField != null && ((GuiTextField)textField).func_146206_l()) {
                        return true;
                    }
                }
                catch (final IllegalAccessException ex) {}
            }
        }
        return false;
    }
    
    static {
        KeyBindings.lightOverlay = new KeyBinding("key.moreoverlays.lightoverlay.desc", (IKeyConflictContext)KeyConflictContext.IN_GAME, 65, "key.moreoverlays.category");
        KeyBindings.chunkBounds = new KeyBinding("key.moreoverlays.chunkbounds.desc", (IKeyConflictContext)KeyConflictContext.IN_GAME, 67, "key.moreoverlays.category");
    }
}
