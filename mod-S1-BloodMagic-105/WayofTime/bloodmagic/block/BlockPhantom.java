// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import javax.annotation.Nullable;
import WayofTime.bloodmagic.tile.TilePhantomBlock;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.block.Block;

public class BlockPhantom extends Block implements IVariantProvider
{
    public BlockPhantom() {
        super(Material.field_151580_n);
        this.func_149663_c("bloodmagic.phantom");
        this.func_149647_a(BloodMagic.TAB_BM);
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176214_u(final IBlockState state) {
        return false;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return world.func_180495_p(pos.func_177972_a(side)) != state || (state.func_177230_c() != this && super.func_176225_a(state, world, pos, side));
    }
    
    public int func_149745_a(final Random par1Random) {
        return 0;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TilePhantomBlock(20);
    }
}
