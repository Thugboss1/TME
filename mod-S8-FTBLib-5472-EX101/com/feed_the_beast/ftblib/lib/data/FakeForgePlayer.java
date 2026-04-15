// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.data;

import net.minecraft.entity.player.EntityPlayerMP;
import com.mojang.authlib.GameProfile;
import com.feed_the_beast.ftblib.lib.util.ServerUtils;

public class FakeForgePlayer extends ForgePlayer
{
    public FakeForgePlayer(final Universe u) {
        super(u, ServerUtils.FAKE_PLAYER_PROFILE.getId(), ServerUtils.FAKE_PLAYER_PROFILE.getName());
    }
    
    @Override
    public GameProfile getProfile() {
        return ServerUtils.FAKE_PLAYER_PROFILE;
    }
    
    @Override
    public boolean isOnline() {
        return this.tempPlayer != null;
    }
    
    @Override
    public EntityPlayerMP getPlayer() {
        if (this.tempPlayer == null) {
            throw new NullPointerException("Fake player not set yet!");
        }
        return this.tempPlayer;
    }
    
    @Override
    public boolean isFake() {
        return true;
    }
    
    @Override
    public boolean isOP() {
        return false;
    }
    
    @Override
    public void markDirty() {
        this.team.universe.markDirty();
    }
}
