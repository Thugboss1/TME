// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.waila;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.Iterator;
import java.util.Optional;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.tileentity.TileEntity;
import appeng.api.parts.IPart;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import com.google.common.collect.Lists;
import appeng.integration.modules.waila.part.PartStackWailaDataProvider;
import appeng.integration.modules.waila.part.P2PStateWailaDataProvider;
import appeng.integration.modules.waila.part.PowerStateWailaDataProvider;
import appeng.integration.modules.waila.part.StorageMonitorWailaDataProvider;
import appeng.integration.modules.waila.part.ChannelWailaDataProvider;
import appeng.integration.modules.waila.part.Tracer;
import appeng.integration.modules.waila.part.PartAccessor;
import appeng.integration.modules.waila.part.IPartWailaDataProvider;
import java.util.List;
import mcp.mobius.waila.api.IWailaDataProvider;

public final class PartWailaDataProvider implements IWailaDataProvider
{
    private final List<IPartWailaDataProvider> providers;
    private final PartAccessor accessor;
    private final Tracer tracer;
    
    public PartWailaDataProvider() {
        this.accessor = new PartAccessor();
        this.tracer = new Tracer();
        final IPartWailaDataProvider channel = new ChannelWailaDataProvider();
        final IPartWailaDataProvider storageMonitor = new StorageMonitorWailaDataProvider();
        final IPartWailaDataProvider powerState = new PowerStateWailaDataProvider();
        final IPartWailaDataProvider p2pState = new P2PStateWailaDataProvider();
        final IPartWailaDataProvider partStack = new PartStackWailaDataProvider();
        this.providers = Lists.newArrayList((Object[])new IPartWailaDataProvider[] { channel, storageMonitor, powerState, partStack, p2pState });
    }
    
    public ItemStack getWailaStack(final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final TileEntity te = accessor.getTileEntity();
        final RayTraceResult mop = accessor.getMOP();
        final Optional<IPart> maybePart = this.accessor.getMaybePart(te, mop);
        if (maybePart.isPresent()) {
            final IPart part = maybePart.get();
            ItemStack wailaStack = ItemStack.field_190927_a;
            for (final IPartWailaDataProvider provider : this.providers) {
                wailaStack = provider.getWailaStack(part, config, wailaStack);
            }
            return wailaStack;
        }
        return ItemStack.field_190927_a;
    }
    
    public List<String> getWailaHead(final ItemStack itemStack, final List<String> currentToolTip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final TileEntity te = accessor.getTileEntity();
        final RayTraceResult mop = accessor.getMOP();
        final Optional<IPart> maybePart = this.accessor.getMaybePart(te, mop);
        if (maybePart.isPresent()) {
            final IPart part = maybePart.get();
            for (final IPartWailaDataProvider provider : this.providers) {
                provider.getWailaHead(part, currentToolTip, accessor, config);
            }
        }
        return currentToolTip;
    }
    
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currentToolTip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final TileEntity te = accessor.getTileEntity();
        final RayTraceResult mop = accessor.getMOP();
        final Optional<IPart> maybePart = this.accessor.getMaybePart(te, mop);
        if (maybePart.isPresent()) {
            final IPart part = maybePart.get();
            for (final IPartWailaDataProvider provider : this.providers) {
                provider.getWailaBody(part, currentToolTip, accessor, config);
            }
        }
        return currentToolTip;
    }
    
    public List<String> getWailaTail(final ItemStack itemStack, final List<String> currentToolTip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final TileEntity te = accessor.getTileEntity();
        final RayTraceResult mop = accessor.getMOP();
        final Optional<IPart> maybePart = this.accessor.getMaybePart(te, mop);
        if (maybePart.isPresent()) {
            final IPart part = maybePart.get();
            for (final IPartWailaDataProvider provider : this.providers) {
                provider.getWailaTail(part, currentToolTip, accessor, config);
            }
        }
        return currentToolTip;
    }
    
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        final RayTraceResult mop = this.tracer.retraceBlock(world, player, pos);
        if (mop != null) {
            final Optional<IPart> maybePart = this.accessor.getMaybePart(te, mop);
            if (maybePart.isPresent()) {
                final IPart part = maybePart.get();
                for (final IPartWailaDataProvider provider : this.providers) {
                    provider.getNBTData(player, part, te, tag, world, pos);
                }
            }
        }
        return tag;
    }
}
