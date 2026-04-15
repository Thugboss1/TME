// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.chunkloading;

import net.minecraftforge.common.MinecraftForge;
import net.minecraft.nbt.NBTBase;
import gnu.trove.procedure.TObjectLongProcedure;
import net.minecraft.nbt.NBTTagList;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.FMLCommonHandler;
import com.mojang.authlib.GameProfile;
import gnu.trove.map.hash.TObjectLongHashMap;
import com.rwtema.extrautils2.backend.save.SaveModule;

public class ChunkLoaderLoginTimes extends SaveModule
{
    private static final long MAX_WAIT_TIME = 604800000L;
    public static ChunkLoaderLoginTimes instance;
    static TObjectLongHashMap<GameProfile> loginTimes;
    boolean loaded;
    
    public ChunkLoaderLoginTimes() {
        super("ChunkLoaderData");
        this.loaded = false;
    }
    
    public boolean isValid(final GameProfile profile) {
        if (!this.loaded) {
            return true;
        }
        for (final EntityPlayerMP playerMP : FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_181057_v()) {
            if (playerMP.func_146103_bH().equals((Object)profile)) {
                ChunkLoaderLoginTimes.loginTimes.put((Object)profile, System.currentTimeMillis());
                return true;
            }
        }
        final long l = System.currentTimeMillis() - ChunkLoaderLoginTimes.loginTimes.get((Object)profile);
        return l < 604800000L;
    }
    
    @SubscribeEvent
    public void playerLogin(final PlayerEvent.PlayerLoggedInEvent event) {
        ChunkLoaderLoginTimes.loginTimes.put((Object)event.player.func_146103_bH(), System.currentTimeMillis());
        XUChunkLoaderManager.dirty = true;
        this.markDirty();
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        ChunkLoaderLoginTimes.loginTimes.clear();
        final NBTTagList loginTimes = nbt.func_150295_c("LoginTimes", 10);
        for (int i = 0; i < loginTimes.func_74745_c(); ++i) {
            final NBTTagCompound loginTime = loginTimes.func_150305_b(i);
            final GameProfile profile = NBTHelper.profileFromNBT(loginTime);
            if (profile != null) {
                ChunkLoaderLoginTimes.loginTimes.put((Object)profile, loginTime.func_74763_f("LoginTime"));
            }
        }
        this.loaded = true;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        final NBTTagList tagList = new NBTTagList();
        ChunkLoaderLoginTimes.loginTimes.forEachEntry((TObjectLongProcedure)new TObjectLongProcedure<GameProfile>() {
            public boolean execute(final GameProfile a, final long b) {
                final NBTTagCompound t = NBTHelper.proifleToNBT(a);
                t.func_74772_a("LoginTime", b);
                tagList.func_74742_a((NBTBase)t);
                return true;
            }
        });
        nbt.func_74782_a("LoginTimes", (NBTBase)tagList);
    }
    
    @Override
    public void reset() {
        ChunkLoaderLoginTimes.loginTimes.clear();
    }
    
    static {
        ChunkLoaderLoginTimes.loginTimes = (TObjectLongHashMap<GameProfile>)new TObjectLongHashMap();
        ChunkLoaderLoginTimes.instance = new ChunkLoaderLoginTimes();
        MinecraftForge.EVENT_BUS.register((Object)ChunkLoaderLoginTimes.instance);
    }
}
