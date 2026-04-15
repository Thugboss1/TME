// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.cablebus;

import net.minecraft.world.WorldType;
import net.minecraft.world.biome.Biome;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public class FacadeBlockAccess implements IBlockAccess
{
    private final IBlockAccess world;
    private final BlockPos pos;
    private final EnumFacing side;
    private final IBlockState state;
    
    public FacadeBlockAccess(final IBlockAccess world, final BlockPos pos, final EnumFacing side, final IBlockState state) {
        this.world = world;
        this.pos = pos;
        this.side = side;
        this.state = state;
    }
    
    @Nullable
    public TileEntity func_175625_s(final BlockPos pos) {
        return this.world.func_175625_s(pos);
    }
    
    public int func_175626_b(final BlockPos pos, final int lightValue) {
        return this.world.func_175626_b(pos, lightValue);
    }
    
    public IBlockState func_180495_p(final BlockPos pos) {
        if (this.pos == pos) {
            return this.state;
        }
        return this.world.func_180495_p(pos);
    }
    
    public boolean func_175623_d(final BlockPos pos) {
        final IBlockState state = this.func_180495_p(pos);
        return state.func_177230_c().isAir(state, this.world, pos);
    }
    
    public Biome func_180494_b(final BlockPos pos) {
        return this.world.func_180494_b(pos);
    }
    
    public int func_175627_a(final BlockPos pos, final EnumFacing direction) {
        return this.world.func_175627_a(pos, direction);
    }
    
    public WorldType func_175624_G() {
        return this.world.func_175624_G();
    }
    
    public boolean isSideSolid(final BlockPos pos, final EnumFacing side, final boolean _default) {
        if (pos.func_177958_n() < -30000000 || pos.func_177952_p() < -30000000 || pos.func_177958_n() >= 30000000 || pos.func_177952_p() >= 30000000) {
            return _default;
        }
        return this.func_180495_p(pos).isSideSolid((IBlockAccess)this, pos, side);
    }
}
