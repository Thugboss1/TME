// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import forestry.core.gui.IGuiHandlerTile;
import forestry.core.gui.GuiHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import forestry.core.tiles.TileUtil;
import forestry.sorting.tiles.TileGeneticFilter;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import forestry.core.CreativeTabForestry;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyBool;
import forestry.api.core.IItemModelRegister;
import forestry.core.blocks.BlockForestry;

public class BlockGeneticFilter extends BlockForestry implements IItemModelRegister
{
    public static final PropertyBool NORTH;
    public static final PropertyBool EAST;
    public static final PropertyBool SOUTH;
    public static final PropertyBool WEST;
    public static final PropertyBool UP;
    public static final PropertyBool DOWN;
    private static final AxisAlignedBB BOX_CENTER;
    private static final AxisAlignedBB BOX_DOWN;
    private static final AxisAlignedBB BOX_UP;
    private static final AxisAlignedBB BOX_NORTH;
    private static final AxisAlignedBB BOX_SOUTH;
    private static final AxisAlignedBB BOX_WEST;
    private static final AxisAlignedBB BOX_EAST;
    private static final AxisAlignedBB[] BOX_FACES;
    
    public BlockGeneticFilter() {
        super(Material.field_151575_d);
        this.func_149647_a(CreativeTabForestry.tabForestry);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockGeneticFilter.NORTH, (Comparable)false).func_177226_a((IProperty)BlockGeneticFilter.EAST, (Comparable)false).func_177226_a((IProperty)BlockGeneticFilter.SOUTH, (Comparable)false).func_177226_a((IProperty)BlockGeneticFilter.WEST, (Comparable)false).func_177226_a((IProperty)BlockGeneticFilter.UP, (Comparable)false).func_177226_a((IProperty)BlockGeneticFilter.DOWN, (Comparable)false));
        this.func_149713_g(0);
        this.func_149711_c(0.25f);
        this.func_149752_b(3.0f);
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileGeneticFilter geneticFilter = TileUtil.getTile(worldIn, pos, TileGeneticFilter.class);
        if (geneticFilter == null) {
            return this.func_176223_P();
        }
        return state.func_177226_a((IProperty)BlockGeneticFilter.NORTH, (Comparable)geneticFilter.isConnected(EnumFacing.NORTH)).func_177226_a((IProperty)BlockGeneticFilter.EAST, (Comparable)geneticFilter.isConnected(EnumFacing.EAST)).func_177226_a((IProperty)BlockGeneticFilter.SOUTH, (Comparable)geneticFilter.isConnected(EnumFacing.SOUTH)).func_177226_a((IProperty)BlockGeneticFilter.WEST, (Comparable)geneticFilter.isConnected(EnumFacing.WEST)).func_177226_a((IProperty)BlockGeneticFilter.UP, (Comparable)geneticFilter.isConnected(EnumFacing.UP)).func_177226_a((IProperty)BlockGeneticFilter.DOWN, (Comparable)geneticFilter.isConnected(EnumFacing.DOWN));
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileGeneticFilter tile = TileUtil.getTile((IBlockAccess)worldIn, pos, TileGeneticFilter.class);
        if (tile != null && TileUtil.isUsableByPlayer(playerIn, tile)) {
            if (!worldIn.field_72995_K) {
                GuiHandler.openGui(playerIn, tile);
            }
            return true;
        }
        return false;
    }
    
    @Nullable
    public RayTraceResult func_180636_a(final IBlockState blockState, final World worldIn, final BlockPos pos, final Vec3d start, final Vec3d end) {
        RayTraceResult result = this.func_185503_a(pos, start, end, BlockGeneticFilter.BOX_CENTER);
        if (result != null) {
            result.subHit = 0;
            return result;
        }
        final TileGeneticFilter geneticFilter = TileUtil.getTile((IBlockAccess)worldIn, pos, TileGeneticFilter.class);
        if (geneticFilter != null) {
            for (final EnumFacing facing : EnumFacing.field_82609_l) {
                if (geneticFilter.isConnected(facing)) {
                    result = this.func_185503_a(pos, start, end, BlockGeneticFilter.BOX_FACES[facing.ordinal()]);
                    if (result != null) {
                        result.subHit = 1 + facing.ordinal();
                        return result;
                    }
                }
            }
        }
        return null;
    }
    
    public void func_185477_a(final IBlockState state, final World worldIn, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean isActualState) {
        func_185492_a(pos, entityBox, (List)collidingBoxes, BlockGeneticFilter.BOX_CENTER);
        final TileGeneticFilter geneticFilter = TileUtil.getTile((IBlockAccess)worldIn, pos, TileGeneticFilter.class);
        if (geneticFilter != null) {
            for (final EnumFacing facing : EnumFacing.field_82609_l) {
                if (geneticFilter.isConnected(facing)) {
                    func_185492_a(pos, entityBox, (List)collidingBoxes, BlockGeneticFilter.BOX_FACES[facing.ordinal()]);
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB func_180640_a(final IBlockState state, final World worldIn, final BlockPos pos) {
        final RayTraceResult trace = Minecraft.func_71410_x().field_71476_x;
        if (trace == null || trace.subHit < 0 || !pos.equals((Object)trace.func_178782_a())) {
            return BlockGeneticFilter.field_185505_j.func_186670_a(pos);
        }
        AxisAlignedBB aabb = BlockGeneticFilter.field_185505_j;
        final int sub = trace.subHit;
        if (sub == 0) {
            aabb = BlockGeneticFilter.BOX_CENTER;
        }
        else if (sub < 7) {
            aabb = BlockGeneticFilter.BOX_FACES[sub - 1];
        }
        return aabb.func_186670_a(pos);
    }
    
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockGeneticFilter.NORTH, (IProperty)BlockGeneticFilter.EAST, (IProperty)BlockGeneticFilter.SOUTH, (IProperty)BlockGeneticFilter.WEST, (IProperty)BlockGeneticFilter.UP, (IProperty)BlockGeneticFilter.DOWN });
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileGeneticFilter();
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    static {
        NORTH = PropertyBool.func_177716_a("north");
        EAST = PropertyBool.func_177716_a("east");
        SOUTH = PropertyBool.func_177716_a("south");
        WEST = PropertyBool.func_177716_a("west");
        UP = PropertyBool.func_177716_a("up");
        DOWN = PropertyBool.func_177716_a("down");
        BOX_CENTER = new AxisAlignedBB(0.3125, 0.3125, 0.3125, 0.6875, 0.6875, 0.6875);
        BOX_DOWN = new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 0.3125, 0.75);
        BOX_UP = new AxisAlignedBB(0.25, 0.6875, 0.25, 0.75, 1.0, 0.75);
        BOX_NORTH = new AxisAlignedBB(0.25, 0.25, 0.0, 0.75, 0.75, 0.3125);
        BOX_SOUTH = new AxisAlignedBB(0.25, 0.25, 0.6875, 0.75, 0.75, 1.0);
        BOX_WEST = new AxisAlignedBB(0.0, 0.25, 0.25, 0.3125, 0.75, 0.75);
        BOX_EAST = new AxisAlignedBB(0.6875, 0.25, 0.25, 1.0, 0.75, 0.75);
        BOX_FACES = new AxisAlignedBB[] { BlockGeneticFilter.BOX_DOWN, BlockGeneticFilter.BOX_UP, BlockGeneticFilter.BOX_NORTH, BlockGeneticFilter.BOX_SOUTH, BlockGeneticFilter.BOX_WEST, BlockGeneticFilter.BOX_EAST };
    }
}
