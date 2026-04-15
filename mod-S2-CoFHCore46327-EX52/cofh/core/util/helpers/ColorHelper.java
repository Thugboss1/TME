// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Iterator;
import cofh.core.util.oredict.OreDictionaryArbiter;
import cofh.api.item.IToolDye;
import net.minecraft.item.ItemStack;
import java.util.Map;

public final class ColorHelper
{
    public static final int DYE_BLACK = 1644825;
    public static final int DYE_RED = 13388876;
    public static final int DYE_GREEN = 6717235;
    public static final int DYE_BROWN = 8349260;
    public static final int DYE_BLUE = 3368652;
    public static final int DYE_PURPLE = 11691749;
    public static final int DYE_CYAN = 5020082;
    public static final int DYE_LIGHT_GRAY = 10066329;
    public static final int DYE_GRAY = 5000268;
    public static final int DYE_PINK = 15905484;
    public static final int DYE_LIME = 8375321;
    public static final int DYE_YELLOW = 15066419;
    public static final int DYE_LIGHT_BLUE = 10072818;
    public static final int DYE_MAGENTA = 15040472;
    public static final int DYE_ORANGE = 15905331;
    public static final int DYE_WHITE = 16777215;
    public static final int[] DYE_COLORS;
    public static final String[] WOOL_COLOR_CONFIG;
    public static final Map<String, Integer> COLOR_MAP;
    
    private ColorHelper() {
    }
    
    public static boolean isDye(final ItemStack stack) {
        if (stack.func_77973_b() instanceof IToolDye) {
            return ((IToolDye)stack.func_77973_b()).hasColor(stack);
        }
        for (final String ore : OreDictionaryArbiter.getAllOreNames(stack)) {
            if (ore.startsWith("dye") || ore.equals("dye")) {
                return true;
            }
        }
        return false;
    }
    
    public static int getDyeColor(final int color) {
        return (color < 0 || color > 15) ? 16777215 : ColorHelper.DYE_COLORS[color];
    }
    
    public static int getDyeColor(final ItemStack stack) {
        if (stack.func_77973_b() instanceof IToolDye) {
            return ((IToolDye)stack.func_77973_b()).getColor(stack);
        }
        for (final String ore : OreDictionaryArbiter.getAllOreNames(stack)) {
            if (ore.startsWith("dye") && !ore.equals("dye")) {
                return ColorHelper.COLOR_MAP.get(ore);
            }
        }
        return 16777215;
    }
    
    public static boolean hasColor0(final ItemStack stack) {
        return stack.func_77942_o() && stack.func_77978_p().func_74764_b("Color0");
    }
    
    public static boolean hasColor1(final ItemStack stack) {
        return stack.func_77942_o() && stack.func_77978_p().func_74764_b("Color1");
    }
    
    public static int getColor0(final ItemStack stack) {
        return stack.func_77942_o() ? stack.func_77978_p().func_74762_e("Color0") : 16777215;
    }
    
    public static int getColor1(final ItemStack stack) {
        return stack.func_77942_o() ? stack.func_77978_p().func_74762_e("Color1") : 16777215;
    }
    
    static {
        DYE_COLORS = new int[] { 1644825, 13388876, 6717235, 8349260, 3368652, 11691749, 5020082, 10066329, 5000268, 15905484, 8375321, 15066419, 10072818, 15040472, 15905331, 16777215 };
        WOOL_COLOR_CONFIG = new String[] { "White", "Orange", "Magenta", "LightBlue", "Yellow", "Lime", "Pink", "Gray", "LightGray", "Cyan", "Purple", "Blue", "Brown", "Green", "Red", "Black" };
        (COLOR_MAP = (Map)new Object2ObjectOpenHashMap()).put("dyeBlack", 1644825);
        ColorHelper.COLOR_MAP.put("dyeRed", 13388876);
        ColorHelper.COLOR_MAP.put("dyeGreen", 6717235);
        ColorHelper.COLOR_MAP.put("dyeBrown", 8349260);
        ColorHelper.COLOR_MAP.put("dyeBlue", 3368652);
        ColorHelper.COLOR_MAP.put("dyePurple", 11691749);
        ColorHelper.COLOR_MAP.put("dyeCyan", 5020082);
        ColorHelper.COLOR_MAP.put("dyeLightGray", 10066329);
        ColorHelper.COLOR_MAP.put("dyeGray", 5000268);
        ColorHelper.COLOR_MAP.put("dyePink", 15905484);
        ColorHelper.COLOR_MAP.put("dyeLime", 8375321);
        ColorHelper.COLOR_MAP.put("dyeYellow", 15066419);
        ColorHelper.COLOR_MAP.put("dyeLightBlue", 10072818);
        ColorHelper.COLOR_MAP.put("dyeMagenta", 15040472);
        ColorHelper.COLOR_MAP.put("dyeOrange", 15905331);
        ColorHelper.COLOR_MAP.put("dyeWhite", 16777215);
    }
}
