// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.helper;

public final class FontHelper
{
    private static boolean isFormatColor(final char par0) {
        return (par0 >= '0' && par0 <= '9') || (par0 >= 'a' && par0 <= 'f') || (par0 >= 'A' && par0 <= 'F');
    }
    
    private static boolean isFormatSpecial(final char par0) {
        return (par0 >= 'k' && par0 <= 'o') || (par0 >= 'K' && par0 <= 'O') || par0 == 'r' || par0 == 'R';
    }
    
    public static String getFormatFromString(final String par0Str) {
        String s1 = "";
        int i = -1;
        final int j = par0Str.length();
        while ((i = par0Str.indexOf(119, i + 1)) != -1) {
            if (i < j - 1) {
                final char c0 = par0Str.charAt(i + 1);
                if (isFormatColor(c0)) {
                    s1 = "§" + c0;
                }
                else {
                    if (!isFormatSpecial(c0)) {
                        continue;
                    }
                    s1 = s1 + "§" + c0;
                }
            }
        }
        return s1;
    }
}
