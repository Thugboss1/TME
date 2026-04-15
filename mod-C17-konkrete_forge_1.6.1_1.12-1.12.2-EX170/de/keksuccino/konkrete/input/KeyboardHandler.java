// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.input;

import java.util.HashMap;
import java.util.ArrayList;
import de.keksuccino.konkrete.math.MathUtils;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import org.lwjgl.input.Keyboard;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import java.util.function.Consumer;
import java.util.Map;
import java.util.List;

public class KeyboardHandler
{
    private static boolean ctrlPressed;
    private static boolean altPressed;
    private static int keycode;
    private static char typedChar;
    private static List<Integer> ids;
    private static Map<Integer, Consumer<KeyboardData>> pressedRaw;
    private static Map<Integer, Consumer<KeyboardData>> releasedRaw;
    private static Map<Integer, Consumer<KeyboardData>> keyPressedListeners;
    private static Map<Integer, Consumer<KeyboardData>> keyReleasedListeners;
    private static boolean init;
    
    public static void init() {
        if (!KeyboardHandler.init) {
            MinecraftForge.EVENT_BUS.register((Object)new KeyboardHandler());
            addKeyPressedListener(key -> {
                if (key.keycode == 29 || key.keycode == 157) {
                    KeyboardHandler.ctrlPressed = true;
                }
                if (key.keycode == 56) {
                    KeyboardHandler.altPressed = true;
                }
                return;
            });
            addKeyReleasedListener(key -> {
                if (key.keycode == 29 || key.keycode == 157) {
                    KeyboardHandler.ctrlPressed = false;
                }
                if (key.keycode == 56) {
                    KeyboardHandler.altPressed = false;
                }
                return;
            });
            KeyboardHandler.init = true;
        }
    }
    
    @SubscribeEvent
    public void onKeyPressPost(final GuiScreenEvent.KeyboardInputEvent.Post e) {
        KeyboardHandler.keycode = Keyboard.getEventKey();
        KeyboardHandler.typedChar = Keyboard.getEventCharacter();
        KeyboardHandler.keyPressedListeners.clear();
        KeyboardHandler.keyPressedListeners.putAll(KeyboardHandler.pressedRaw);
        KeyboardHandler.keyReleasedListeners.clear();
        KeyboardHandler.keyReleasedListeners.putAll(KeyboardHandler.releasedRaw);
        if ((Keyboard.getEventKey() == 0 && KeyboardHandler.typedChar >= ' ') || Keyboard.getEventKeyState()) {
            for (final Consumer<KeyboardData> c : KeyboardHandler.keyPressedListeners.values()) {
                c.accept(new KeyboardData(KeyboardHandler.keycode, KeyboardHandler.typedChar));
            }
        }
        if (!Keyboard.getEventKeyState()) {
            for (final Consumer<KeyboardData> c : KeyboardHandler.keyReleasedListeners.values()) {
                c.accept(new KeyboardData(KeyboardHandler.keycode, KeyboardHandler.typedChar));
            }
        }
    }
    
    public static int getCurrentKeyCode() {
        return KeyboardHandler.keycode;
    }
    
    public static char getCurrentChar() {
        return KeyboardHandler.typedChar;
    }
    
    public static int addKeyPressedListener(final Consumer<KeyboardData> c) {
        final int id = generateUniqueId();
        KeyboardHandler.pressedRaw.put(id, c);
        return id;
    }
    
    public static int addKeyReleasedListener(final Consumer<KeyboardData> c) {
        final int id = generateUniqueId();
        KeyboardHandler.releasedRaw.put(id, c);
        return id;
    }
    
    public static void removeKeyPressedListener(final int id) {
        if (KeyboardHandler.pressedRaw.containsKey(id)) {
            KeyboardHandler.pressedRaw.remove(id);
        }
    }
    
    public static void removeKeyReleasedListener(final int id) {
        if (KeyboardHandler.releasedRaw.containsKey(id)) {
            KeyboardHandler.releasedRaw.remove(id);
        }
    }
    
    public static boolean isCtrlPressed() {
        return KeyboardHandler.ctrlPressed;
    }
    
    public static boolean isAltPressed() {
        return KeyboardHandler.altPressed;
    }
    
    private static int generateUniqueId() {
        int i;
        for (i = MathUtils.getRandomNumberInRange(100000000, 999999999); KeyboardHandler.ids.contains(i); i = MathUtils.getRandomNumberInRange(100000000, 999999999)) {}
        KeyboardHandler.ids.add(i);
        return i;
    }
    
    static {
        KeyboardHandler.ctrlPressed = false;
        KeyboardHandler.altPressed = false;
        KeyboardHandler.keycode = 0;
        KeyboardHandler.typedChar = " ".charAt(0);
        KeyboardHandler.ids = new ArrayList<Integer>();
        KeyboardHandler.pressedRaw = new HashMap<Integer, Consumer<KeyboardData>>();
        KeyboardHandler.releasedRaw = new HashMap<Integer, Consumer<KeyboardData>>();
        KeyboardHandler.keyPressedListeners = new HashMap<Integer, Consumer<KeyboardData>>();
        KeyboardHandler.keyReleasedListeners = new HashMap<Integer, Consumer<KeyboardData>>();
        KeyboardHandler.init = false;
    }
}
