// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.aspect;

import java.util.Collection;
import java.util.Random;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Collections;
import thaumcraft.api.aspects.Aspect;
import java.util.ArrayList;
import net.minecraft.util.text.TextFormatting;
import java.util.HashMap;

public final class AspectUtil
{
    private static final HashMap<TextFormatting, Integer> CHAT_COLORS;
    private static ArrayList<String> ASPECT_KEYS;
    
    private AspectUtil() {
    }
    
    public static String getChatColorForAspect(final Aspect aspect) {
        return getChatColorForAspect(aspect, Collections.emptySet());
    }
    
    public static String getChatColorForAspect(final Aspect aspect, final Set<TextFormatting> forbiddenColors) {
        if (aspect.getChatcolor() != null) {
            return '§' + aspect.getChatcolor();
        }
        int smallestDistance = Integer.MAX_VALUE;
        String color = "";
        final int aspectColor = aspect.getColor();
        final int r = aspectColor >> 16 & 0xFF;
        final int g = aspectColor >> 8 & 0xFF;
        final int b = aspectColor & 0xFF;
        for (final Map.Entry<TextFormatting, Integer> entry : AspectUtil.CHAT_COLORS.entrySet()) {
            if (!forbiddenColors.contains(entry.getKey())) {
                final int number = entry.getValue();
                final int red = number >> 16 & 0xFF;
                final int green = number >> 8 & 0xFF;
                final int blue = number & 0xFF;
                final int distance = (int)(Math.pow(red - r, 2.0) + Math.pow(green - g, 2.0) + Math.pow(blue - b, 2.0));
                if (distance >= smallestDistance) {
                    continue;
                }
                smallestDistance = distance;
                color = entry.getKey().toString();
            }
        }
        return color;
    }
    
    public static Aspect getRandomAspect(final Random rand) {
        if (AspectUtil.ASPECT_KEYS == null) {
            AspectUtil.ASPECT_KEYS = new ArrayList<String>(Aspect.aspects.keySet());
        }
        if (!AspectUtil.ASPECT_KEYS.isEmpty()) {
            return Aspect.getAspect((String)AspectUtil.ASPECT_KEYS.get(rand.nextInt(AspectUtil.ASPECT_KEYS.size())));
        }
        return Aspect.ORDER;
    }
    
    static {
        (CHAT_COLORS = new HashMap<TextFormatting, Integer>()).put(TextFormatting.BLACK, 0);
        AspectUtil.CHAT_COLORS.put(TextFormatting.DARK_BLUE, 170);
        AspectUtil.CHAT_COLORS.put(TextFormatting.DARK_GREEN, 43520);
        AspectUtil.CHAT_COLORS.put(TextFormatting.DARK_AQUA, 43690);
        AspectUtil.CHAT_COLORS.put(TextFormatting.DARK_RED, 11141120);
        AspectUtil.CHAT_COLORS.put(TextFormatting.DARK_PURPLE, 11141290);
        AspectUtil.CHAT_COLORS.put(TextFormatting.GOLD, 16755200);
        AspectUtil.CHAT_COLORS.put(TextFormatting.GRAY, 11184810);
        AspectUtil.CHAT_COLORS.put(TextFormatting.DARK_GRAY, 5592405);
        AspectUtil.CHAT_COLORS.put(TextFormatting.BLUE, 5592575);
        AspectUtil.CHAT_COLORS.put(TextFormatting.GREEN, 5635925);
        AspectUtil.CHAT_COLORS.put(TextFormatting.AQUA, 5636095);
        AspectUtil.CHAT_COLORS.put(TextFormatting.RED, 16733525);
        AspectUtil.CHAT_COLORS.put(TextFormatting.LIGHT_PURPLE, 16733695);
        AspectUtil.CHAT_COLORS.put(TextFormatting.YELLOW, 16777045);
        AspectUtil.CHAT_COLORS.put(TextFormatting.WHITE, 16777215);
    }
}
