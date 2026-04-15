// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import com.google.common.collect.Lists;
import java.util.function.IntFunction;
import java.util.stream.IntStream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.List;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import com.mojang.authlib.GameProfile;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.UUID;
import net.minecraft.item.ItemStack;
import java.util.stream.Stream;
import net.minecraft.entity.player.EntityPlayer;
import java.util.function.Function;
import java.util.ArrayList;

public class PlayerHelper
{
    public static final ArrayList<Function<EntityPlayer, Stream<ItemStack>>> getPlayerInventories;
    private static final UUID temaID;
    
    public static boolean isPlayerReal(final EntityPlayer player) {
        return player != null && player.field_70170_p != null && !player.field_70170_p.field_72995_K && (player.getClass() == EntityPlayerMP.class || FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_181057_v().contains(player));
    }
    
    public static boolean isTema(final GameProfile gameProfile) {
        return isTema(gameProfile.getName(), gameProfile.getId());
    }
    
    private static boolean isTema(final String name, final UUID id) {
        return "RWTema".equals(name) && id.equals(PlayerHelper.temaID);
    }
    
    public static boolean isThisPlayerACheatyBastardOfCheatBastardness(final EntityPlayer player) {
        return isPlayerReal(player) && isTema(player.func_146103_bH());
    }
    
    public static void syncInventory(final EntityPlayerMP player) {
        player.field_71071_by.func_70296_d();
        player.field_71133_b.func_184103_al().func_72385_f(player);
    }
    
    public static RayTraceResult rayTrace(final EntityPlayer player) {
        if (player == null) {
            return null;
        }
        final float pitch = player.field_70125_A;
        final float yaw = player.field_70177_z;
        final double dx = player.field_70165_t;
        final double dy = player.field_70163_u + player.func_70047_e();
        final double dz = player.field_70161_v;
        final Vec3d vec3 = new Vec3d(dx, dy, dz);
        final float f2 = MathHelper.func_76134_b(-yaw * 0.017453292f - 3.1415927f);
        final float f3 = MathHelper.func_76126_a(-yaw * 0.017453292f - 3.1415927f);
        final float f4 = -MathHelper.func_76134_b(-pitch * 0.017453292f);
        final float f5 = MathHelper.func_76126_a(-pitch * 0.017453292f);
        final float f6 = f3 * f4;
        final float f7 = f2 * f4;
        double d3 = 5.0;
        if (player instanceof EntityPlayerMP) {
            d3 = ((EntityPlayerMP)player).field_71134_c.getBlockReachDistance();
        }
        final Vec3d vec4 = vec3.func_72441_c(f6 * d3, f5 * d3, f7 * d3);
        return player.field_70170_p.func_147447_a(vec3, vec4, false, false, true);
    }
    
    public static List<ItemStack> getAllPlayerItems(final EntityPlayer player) {
        return PlayerHelper.getPlayerInventories.stream().flatMap(t -> t.apply(player)).filter(Objects::nonNull).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
    }
    
    static {
        getPlayerInventories = Lists.newArrayList((Object[])new Function[] { player -> IntStream.range(0, player.field_71071_by.func_70302_i_()).mapToObj((IntFunction<?>)player.field_71071_by::func_70301_a) });
        temaID = UUID.fromString("72ddaa05-7bbe-4ae2-9892-2c8d90ea0ad8");
    }
}
