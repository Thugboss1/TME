// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.util;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.Language;
import net.minecraft.client.resources.LanguageManager;
import net.minecraft.client.Minecraft;
import java.util.Locale;
import net.minecraft.util.ResourceLocation;
import binnie.core.ModId;
import net.minecraftforge.fml.common.SidedProxy;
import binnie.core.proxy.I18NProxy;
import javax.annotation.Nullable;
import java.text.NumberFormat;

public class I18N
{
    @Nullable
    private static NumberFormat percentFormat;
    @Nullable
    private static NumberFormat numberFormat;
    @SidedProxy(clientSide = "binnie.core.proxy.I18NClient", serverSide = "binnie.core.proxy.I18NServer", modId = "binniecore")
    private static I18NProxy proxy;
    
    public static void onResourceReload() {
        I18N.percentFormat = null;
        I18N.numberFormat = null;
    }
    
    public static NumberFormat getPercentFormat() {
        if (I18N.percentFormat == null) {
            I18N.percentFormat = NumberFormat.getPercentInstance(getLocale());
        }
        return I18N.percentFormat;
    }
    
    public static NumberFormat getNumberFormat() {
        if (I18N.numberFormat == null) {
            I18N.numberFormat = NumberFormat.getNumberInstance(getLocale());
        }
        return I18N.numberFormat;
    }
    
    public static String localiseOrBlank(final String key) {
        return I18N.proxy.localiseOrBlank(key);
    }
    
    public static String localise(final String key) {
        return I18N.proxy.localise(key);
    }
    
    public static String localise(final ModId modId, final String path, final Object... format) {
        return I18N.proxy.localise(modId, path, format);
    }
    
    public static String localise(final ResourceLocation key) {
        return I18N.proxy.localise(key);
    }
    
    public static boolean canLocalise(final String key) {
        return I18N.proxy.canLocalise(key);
    }
    
    public static String localise(final String key, final Object... format) {
        return I18N.proxy.localise(key, format);
    }
    
    public static String localise(final ResourceLocation key, final Object... format) {
        return I18N.proxy.localise(key, format);
    }
    
    @SideOnly(Side.CLIENT)
    public static Locale getLocale() {
        final Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft != null) {
            final LanguageManager languageManager = minecraft.func_135016_M();
            if (languageManager != null) {
                final Language currentLanguage = languageManager.func_135041_c();
                if (currentLanguage != null) {
                    return currentLanguage.getJavaLocale();
                }
            }
        }
        return Locale.getDefault();
    }
}
