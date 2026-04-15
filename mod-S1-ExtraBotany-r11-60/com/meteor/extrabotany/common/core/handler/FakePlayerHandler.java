// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.core.handler;

import net.minecraft.world.World;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraft.world.WorldServer;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayerMP;
import java.lang.ref.WeakReference;
import com.mojang.authlib.GameProfile;

public class FakePlayerHandler
{
    private static GameProfile gameProfile;
    private static WeakReference<EntityPlayerMP> fakePlayer;
    
    public FakePlayerHandler() {
        FakePlayerHandler.gameProfile = new GameProfile(UUID.fromString("77591457-dbd0-4c11-83d4-b5017158284a"), "[ExtraBotany]");
        FakePlayerHandler.fakePlayer = new WeakReference<EntityPlayerMP>(null);
    }
    
    public static WeakReference<EntityPlayerMP> getFakePlayer(final WorldServer server) {
        if (FakePlayerHandler.fakePlayer.get() == null) {
            FakePlayerHandler.fakePlayer = new WeakReference<EntityPlayerMP>((EntityPlayerMP)FakePlayerFactory.get(server, FakePlayerHandler.gameProfile));
        }
        else {
            FakePlayerHandler.fakePlayer.get().field_70170_p = (World)server;
        }
        return FakePlayerHandler.fakePlayer;
    }
}
