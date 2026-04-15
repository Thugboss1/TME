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

public interface IPartWailaDataProvider
{
    ItemStack getWailaStack(final IPart p0, final IWailaConfigHandler p1, final ItemStack p2);
    
    List<String> getWailaHead(final IPart p0, final List<String> p1, final IWailaDataAccessor p2, final IWailaConfigHandler p3);
    
    List<String> getWailaBody(final IPart p0, final List<String> p1, final IWailaDataAccessor p2, final IWailaConfigHandler p3);
    
    List<String> getWailaTail(final IPart p0, final List<String> p1, final IWailaDataAccessor p2, final IWailaConfigHandler p3);
    
    NBTTagCompound getNBTData(final EntityPlayerMP p0, final IPart p1, final TileEntity p2, final NBTTagCompound p3, final World p4, final BlockPos p5);
}
