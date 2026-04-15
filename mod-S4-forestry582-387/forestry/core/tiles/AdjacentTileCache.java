// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import java.util.Iterator;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import net.minecraft.tileentity.TileEntity;

public final class AdjacentTileCache
{
    private static final int DELAY_MIN = 20;
    private static final int DELAY_MAX = 2400;
    private static final int DELAY_STEP = 2;
    private final Timer[] timer;
    private final TileEntity[] cache;
    private final int[] delay;
    private final TileEntity source;
    private final Set<ICacheListener> listeners;
    
    public AdjacentTileCache(final TileEntity tile) {
        this.timer = new Timer[6];
        this.cache = new TileEntity[6];
        this.delay = new int[6];
        this.listeners = new LinkedHashSet<ICacheListener>();
        this.source = tile;
        Arrays.fill(this.delay, 20);
        for (int i = 0; i < this.timer.length; ++i) {
            this.timer[i] = new Timer();
        }
    }
    
    public void addListener(final ICacheListener listener) {
        this.listeners.add(listener);
    }
    
    @Nullable
    private TileEntity searchSide(final EnumFacing side) {
        final World world = this.source.func_145831_w();
        final BlockPos pos = this.source.func_174877_v().func_177972_a(side);
        if (world.func_175667_e(pos) && !world.func_175623_d(pos)) {
            return TileUtil.getTile((IBlockAccess)world, pos);
        }
        return null;
    }
    
    public void refresh() {
        for (final EnumFacing side : EnumFacing.values()) {
            this.getTileOnSide(side);
        }
    }
    
    public void purge() {
        Arrays.fill(this.cache, null);
        Arrays.fill(this.delay, 20);
        for (final Timer t : this.timer) {
            t.reset();
        }
        this.changed();
        for (final ICacheListener listener : this.listeners) {
            listener.purge();
        }
    }
    
    public void onNeighborChange() {
        Arrays.fill(this.delay, 20);
    }
    
    protected void setTile(final int side, @Nullable final TileEntity tile) {
        if (this.cache[side] != tile) {
            this.cache[side] = tile;
            this.changed();
        }
    }
    
    private void changed() {
        for (final ICacheListener listener : this.listeners) {
            listener.changed();
        }
    }
    
    private boolean areCoordinatesOnSide(final EnumFacing side, final TileEntity target) {
        return this.source.func_174877_v().func_177958_n() + side.func_82601_c() == target.func_174877_v().func_177958_n() && this.source.func_174877_v().func_177956_o() + side.func_96559_d() == target.func_174877_v().func_177956_o() && this.source.func_174877_v().func_177952_p() + side.func_82599_e() == target.func_174877_v().func_177952_p();
    }
    
    @Nullable
    public TileEntity getTileOnSide(final EnumFacing side) {
        final int s = side.ordinal();
        if (this.cache[s] != null) {
            if (!this.cache[s].func_145837_r() && this.areCoordinatesOnSide(side, this.cache[s])) {
                return this.cache[s];
            }
            this.setTile(s, null);
        }
        if (this.timer[s].hasTriggered(this.source.func_145831_w(), this.delay[s])) {
            this.setTile(s, this.searchSide(side));
            if (this.cache[s] == null) {
                this.incrementDelay(s);
            }
            else {
                this.delay[s] = 20;
            }
        }
        return this.cache[s];
    }
    
    private void incrementDelay(final int side) {
        final int[] delay = this.delay;
        delay[side] += 2;
        if (this.delay[side] > 2400) {
            this.delay[side] = 2400;
        }
    }
    
    public TileEntity getSource() {
        return this.source;
    }
    
    private static class Timer
    {
        private long startTime;
        
        private Timer() {
            this.startTime = Long.MIN_VALUE;
        }
        
        public boolean hasTriggered(final World world, final int ticks) {
            final long currentTime = world.func_82737_E();
            if (currentTime >= ticks + this.startTime || this.startTime > currentTime) {
                this.startTime = currentTime;
                return true;
            }
            return false;
        }
        
        public void reset() {
            this.startTime = Long.MIN_VALUE;
        }
    }
    
    public interface ICacheListener
    {
        void changed();
        
        void purge();
    }
}
