// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.kits;

import appeng.parts.CableBusContainer;
import net.minecraft.tileentity.TileEntity;
import appeng.me.helpers.IGridProxyable;
import com.zuxelus.energycontrol.api.ItemStackHelper;
import com.zuxelus.energycontrol.init.ModItems;
import appeng.api.util.AEPartLocation;
import appeng.parts.reporting.PartStorageMonitor;
import appeng.tile.networking.TileCableBus;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ItemKitAppEng extends ItemKitBase
{
    public ItemKitAppEng() {
        super(10, "kit_app_eng");
    }
    
    @Override
    public ItemStack getSensorCard(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileCableBus) {
            final CableBusContainer cb = ((TileCableBus)te).getCableBus();
            if (cb != null && cb.getPart(AEPartLocation.fromFacing(side)) instanceof PartStorageMonitor) {
                final ItemStack newCard = new ItemStack(ModItems.itemCard, 1, 27);
                ItemStackHelper.setCoordinates(newCard, pos);
                return newCard;
            }
        }
        if (te instanceof IGridProxyable) {
            final ItemStack newCard2 = new ItemStack(ModItems.itemCard, 1, 22);
            ItemStackHelper.setCoordinates(newCard2, pos);
            return newCard2;
        }
        return ItemStack.field_190927_a;
    }
}
