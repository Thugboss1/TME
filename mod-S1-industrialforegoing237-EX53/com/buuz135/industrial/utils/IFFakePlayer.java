// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils;

import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.item.ItemStack;
import net.minecraft.world.WorldServer;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraftforge.common.util.FakePlayer;

public class IFFakePlayer extends FakePlayer
{
    private static final UUID uuid;
    private static GameProfile PROFILE;
    
    public IFFakePlayer(final WorldServer worldIn) {
        super(worldIn, IFFakePlayer.PROFILE);
    }
    
    protected void func_184606_a_(final ItemStack stack) {
    }
    
    public void func_175141_a(final TileEntitySign signTile) {
    }
    
    static {
        uuid = UUID.fromString("ec5b5875-ebb5-4b47-833b-0de37ac9e6d7");
        IFFakePlayer.PROFILE = new GameProfile(IFFakePlayer.uuid, "[IF]");
    }
}
