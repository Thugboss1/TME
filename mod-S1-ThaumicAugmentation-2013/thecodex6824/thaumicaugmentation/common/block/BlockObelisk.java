// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import javax.annotation.Nullable;
import thecodex6824.thaumicaugmentation.common.tile.TileObeliskVisual;
import thecodex6824.thaumicaugmentation.common.tile.TileObelisk;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicate;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import thecodex6824.thaumicaugmentation.common.util.BitUtil;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import thecodex6824.thaumicaugmentation.api.block.property.IDirectionalBlock;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import thecodex6824.thaumicaugmentation.api.block.property.IObeliskPart;
import thecodex6824.thaumicaugmentation.api.block.property.IObeliskType;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockObelisk extends BlockTABase implements IObeliskType, IObeliskPart
{
    public BlockObelisk() {
        super(Material.field_151576_e);
        this.func_149711_c(-1.0f);
        this.func_149752_b(6000000.0f);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)ObeliskType.ELDRITCH).func_177226_a((IProperty)IObeliskPart.OBELISK_PART, (Comparable)ObeliskPart.MIDDLE));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)IObeliskType.OBELISK_TYPE, (IProperty)IObeliskPart.OBELISK_PART, (IProperty)IDirectionalBlock.DIRECTION });
    }
    
    public int func_176201_c(final IBlockState state) {
        int meta = ((ObeliskPart)state.func_177229_b((IProperty)IObeliskPart.OBELISK_PART)).getMeta();
        meta |= ((ObeliskType)state.func_177229_b((IProperty)IObeliskType.OBELISK_TYPE)).getMeta() << 2;
        return meta;
    }
    
    public IBlockState func_176203_a(final int meta) {
        final IBlockState state = this.func_176223_P().func_177226_a((IProperty)IObeliskPart.OBELISK_PART, (Comparable)ObeliskPart.fromMeta(BitUtil.getBits(meta, 0, 2)));
        return state.func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)ObeliskType.fromMeta(BitUtil.getBits(meta, 2, 4)));
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (state.func_177229_b((IProperty)IObeliskPart.OBELISK_PART) == ObeliskPart.CAP) {
            final IBlockState down = world.func_180495_p(pos.func_177977_b());
            if (down.func_177227_a().contains(IObeliskPart.OBELISK_PART) && down.func_177229_b((IProperty)IObeliskPart.OBELISK_PART) == ObeliskPart.INNER) {
                return state.func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)EnumFacing.UP);
            }
            return state.func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)EnumFacing.DOWN);
        }
        else {
            if (state.func_177229_b((IProperty)IObeliskPart.OBELISK_PART) != ObeliskPart.INNER) {
                return state;
            }
            final IBlockState down = world.func_180495_p(pos.func_177977_b());
            if (down.func_177227_a().contains(IObeliskPart.OBELISK_PART) && down.func_177229_b((IProperty)IObeliskPart.OBELISK_PART) == ObeliskPart.MIDDLE) {
                return state.func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)EnumFacing.DOWN);
            }
            return state.func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)EnumFacing.UP);
        }
    }
    
    public ItemStack func_185473_a(final World world, final BlockPos pos, final IBlockState state) {
        return new ItemStack(TAItems.OBELISK_PLACER, 1, ((ObeliskType)state.func_177229_b((IProperty)IObeliskType.OBELISK_TYPE)).getMeta());
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        final IBlockState d = world.func_180495_p(pos.func_177977_b());
        final IBlockState u = world.func_180495_p(pos.func_177984_a());
        final ObeliskPart down = (d.func_177230_c() == TABlocks.OBELISK) ? ((ObeliskPart)d.func_177229_b((IProperty)IObeliskPart.OBELISK_PART)) : null;
        final ObeliskPart up = (u.func_177230_c() == TABlocks.OBELISK) ? ((ObeliskPart)u.func_177229_b((IProperty)IObeliskPart.OBELISK_PART)) : null;
        final ObeliskPart check = (ObeliskPart)state.func_177229_b((IProperty)IObeliskPart.OBELISK_PART);
        if (check == ObeliskPart.CAP) {
            if (down != ObeliskPart.INNER && up != ObeliskPart.INNER) {
                world.func_175655_b(pos, false);
            }
        }
        else if (check == ObeliskPart.INNER) {
            if ((down != ObeliskPart.CAP || up != ObeliskPart.MIDDLE) && (down != ObeliskPart.MIDDLE || up != ObeliskPart.CAP)) {
                world.func_175655_b(pos, false);
            }
        }
        else if (down != ObeliskPart.INNER || up != ObeliskPart.INNER) {
            world.func_175655_b(pos, false);
        }
    }
    
    public int getLightOpacity(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return 0;
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return (state.func_177229_b((IProperty)IObeliskPart.OBELISK_PART) == ObeliskPart.CAP) ? 0 : 9;
    }
    
    public boolean func_176200_f(final IBlockAccess worldIn, final BlockPos pos) {
        return false;
    }
    
    public boolean isReplaceableOreGen(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Predicate<IBlockState> target) {
        return false;
    }
    
    public boolean canBeReplacedByLeaves(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        return false;
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 0;
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 0;
    }
    
    public EnumPushReaction func_149656_h(final IBlockState state) {
        return EnumPushReaction.IGNORE;
    }
    
    public boolean isFlammable(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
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
        return state.func_177229_b((IProperty)IObeliskPart.OBELISK_PART) != ObeliskPart.CAP;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        if (state.func_177229_b((IProperty)IObeliskPart.OBELISK_PART) == ObeliskPart.MIDDLE) {
            return new TileObelisk();
        }
        return new TileObeliskVisual();
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return (side.func_176740_k() != EnumFacing.Axis.Y || state.func_177229_b((IProperty)IObeliskPart.OBELISK_PART) == ObeliskPart.CAP) && super.func_176225_a(state, world, pos, side);
    }
}
