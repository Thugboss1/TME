// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.circuits;

public class CircuitElectricBoost extends CircuitElectricChange
{
    public CircuitElectricBoost(final String uid, final int eu, final int rf) {
        super(uid);
        this.configureChange(eu, rf);
    }
}
