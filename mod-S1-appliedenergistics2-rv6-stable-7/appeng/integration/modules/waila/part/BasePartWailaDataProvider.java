// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.waila.part;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaConfigHandler;
import appeng.api.parts.IPart;

public abstract class BasePartWailaDataProvider implements IPartWailaDataProvider
{
    @Override
    public ItemStack getWailaStack(final IPart part, final IWailaConfigHandler config, final ItemStack partStack) {
        return ItemStack.field_190927_a;
    }
    
    @Override
    public List<String> getWailaHead(final IPart part, final List<String> currentToolTip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return currentToolTip;
    }
    
    @Override
    public List<String> getWailaBody(final IPart part, final List<String> currentToolTip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return currentToolTip;
    }
    
    @Override
    public List<String> getWailaTail(final IPart part, final List<String> currentToolTip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return currentToolTip;
    }
    
    @Override
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final IPart part, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        return tag;
    }
}
