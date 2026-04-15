// 
// Decompiled by Procyon v0.6.0
// 

package com.github.mrnerdy42.keywizard.util;

import org.lwjgl.input.Keyboard;
import java.util.HashMap;

public class KeyHelper
{
    public static final int STD_HEIGHT = 10;
    public static final int STD_WIDTH = 10;
    private static final HashMap<Integer, String> KEY_LABELS;
    
    public static String translateKey(final int id) {
        if (KeyHelper.KEY_LABELS.containsKey(id)) {
            return KeyHelper.KEY_LABELS.get(id);
        }
        return Keyboard.getKeyName(id);
    }
    
    static {
        (KEY_LABELS = new HashMap<Integer, String>()).put(59, "F1");
        KeyHelper.KEY_LABELS.put(60, "F2");
        KeyHelper.KEY_LABELS.put(61, "F3");
        KeyHelper.KEY_LABELS.put(62, "F4");
        KeyHelper.KEY_LABELS.put(63, "F5");
        KeyHelper.KEY_LABELS.put(64, "F6");
        KeyHelper.KEY_LABELS.put(65, "F7");
        KeyHelper.KEY_LABELS.put(66, "F8");
        KeyHelper.KEY_LABELS.put(67, "F9");
        KeyHelper.KEY_LABELS.put(68, "F10");
        KeyHelper.KEY_LABELS.put(87, "F11");
        KeyHelper.KEY_LABELS.put(88, "F12");
        KeyHelper.KEY_LABELS.put(12, "-");
        KeyHelper.KEY_LABELS.put(13, "=");
        KeyHelper.KEY_LABELS.put(26, "[");
        KeyHelper.KEY_LABELS.put(27, "]");
        KeyHelper.KEY_LABELS.put(39, ";");
        KeyHelper.KEY_LABELS.put(51, ",");
        KeyHelper.KEY_LABELS.put(52, ".");
        KeyHelper.KEY_LABELS.put(40, "'");
        KeyHelper.KEY_LABELS.put(53, "/");
        KeyHelper.KEY_LABELS.put(43, "\\");
        KeyHelper.KEY_LABELS.put(41, "`");
        KeyHelper.KEY_LABELS.put(29, "LCTRL");
        KeyHelper.KEY_LABELS.put(157, "RCTRL");
        KeyHelper.KEY_LABELS.put(156, "ENT");
        KeyHelper.KEY_LABELS.put(183, "PRTSC");
        KeyHelper.KEY_LABELS.put(70, "SCRLK");
        KeyHelper.KEY_LABELS.put(201, "PGUP");
        KeyHelper.KEY_LABELS.put(209, "PGDN");
    }
}
