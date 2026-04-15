// 
// Decompiled by Procyon v0.6.0
// 

package appeng.server;

import appeng.client.ActionKey;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import appeng.items.tools.ToolNetworkTool;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.api.parts.CableRenderMode;
import net.minecraft.util.math.RayTraceResult;
import java.util.Random;
import appeng.client.EffectType;
import java.util.Iterator;
import appeng.core.sync.network.NetworkHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import appeng.core.sync.AppEngPacket;
import net.minecraft.server.MinecraftServer;
import java.util.ArrayList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import appeng.util.Platform;
import java.util.List;
import appeng.block.AEBaseBlock;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.CommonHelper;

public class ServerHelper extends CommonHelper
{
    private EntityPlayer renderModeBased;
    
    @Override
    public void preinit() {
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public World getWorld() {
        throw new UnsupportedOperationException("This is a server...");
    }
    
    @Override
    public void bindTileEntitySpecialRenderer(final Class<? extends TileEntity> tile, final AEBaseBlock blk) {
        throw new UnsupportedOperationException("This is a server...");
    }
    
    @Override
    public List<EntityPlayer> getPlayers() {
        if (!Platform.isClient()) {
            final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
            if (server != null) {
                return server.func_184103_al().func_181057_v();
            }
        }
        return new ArrayList<EntityPlayer>();
    }
    
    @Override
    public void sendToAllNearExcept(final EntityPlayer p, final double x, final double y, final double z, final double dist, final World w, final AppEngPacket packet) {
        if (Platform.isClient()) {
            return;
        }
        for (final EntityPlayer o : this.getPlayers()) {
            final EntityPlayerMP entityplayermp = (EntityPlayerMP)o;
            if (entityplayermp != p && entityplayermp.field_70170_p == w) {
                final double dX = x - entityplayermp.field_70165_t;
                final double dY = y - entityplayermp.field_70163_u;
                final double dZ = z - entityplayermp.field_70161_v;
                if (dX * dX + dY * dY + dZ * dZ >= dist * dist) {
                    continue;
                }
                NetworkHandler.instance().sendTo(packet, entityplayermp);
            }
        }
    }
    
    @Override
    public void spawnEffect(final EffectType type, final World world, final double posX, final double posY, final double posZ, final Object o) {
    }
    
    @Override
    public boolean shouldAddParticles(final Random r) {
        return false;
    }
    
    @Override
    public RayTraceResult getRTR() {
        return null;
    }
    
    @Override
    public void postInit() {
    }
    
    @Override
    public CableRenderMode getRenderMode() {
        if (this.renderModeBased == null) {
            return CableRenderMode.STANDARD;
        }
        return this.renderModeForPlayer(this.renderModeBased);
    }
    
    @Override
    public void triggerUpdates() {
    }
    
    @Override
    public void updateRenderMode(final EntityPlayer player) {
        this.renderModeBased = player;
    }
    
    protected CableRenderMode renderModeForPlayer(final EntityPlayer player) {
        if (player != null) {
            for (int x = 0; x < InventoryPlayer.func_70451_h(); ++x) {
                final ItemStack is = player.field_71071_by.func_70301_a(x);
                if (!is.func_190926_b() && is.func_77973_b() instanceof ToolNetworkTool) {
                    final NBTTagCompound c = is.func_77978_p();
                    if (c != null && c.func_74767_n("hideFacades")) {
                        return CableRenderMode.CABLE_VIEW;
                    }
                }
            }
        }
        return CableRenderMode.STANDARD;
    }
    
    @Override
    public boolean isKeyPressed(final ActionKey key) {
        return false;
    }
    
    @Override
    public boolean isActionKey(final ActionKey key, final int pressedKeyCode) {
        return false;
    }
}
