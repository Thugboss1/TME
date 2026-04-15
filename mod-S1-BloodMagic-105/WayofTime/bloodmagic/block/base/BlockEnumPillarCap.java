// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block.base;

import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import org.apache.commons.lang3.ArrayUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.util.IStringSerializable;

public class BlockEnumPillarCap<E extends Enum<E> & IStringSerializable> extends BlockEnum<E>
{
    public static final PropertyDirection FACING;
    
    public BlockEnumPillarCap(final Material material, final Class<E> enumClass, final String propName) {
        super(material, enumClass, propName);
    }
    
    public BlockEnumPillarCap(final Material material, final Class<E> enumClass) {
        this(material, enumClass, "type");
    }
    
    @Override
    protected BlockStateContainer createStateContainer() {
        return new BlockStateContainer.Builder((Block)this).add(new IProperty[] { (IProperty)this.getProperty(), (IProperty)BlockEnumPillarCap.FACING }).build();
    }
    
    @Override
    public IBlockState func_176203_a(final int meta) {
        final IBlockState state = this.func_176194_O().func_177621_b().func_177226_a((IProperty)this.getProperty(), (Comparable)this.getTypes()[meta % 2]);
        return state.func_177226_a((IProperty)BlockEnumPillarCap.FACING, (Comparable)EnumFacing.func_82600_a(meta / 2));
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        final int i = ArrayUtils.indexOf(this.getTypes(), (Object)state.func_177229_b((IProperty)this.getProperty()));
        return i + 2 * ((EnumFacing)state.func_177229_b((IProperty)BlockEnumPillarCap.FACING)).func_176745_a();
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this, 1, this.func_180651_a(state));
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return state.func_177226_a((IProperty)BlockEnumPillarCap.FACING, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)BlockEnumPillarCap.FACING)));
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirrorIn) {
        return state.func_185907_a(mirrorIn.func_185800_a((EnumFacing)state.func_177229_b((IProperty)BlockEnumPillarCap.FACING)));
    }
    
    protected ItemStack func_180643_i(final IBlockState state) {
        return new ItemStack((Block)this, 1, this.func_180651_a(state));
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return super.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, meta, placer, hand).func_177226_a((IProperty)BlockEnumPillarCap.FACING, (Comparable)facing);
    }
    
    @Override
    public int func_180651_a(final IBlockState state) {
        return super.func_176201_c(state);
    }
    
    static {
        FACING = PropertyDirection.func_177714_a("facing");
    }
}
