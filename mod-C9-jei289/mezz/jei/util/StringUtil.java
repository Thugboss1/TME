// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.util;

import net.minecraft.client.gui.FontRenderer;

public final class StringUtil
{
    private StringUtil() {
    }
    
    public static String truncateStringToWidth(final String string, final int width, final FontRenderer fontRenderer) {
        return fontRenderer.func_78269_a(string, width - fontRenderer.func_78256_a("...")) + "...";
    }
}
