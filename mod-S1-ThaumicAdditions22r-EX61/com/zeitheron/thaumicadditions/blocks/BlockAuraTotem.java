// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks;

import net.minecraft.util.IStringSerializable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.Block;

public class BlockAuraTotem extends Block
{
    public static final PropertyEnum<EnumTotemVariant> VARIANT;
    
    public BlockAuraTotem() {
        super(Material.field_151575_d);
        this.func_149663_c("aura_totem");
        this.func_149711_c(2.0f);
        this.setHarvestLevel("axe", 0);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        if (this.func_176201_c(state) % 2 == 1) {
            return new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 1.0, 0.875);
        }
        return super.func_185496_a(state, source, pos);
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        final IBlockState low = world.func_180495_p(pos.func_177977_b());
        final IBlockState high = world.func_180495_p(pos.func_177984_a());
        if (low.func_177230_c() == this) {
            return this.func_176203_a((this.func_176201_c(low) + 1) % 5);
        }
        if (high.func_177230_c() == this) {
            return this.func_176203_a((this.func_176201_c(high) == 0) ? 4 : ((this.func_176201_c(high) - 1) % 5));
        }
        return this.func_176203_a(0);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final IBlockState low = world.func_180495_p(pos.func_177977_b());
        final IBlockState high = world.func_180495_p(pos.func_177984_a());
        if (low.func_177230_c() == this) {
            int j = 0;
            IBlockState tmps;
            for (int k = 4, i = 0; i < 4 && (tmps = world.func_180495_p(pos.func_177979_c(1 + i))).func_177230_c() == this && this.func_176201_c(tmps) < k; k = this.func_176201_c(tmps), ++j, ++i) {}
            if (this.func_176201_c(state) != j) {
                world.func_180501_a(pos, this.func_176203_a(j), 3);
            }
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockAuraTotem.VARIANT });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumTotemVariant)state.func_177229_b((IProperty)BlockAuraTotem.VARIANT)).ordinal();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockAuraTotem.VARIANT, (Comparable)EnumTotemVariant.values()[meta % 5]);
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)EnumTotemVariant.class);
    }
    
    public enum EnumTotemVariant implements IStringSerializable
    {
        BASE, 
        BASE_TO_CENTER, 
        CENTER, 
        CENTER_TO_TOP, 
        TOP;
        
        public String func_176610_l() {
            return "v0" + this.ordinal();
        }
    }
}
