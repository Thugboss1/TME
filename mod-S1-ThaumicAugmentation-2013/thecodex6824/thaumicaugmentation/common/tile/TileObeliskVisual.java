// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IObeliskPart;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;

public class TileObeliskVisual extends TileEntity
{
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    public double func_145833_n() {
        return 16384.0;
    }
    
    public boolean hasFastRenderer() {
        return true;
    }
    
    public AxisAlignedBB getRenderBoundingBox() {
        return new AxisAlignedBB(this.field_174879_c).func_72314_b(0.0, 1.0, 0.0);
    }
    
    public boolean shouldRenderInPass(final int pass) {
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (state.func_177227_a().contains(IObeliskPart.OBELISK_PART) && state.func_177229_b((IProperty)IObeliskPart.OBELISK_PART) != IObeliskPart.ObeliskPart.CAP) {
            return pass == 1;
        }
        return pass == 0;
    }
}
