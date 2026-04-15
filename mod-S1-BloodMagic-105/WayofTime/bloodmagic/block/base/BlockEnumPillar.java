// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block.base;

import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.Rotation;
import com.google.common.collect.UnmodifiableIterator;
import org.apache.commons.lang3.ArrayUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.material.Material;
import net.minecraft.util.IStringSerializable;

public class BlockEnumPillar<E extends Enum<E> & IStringSerializable> extends BlockEnum<E>
{
    public BlockEnumPillar(final Material material, final Class<E> enumClass, final String propName) {
        super(material, enumClass, propName);
    }
    
    public BlockEnumPillar(final Material material, final Class<E> enumClass) {
        this(material, enumClass, "type");
    }
    
    @Override
    protected BlockStateContainer createStateContainer() {
        return new BlockStateContainer.Builder((Block)this).add(new IProperty[] { (IProperty)this.getProperty(), (IProperty)BlockRotatedPillar.field_176298_M }).build();
    }
    
    @Override
    public IBlockState func_176203_a(final int meta) {
        IBlockState state = this.func_176194_O().func_177621_b().func_177226_a((IProperty)this.getProperty(), (Comparable)this.getTypes()[meta % 5]);
        switch (meta / 5) {
            case 0: {
                state = state.func_177226_a((IProperty)BlockRotatedPillar.field_176298_M, (Comparable)EnumFacing.Axis.Y);
                break;
            }
            case 1: {
                state = state.func_177226_a((IProperty)BlockRotatedPillar.field_176298_M, (Comparable)EnumFacing.Axis.X);
                break;
            }
            case 2: {
                state = state.func_177226_a((IProperty)BlockRotatedPillar.field_176298_M, (Comparable)EnumFacing.Axis.Z);
                break;
            }
            default: {
                state.func_177226_a((IProperty)BlockRotatedPillar.field_176298_M, (Comparable)EnumFacing.Axis.Y);
                break;
            }
        }
        return state;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this, 1, this.func_180651_a(state));
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        int i = ArrayUtils.indexOf(this.getTypes(), (Object)state.func_177229_b((IProperty)this.getProperty()));
        switch ((EnumFacing.Axis)state.func_177229_b((IProperty)BlockRotatedPillar.field_176298_M)) {
            case X: {
                i += 5;
                break;
            }
            case Z: {
                i += 10;
                break;
            }
        }
        return i;
    }
    
    public boolean rotateBlock(final World world, final BlockPos pos, final EnumFacing axis) {
        final IBlockState state = world.func_180495_p(pos);
        for (final IProperty<?> prop : state.func_177228_b().keySet()) {
            if (prop == BlockRotatedPillar.field_176298_M) {
                world.func_175656_a(pos, state.func_177231_a((IProperty)prop));
                return true;
            }
        }
        return false;
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        switch (rot) {
            case COUNTERCLOCKWISE_90:
            case CLOCKWISE_90: {
                switch ((EnumFacing.Axis)state.func_177229_b((IProperty)BlockRotatedPillar.field_176298_M)) {
                    case X: {
                        return state.func_177226_a((IProperty)BlockRotatedPillar.field_176298_M, (Comparable)EnumFacing.Axis.Z);
                    }
                    case Z: {
                        return state.func_177226_a((IProperty)BlockRotatedPillar.field_176298_M, (Comparable)EnumFacing.Axis.X);
                    }
                    default: {
                        return state;
                    }
                }
                break;
            }
            default: {
                return state;
            }
        }
    }
    
    protected ItemStack func_180643_i(final IBlockState state) {
        return new ItemStack((Block)this, 1, this.func_180651_a(state));
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return super.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, meta, placer, hand).func_177226_a((IProperty)BlockRotatedPillar.field_176298_M, (Comparable)facing.func_176740_k());
    }
    
    @Override
    public int func_180651_a(final IBlockState state) {
        return super.func_176201_c(state);
    }
}
