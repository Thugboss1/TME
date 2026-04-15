// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.blocks.machines;

import net.minecraftforge.fml.common.network.internal.FMLNetworkHandler;
import net.foxmcloud.draconicadditions.DraconicAdditions;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileChaoticArmorGenerator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public class ChaoticArmorGenerator extends ArmorGenerator
{
    @Override
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileChaoticArmorGenerator();
    }
    
    @Override
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K) {
            FMLNetworkHandler.openGui(player, (Object)DraconicAdditions.instance, 0, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
}
