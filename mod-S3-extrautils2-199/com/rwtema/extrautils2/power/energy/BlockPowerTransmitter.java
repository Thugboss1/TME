// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power.energy;

import net.minecraft.block.state.BlockStateContainer;
import com.rwtema.extrautils2.utils.Lang;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockPowerTransmitter extends XUBlockStatic
{
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return new XUBlockStateCreator.Builder(this).addWorldProperties((IProperty)XUBlockStateCreator.ROTATION_ALL).build();
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final BoxModel model = new BoxModel();
        model.addBoxI(4, 0, 4, 12, 2, 12);
        model.addBoxI(2, 0, 7, 14, 1, 9);
        model.addBoxI(7, 0, 2, 9, 1, 14);
        model.setTextures("transfernodes/transmitter_side", 0, "transfernodes/transmitter_bottom", "transfernodes/transmitter_top");
        model.rotateToSide((EnumFacing)state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL));
        return model;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TilePowerTransmitter();
    }
    
    @Nonnull
    @Override
    public IBlockState xuOnBlockPlacedBase(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.xuBlockState.getStateFromDropMeta(meta).func_177226_a((IProperty)XUBlockStateCreator.ROTATION_ALL, (Comparable)facing.func_176734_d());
    }
    
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        tooltip.add(Lang.translateArgs("Transmits RF energy from batteries to nearby blocks", new Object[0]));
        tooltip.add(Lang.translateArgs("Max Transfer: %s RF/T", 80));
        tooltip.add(Lang.translateArgs("Range: %s blocks", 4));
        tooltip.add(Lang.translateArgs("Requires: %s GP", 4));
    }
}
