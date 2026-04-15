// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block.comp;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import ic2.core.util.WorldSearchUtil;
import ic2.core.block.TileEntityBlock;
import ic2.core.block.reactor.tileentity.TileEntityNuclearReactorElectric;

public class FluidReactorLookup extends TileEntityComponent
{
    private TileEntityNuclearReactorElectric reactor;
    private long lastReactorUpdate;
    
    public FluidReactorLookup(final TileEntityBlock parent) {
        super(parent);
    }
    
    public TileEntityNuclearReactorElectric getReactor() {
        final long time = this.parent.func_145831_w().func_82737_E();
        if (time != this.lastReactorUpdate) {
            this.updateReactor();
            this.lastReactorUpdate = time;
        }
        else if (this.reactor != null && (this.reactor.func_145837_r() || !this.reactor.isFluidCooled())) {
            this.reactor = null;
        }
        return this.reactor;
    }
    
    private void updateReactor() {
        final int dist = 2;
        final World world = this.parent.func_145831_w();
        final BlockPos pos = this.parent.func_174877_v();
        if (!world.func_175697_a(pos, 2)) {
            this.reactor = null;
            return;
        }
        if (this.reactor != null && !this.reactor.func_145837_r() && this.reactor.isFluidCooled() && this.reactor.func_145831_w() == world && world.func_175625_s(this.reactor.func_174877_v()) == this.reactor) {
            final BlockPos reactorPos = this.reactor.func_174877_v();
            final int dx = Math.abs(pos.func_177958_n() - reactorPos.func_177958_n());
            final int dy = Math.abs(pos.func_177956_o() - reactorPos.func_177956_o());
            final int dz = Math.abs(pos.func_177952_p() - reactorPos.func_177952_p());
            if (dx <= 2 && dy <= 2 && dz <= 2 && (dx == 2 || dy == 2 || dz == 2)) {
                return;
            }
        }
        this.reactor = null;
        WorldSearchUtil.findTileEntities(world, pos, 2, new WorldSearchUtil.ITileEntityResultHandler() {
            @Override
            public boolean onMatch(final TileEntity te) {
                if (te instanceof TileEntityNuclearReactorElectric) {
                    final TileEntityNuclearReactorElectric cReactor = (TileEntityNuclearReactorElectric)te;
                    if (cReactor.isFluidCooled()) {
                        FluidReactorLookup.this.reactor = cReactor;
                        return true;
                    }
                }
                return false;
            }
        });
    }
}
