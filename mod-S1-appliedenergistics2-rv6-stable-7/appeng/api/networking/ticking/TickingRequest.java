// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.ticking;

public class TickingRequest
{
    public final int minTickRate;
    public final int maxTickRate;
    public final boolean isSleeping;
    public final boolean canBeAlerted;
    
    public TickingRequest(final int min, final int max, final boolean sleep, final boolean alertable) {
        this.minTickRate = min;
        this.maxTickRate = max;
        this.isSleeping = sleep;
        this.canBeAlerted = alertable;
    }
}
