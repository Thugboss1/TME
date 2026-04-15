// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api;

import java.util.regex.Pattern;

public class SpecialChars
{
    public static String MCStyle;
    public static final Pattern patternMinecraft;
    @Deprecated
    public static String BLACK;
    @Deprecated
    public static String DBLUE;
    @Deprecated
    public static String DGREEN;
    @Deprecated
    public static String DAQUA;
    @Deprecated
    public static String DRED;
    @Deprecated
    public static String DPURPLE;
    @Deprecated
    public static String GOLD;
    @Deprecated
    public static String GRAY;
    @Deprecated
    public static String DGRAY;
    @Deprecated
    public static String BLUE;
    @Deprecated
    public static String GREEN;
    @Deprecated
    public static String AQUA;
    @Deprecated
    public static String RED;
    @Deprecated
    public static String LPURPLE;
    @Deprecated
    public static String YELLOW;
    @Deprecated
    public static String WHITE;
    @Deprecated
    public static String OBF;
    @Deprecated
    public static String BOLD;
    @Deprecated
    public static String STRIKE;
    @Deprecated
    public static String UNDER;
    @Deprecated
    public static String ITALIC;
    @Deprecated
    public static String RESET;
    public static String WailaStyle;
    public static final Pattern patternWaila;
    public static String WailaIcon;
    public static final Pattern patternIcon;
    public static String WailaRenderer;
    public static final Pattern patternLineSplit;
    public static String TAB;
    public static final Pattern patternTab;
    public static String WailaSplitter;
    public static String ALIGNRIGHT;
    public static final Pattern patternRight;
    public static String ALIGNCENTER;
    public static final Pattern patternCenter;
    public static String HEART;
    public static String HHEART;
    public static String EHEART;
    public static String RENDER;
    public static final Pattern patternRender;
    
    public static String getRenderString(final String name, final String... params) {
        String result = SpecialChars.RENDER + "{" + name;
        for (final String s : params) {
            result = result + "+," + s;
        }
        result = result + "}" + SpecialChars.WailaSplitter;
        return result;
    }
    
    static {
        SpecialChars.MCStyle = "§";
        patternMinecraft = Pattern.compile("(?i)" + SpecialChars.MCStyle + "[0-9A-FK-OR]");
        SpecialChars.BLACK = SpecialChars.MCStyle + "0";
        SpecialChars.DBLUE = SpecialChars.MCStyle + "1";
        SpecialChars.DGREEN = SpecialChars.MCStyle + "2";
        SpecialChars.DAQUA = SpecialChars.MCStyle + "3";
        SpecialChars.DRED = SpecialChars.MCStyle + "4";
        SpecialChars.DPURPLE = SpecialChars.MCStyle + "5";
        SpecialChars.GOLD = SpecialChars.MCStyle + "6";
        SpecialChars.GRAY = SpecialChars.MCStyle + "7";
        SpecialChars.DGRAY = SpecialChars.MCStyle + "8";
        SpecialChars.BLUE = SpecialChars.MCStyle + "9";
        SpecialChars.GREEN = SpecialChars.MCStyle + "a";
        SpecialChars.AQUA = SpecialChars.MCStyle + "b";
        SpecialChars.RED = SpecialChars.MCStyle + "c";
        SpecialChars.LPURPLE = SpecialChars.MCStyle + "d";
        SpecialChars.YELLOW = SpecialChars.MCStyle + "e";
        SpecialChars.WHITE = SpecialChars.MCStyle + "f";
        SpecialChars.OBF = SpecialChars.MCStyle + "k";
        SpecialChars.BOLD = SpecialChars.MCStyle + "l";
        SpecialChars.STRIKE = SpecialChars.MCStyle + "m";
        SpecialChars.UNDER = SpecialChars.MCStyle + "n";
        SpecialChars.ITALIC = SpecialChars.MCStyle + "o";
        SpecialChars.RESET = SpecialChars.MCStyle + "r";
        SpecialChars.WailaStyle = "¤";
        patternWaila = Pattern.compile("(?i)(" + SpecialChars.WailaStyle + "(?<type>..))");
        SpecialChars.WailaIcon = "¥";
        patternIcon = Pattern.compile("(?i)(" + SpecialChars.WailaStyle + SpecialChars.WailaIcon + "(?<type>[0-9a-z]))");
        SpecialChars.WailaRenderer = "¦";
        patternLineSplit = Pattern.compile("(?i)(" + SpecialChars.WailaStyle + SpecialChars.WailaStyle + "[^" + SpecialChars.WailaStyle + "]+|" + SpecialChars.WailaStyle + SpecialChars.WailaIcon + "[0-9A-Z]|" + SpecialChars.WailaStyle + SpecialChars.WailaRenderer + "a\\{([^,}]*),?([^}].*)\\}$|[^" + SpecialChars.WailaStyle + "]+)");
        SpecialChars.TAB = SpecialChars.WailaStyle + SpecialChars.WailaStyle + "a";
        patternTab = Pattern.compile("(?i)" + SpecialChars.TAB);
        SpecialChars.WailaSplitter = SpecialChars.WailaStyle + "\u03d6";
        SpecialChars.ALIGNRIGHT = SpecialChars.WailaStyle + SpecialChars.WailaStyle + "b";
        patternRight = Pattern.compile("(?i)" + SpecialChars.ALIGNRIGHT);
        SpecialChars.ALIGNCENTER = SpecialChars.WailaStyle + SpecialChars.WailaStyle + "c";
        patternCenter = Pattern.compile("(?i)" + SpecialChars.ALIGNCENTER);
        SpecialChars.HEART = SpecialChars.WailaStyle + SpecialChars.WailaIcon + "a";
        SpecialChars.HHEART = SpecialChars.WailaStyle + SpecialChars.WailaIcon + "b";
        SpecialChars.EHEART = SpecialChars.WailaStyle + SpecialChars.WailaIcon + "c";
        SpecialChars.RENDER = SpecialChars.WailaStyle + SpecialChars.WailaRenderer + "a";
        patternRender = Pattern.compile("(?i)(" + SpecialChars.RENDER + "\\{(?<name>[^,}]*)\\+,?(?<args>.*)\\}$)");
    }
}
