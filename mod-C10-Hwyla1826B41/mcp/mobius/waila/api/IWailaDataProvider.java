// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IWailaDataProvider
{
    @Nonnull
    default ItemStack getWailaStack(final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return accessor.getStack();
    }
    
    @Nonnull
    default List<String> getWailaHead(final ItemStack itemStack, final List<String> tooltip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return tooltip;
    }
    
    @Nonnull
    default List<String> getWailaBody(final ItemStack itemStack, final List<String> tooltip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return tooltip;
    }
    
    @Nonnull
    default List<String> getWailaTail(final ItemStack itemStack, final List<String> tooltip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return tooltip;
    }
    
    @Nonnull
    default NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        return tag;
    }
}
