// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import javax.annotation.Nonnull;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import java.lang.ref.WeakReference;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.util.FakePlayer;

public class MekFakePlayer extends FakePlayer
{
    private static MekFakePlayer INSTANCE;
    
    public MekFakePlayer(final WorldServer world, final GameProfile name) {
        super(world, name);
    }
    
    public static WeakReference<EntityPlayer> getInstance(final WorldServer world) {
        if (MekFakePlayer.INSTANCE == null) {
            MekFakePlayer.INSTANCE = new MekFakePlayer(world, Mekanism.gameProfile);
        }
        MekFakePlayer.INSTANCE.field_70170_p = (World)world;
        return new WeakReference<EntityPlayer>((EntityPlayer)MekFakePlayer.INSTANCE);
    }
    
    public static WeakReference<EntityPlayer> getInstance(final WorldServer world, final double x, final double y, final double z) {
        if (MekFakePlayer.INSTANCE == null) {
            MekFakePlayer.INSTANCE = new MekFakePlayer(world, Mekanism.gameProfile);
        }
        MekFakePlayer.INSTANCE.field_70170_p = (World)world;
        MekFakePlayer.INSTANCE.field_70165_t = x;
        MekFakePlayer.INSTANCE.field_70163_u = y;
        MekFakePlayer.INSTANCE.field_70161_v = z;
        return new WeakReference<EntityPlayer>((EntityPlayer)MekFakePlayer.INSTANCE);
    }
    
    public static void releaseInstance(final World world) {
        if (MekFakePlayer.INSTANCE != null && MekFakePlayer.INSTANCE.field_70170_p == world) {
            MekFakePlayer.INSTANCE = null;
        }
    }
    
    public boolean func_70687_e(@Nonnull final PotionEffect effect) {
        return false;
    }
}
