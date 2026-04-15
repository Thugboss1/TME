// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.handler;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import codechicken.nei.PlayerSave;
import codechicken.nei.network.NEIServerPacketHandler;
import codechicken.nei.util.NEIServerUtils;
import codechicken.nei.NEIServerConfig;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import codechicken.nei.util.NEIClientUtils;
import codechicken.nei.NEIClientConfig;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import java.util.ArrayList;
import net.minecraft.entity.item.EntityItem;
import java.util.List;

public class MagnetModeHandler
{
    public static final MagnetModeHandler INSTANCE;
    private List<EntityItem> clientMagnetItems;
    public static final float DISTANCE_XZ = 16.0f;
    public static final float DISTANCE_Y = 8.0f;
    public static final double MAX_SPEED_XZ = 0.5;
    public static final double MAX_SPEED_Y = 0.5;
    public static final double SPEED_XZ = 0.05;
    public static final double SPEED_Y = 0.07;
    
    public MagnetModeHandler() {
        this.clientMagnetItems = new ArrayList<EntityItem>();
    }
    
    public void trackMagnetItem(final int entityID, final World world) {
        final Entity e = world.func_73045_a(entityID);
        if (e instanceof EntityItem) {
            this.clientMagnetItems.add((EntityItem)e);
        }
    }
    
    public void nukeClientMagnetTracker() {
        this.clientMagnetItems.clear();
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void clientTickEvent(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END || Minecraft.func_71410_x().field_71441_e == null) {
            return;
        }
        if (!NEIClientConfig.isMagnetModeEnabled()) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        final Iterator<EntityItem> iterator = this.clientMagnetItems.iterator();
        while (iterator.hasNext()) {
            final EntityItem item = iterator.next();
            if (item.func_174874_s()) {
                continue;
            }
            if (item.field_70128_L) {
                iterator.remove();
            }
            if (item.getEntityData().func_74767_n("PreventRemoteMovement")) {
                continue;
            }
            if (!NEIClientUtils.canItemFitInInventory(player, item.func_92059_d())) {
                continue;
            }
            double dx = player.field_70165_t - item.field_70165_t;
            double dy = player.field_70163_u + player.func_70047_e() - item.field_70163_u;
            double dz = player.field_70161_v - item.field_70161_v;
            final double absxz = Math.sqrt(dx * dx + dz * dz);
            final double absy = Math.abs(dy);
            if (absxz > 16.0) {
                continue;
            }
            if (absy > 8.0) {
                continue;
            }
            if (absxz > 1.0) {
                dx /= absxz;
                dz /= absxz;
            }
            if (absy > 1.0) {
                dy /= absy;
            }
            double vx = item.field_70159_w + 0.05 * dx;
            double vy = item.field_70181_x + 0.07 * dy;
            double vz = item.field_70179_y + 0.05 * dz;
            final double absvxz = Math.sqrt(vx * vx + vz * vz);
            final double absvy = Math.abs(vy);
            final double rationspeedxz = absvxz / 0.5;
            if (rationspeedxz > 1.0) {
                vx /= rationspeedxz;
                vz /= rationspeedxz;
            }
            final double rationspeedy = absvy / 0.5;
            if (rationspeedy > 1.0) {
                vy /= rationspeedy;
            }
            if (absvxz < 0.2 && absxz < 0.2) {
                item.func_70106_y();
            }
            item.func_70016_h(vx, vy, vz);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void tickEvent(final TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.START && event.player instanceof EntityPlayerMP) {
            final EntityPlayerMP player = (EntityPlayerMP)event.player;
            final PlayerSave save = NEIServerConfig.getSaveForPlayer(player.func_70005_c_());
            if (save == null) {
                return;
            }
            if (!save.isActionEnabled("magnet") || player.field_70128_L) {
                return;
            }
            final List<EntityItem> items = player.field_70170_p.func_72872_a((Class)EntityItem.class, player.func_174813_aQ().func_72314_b(16.0, 8.0, 16.0));
            for (final EntityItem item : items) {
                if (item.func_174874_s()) {
                    continue;
                }
                if (!NEIServerUtils.canItemFitInInventory((EntityPlayer)player, item.func_92059_d())) {
                    continue;
                }
                if (item.getEntityData().func_74767_n("PreventRemoteMovement")) {
                    continue;
                }
                if (save.magneticItems.add(item)) {
                    NEIServerPacketHandler.sendTrackedMagnetItem(player, item);
                }
                double dx = player.field_70165_t - item.field_70165_t;
                double dy = player.field_70163_u + player.func_70047_e() - item.field_70163_u;
                double dz = player.field_70161_v - item.field_70161_v;
                final double absxz = Math.sqrt(dx * dx + dz * dz);
                final double absy = Math.abs(dy);
                if (absxz > 16.0) {
                    continue;
                }
                if (absxz < 1.0) {
                    item.func_70100_b_((EntityPlayer)player);
                }
                if (absxz > 1.0) {
                    dx /= absxz;
                    dz /= absxz;
                }
                if (absy > 1.0) {
                    dy /= absy;
                }
                double vx = item.field_70159_w + 0.05 * dx;
                double vy = item.field_70181_x + 0.07 * dy;
                double vz = item.field_70179_y + 0.05 * dz;
                final double absvxz = Math.sqrt(vx * vx + vz * vz);
                final double absvy = Math.abs(vy);
                final double rationspeedxz = absvxz / 0.5;
                if (rationspeedxz > 1.0) {
                    vx /= rationspeedxz;
                    vz /= rationspeedxz;
                }
                final double rationspeedy = absvy / 0.5;
                if (absvy > 1.0) {
                    vy /= rationspeedy;
                }
                item.field_70159_w = vx;
                item.field_70181_x = vy;
                item.field_70179_y = vz;
            }
        }
    }
    
    static {
        INSTANCE = new MagnetModeHandler();
    }
}
