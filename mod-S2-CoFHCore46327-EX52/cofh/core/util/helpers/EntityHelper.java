// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.network.play.server.SPacketEntityEffect;
import net.minecraft.potion.PotionEffect;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketRespawn;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.management.PlayerList;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.EntityLivingBase;

public class EntityHelper
{
    private EntityHelper() {
    }
    
    public static int getEntityFacingCardinal(final EntityLivingBase living) {
        final int quadrant = MathHelper.floor(living.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3;
        switch (quadrant) {
            case 0: {
                return 2;
            }
            case 1: {
                return 5;
            }
            case 2: {
                return 3;
            }
            default: {
                return 4;
            }
        }
    }
    
    public static EnumFacing getEntityFacingForgeDirection(final EntityLivingBase living) {
        return EnumFacing.field_82609_l[getEntityFacingCardinal(living)];
    }
    
    public static void transferEntityToDimension(final Entity entity, final int dimension, final PlayerList manager) {
        if (entity instanceof EntityPlayerMP) {
            transferPlayerToDimension((EntityPlayerMP)entity, dimension, manager);
            return;
        }
        final WorldServer worldserver = manager.func_72365_p().func_71218_a(entity.field_71093_bK);
        entity.field_71093_bK = dimension;
        final WorldServer worldserver2 = manager.func_72365_p().func_71218_a(entity.field_71093_bK);
        worldserver.func_72973_f(entity);
        if (entity.func_184207_aI()) {
            entity.func_184226_ay();
        }
        if (entity.func_184218_aH()) {
            entity.func_184210_p();
        }
        entity.field_70128_L = false;
        transferEntityToWorld(entity, worldserver, worldserver2);
    }
    
    public static void transferEntityToWorld(final Entity entity, final WorldServer oldWorld, final WorldServer newWorld) {
        final WorldProvider pOld = oldWorld.field_73011_w;
        final WorldProvider pNew = newWorld.field_73011_w;
        final double moveFactor = pOld.getMovementFactor() / pNew.getMovementFactor();
        double x = entity.field_70165_t * moveFactor;
        double z = entity.field_70161_v * moveFactor;
        oldWorld.field_72984_F.func_76320_a("placing");
        x = net.minecraft.util.math.MathHelper.func_151237_a(x, -2.9999872E7, 2.9999872E7);
        z = net.minecraft.util.math.MathHelper.func_151237_a(z, -2.9999872E7, 2.9999872E7);
        if (entity.func_70089_S()) {
            entity.func_70012_b(x, entity.field_70163_u, z, entity.field_70177_z, entity.field_70125_A);
            newWorld.func_72838_d(entity);
            newWorld.func_72866_a(entity, false);
        }
        oldWorld.field_72984_F.func_76319_b();
        entity.func_70029_a((World)newWorld);
    }
    
    public static void transferPlayerToDimension(final EntityPlayerMP player, final int dimension, final PlayerList manager) {
        final int oldDim = player.field_71093_bK;
        final WorldServer worldserver = manager.func_72365_p().func_71218_a(player.field_71093_bK);
        player.field_71093_bK = dimension;
        final WorldServer worldserver2 = manager.func_72365_p().func_71218_a(player.field_71093_bK);
        player.field_71135_a.func_147359_a((Packet)new SPacketRespawn(player.field_71093_bK, player.field_70170_p.func_175659_aa(), player.field_70170_p.func_72912_H().func_76067_t(), player.field_71134_c.func_73081_b()));
        worldserver.func_72973_f((Entity)player);
        if (player.func_184207_aI()) {
            player.func_184226_ay();
        }
        if (player.func_184218_aH()) {
            player.func_184210_p();
        }
        player.field_70128_L = false;
        transferEntityToWorld((Entity)player, worldserver, worldserver2);
        manager.func_72375_a(player, worldserver);
        player.field_71135_a.func_147364_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, player.field_70177_z, player.field_70125_A);
        player.field_71134_c.func_73080_a(worldserver2);
        manager.func_72354_b(player, worldserver2);
        manager.func_72385_f(player);
        for (final PotionEffect potioneffect : player.func_70651_bq()) {
            player.field_71135_a.func_147359_a((Packet)new SPacketEntityEffect(player.func_145782_y(), potioneffect));
        }
        FMLCommonHandler.instance().firePlayerChangedDimensionEvent((EntityPlayer)player, oldDim, dimension);
    }
    
    public static void transferEntityToDimension(final Entity entity, final double x, final double y, final double z, final int dimension, final PlayerList manager) {
        if (entity instanceof EntityPlayerMP) {
            transferPlayerToDimension((EntityPlayerMP)entity, dimension, manager);
            return;
        }
        final WorldServer worldserver = manager.func_72365_p().func_71218_a(entity.field_71093_bK);
        entity.field_71093_bK = dimension;
        final WorldServer worldserver2 = manager.func_72365_p().func_71218_a(entity.field_71093_bK);
        worldserver.func_72973_f(entity);
        if (entity.func_184207_aI()) {
            entity.func_184226_ay();
        }
        if (entity.func_184218_aH()) {
            entity.func_184210_p();
        }
        entity.field_70128_L = false;
        transferEntityToWorld(entity, x, y, z, worldserver, worldserver2);
    }
    
    public static void transferEntityToWorld(final Entity entity, double x, final double y, double z, final WorldServer oldWorld, final WorldServer newWorld) {
        oldWorld.field_72984_F.func_76320_a("placing");
        x = net.minecraft.util.math.MathHelper.func_151237_a(x, -2.9999872E7, 2.9999872E7);
        z = net.minecraft.util.math.MathHelper.func_151237_a(z, -2.9999872E7, 2.9999872E7);
        if (entity.func_70089_S()) {
            entity.func_70012_b(x, y, z, entity.field_70177_z, entity.field_70125_A);
            newWorld.func_72838_d(entity);
            newWorld.func_72866_a(entity, false);
        }
        oldWorld.field_72984_F.func_76319_b();
        entity.func_70029_a((World)newWorld);
    }
    
    public static void transferPlayerToDimension(final EntityPlayerMP player, final double x, final double y, final double z, final int dimension, final PlayerList manager) {
        final int oldDim = player.field_71093_bK;
        final WorldServer worldserver = manager.func_72365_p().func_71218_a(player.field_71093_bK);
        player.field_71093_bK = dimension;
        final WorldServer worldserver2 = manager.func_72365_p().func_71218_a(player.field_71093_bK);
        player.field_71135_a.func_147359_a((Packet)new SPacketRespawn(player.field_71093_bK, player.field_70170_p.func_175659_aa(), player.field_70170_p.func_72912_H().func_76067_t(), player.field_71134_c.func_73081_b()));
        worldserver.func_72973_f((Entity)player);
        if (player.func_184207_aI()) {
            player.func_184226_ay();
        }
        if (player.func_184218_aH()) {
            player.func_184210_p();
        }
        player.field_70128_L = false;
        transferEntityToWorld((Entity)player, worldserver, worldserver2);
        manager.func_72375_a(player, worldserver);
        player.field_71135_a.func_147364_a(x, y, z, player.field_70177_z, player.field_70125_A);
        player.field_71134_c.func_73080_a(worldserver2);
        manager.func_72354_b(player, worldserver2);
        manager.func_72385_f(player);
        for (final PotionEffect potioneffect : player.func_70651_bq()) {
            player.field_71135_a.func_147359_a((Packet)new SPacketEntityEffect(player.func_145782_y(), potioneffect));
        }
        FMLCommonHandler.instance().firePlayerChangedDimensionEvent((EntityPlayer)player, oldDim, dimension);
    }
}
