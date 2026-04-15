// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui;

import com.google.common.base.Preconditions;
import mezz.jei.api.gui.ITickTimer;

public class TickTimer implements ITickTimer
{
    private final int msPerCycle;
    private final int maxValue;
    private final boolean countDown;
    private final long startTime;
    
    public TickTimer(final int ticksPerCycle, final int maxValue, final boolean countDown) {
        Preconditions.checkArgument(ticksPerCycle > 0, (Object)"Must have at least 1 tick per cycle.");
        Preconditions.checkArgument(maxValue > 0, (Object)"max value must be greater than 0");
        this.msPerCycle = ticksPerCycle * 50;
        this.maxValue = maxValue;
        this.countDown = countDown;
        this.startTime = System.currentTimeMillis();
    }
    
    @Override
    public int getValue() {
        final long currentTime = System.currentTimeMillis();
        return getValue(this.startTime, currentTime, this.maxValue, this.msPerCycle, this.countDown);
    }
    
    @Override
    public int getMaxValue() {
        return this.maxValue;
    }
    
    public static int getValue(final long startTime, final long currentTime, final int maxValue, final int msPerCycle, final boolean countDown) {
        final long msPassed = (currentTime - startTime) % msPerCycle;
        final int value = (int)Math.floorDiv(msPassed * (maxValue + 1), msPerCycle);
        if (countDown) {
            return maxValue - value;
        }
        return value;
    }
}
