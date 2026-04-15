// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.waila;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import com.google.common.collect.Lists;
import appeng.integration.modules.waila.tile.CraftingMonitorWailaDataProvider;
import appeng.integration.modules.waila.tile.PowerStateWailaDataProvider;
import appeng.integration.modules.waila.tile.PowerStorageWailaDataProvider;
import appeng.integration.modules.waila.tile.ChargerWailaDataProvider;
import java.util.List;
import mcp.mobius.waila.api.IWailaDataProvider;

public final class TileWailaDataProvider implements IWailaDataProvider
{
    private final List<IWailaDataProvider> providers;
    
    public TileWailaDataProvider() {
        final IWailaDataProvider charger = (IWailaDataProvider)new ChargerWailaDataProvider();
        final IWailaDataProvider energyCell = (IWailaDataProvider)new PowerStorageWailaDataProvider();
        final IWailaDataProvider craftingBlock = (IWailaDataProvider)new PowerStateWailaDataProvider();
        final IWailaDataProvider craftingMonitor = (IWailaDataProvider)new CraftingMonitorWailaDataProvider();
        this.providers = Lists.newArrayList((Object[])new IWailaDataProvider[] { charger, energyCell, craftingBlock, craftingMonitor });
    }
    
    public ItemStack getWailaStack(final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return ItemStack.field_190927_a;
    }
    
    public List<String> getWailaHead(final ItemStack itemStack, final List<String> currentToolTip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        for (final IWailaDataProvider provider : this.providers) {
            provider.getWailaHead(itemStack, (List)currentToolTip, accessor, config);
        }
        return currentToolTip;
    }
    
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currentToolTip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        for (final IWailaDataProvider provider : this.providers) {
            provider.getWailaBody(itemStack, (List)currentToolTip, accessor, config);
        }
        return currentToolTip;
    }
    
    public List<String> getWailaTail(final ItemStack itemStack, final List<String> currentToolTip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        for (final IWailaDataProvider provider : this.providers) {
            provider.getWailaTail(itemStack, (List)currentToolTip, accessor, config);
        }
        return currentToolTip;
    }
    
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        for (final IWailaDataProvider provider : this.providers) {
            provider.getNBTData(player, te, tag, world, pos);
        }
        return tag;
    }
}
