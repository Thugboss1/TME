// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import java.util.UUID;
import com.mojang.authlib.GameProfile;
import net.minecraft.nbt.NBTTagCompound;
import org.apache.commons.lang3.ObjectUtils;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.Random;

public class Freq
{
    private static final String XU_TAG = "XU2";
    private static final String XU_FREQ_TAG = "Frequency";
    public static Freq INSTANCE;
    private static Random rand;
    
    public static int getBasePlayerFreq(final EntityPlayerMP player) {
        final NBTTagCompound entityData = NBTHelper.getPersistentTag((EntityPlayer)player);
        final NBTTagCompound xu2Tag = NBTHelper.getOrInitTagCompound(entityData, "XU2");
        int i = xu2Tag.func_74762_e("Frequency");
        PowerSettings.instance.markDirty();
        final GameProfile gameProfile = player.func_146103_bH();
        if (i != 0) {
            PowerManager.instance.frequncies.putIfAbsent(i, (Object)gameProfile);
            return i;
        }
        synchronized (PowerManager.MUTEX) {
            final UUID uuid = EntityPlayer.func_146094_a(gameProfile);
            Freq.rand.setSeed(uuid.getLeastSignificantBits() ^ uuid.getMostSignificantBits() ^ (long)ObjectUtils.hashCode((Object)gameProfile.getName()));
            do {
                i = Freq.rand.nextInt();
            } while (i == 0 || PowerManager.instance.frequncies.containsKey(i));
            xu2Tag.func_74768_a("Frequency", i);
            PowerManager.instance.frequncies.put(i, (Object)gameProfile);
            PowerManager.instance.reassignValues();
        }
        return i;
    }
    
    @SubscribeEvent
    public void load(final PlayerEvent.LoadFromFile event) {
        getBasePlayerFreq((EntityPlayerMP)event.getEntityPlayer());
    }
    
    static {
        Freq.rand = new Random();
        Freq.INSTANCE = new Freq();
    }
}
