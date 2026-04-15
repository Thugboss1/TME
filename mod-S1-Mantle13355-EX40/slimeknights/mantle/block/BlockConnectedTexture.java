// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.block;

import javax.annotation.Nonnull;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.Block;

public class BlockConnectedTexture extends Block
{
    public static final PropertyBool CONNECTED_DOWN;
    public static final PropertyBool CONNECTED_UP;
    public static final PropertyBool CONNECTED_NORTH;
    public static final PropertyBool CONNECTED_SOUTH;
    public static final PropertyBool CONNECTED_WEST;
    public static final PropertyBool CONNECTED_EAST;
    
    public BlockConnectedTexture(final Material material) {
        super(material);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_DOWN, (Comparable)Boolean.FALSE).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_EAST, (Comparable)Boolean.FALSE).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_NORTH, (Comparable)Boolean.FALSE).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_SOUTH, (Comparable)Boolean.FALSE).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_UP, (Comparable)Boolean.FALSE).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_WEST, (Comparable)Boolean.FALSE));
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos position) {
        return state.func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_DOWN, (Comparable)this.isSideConnectable(state, world, position, EnumFacing.DOWN)).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_EAST, (Comparable)this.isSideConnectable(state, world, position, EnumFacing.EAST)).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_NORTH, (Comparable)this.isSideConnectable(state, world, position, EnumFacing.NORTH)).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_SOUTH, (Comparable)this.isSideConnectable(state, world, position, EnumFacing.SOUTH)).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_UP, (Comparable)this.isSideConnectable(state, world, position, EnumFacing.UP)).func_177226_a((IProperty)BlockConnectedTexture.CONNECTED_WEST, (Comparable)this.isSideConnectable(state, world, position, EnumFacing.WEST));
    }
    
    @Nonnull
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockConnectedTexture.CONNECTED_DOWN, (IProperty)BlockConnectedTexture.CONNECTED_UP, (IProperty)BlockConnectedTexture.CONNECTED_NORTH, (IProperty)BlockConnectedTexture.CONNECTED_SOUTH, (IProperty)BlockConnectedTexture.CONNECTED_WEST, (IProperty)BlockConnectedTexture.CONNECTED_EAST });
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    private boolean isSideConnectable(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final IBlockState connected = world.func_180495_p(pos.func_177972_a(side));
        return connected != null && this.canConnect(state, connected);
    }
    
    protected boolean canConnect(@Nonnull final IBlockState original, @Nonnull final IBlockState connected) {
        return original.func_177230_c() == connected.func_177230_c();
    }
    
    static {
        CONNECTED_DOWN = PropertyBool.func_177716_a("connected_down");
        CONNECTED_UP = PropertyBool.func_177716_a("connected_up");
        CONNECTED_NORTH = PropertyBool.func_177716_a("connected_north");
        CONNECTED_SOUTH = PropertyBool.func_177716_a("connected_south");
        CONNECTED_WEST = PropertyBool.func_177716_a("connected_west");
        CONNECTED_EAST = PropertyBool.func_177716_a("connected_east");
    }
}
