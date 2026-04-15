// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.block;

import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import net.minecraft.util.IStringSerializable;

public class EnumBlockConnectedTexture<E extends Enum<E> & IEnumMeta & IStringSerializable> extends EnumBlock<E>
{
    public EnumBlockConnectedTexture(final Material material, final PropertyEnum<E> prop, final Class<E> clazz) {
        super(material, prop, clazz);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_DOWN, (Comparable)Boolean.FALSE).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_EAST, (Comparable)Boolean.FALSE).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_NORTH, (Comparable)Boolean.FALSE).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_SOUTH, (Comparable)Boolean.FALSE).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_UP, (Comparable)Boolean.FALSE).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_WEST, (Comparable)Boolean.FALSE));
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos position) {
        return state.func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_DOWN, (Comparable)this.isSideConnectable(state, world, position, EnumFacing.DOWN)).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_EAST, (Comparable)this.isSideConnectable(state, world, position, EnumFacing.EAST)).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_NORTH, (Comparable)this.isSideConnectable(state, world, position, EnumFacing.NORTH)).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_SOUTH, (Comparable)this.isSideConnectable(state, world, position, EnumFacing.SOUTH)).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_UP, (Comparable)this.isSideConnectable(state, world, position, EnumFacing.UP)).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_WEST, (Comparable)this.isSideConnectable(state, world, position, EnumFacing.WEST));
    }
    
    @Nonnull
    @Override
    protected BlockStateContainer func_180661_e() {
        if (this.prop == null) {
            return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)EnumBlockConnectedTexture.tmp, (IProperty)BlockConnectedTexture.CONNECTED_DOWN, (IProperty)BlockConnectedTexture.CONNECTED_UP, (IProperty)BlockConnectedTexture.CONNECTED_NORTH, (IProperty)BlockConnectedTexture.CONNECTED_SOUTH, (IProperty)BlockConnectedTexture.CONNECTED_WEST, (IProperty)BlockConnectedTexture.CONNECTED_EAST });
        }
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)this.prop, (IProperty)BlockConnectedTexture.CONNECTED_DOWN, (IProperty)BlockConnectedTexture.CONNECTED_UP, (IProperty)BlockConnectedTexture.CONNECTED_NORTH, (IProperty)BlockConnectedTexture.CONNECTED_SOUTH, (IProperty)BlockConnectedTexture.CONNECTED_WEST, (IProperty)BlockConnectedTexture.CONNECTED_EAST });
    }
    
    private boolean isSideConnectable(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final IBlockState connected = world.func_180495_p(pos.func_177972_a(side));
        return connected != null && this.canConnect(state, connected);
    }
    
    protected boolean canConnect(final IBlockState original, final IBlockState connected) {
        return connected.func_177230_c() == original.func_177230_c() && connected.func_177229_b((IProperty)this.prop) == original.func_177229_b((IProperty)this.prop);
    }
}
