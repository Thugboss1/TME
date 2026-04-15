// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.cover;

import net.minecraft.world.biome.Biome;
import net.minecraft.world.WorldType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import cofh.core.render.IBlockAppearance;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public class CoverBlockAccess implements IBlockAccess
{
    public final IBlockAccess world;
    public final BlockPos pos;
    public final EnumFacing side;
    public final IBlockState state;
    
    public CoverBlockAccess(final IBlockAccess world, final BlockPos pos, final EnumFacing side, final IBlockState state) {
        this.world = world;
        this.pos = pos;
        this.side = side;
        this.state = state;
    }
    
    public Result getAction(final BlockPos pos) {
        if (this.pos == pos) {
            return Result.BASE;
        }
        if (pos == this.pos.func_177972_a(this.side)) {
            return Result.ORIGINAL;
        }
        final IBlockState worldState = this.world.func_180495_p(pos);
        final Block worldBlock = worldState.func_177230_c();
        if (!(worldBlock instanceof IBlockAppearance)) {
            return Result.ORIGINAL;
        }
        final IBlockAppearance blockAppearance = (IBlockAppearance)worldBlock;
        if (blockAppearance.supportsVisualConnections()) {
            return Result.COVER;
        }
        if (blockAppearance.getVisualState(this.world, pos, this.side).equals(this.state)) {
            return this.state.func_185915_l() ? Result.BEDROCK : Result.AIR;
        }
        return Result.COVER;
    }
    
    public IBlockState func_180495_p(final BlockPos pos) {
        final Result action = this.getAction(pos);
        IBlockState ret;
        if (action == Result.ORIGINAL) {
            ret = this.world.func_180495_p(pos);
        }
        else if (action == Result.AIR) {
            ret = Blocks.field_150350_a.func_176223_P();
        }
        else if (action == Result.BEDROCK) {
            ret = Blocks.field_150357_h.func_176223_P();
        }
        else if (action == Result.COVER) {
            ret = ((IBlockAppearance)this.world.func_180495_p(pos).func_177230_c()).getVisualState(this.world, pos, this.side);
        }
        else {
            ret = this.state;
        }
        return ret;
    }
    
    public TileEntity func_175625_s(final BlockPos pos) {
        return (this.getAction(pos) == Result.ORIGINAL) ? this.world.func_175625_s(pos) : null;
    }
    
    @SideOnly(Side.CLIENT)
    public int func_175626_b(final BlockPos pos, final int t) {
        if ((this.side == EnumFacing.DOWN && pos.func_177956_o() > this.pos.func_177956_o()) || (this.side == EnumFacing.UP && pos.func_177956_o() < this.pos.func_177956_o()) || (this.side == EnumFacing.NORTH && pos.func_177952_p() > this.pos.func_177952_p()) || (this.side == EnumFacing.SOUTH && pos.func_177952_p() < this.pos.func_177952_p()) || (this.side == EnumFacing.WEST && pos.func_177958_n() > this.pos.func_177958_n()) || (this.side == EnumFacing.EAST && pos.func_177958_n() < this.pos.func_177958_n())) {
            return this.world.func_175626_b(this.pos, t);
        }
        return this.world.func_175626_b(pos, t);
    }
    
    public int func_175627_a(final BlockPos pos, final EnumFacing side) {
        return this.world.func_175627_a(pos, side);
    }
    
    public WorldType func_175624_G() {
        return this.world.func_175624_G();
    }
    
    public boolean func_175623_d(final BlockPos pos) {
        final Result action = this.getAction(pos);
        return action == Result.AIR || (action == Result.ORIGINAL && this.world.func_175623_d(pos)) || (action == Result.COVER && this.func_180495_p(pos).func_177230_c().isAir(this.func_180495_p(pos), (IBlockAccess)this, pos));
    }
    
    @SideOnly(Side.CLIENT)
    public Biome func_180494_b(final BlockPos pos) {
        return this.world.func_180494_b(pos);
    }
    
    public boolean isSideSolid(final BlockPos pos, final EnumFacing side, final boolean _default) {
        if (pos.func_177958_n() < -30000000 || pos.func_177952_p() < -30000000 || pos.func_177958_n() >= 30000000 || pos.func_177952_p() >= 30000000) {
            return _default;
        }
        return this.func_180495_p(pos).isSideSolid((IBlockAccess)this, pos, side);
    }
    
    public enum Result
    {
        ORIGINAL, 
        AIR, 
        BASE, 
        BEDROCK, 
        COVER;
    }
}
