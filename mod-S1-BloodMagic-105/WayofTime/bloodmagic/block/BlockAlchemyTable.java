// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import WayofTime.bloodmagic.item.block.ItemBlockAlchemyTable;
import net.minecraft.item.ItemBlock;
import javax.annotation.Nullable;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.properties.IProperty;
import WayofTime.bloodmagic.tile.TileAlchemyTable;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.Block;

public class BlockAlchemyTable extends Block implements IBMBlock
{
    public static final PropertyBool INVISIBLE;
    public static final PropertyEnum<EnumFacing> DIRECTION;
    private static final AxisAlignedBB BODY;
    
    public BlockAlchemyTable() {
        super(Material.field_151576_e);
        this.func_149663_c("bloodmagic.alchemyTable");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.setHarvestLevel("pickaxe", 0);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockAlchemyTable.BODY;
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
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT_MIPPED || layer == BlockRenderLayer.TRANSLUCENT;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P();
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileAlchemyTable) {
            return state.func_177226_a((IProperty)BlockAlchemyTable.INVISIBLE, (Comparable)((TileAlchemyTable)tile).isInvisible()).func_177226_a((IProperty)BlockAlchemyTable.DIRECTION, (Comparable)((TileAlchemyTable)tile).getDirection());
        }
        return state.func_177226_a((IProperty)BlockAlchemyTable.INVISIBLE, (Comparable)false);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockAlchemyTable.DIRECTION, (IProperty)BlockAlchemyTable.INVISIBLE });
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        BlockPos position = pos;
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileAlchemyTable && ((TileAlchemyTable)tile).isSlave()) {
            position = ((TileAlchemyTable)tile).getConnectedPos();
            tile = world.func_175625_s(position);
            if (!(tile instanceof TileAlchemyTable)) {
                return false;
            }
        }
        player.openGui((Object)BloodMagic.instance, 4, world, position.func_177958_n(), position.func_177956_o(), position.func_177952_p());
        return true;
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState blockState) {
        final TileAlchemyTable tile = (TileAlchemyTable)world.func_175625_s(pos);
        if (tile != null && !tile.isSlave()) {
            tile.dropItems();
        }
        super.func_180663_b(world, pos, blockState);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileAlchemyTable();
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TileAlchemyTable tile = (TileAlchemyTable)world.func_175625_s(pos);
        if (tile != null) {
            final BlockPos connectedPos = tile.getConnectedPos();
            final TileEntity connectedTile = world.func_175625_s(connectedPos);
            if (!(connectedTile instanceof TileAlchemyTable) || !((TileAlchemyTable)connectedTile).getConnectedPos().equals((Object)pos)) {
                this.func_180663_b(world, pos, state);
                world.func_175698_g(pos);
            }
        }
    }
    
    public ItemBlock getItem() {
        return new ItemBlockAlchemyTable(this);
    }
    
    static {
        INVISIBLE = PropertyBool.func_177716_a("invisible");
        DIRECTION = PropertyEnum.func_177709_a("direction", (Class)EnumFacing.class);
        BODY = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.8125, 1.0);
    }
}
