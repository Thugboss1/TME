// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item.playerentity;

import java.util.HashMap;
import java.io.InputStream;
import javax.xml.bind.annotation.adapters.HexBinaryAdapter;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.io.File;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class PlayerEntityCache
{
    private static volatile Map<String, ResourceLocation> skins;
    private static volatile Map<String, ResourceLocation> capes;
    private static volatile Map<String, Boolean> slimskin;
    
    public static boolean isSkinCached(final String playerName) {
        return PlayerEntityCache.skins.containsKey(playerName);
    }
    
    public static void cacheSkin(final String playerName, final ResourceLocation skin) {
        PlayerEntityCache.skins.put(playerName, skin);
    }
    
    public static ResourceLocation getSkin(final String playerName) {
        return PlayerEntityCache.skins.get(playerName);
    }
    
    public static boolean isCapeCached(final String playerName) {
        return PlayerEntityCache.capes.containsKey(playerName);
    }
    
    public static void cacheCape(final String playerName, final ResourceLocation cape) {
        PlayerEntityCache.capes.put(playerName, cape);
    }
    
    public static ResourceLocation getCape(final String playerName) {
        return PlayerEntityCache.capes.get(playerName);
    }
    
    public static boolean isSlimSkinInfoCached(final String playerName) {
        return PlayerEntityCache.slimskin.containsKey(playerName);
    }
    
    public static void cacheIsSlimSkin(final String playerName, final boolean isSlimSkin) {
        PlayerEntityCache.slimskin.put(playerName, isSlimSkin);
    }
    
    public static boolean getIsSlimSkin(final String playerName) {
        return PlayerEntityCache.slimskin.containsKey(playerName) && PlayerEntityCache.slimskin.get(playerName);
    }
    
    public static String calculateSHA1(final File file) {
        try {
            final MessageDigest sha1 = MessageDigest.getInstance("SHA-1");
            final InputStream input = new FileInputStream(file);
            final byte[] buffer = new byte[8192];
            for (int len = input.read(buffer); len != -1; len = input.read(buffer)) {
                sha1.update(buffer, 0, len);
            }
            return new HexBinaryAdapter().marshal(sha1.digest());
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    static {
        PlayerEntityCache.skins = new HashMap<String, ResourceLocation>();
        PlayerEntityCache.capes = new HashMap<String, ResourceLocation>();
        PlayerEntityCache.slimskin = new HashMap<String, Boolean>();
    }
}
