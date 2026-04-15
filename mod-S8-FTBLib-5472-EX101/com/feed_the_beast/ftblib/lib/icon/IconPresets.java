// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import java.util.HashMap;
import java.util.Map;

public class IconPresets
{
    public static final Map<String, Icon> MAP;
    
    static {
        (MAP = new HashMap<String, Icon>()).put("#gray_button", IconWithBorder.BUTTON_GRAY);
        IconPresets.MAP.put("#red_button", IconWithBorder.BUTTON_RED);
        IconPresets.MAP.put("#green_button", IconWithBorder.BUTTON_GREEN);
        IconPresets.MAP.put("#blue_button", IconWithBorder.BUTTON_BLUE);
        IconPresets.MAP.put("#gray_round_button", IconWithBorder.BUTTON_ROUND_GRAY);
        IconPresets.MAP.put("#red_round_button", IconWithBorder.BUTTON_ROUND_RED);
        IconPresets.MAP.put("#green_round_button", IconWithBorder.BUTTON_ROUND_GREEN);
        IconPresets.MAP.put("#blue_round_button", IconWithBorder.BUTTON_ROUND_BLUE);
    }
}
