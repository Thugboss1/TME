// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import net.minecraft.item.ItemBlock;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.tile.TileIncenseAltar;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.block.Block;

public class BlockIncenseAltar extends Block implements IVariantProvider, IBMBlock
{
    protected static final AxisAlignedBB AABB;
    
    public BlockIncenseAltar() {
        super(Material.field_151576_e);
        this.func_149663_c("bloodmagic.incenseAltar");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.setHarvestLevel("pickaxe", 0);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockIncenseAltar.AABB;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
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
    
    public void func_180663_b(final World world, final BlockPos blockPos, final IBlockState blockState) {
        final TileIncenseAltar TileIncenseAltar = (TileIncenseAltar)world.func_175625_s(blockPos);
        if (TileIncenseAltar != null) {
            TileIncenseAltar.dropItems();
        }
        super.func_180663_b(world, blockPos, blockState);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileIncenseAltar();
    }
    
    public ItemBlock getItem() {
        return new ItemBlock((Block)this);
    }
    
    static {
        AABB = new AxisAlignedBB(0.3125, 0.0, 0.3125, 0.75, 1.0, 0.6875);
    }
}
