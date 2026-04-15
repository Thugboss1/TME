// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.multipart;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import mekanism.common.MekanismBlocks;
import mekanism.common.block.BlockGlowPanel;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.EnumColor;
import mekanism.common.tile.TileEntityGlowPanel;
import net.minecraft.item.ItemStack;
import mcmultipart.api.container.IPartInfo;
import net.minecraft.block.properties.IProperty;
import mekanism.common.block.states.BlockStateFacing;
import net.minecraft.world.IBlockAccess;
import mcmultipart.api.slot.EnumFaceSlot;
import mcmultipart.api.slot.IPartSlot;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import mcmultipart.api.multipart.IMultipart;

public class MultipartGlowPanel implements IMultipart
{
    public IPartSlot getSlotForPlacement(final World world, final BlockPos pos, final IBlockState state, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final EntityLivingBase placer) {
        return (IPartSlot)EnumFaceSlot.values()[facing.ordinal()];
    }
    
    public IPartSlot getSlotFromWorld(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        return (IPartSlot)EnumFaceSlot.values()[((EnumFacing)state.func_177229_b((IProperty)BlockStateFacing.facingProperty)).ordinal()];
    }
    
    public void onPartPlacedBy(final IPartInfo part, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity tile = part.getTile().getTileEntity();
        if (tile instanceof TileEntityGlowPanel) {
            final EnumFacing facing = EnumFacing.field_82609_l[((EnumFaceSlot)part.getSlot()).ordinal()];
            final EnumColor col = EnumColor.DYES[stack.func_77952_i()];
            final TileEntityGlowPanel glowPanel = (TileEntityGlowPanel)tile;
            glowPanel.setOrientation(facing);
            glowPanel.setColour(col);
        }
    }
    
    public void onPartRemoved(final IPartInfo part, final IPartInfo otherPart) {
        final TileEntity tile = part.getTile().getTileEntity();
        if (tile instanceof TileEntityGlowPanel && !BlockGlowPanel.canStay((IBlockAccess)part.getPartWorld(), part.getPartPos())) {
            final BlockPos pos = part.getPartPos();
            final TileEntityGlowPanel glowPanel = (TileEntityGlowPanel)tile;
            final ItemStack stack = new ItemStack(MekanismBlocks.GlowPanel, 1, glowPanel.colour.getMetaValue());
            Block.func_180635_a(part.getActualWorld(), pos, stack);
            part.remove();
        }
    }
    
    public void onPartHarvested(final IPartInfo part, final EntityPlayer player) {
        final TileEntity tile = part.getTile().getTileEntity();
        if (tile instanceof TileEntityGlowPanel) {
            final IBlockState partState = part.getState();
            partState.func_177230_c().removedByPlayer(partState, part.getPartWorld(), part.getContainer().getPartPos(), player, true);
        }
        super.onPartHarvested(part, player);
    }
    
    public Block getBlock() {
        return MekanismBlocks.GlowPanel;
    }
}
