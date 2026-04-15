// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import java.util.Random;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.util.NonNullList;
import net.minecraft.block.state.BlockFaceShape;
import thecodex6824.thaumicaugmentation.common.tile.TileCrabVent;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.api.block.property.IDirectionalBlock;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockCrabVent extends BlockTABase implements IDirectionalBlock, IItemBlockProvider
{
    protected static final AxisAlignedBB DOWN_BOX;
    protected static final AxisAlignedBB EAST_BOX;
    protected static final AxisAlignedBB NORTH_BOX;
    protected static final AxisAlignedBB SOUTH_BOX;
    protected static final AxisAlignedBB UP_BOX;
    protected static final AxisAlignedBB WEST_BOX;
    
    public BlockCrabVent() {
        super(Material.field_151576_e);
        this.func_149711_c(7.0f);
        this.func_149752_b(20.0f);
        this.setHarvestLevel("pickaxe", 0);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)EnumFacing.UP));
    }
    
    @Override
    public ItemBlock createItemBlock() {
        return new ItemBlock(this) {
            @SideOnly(Side.CLIENT)
            public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
                if (!TAConfig.disableCreativeOnlyText.getValue()) {
                    tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.creative_only", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)).func_150254_d());
                }
            }
        };
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)IDirectionalBlock.DIRECTION });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)).func_176745_a();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)EnumFacing.func_82600_a(meta));
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)facing);
    }
    
    public boolean func_176198_a(final World world, final BlockPos pos, final EnumFacing side) {
        final BlockPos test = pos.func_177972_a(side.func_176734_d());
        return world.func_180495_p(test).isSideSolid((IBlockAccess)world, test, side);
    }
    
    public EnumPushReaction func_149656_h(final IBlockState state) {
        return EnumPushReaction.DESTROY;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        switch ((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)) {
            case DOWN: {
                return BlockCrabVent.DOWN_BOX;
            }
            case EAST: {
                return BlockCrabVent.EAST_BOX;
            }
            case NORTH: {
                return BlockCrabVent.NORTH_BOX;
            }
            case SOUTH: {
                return BlockCrabVent.SOUTH_BOX;
            }
            case WEST: {
                return BlockCrabVent.WEST_BOX;
            }
            default: {
                return BlockCrabVent.UP_BOX;
            }
        }
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return state.func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)));
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirror) {
        return state.func_185907_a(mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)));
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileCrabVent();
    }
    
    public boolean func_189539_a(final IBlockState state, final World world, final BlockPos pos, final int id, final int param) {
        if (!world.field_72995_K) {
            return true;
        }
        final TileEntity tile = world.func_175625_s(pos);
        return tile != null && tile.func_145842_c(id, param);
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return null;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149637_q(final IBlockState state) {
        return false;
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
    
    public boolean func_149751_l(final IBlockState state) {
        return true;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final Random rand = (world instanceof World) ? ((World)world).field_73012_v : BlockCrabVent.RANDOM;
        int chance = 100;
        if (fortune > 0) {
            chance /= fortune;
        }
        if (rand.nextInt(Math.max(chance, 1)) == 0) {
            drops.add((Object)new ItemStack(ItemsTC.curio, 1, 1));
        }
    }
    
    public int getExpDrop(final IBlockState state, final IBlockAccess world, final BlockPos pos, final int fortune) {
        final Random rand = (world instanceof World) ? ((World)world).field_73012_v : BlockCrabVent.RANDOM;
        return 15 + rand.nextInt(15) + rand.nextInt(15) + ((fortune > 0) ? rand.nextInt(fortune * 3) : 0);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final EnumFacing dir = ((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)).func_176734_d();
        if (!world.func_180495_p(pos.func_177972_a(dir)).isSideSolid((IBlockAccess)world, pos.func_177972_a(dir), dir.func_176734_d())) {
            world.func_175698_g(pos);
            this.func_176226_b(world, pos, state, 0);
        }
    }
    
    static {
        DOWN_BOX = new AxisAlignedBB(0.0, 0.75, 0.0, 1.0, 1.0, 1.0);
        EAST_BOX = new AxisAlignedBB(0.0, 0.0, 0.0, 0.25, 1.0, 1.0);
        NORTH_BOX = new AxisAlignedBB(0.0, 0.0, 0.75, 1.0, 1.0, 1.0);
        SOUTH_BOX = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.25);
        UP_BOX = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.25, 1.0);
        WEST_BOX = new AxisAlignedBB(0.75, 0.0, 0.0, 1.0, 1.0, 1.0);
    }
}
