// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import java.text.NumberFormat;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.EnumRarity;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.text.translation.I18n;
import java.util.Locale;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import org.lwjgl.input.Keyboard;

public final class StringHelper
{
    public static final String[] ROMAN_NUMERAL;
    public static final String BLACK = "§0";
    public static final String BLUE = "§1";
    public static final String GREEN = "§2";
    public static final String TEAL = "§3";
    public static final String RED = "§4";
    public static final String PURPLE = "§5";
    public static final String ORANGE = "§6";
    public static final String LIGHT_GRAY = "§7";
    public static final String GRAY = "§8";
    public static final String LIGHT_BLUE = "§9";
    public static final String BRIGHT_GREEN = "§a";
    public static final String BRIGHT_BLUE = "§b";
    public static final String LIGHT_RED = "§c";
    public static final String PINK = "§d";
    public static final String YELLOW = "§e";
    public static final String WHITE = "§f";
    public static final String OBFUSCATED = "§k";
    public static final String BOLD = "§l";
    public static final String STRIKETHROUGH = "§m";
    public static final String UNDERLINE = "§n";
    public static final String ITALIC = "§o";
    public static final String END = "§r";
    public static boolean displayShiftForDetail;
    public static boolean displayStackCount;
    
    private StringHelper() {
    }
    
    public static String toString(final Object o, final String nullDefault) {
        return (o != null) ? o.toString() : nullDefault;
    }
    
    public static boolean isAltKeyDown() {
        return Keyboard.isKeyDown(56) || Keyboard.isKeyDown(184);
    }
    
    public static boolean isControlKeyDown() {
        return Keyboard.isKeyDown(29) || Keyboard.isKeyDown(157);
    }
    
    public static boolean isShiftKeyDown() {
        return Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54);
    }
    
    public static int getSplitStringHeight(final FontRenderer fontRenderer, final String input, final int width) {
        final List stringRows = fontRenderer.func_78271_c(input, width);
        return stringRows.size() * fontRenderer.field_78288_b;
    }
    
    public static String titleCase(final String input) {
        return input.substring(0, 1).toUpperCase(Locale.US) + input.substring(1);
    }
    
    public static String localize(final String key) {
        return I18n.func_74838_a(key);
    }
    
    public static String localizeFormat(final String key, final Object... format) {
        return I18n.func_74837_a(key, format);
    }
    
    public static boolean canLocalize(final String key) {
        return I18n.func_94522_b(key);
    }
    
    public static String getKeyName(final int key) {
        if (key < 0) {
            return I18n.func_74837_a("key.mouseButton", new Object[] { key + 101 });
        }
        if (key > 256) {
            return Keyboard.getKeyName(0);
        }
        return Keyboard.getKeyName(key);
    }
    
    public static String getFluidName(final FluidStack stack) {
        final Fluid fluid = stack.getFluid();
        String name = "§r";
        if (fluid.getRarity() == EnumRarity.UNCOMMON) {
            name += "§e";
        }
        else if (fluid.getRarity() == EnumRarity.RARE) {
            name += "§b";
        }
        else if (fluid.getRarity() == EnumRarity.EPIC) {
            name += "§d";
        }
        name = name + fluid.getLocalizedName(stack) + "§r";
        return name;
    }
    
    public static String getFluidName(final FluidStack stack, final String defaultName) {
        if (stack == null) {
            return defaultName;
        }
        return getFluidName(stack);
    }
    
    public static String getItemName(final ItemStack stack) {
        String name = "§r";
        if (stack.func_77953_t() == EnumRarity.UNCOMMON) {
            name += "§e";
        }
        else if (stack.func_77953_t() == EnumRarity.RARE) {
            name += "§b";
        }
        else if (stack.func_77953_t() == EnumRarity.EPIC) {
            name += "§d";
        }
        name = name + stack.func_82833_r() + "§r";
        return name;
    }
    
    public static String getScaledNumber(final long number) {
        if (number >= 1000000000L) {
            return number / 1000000000L + "." + number % 1000000000L / 100000000L + number % 100000000L / 10000000L + "G";
        }
        if (number >= 1000000L) {
            return number / 1000000L + "." + number % 1000000L / 100000L + number % 100000L / 10000L + "M";
        }
        if (number >= 1000L) {
            return number / 1000L + "." + number % 1000L / 100L + number % 100L / 10L + "k";
        }
        return String.valueOf(number);
    }
    
    public static String toNumerals(final short v) {
        final String s = "potion.potency." + v;
        if (I18n.func_94522_b(s)) {
            return I18n.func_74837_a(s, new Object[0]);
        }
        final StringBuilder r = new StringBuilder();
        int i = v;
        if (i < 0) {
            i = -i;
            r.append('-');
        }
        for (final Numeral k : Numeral.values) {
            int j = i / k.value;
            while (j-- > 0) {
                r.append(k.name);
            }
            i %= k.value;
        }
        return r.toString();
    }
    
    public static String formatNumber(final long number) {
        return NumberFormat.getInstance().format(number);
    }
    
    public static String getActivationText(final String key) {
        return "§b" + localize(key) + "§r";
    }
    
    public static String getDeactivationText(final String key) {
        return "§e" + localize(key) + "§r";
    }
    
    public static String getInfoText(final String key) {
        return "§a" + localize(key) + "§r";
    }
    
    public static String getNoticeText(final String key) {
        return "§6" + localize(key) + "§r";
    }
    
    public static String getFlavorText(final String key) {
        return "§7§o" + localize(key) + "§r";
    }
    
    public static String getRarity(final int level) {
        switch (level) {
            case 2: {
                return "§e";
            }
            case 3: {
                return "§b";
            }
            default: {
                return "§7";
            }
        }
    }
    
    public static String shiftForDetails() {
        return localize("info.cofh.holdShiftForDetails");
    }
    
    public static String tutorialTabAugment() {
        return localize("info.cofh.tutorial.tabAugment");
    }
    
    public static String tutorialTabAugmentUpgrade() {
        return localize("info.cofh.tutorial.tabAugmentUpgrade");
    }
    
    public static String tutorialTabConfiguration() {
        return localize("info.cofh.tutorial.tabConfiguration");
    }
    
    public static String tutorialTabRedstone() {
        return localize("info.cofh.tutorial.tabRedstone");
    }
    
    public static String tutorialTabSecurity() {
        return localize("info.cofh.tutorial.tabSecurity");
    }
    
    public static String tutorialTabFluxRequired() {
        return localize("info.cofh.tutorial.fluxRequired");
    }
    
    static {
        ROMAN_NUMERAL = new String[] { "", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X" };
        StringHelper.displayShiftForDetail = true;
        StringHelper.displayStackCount = false;
    }
    
    private enum Numeral
    {
        M(1000), 
        CM(900), 
        D(500), 
        CD(400), 
        C(100), 
        XC(90), 
        L(50), 
        XL(40), 
        X(10), 
        IX(9), 
        V(5), 
        IV(4), 
        I(1);
        
        public final String name;
        public final int value;
        private static final Numeral[] values;
        
        private Numeral(final int val) {
            this.name = this.name();
            this.value = val;
        }
        
        static {
            values = values();
        }
    }
}
