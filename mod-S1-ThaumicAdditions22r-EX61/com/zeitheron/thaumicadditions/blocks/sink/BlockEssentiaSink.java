// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks.sink;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.Block;
import com.zeitheron.thaumicadditions.init.BlocksTAR;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.utils.WorldUtil;
import com.zeitheron.thaumicadditions.api.items.IAspectChargableItem;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import com.zeitheron.hammercore.internal.blocks.base.IBlockHorizontal;
import com.zeitheron.thaumicadditions.tiles.TileEssentiaSink;
import com.zeitheron.hammercore.internal.blocks.base.BlockDeviceHC;

public class BlockEssentiaSink extends BlockDeviceHC<TileEssentiaSink> implements IBlockHorizontal
{
    public BlockEssentiaSink() {
        super(Material.field_151576_e, (Class)TileEssentiaSink.class, "essentia_sink");
        this.func_149672_a(SoundType.field_185848_a);
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            final TileEssentiaSink sink = (TileEssentiaSink)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileEssentiaSink.class);
            if (sink != null) {
                final ItemStack held = playerIn.func_184586_b(hand);
                final ItemStack inv = sink.inventory.func_70301_a(0);
                if (inv.func_190926_b() && !held.func_190926_b() && held.func_77973_b() instanceof IAspectChargableItem) {
                    sink.inventory.func_70299_a(0, held.func_77979_a(1));
                    sink.sendChangesToNearby();
                }
                if (!inv.func_190926_b()) {
                    if (!playerIn.field_71071_by.func_70441_a(inv)) {
                        WorldUtil.spawnItemStack(worldIn, pos, inv);
                    }
                    sink.sendChangesToNearby();
                }
            }
        }
        return true;
    }
    
    public boolean func_176196_c(final World worldIn, final BlockPos pos) {
        if (worldIn.func_180495_p(pos.func_177984_a()).func_177230_c().func_176200_f((IBlockAccess)worldIn, pos.func_177984_a())) {
            return super.func_176196_c(worldIn, pos);
        }
        return worldIn.func_180495_p(pos.func_177977_b()).func_177230_c().func_176200_f((IBlockAccess)worldIn, pos.func_177977_b()) && super.func_176196_c(worldIn, pos);
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        if (worldIn.func_180495_p(pos.func_177984_a()).func_177230_c().func_176200_f((IBlockAccess)worldIn, pos.func_177984_a())) {
            worldIn.func_175656_a(pos.func_177984_a(), BlocksTAR.ESSENTIA_SINK_AUX.func_176223_P());
        }
        else if (worldIn.func_180495_p(pos.func_177977_b()).func_177230_c().func_176200_f((IBlockAccess)worldIn, pos.func_177977_b())) {
            worldIn.func_175656_a(pos, BlocksTAR.ESSENTIA_SINK_AUX.func_176223_P());
            worldIn.func_175656_a(pos.func_177977_b(), state);
        }
        else {
            worldIn.func_175655_b(pos, true);
        }
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos frompos) {
        if (worldIn.func_180495_p(pos.func_177984_a()).func_177230_c() != BlocksTAR.ESSENTIA_SINK_AUX) {
            final TileEssentiaSink sink = (TileEssentiaSink)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileEssentiaSink.class);
            sink.inventory.drop(worldIn, pos);
            sink.inventory.func_174888_l();
            worldIn.func_175655_b(pos, true);
        }
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
}
