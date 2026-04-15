// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.integration.waila;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EnumFacing;
import com.meteor.extrabotany.common.block.tile.TileManaLiquefaction;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import com.meteor.extrabotany.common.block.BlockManaLiquefaction;
import mcp.mobius.waila.api.IWailaRegistrar;
import mcp.mobius.waila.api.IWailaDataProvider;

public class WailaManaLiquefaction implements IWailaDataProvider
{
    public static void register(final IWailaRegistrar registrar) {
        registrar.registerBodyProvider((IWailaDataProvider)new WailaManaLiquefaction(), (Class)BlockManaLiquefaction.class);
    }
    
    public ItemStack getWailaStack(final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return null;
    }
    
    public List<String> getWailaHead(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return currenttip;
    }
    
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (accessor.getTileEntity() instanceof TileManaLiquefaction) {
            final TileManaLiquefaction pool = (TileManaLiquefaction)accessor.getTileEntity();
            int redstoneSignal = 0;
            for (final EnumFacing dir : EnumFacing.field_82609_l) {
                final int redstoneSide = pool.func_145831_w().func_175651_c(pool.func_174877_v().func_177972_a(dir), dir);
                redstoneSignal = Math.max(redstoneSignal, redstoneSide);
            }
            currenttip.add("Mana:" + pool.getCurrentMana() + "/1000000");
            currenttip.add("Fluided Mana:" + pool.energy + "/" + 16000);
            if (redstoneSignal == 0) {
                currenttip.add("Mode: Fluided Mana to Mana");
            }
            else {
                currenttip.add("Mode: Mana to Fluided Mana");
            }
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
