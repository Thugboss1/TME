// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture;

import java.util.HashMap;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import net.minecraft.client.entity.AbstractClientPlayer;
import java.util.Map;

public class ClientSkinManager
{
    private static final Map<String, String> playerSTs;
    
    public static Map<MinecraftProfileTexture.Type, ResourceLocation> getPlayerMap(final AbstractClientPlayer acp) {
        final NetworkPlayerInfo npi = Minecraft.func_71410_x().func_147114_u().func_175102_a(acp.func_110124_au());
        if (npi != null) {
            final String uuids = acp.func_110124_au().toString();
            if (!ClientSkinManager.playerSTs.containsKey(uuids)) {
                ClientSkinManager.playerSTs.put(uuids, npi.field_178863_g);
            }
            return npi.field_187107_a;
        }
        return null;
    }
    
    public static boolean bindTexture(final AbstractClientPlayer acp, final MinecraftProfileTexture.Type type, final ResourceLocation location) {
        final Map<MinecraftProfileTexture.Type, ResourceLocation> mp = getPlayerMap(acp);
        if (mp != null) {
            mp.put(type, location);
            return true;
        }
        return false;
    }
    
    static {
        playerSTs = new HashMap<String, String>();
    }
}
