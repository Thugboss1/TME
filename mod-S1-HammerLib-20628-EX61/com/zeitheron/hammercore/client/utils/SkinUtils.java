// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import java.util.HashMap;
import net.minecraft.entity.player.EntityPlayer;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.util.ResourceLocation;
import net.minecraft.tileentity.TileEntitySkull;
import com.zeitheron.hammercore.utils.PlayerUtil;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import java.util.Map;

public class SkinUtils
{
    private static final Map<UUID, GameProfile> uuidProfiles;
    private static final Map<String, GameProfile> nameProfiles;
    
    public static GameProfile bakeProfileByUUID(final UUID uid) {
        if (SkinUtils.uuidProfiles.get(uid) != null) {
            return SkinUtils.uuidProfiles.get(uid);
        }
        final GameProfile profile = TileEntitySkull.func_174884_b(new GameProfile(uid, PlayerUtil.getUsernameFromUUID(uid)));
        SkinUtils.uuidProfiles.put(uid, profile);
        return profile;
    }
    
    public static GameProfile bakeProfileByUsername(final String username) {
        if (SkinUtils.nameProfiles.get(username) != null) {
            return SkinUtils.nameProfiles.get(username);
        }
        final GameProfile profile = TileEntitySkull.func_174884_b(new GameProfile(PlayerUtil.getUUIDFromUsername(username), username));
        SkinUtils.nameProfiles.put(username, profile);
        return profile;
    }
    
    public static ResourceLocation getSkinTexture(GameProfile profile) {
        profile = TileEntitySkull.func_174884_b(profile);
        ResourceLocation resourcelocation = DefaultPlayerSkin.func_177335_a();
        if (profile != null) {
            final Minecraft minecraft = Minecraft.func_71410_x();
            final Map<MinecraftProfileTexture.Type, MinecraftProfileTexture> map = minecraft.func_152342_ad().func_152788_a(profile);
            if (map.containsKey(MinecraftProfileTexture.Type.SKIN)) {
                resourcelocation = minecraft.func_152342_ad().func_152792_a((MinecraftProfileTexture)map.get(MinecraftProfileTexture.Type.SKIN), MinecraftProfileTexture.Type.SKIN);
            }
            else {
                final UUID uuid = EntityPlayer.func_146094_a(profile);
                resourcelocation = DefaultPlayerSkin.func_177334_a(uuid);
            }
        }
        return resourcelocation;
    }
    
    static {
        uuidProfiles = new HashMap<UUID, GameProfile>();
        nameProfiles = new HashMap<String, GameProfile>();
    }
}
