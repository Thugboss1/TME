// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraftforge.event.entity.player.PlayerEvent;
import java.util.Iterator;
import com.rwtema.extrautils2.utils.helpers.WorldHelper;
import net.minecraft.init.Blocks;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.RayTraceResult;
import com.rwtema.extrautils2.utils.helpers.PlayerHelper;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.MathHelper;
import java.util.List;
import com.rwtema.extrautils2.utils.PositionPool;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.init.Items;
import net.minecraft.item.Item;

public class ItemDestructionWand extends ItemSelectionWand
{
    Item[] harvestDelegates;
    Item[] speedDelegates;
    
    public ItemDestructionWand(final String texture, final String name, final float[] col, final int range) {
        super(texture, name, col, range);
        this.harvestDelegates = new Item[] { Items.field_151051_r, Items.field_151050_s, Items.field_151050_s };
        this.speedDelegates = new Item[] { Items.field_151037_a, Items.field_151035_b, Items.field_151035_b };
    }
    
    @Override
    protected boolean initialCheck(final World world, final BlockPos pos, final EnumFacing side, final ItemStack pickBlock1, final IBlockState state) {
        return !this.func_150897_b(state);
    }
    
    @Override
    protected int getNumBlocks(final EntityPlayer player, final int maxBlocks, final ItemStack pickBlock1, final boolean grassBlock) {
        return this.range;
    }
    
    @Override
    protected boolean checkAndAddBlocks(final EntityPlayer player, final World world, final EnumFacing side, final ItemStack pickBlock1, final Block block, final IBlockState mainState, final PositionPool pool, final BlockPos p, final List<BlockPos> blocks) {
        if (!player.func_184823_b(mainState)) {
            return false;
        }
        final BlockPos p2 = p.func_177972_a(side);
        if (!player.field_71075_bZ.field_75100_b && p.func_177958_n() == MathHelper.func_76128_c(player.field_70165_t) && p.func_177956_o() == MathHelper.func_76128_c(player.field_70163_u - 0.20000000298023224) && p.func_177952_p() == MathHelper.func_76128_c(player.field_70161_v)) {
            return false;
        }
        final IBlockState blockState1 = world.func_180495_p(p2);
        final Block block2 = blockState1.func_177230_c();
        if (block2.isNormalCube(blockState1, (IBlockAccess)world, p2)) {
            return false;
        }
        AxisAlignedBB collisionBoundingBox = blockState1.func_185890_d((IBlockAccess)world, p2);
        if (collisionBoundingBox != null) {
            collisionBoundingBox = collisionBoundingBox.func_72317_d((double)(-p2.func_177958_n()), (double)(-p2.func_177956_o()), (double)(-p2.func_177952_p()));
            switch (side) {
                case UP: {
                    if (collisionBoundingBox.field_72338_b <= 0.0) {
                        return false;
                    }
                }
                case DOWN: {
                    if (collisionBoundingBox.field_72337_e >= 1.0) {
                        return false;
                    }
                }
                case SOUTH: {
                    if (collisionBoundingBox.field_72339_c <= 0.0) {
                        return false;
                    }
                    break;
                }
                case NORTH: {
                    if (collisionBoundingBox.field_72334_f >= 1.0) {
                        return false;
                    }
                    break;
                }
                case EAST: {
                    if (collisionBoundingBox.field_72340_a <= 0.0) {
                        return false;
                    }
                    break;
                }
                case WEST: {
                    if (collisionBoundingBox.field_72336_d >= 1.0) {
                        return false;
                    }
                    break;
                }
            }
        }
        blocks.add(p);
        return true;
    }
    
    public boolean onBlockStartBreak(final ItemStack itemstack, final BlockPos pos, final EntityPlayer player) {
        final World world = player.field_70170_p;
        if (world.func_175623_d(pos)) {
            return false;
        }
        if (world.field_72995_K) {
            return false;
        }
        final RayTraceResult mop = PlayerHelper.rayTrace(player);
        if (mop == null || mop.field_72313_a != RayTraceResult.Type.BLOCK || !mop.func_178782_a().equals((Object)pos)) {
            return false;
        }
        final IBlockState blockState = world.func_180495_p(pos);
        final Block block = blockState.func_177230_c();
        final ItemStack pickBlock = this.getStack(world, pos);
        final List<BlockPos> potentialBlocks = this.getPotentialBlocks(player, world, pos, mop.field_178784_b, this.range, pickBlock, blockState, block);
        if (potentialBlocks.isEmpty()) {
            return false;
        }
        final boolean doDrops = !player.field_71075_bZ.field_75098_d;
        for (final BlockPos potentialBlock : potentialBlocks) {
            final IBlockState iblockstate = world.func_180495_p(potentialBlock);
            final Block block2 = iblockstate.func_177230_c();
            if (iblockstate.func_185904_a() != Material.field_151579_a) {
                if (doDrops) {
                    block2.func_176226_b(world, potentialBlock, iblockstate, 0);
                }
                world.func_180501_a(potentialBlock, Blocks.field_150350_a.func_176223_P(), 3);
                WorldHelper.markBlockForUpdate(world, potentialBlock);
            }
        }
        return true;
    }
    
    public boolean func_150897_b(final IBlockState state) {
        if (state.func_185904_a().func_76229_l()) {
            return true;
        }
        for (final Item item : this.harvestDelegates) {
            if (item.func_150897_b(state)) {
                return true;
            }
        }
        return super.func_150897_b(state);
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        float t = super.func_150893_a(stack, state);
        for (final Item item : this.speedDelegates) {
            t = Math.max(t, item.func_150893_a(stack, state));
        }
        return t;
    }
    
    @SubscribeEvent
    public void adjustDigSpeed(final PlayerEvent.BreakSpeed event) {
        final EntityPlayer player = event.getEntityPlayer();
        if (StackHelper.isNull(player.func_184614_ca()) || player.func_184614_ca().func_77973_b() != this) {
            return;
        }
        final BlockPos pos = event.getPos();
        final World world = player.field_70170_p;
        if (world.func_175623_d(pos)) {
            return;
        }
        final RayTraceResult mop = PlayerHelper.rayTrace(player);
        if (mop == null || mop.field_72313_a != RayTraceResult.Type.BLOCK || !mop.func_178782_a().equals((Object)pos)) {
            event.setCanceled(true);
            return;
        }
        final IBlockState blockState = world.func_180495_p(pos);
        final Block block = blockState.func_177230_c();
        final ItemStack pickBlock = this.getStack(world, pos);
        final List<BlockPos> potentialBlocks = this.getPotentialBlocks(player, world, pos, mop.field_178784_b, this.range, pickBlock, blockState, block);
        if (potentialBlocks.isEmpty()) {
            event.setCanceled(true);
            return;
        }
        event.setNewSpeed(event.getNewSpeed() / potentialBlocks.size());
    }
}
