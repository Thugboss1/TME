// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import com.brandon3055.brandonscore.blocks.BlockMobSafe;

public class DraconiumBlock extends BlockMobSafe
{
    public static PropertyBool CHARGED;
    
    public DraconiumBlock() {
        super(Material.field_151573_f);
        this.setHarvestLevel("pickaxe", 3);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)DraconiumBlock.CHARGED, (Comparable)false));
        this.addName(0, "draconium_block");
        this.addName(1, "draconium_block_charged");
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        list.add((Object)new ItemStack((Block)this, 1, 0));
        list.add((Object)new ItemStack((Block)this, 1, 1));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)DraconiumBlock.CHARGED });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((boolean)state.func_177229_b((IProperty)DraconiumBlock.CHARGED)) ? 1 : 0;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)DraconiumBlock.CHARGED, (Comparable)(meta == 1));
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return super.func_176221_a(state, worldIn, pos);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        world.func_175656_a(pos, state.func_177226_a((IProperty)DraconiumBlock.CHARGED, (Comparable)(stack.func_77952_i() == 1)));
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this, 1, (int)(((boolean)world.func_180495_p(pos).func_177229_b((IProperty)DraconiumBlock.CHARGED)) ? 1 : 0));
    }
    
    public float getEnchantPowerBonus(final World world, final BlockPos pos) {
        if (world.func_180495_p(pos).func_177229_b((IProperty)DraconiumBlock.CHARGED)) {
            return 12.0f;
        }
        return 4.0f;
    }
    
    static {
        DraconiumBlock.CHARGED = PropertyBool.func_177716_a("charged");
    }
}
