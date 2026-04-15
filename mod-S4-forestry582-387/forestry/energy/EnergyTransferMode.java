// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy;

public enum EnergyTransferMode
{
    EXTRACT, 
    RECEIVE, 
    BOTH, 
    NONE;
    
    public boolean canExtract() {
        switch (this) {
            case EXTRACT:
            case BOTH: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public boolean canReceive() {
        switch (this) {
            case BOTH:
            case RECEIVE: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
}
