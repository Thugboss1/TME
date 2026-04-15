// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.key;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import org.lwjgl.input.Mouse;
import org.lwjgl.input.Keyboard;
import java.util.ArrayList;
import java.util.Map;

public class KeyHandlerCore
{
    public static final KeyHandlerCore INSTANCE;
    static Map<String, IKeyBinding> clientBinds;
    static Map<String, IKeyBinding> serverBinds;
    static ArrayList<IKeyBinding> keys;
    
    public static boolean isKeyDown(final int key) {
        return key != 0 && key < 256 && ((key >= 0) ? Keyboard.isKeyDown(key) : Mouse.isButtonDown(key + 100));
    }
    
    public static boolean addClientKeyBind(final IKeyBinding binding) {
        if (!KeyHandlerCore.clientBinds.containsKey(binding.getUUID())) {
            KeyHandlerCore.keys.add(binding);
            KeyHandlerCore.clientBinds.put(binding.getUUID(), binding);
            return true;
        }
        return false;
    }
    
    public static boolean addServerKeyBind(final IKeyBinding binding) {
        if (!KeyHandlerCore.serverBinds.containsKey(binding.getUUID())) {
            KeyHandlerCore.serverBinds.put(binding.getUUID(), binding);
            return true;
        }
        return false;
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void handleKeyInputEvent(final InputEvent.KeyInputEvent event) {
        for (final IKeyBinding key : KeyHandlerCore.keys) {
            final int press = key.getKey();
            if (press > 0 && isKeyDown(press) && key.keyPressClient() && key.hasServerSide()) {
                PacketKey.sendToServer(key.getUUID());
            }
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void handleMouseInputEvent(final InputEvent.MouseInputEvent event) {
        for (final IKeyBinding key : KeyHandlerCore.keys) {
            final int press = key.getKey();
            if (press < 0 && isKeyDown(press) && key.keyPressClient() && key.hasServerSide()) {
                PacketKey.sendToServer(key.getUUID());
            }
        }
    }
    
    static {
        INSTANCE = new KeyHandlerCore();
        KeyHandlerCore.clientBinds = (Map<String, IKeyBinding>)new Object2ObjectOpenHashMap();
        KeyHandlerCore.serverBinds = (Map<String, IKeyBinding>)new Object2ObjectOpenHashMap();
        KeyHandlerCore.keys = new ArrayList<IKeyBinding>();
    }
}
