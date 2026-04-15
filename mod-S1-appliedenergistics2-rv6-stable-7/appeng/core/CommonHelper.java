// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core;

import javax.annotation.Nonnull;
import appeng.client.ActionKey;
import appeng.api.parts.CableRenderMode;
import net.minecraft.util.math.RayTraceResult;
import java.util.Random;
import appeng.client.EffectType;
import appeng.core.sync.AppEngPacket;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import appeng.block.AEBaseBlock;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public abstract class CommonHelper
{
    public abstract void preinit();
    
    public abstract void init();
    
    public abstract World getWorld();
    
    public abstract void bindTileEntitySpecialRenderer(final Class<? extends TileEntity> p0, final AEBaseBlock p1);
    
    public abstract List<EntityPlayer> getPlayers();
    
    public abstract void sendToAllNearExcept(final EntityPlayer p0, final double p1, final double p2, final double p3, final double p4, final World p5, final AppEngPacket p6);
    
    public abstract void spawnEffect(final EffectType p0, final World p1, final double p2, final double p3, final double p4, final Object p5);
    
    public abstract boolean shouldAddParticles(final Random p0);
    
    public abstract RayTraceResult getRTR();
    
    public abstract void postInit();
    
    public abstract CableRenderMode getRenderMode();
    
    public abstract void triggerUpdates();
    
    public abstract void updateRenderMode(final EntityPlayer p0);
    
    public abstract boolean isKeyPressed(@Nonnull final ActionKey p0);
    
    public abstract boolean isActionKey(@Nonnull final ActionKey p0, final int p1);
}
