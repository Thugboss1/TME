// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.multipart;

import mekanism.common.MekanismBlocks;
import net.minecraft.block.Block;
import mekanism.common.tier.BaseTier;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.tile.transmitter.TileEntitySidedPipe;
import mcmultipart.api.container.IPartInfo;
import net.minecraft.world.IBlockAccess;
import mcmultipart.api.slot.EnumCenterSlot;
import mcmultipart.api.slot.IPartSlot;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import mcmultipart.api.multipart.IMultipart;

public class MultipartTransmitter implements IMultipart
{
    public IPartSlot getSlotForPlacement(final World world, final BlockPos pos, final IBlockState state, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final EntityLivingBase placer) {
        return (IPartSlot)EnumCenterSlot.CENTER;
    }
    
    public IPartSlot getSlotFromWorld(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        return (IPartSlot)EnumCenterSlot.CENTER;
    }
    
    public void onAdded(final IPartInfo part) {
        final TileEntity tile = part.getTile().getTileEntity();
        if (tile instanceof TileEntitySidedPipe) {
            ((TileEntitySidedPipe)tile).onAdded();
        }
    }
    
    public void onPartAdded(final IPartInfo part, final IPartInfo otherPart) {
        final TileEntity tile = part.getTile().getTileEntity();
        if (tile instanceof TileEntitySidedPipe) {
            tile.func_145829_t();
            ((TileEntitySidedPipe)tile).notifyTileChange();
        }
    }
    
    public void onPartChanged(final IPartInfo part, final IPartInfo otherPart) {
        final TileEntity tile = part.getTile().getTileEntity();
        if (tile instanceof TileEntitySidedPipe) {
            ((TileEntitySidedPipe)tile).onPartChanged(otherPart.getPart());
        }
    }
    
    public void onPartHarvested(final IPartInfo part, final EntityPlayer player) {
        final TileEntity tile = part.getTile().getTileEntity();
        if (tile instanceof TileEntitySidedPipe) {
            final IBlockState partState = part.getState();
            partState.func_177230_c().removedByPlayer(partState, part.getPartWorld(), part.getContainer().getPartPos(), player, true);
        }
        super.onPartHarvested(part, player);
    }
    
    public void onPartPlacedBy(final IPartInfo part, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity tile = part.getTile().getTileEntity();
        if (tile instanceof TileEntitySidedPipe) {
            BaseTier baseTier = BaseTier.BASIC;
            if (stack.func_77942_o()) {
                baseTier = BaseTier.values()[stack.func_77978_p().func_74762_e("tier")];
            }
            ((TileEntitySidedPipe)tile).setBaseTier(baseTier);
        }
    }
    
    public Block getBlock() {
        return MekanismBlocks.Transmitter;
    }
}
