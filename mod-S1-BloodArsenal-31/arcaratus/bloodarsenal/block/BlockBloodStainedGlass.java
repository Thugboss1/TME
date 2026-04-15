// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.block;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.BlockRenderLayer;
import java.util.Random;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import arcaratus.bloodarsenal.BloodArsenal;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.block.BlockBreakable;

public class BlockBloodStainedGlass extends BlockBreakable implements IVariantProvider, IBABlock
{
    public BlockBloodStainedGlass(final String name) {
        super(Material.field_151592_s, false);
        this.func_149663_c("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_149647_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.func_149711_c(1.0f);
        this.func_149752_b(3.0f);
        this.func_149672_a(SoundType.field_185853_f);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        final IBlockState iblockstate = blockAccess.func_180495_p(pos.func_177972_a(side));
        final Block block = iblockstate.func_177230_c();
        return blockState != iblockstate || (block != this && block != this && super.func_176225_a(blockState, blockAccess, pos, side));
    }
    
    public int func_149745_a(final Random random) {
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean canSilkHarvest(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        return true;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
}
