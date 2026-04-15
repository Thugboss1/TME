// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import net.minecraft.item.ItemBlock;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.tile.TileSoulForge;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.block.Block;

public class BlockSoulForge extends Block implements IVariantProvider, IBMBlock
{
    protected static final AxisAlignedBB AABB;
    
    public BlockSoulForge() {
        super(Material.field_151573_f);
        this.func_149663_c("bloodmagic.soulForge");
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.setHarvestLevel("pickaxe", 1);
        this.func_149647_a(BloodMagic.TAB_BM);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockSoulForge.AABB;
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
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (world.func_175625_s(pos) instanceof TileSoulForge) {
            player.openGui((Object)BloodMagic.instance, 1, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    public void func_180663_b(final World world, final BlockPos blockPos, final IBlockState blockState) {
        final TileSoulForge tileSoulForge = (TileSoulForge)world.func_175625_s(blockPos);
        if (tileSoulForge != null) {
            tileSoulForge.dropItems();
        }
        super.func_180663_b(world, blockPos, blockState);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileSoulForge();
    }
    
    public ItemBlock getItem() {
        return new ItemBlock((Block)this);
    }
    
    static {
        AABB = new AxisAlignedBB(0.05999999865889549, 0.0, 0.05999999865889549, 0.9399999976158142, 0.75, 0.9399999976158142);
    }
}
