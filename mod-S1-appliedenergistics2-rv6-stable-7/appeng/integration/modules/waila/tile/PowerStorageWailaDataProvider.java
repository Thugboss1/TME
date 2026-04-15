// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.waila.tile;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import appeng.core.localization.WailaText;
import appeng.util.Platform;
import appeng.api.networking.energy.IAEPowerStorage;
import mcp.mobius.waila.api.ITaggedList;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
import net.minecraft.tileentity.TileEntity;
import it.unimi.dsi.fastutil.objects.Object2LongMap;
import appeng.integration.modules.waila.BaseWailaDataProvider;

public final class PowerStorageWailaDataProvider extends BaseWailaDataProvider
{
    private static final String ID_CURRENT_POWER = "currentPower";
    private final Object2LongMap<TileEntity> cache;
    
    public PowerStorageWailaDataProvider() {
        this.cache = (Object2LongMap<TileEntity>)new Object2LongOpenHashMap();
    }
    
    @Override
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currentToolTip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        ((ITaggedList)currentToolTip).removeEntries((Object)"RFEnergyStorage");
        final TileEntity te = accessor.getTileEntity();
        if (te instanceof IAEPowerStorage) {
            final IAEPowerStorage storage = (IAEPowerStorage)te;
            final double maxPower = storage.getAEMaxPower();
            if (maxPower > 0.0) {
                final NBTTagCompound tag = accessor.getNBTData();
                final long internalCurrentPower = this.getInternalCurrentPower(tag, te);
                if (internalCurrentPower >= 0L) {
                    final long internalMaxPower = (long)(100.0 * maxPower);
                    final String formatCurrentPower = Platform.formatPowerLong(internalCurrentPower, false);
                    final String formatMaxPower = Platform.formatPowerLong(internalMaxPower, false);
                    currentToolTip.add(WailaText.Contains.getLocal() + ": " + formatCurrentPower + " / " + formatMaxPower);
                }
            }
        }
        return currentToolTip;
    }
    
    @Override
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        if (te instanceof IAEPowerStorage) {
            final IAEPowerStorage storage = (IAEPowerStorage)te;
            if (storage.getAEMaxPower() > 0.0) {
                final long internalCurrentPower = (long)(100.0 * storage.getAECurrentPower());
                tag.func_74772_a("currentPower", internalCurrentPower);
            }
        }
        return tag;
    }
    
    private long getInternalCurrentPower(final NBTTagCompound tag, final TileEntity te) {
        long internalCurrentPower;
        if (tag.func_74764_b("currentPower")) {
            internalCurrentPower = tag.func_74763_f("currentPower");
            this.cache.put((Object)te, internalCurrentPower);
        }
        else if (this.cache.containsKey((Object)te)) {
            internalCurrentPower = (long)this.cache.get((Object)te);
        }
        else {
            internalCurrentPower = -1L;
        }
        return internalCurrentPower;
    }
}
