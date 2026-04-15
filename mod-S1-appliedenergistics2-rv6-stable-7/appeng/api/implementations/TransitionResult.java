// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations;

public class TransitionResult
{
    public final boolean success;
    public final double energyUsage;
    
    public TransitionResult(final boolean _success, final double power) {
        this.success = _success;
        this.energyUsage = power;
    }
}
