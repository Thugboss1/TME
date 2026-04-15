// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.devices;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileFluxDistiller;
import com.verdantartifice.thaumicwonders.common.blocks.base.BlockDeviceTW;

public class BlockFluxDistiller extends BlockDeviceTW<TileFluxDistiller>
{
    public static final PropertyInteger CHARGE;
    
    public BlockFluxDistiller() {
        super(Material.field_151573_f, TileFluxDistiller.class, "flux_distiller");
        this.func_149672_a(SoundType.field_185852_e);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockFluxDistiller.CHARGE, (Comparable)0));
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockFluxDistiller.CHARGE });
    }
    
    @Override
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockFluxDistiller.CHARGE, (Comparable)meta);
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockFluxDistiller.CHARGE);
    }
    
    public void func_180657_a(final World worldIn, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity te, final ItemStack stack) {
        final ItemStack drop = new ItemStack((Block)this);
        if (!drop.func_77942_o()) {
            drop.func_77982_d(new NBTTagCompound());
        }
        drop.func_77978_p().func_74768_a("charge", this.func_176201_c(state));
        func_180635_a(worldIn, pos, drop);
    }
    
    static {
        CHARGE = PropertyInteger.func_177719_a("charge", 0, 10);
    }
}
