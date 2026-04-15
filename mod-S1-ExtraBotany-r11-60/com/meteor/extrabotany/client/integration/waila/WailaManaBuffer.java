// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.integration.waila;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import com.meteor.extrabotany.common.block.tile.TileManaBuffer;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import com.meteor.extrabotany.common.block.BlockManaBuffer;
import mcp.mobius.waila.api.IWailaRegistrar;
import mcp.mobius.waila.api.IWailaDataProvider;

public class WailaManaBuffer implements IWailaDataProvider
{
    public static void register(final IWailaRegistrar registrar) {
        registrar.registerBodyProvider((IWailaDataProvider)new WailaManaBuffer(), (Class)BlockManaBuffer.class);
    }
    
    public ItemStack getWailaStack(final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return null;
    }
    
    public List<String> getWailaHead(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return currenttip;
    }
    
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (accessor.getTileEntity() instanceof TileManaBuffer) {
            final TileManaBuffer pool = (TileManaBuffer)accessor.getTileEntity();
            currenttip.add("Mana:" + pool.getCurrentMana() + "/" + pool.getMaxMana());
            return currenttip;
        }
        return currenttip;
    }
    
    public List<String> getWailaTail(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return currenttip;
    }
    
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        return tag;
    }
}
