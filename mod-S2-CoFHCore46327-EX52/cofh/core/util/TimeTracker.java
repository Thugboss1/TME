// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util;

import net.minecraft.world.World;

public class TimeTracker
{
    private long lastMark;
    
    public TimeTracker() {
        this.lastMark = Long.MIN_VALUE;
    }
    
    public boolean hasDelayPassed(final World world, final int delay) {
        final long currentTime = world.func_82737_E();
        if (currentTime < this.lastMark) {
            this.lastMark = currentTime;
            return false;
        }
        if (this.lastMark + delay <= currentTime) {
            this.lastMark = currentTime;
            return true;
        }
        return false;
    }
    
    public void markTime(final World world) {
        this.lastMark = world.func_82737_E();
    }
}
