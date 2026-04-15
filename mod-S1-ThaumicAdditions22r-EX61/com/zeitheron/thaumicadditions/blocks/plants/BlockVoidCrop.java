// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks.plants;

import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.entity.EntityLivingBase;
import thaumcraft.common.items.tools.ItemElementalHoe;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Random;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.properties.PropertyInteger;
import com.zeitheron.thaumicadditions.api.seals.ISealFertilizable;
import com.zeitheron.hammercore.api.INoItemBlock;
import net.minecraft.block.BlockCrops;

public class BlockVoidCrop extends BlockCrops implements INoItemBlock, ISealFertilizable
{
    public static final PropertyInteger AGE_4;
    public static final BlockVoidCrop CROP;
    
    private BlockVoidCrop() {
        this.func_149663_c("void_crop");
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        drops.add((Object)new ItemStack((Item)ItemsTAR.VOID_SEED));
        final Random rand = (world instanceof World) ? ((World)world).field_73012_v : BlockVoidCrop.RANDOM;
        if (this.func_185525_y(state)) {
            for (int count = 1 + rand.nextInt(2), i = 0; i < count; ++i) {
                drops.add((Object)new ItemStack(ItemsTC.voidSeed));
            }
            for (int i = 0; i < Math.min(4, 1 + fortune); ++i) {
                if (rand.nextInt(40) == 0) {
                    drops.add((Object)new ItemStack((Item)ItemsTAR.VOID_SEED));
                }
            }
        }
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack held = playerIn.func_184586_b(hand);
        if (held.func_190926_b() || !(held.func_77973_b() instanceof ItemElementalHoe)) {
            return false;
        }
        int i = this.func_185527_x(state) + 1 + worldIn.field_73012_v.nextInt(2);
        final int j = this.func_185526_g();
        if (i > j) {
            i = j;
            return true;
        }
        if (!worldIn.field_72995_K) {
            worldIn.func_180501_a(pos, this.func_185528_e(i), 2);
            worldIn.func_175669_a(2005, pos, 0);
            playerIn.func_184586_b(hand).func_77972_a(3, (EntityLivingBase)playerIn);
        }
        else {
            FXDispatcher.INSTANCE.drawBlockMistParticles(pos, 4259648);
        }
        return true;
    }
    
    public boolean fertilize(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        final int a = this.func_185527_x(state);
        final int na = Math.min(this.func_185526_g(), a + 1 + world.field_73012_v.nextInt(2));
        if (na != a) {
            world.func_180501_a(pos, this.func_185528_e(na), 2);
        }
        return na != a;
    }
    
    public boolean func_180670_a(final World worldIn, final Random rand, final BlockPos pos, final IBlockState state) {
        return false;
    }
    
    protected PropertyInteger func_185524_e() {
        return BlockVoidCrop.AGE_4;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)this.func_185524_e() });
    }
    
    public int func_185526_g() {
        return 3;
    }
    
    protected int func_185529_b(final World worldIn) {
        return 1;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Item)ItemsTAR.VOID_SEED);
    }
    
    public boolean func_180671_f(final World worldIn, final BlockPos pos, final IBlockState state) {
        return super.func_180671_f(worldIn, pos, state) && this.func_185514_i(worldIn.func_180495_p(pos.func_177977_b()));
    }
    
    static {
        AGE_4 = PropertyInteger.func_177719_a("age", 0, 3);
        CROP = new BlockVoidCrop();
    }
}
