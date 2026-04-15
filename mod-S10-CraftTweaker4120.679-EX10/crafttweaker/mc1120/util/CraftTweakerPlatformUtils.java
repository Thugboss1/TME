// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.util;

import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;

public class CraftTweakerPlatformUtils
{
    private CraftTweakerPlatformUtils() {
    }
    
    public static String getLanguage() {
        return (FMLCommonHandler.instance().getSide() == Side.SERVER) ? null : FMLClientHandler.instance().getCurrentLanguage();
    }
    
    public static boolean isLanguageActive(final String lang) {
        final String current = getLanguage();
        return current != null && current.equals(lang);
    }
    
    public static boolean isClient() {
        return FMLCommonHandler.instance().getSide() == Side.CLIENT;
    }
}
