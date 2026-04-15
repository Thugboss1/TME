// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util.helper;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import WayofTime.bloodmagic.altar.IBloodAltar;
import net.minecraft.potion.PotionEffect;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import WayofTime.bloodmagic.event.SacrificeKnifeUsedEvent;
import WayofTime.bloodmagic.ConfigHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;

public class PlayerSacrificeHelper
{
    public static float scalingOfSacrifice;
    public static int soulFrayDuration;
    public static Potion soulFrayId;
    
    public static double getPlayerIncense(final EntityPlayer player) {
        return IncenseHelper.getCurrentIncense(player);
    }
    
    public static void setPlayerIncense(final EntityPlayer player, final double amount) {
        IncenseHelper.setCurrentIncense(player, amount);
    }
    
    public static boolean incrementIncense(final EntityPlayer player, final double min, final double incenseAddition, final double increment) {
        double amount = getPlayerIncense(player);
        if (amount < min || amount >= incenseAddition) {
            return false;
        }
        amount += Math.min(increment, incenseAddition - amount);
        setPlayerIncense(player, amount);
        if (amount == incenseAddition) {
            IncenseHelper.setMaxIncense(player, incenseAddition);
        }
        return true;
    }
    
    public static boolean sacrificePlayerHealth(final EntityPlayer player) {
        if (player.func_70644_a(PlayerSacrificeHelper.soulFrayId)) {
            return false;
        }
        final double amount = getPlayerIncense(player);
        if (amount >= 0.0) {
            final float health = player.func_110143_aJ();
            final float maxHealth = player.func_110138_aP();
            if (health > maxHealth / 10.0) {
                final float sacrificedHealth = health - maxHealth / 10.0f;
                final int lpAdded = (int)(sacrificedHealth * ConfigHandler.values.sacrificialDaggerConversion * getModifier(amount));
                final IBloodAltar altar = getAltar(player.func_130014_f_(), player.func_180425_c());
                if (altar != null) {
                    final SacrificeKnifeUsedEvent evt = new SacrificeKnifeUsedEvent(player, true, true, (int)sacrificedHealth, lpAdded);
                    if (MinecraftForge.EVENT_BUS.post((Event)evt)) {
                        return false;
                    }
                    altar.sacrificialDaggerCall(evt.lpAdded, false);
                    altar.startCycle();
                    player.func_70606_j(maxHealth / 10.0f);
                    setPlayerIncense(player, 0.0);
                    player.func_70690_d(new PotionEffect(RegistrarBloodMagic.SOUL_FRAY, PlayerSacrificeHelper.soulFrayDuration));
                    return true;
                }
            }
        }
        return false;
    }
    
    public static double getModifier(final double amount) {
        return 1.0 + amount * PlayerSacrificeHelper.scalingOfSacrifice;
    }
    
    public static boolean findAndFillAltar(final World world, final EntityLivingBase sacrificingEntity, final int amount, final boolean isSacrifice) {
        final IBloodAltar altarEntity = getAltar(world, sacrificingEntity.func_180425_c());
        if (altarEntity == null) {
            return false;
        }
        altarEntity.sacrificialDaggerCall(amount, isSacrifice);
        altarEntity.startCycle();
        return true;
    }
    
    public static IBloodAltar getAltar(final World world, final BlockPos blockPos) {
        for (int x = -2; x <= 2; ++x) {
            for (int y = -2; y <= 1; ++y) {
                for (int z = -2; z <= 2; ++z) {
                    final TileEntity tileEntity = world.func_175625_s(blockPos.func_177982_a(x, y, z));
                    if (tileEntity instanceof IBloodAltar) {
                        return (IBloodAltar)tileEntity;
                    }
                }
            }
        }
        return null;
    }
    
    static {
        PlayerSacrificeHelper.scalingOfSacrifice = 1.0f;
        PlayerSacrificeHelper.soulFrayDuration = 400;
    }
}
