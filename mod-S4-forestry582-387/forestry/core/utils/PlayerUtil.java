// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import net.minecraft.nbt.NBTUtil;
import net.minecraft.util.StringUtils;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import java.util.UUID;

public abstract class PlayerUtil
{
    private static final UUID emptyUUID;
    
    public static boolean isSameGameProfile(final GameProfile player1, final GameProfile player2) {
        final UUID id1 = player1.getId();
        final UUID id2 = player2.getId();
        if (id1 != null && id2 != null && !id1.equals(PlayerUtil.emptyUUID) && !id2.equals(PlayerUtil.emptyUUID)) {
            return id1.equals(id2);
        }
        return player1.getName() != null && player1.getName().equals(player2.getName());
    }
    
    public static String getOwnerName(@Nullable final GameProfile profile) {
        if (profile == null) {
            return Translator.translateToLocal("for.gui.derelict");
        }
        return profile.getName();
    }
    
    @Nullable
    public static EntityPlayer getPlayer(final World world, @Nullable final GameProfile profile) {
        if (profile != null && profile.getName() != null) {
            EntityPlayer player = world.func_72924_a(profile.getName());
            if (player == null && world instanceof WorldServer) {
                player = (EntityPlayer)FakePlayerFactory.get((WorldServer)world, profile);
            }
            return player;
        }
        if (world instanceof WorldServer) {
            return (EntityPlayer)FakePlayerFactory.getMinecraft((WorldServer)world);
        }
        return null;
    }
    
    @Nullable
    public static EntityPlayer getFakePlayer(final World world, @Nullable final GameProfile profile) {
        if (profile == null || profile.getName() == null) {
            if (world instanceof WorldServer) {
                return (EntityPlayer)FakePlayerFactory.getMinecraft((WorldServer)world);
            }
            return null;
        }
        else {
            if (world instanceof WorldServer) {
                return (EntityPlayer)FakePlayerFactory.get((WorldServer)world, profile);
            }
            return null;
        }
    }
    
    public static void writeGameProfile(final NBTTagCompound tagCompound, final GameProfile profile) {
        if (!StringUtils.func_151246_b(profile.getName())) {
            tagCompound.func_74778_a("Name", profile.getName());
        }
        if (profile.getId() != null) {
            tagCompound.func_74778_a("Id", profile.getId().toString());
        }
    }
    
    @Nullable
    public static GameProfile readGameProfileFromNBT(final NBTTagCompound compound) {
        return NBTUtil.func_152459_a(compound);
    }
    
    static {
        emptyUUID = new UUID(0L, 0L);
    }
}
