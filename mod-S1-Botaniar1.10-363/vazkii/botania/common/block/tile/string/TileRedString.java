// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.string;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import javax.annotation.Nonnull;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ITickable;
import vazkii.botania.api.wand.ITileBound;
import vazkii.botania.common.block.tile.TileMod;

public abstract class TileRedString extends TileMod implements ITileBound, ITickable
{
    private BlockPos binding;
    
    public void func_73660_a() {
        final EnumFacing dir = this.getOrientation();
        BlockPos pos_ = this.func_174877_v();
        final int range = this.getRange();
        final BlockPos currBinding = this.getBinding();
        this.setBinding(null);
        for (int i = 0; i < range; ++i) {
            pos_ = pos_.func_177972_a(dir);
            if (!this.field_145850_b.func_175623_d(pos_)) {
                final TileEntity tile = this.field_145850_b.func_175625_s(pos_);
                if (!(tile instanceof TileRedString)) {
                    if (this.acceptBlock(pos_)) {
                        this.setBinding(pos_);
                        if (currBinding == null || !currBinding.equals((Object)pos_)) {
                            this.onBound(pos_);
                            break;
                        }
                        break;
                    }
                }
            }
        }
    }
    
    public int getRange() {
        return 8;
    }
    
    public abstract boolean acceptBlock(final BlockPos p0);
    
    public void onBound(final BlockPos pos) {
    }
    
    @Nonnull
    public AxisAlignedBB getRenderBoundingBox() {
        return TileRedString.INFINITE_EXTENT_AABB;
    }
    
    @Override
    public BlockPos getBinding() {
        return this.binding;
    }
    
    public void setBinding(final BlockPos binding) {
        this.binding = binding;
    }
    
    public EnumFacing getOrientation() {
        final IBlockState state = this.field_145850_b.func_180495_p(this.func_174877_v());
        if (state.func_177227_a().contains(BotaniaStateProps.FACING)) {
            return (EnumFacing)state.func_177229_b((IProperty)BotaniaStateProps.FACING);
        }
        return EnumFacing.WEST;
    }
    
    public TileEntity getTileAtBinding() {
        final BlockPos binding = this.getBinding();
        return (binding == null) ? null : this.field_145850_b.func_175625_s(binding);
    }
    
    public IBlockState getStateAtBinding() {
        final BlockPos binding = this.getBinding();
        return (binding == null) ? Blocks.field_150350_a.func_176223_P() : this.field_145850_b.func_180495_p(binding);
    }
    
    public Block getBlockAtBinding() {
        return this.getStateAtBinding().func_177230_c();
    }
    
    public boolean hasFastRenderer() {
        return true;
    }
}
