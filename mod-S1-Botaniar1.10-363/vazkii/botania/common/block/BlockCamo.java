// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.common.block.tile.TileCamo;
import net.minecraft.block.Block;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;

public abstract class BlockCamo extends BlockMod
{
    protected BlockCamo(final Material par2Material, final String name) {
        super(par2Material, name);
    }
    
    public static boolean isValidBlock(final IBlockState state) {
        return state.func_185914_p() || state.func_185901_i() == EnumBlockRenderType.MODEL;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntity tile = world.func_175625_s(pos);
        if (world.field_72995_K) {
            return true;
        }
        final ItemStack currentStack = player.func_184586_b(hand);
        if (!currentStack.func_190926_b() && Block.func_149634_a(currentStack.func_77973_b()) != null && tile instanceof TileCamo) {
            final TileCamo camo = (TileCamo)tile;
            final IBlockState changeState = Block.func_149634_a(currentStack.func_77973_b()).func_180642_a(world, pos, side, hitX, hitY, hitZ, currentStack.func_77952_i(), (EntityLivingBase)player);
            if (isValidBlock(changeState) && !(changeState.func_177230_c() instanceof BlockCamo) && changeState.func_185904_a() != Material.field_151579_a) {
                camo.camoState = changeState;
                world.func_184138_a(pos, state, state, 8);
                return true;
            }
        }
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
}
