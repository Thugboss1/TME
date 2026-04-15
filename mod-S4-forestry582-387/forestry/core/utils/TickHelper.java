// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import java.util.Random;

public final class TickHelper
{
    private static final Random rand;
    private int tickCount;
    
    public TickHelper() {
        this.tickCount = TickHelper.rand.nextInt(2048);
    }
    
    public void onTick() {
        ++this.tickCount;
    }
    
    public boolean updateOnInterval(final int tickInterval) {
        return this.tickCount % tickInterval == 0;
    }
    
    static {
        rand = new Random();
    }
}
