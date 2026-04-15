// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.config;

public enum CondenserOutput
{
    TRASH, 
    MATTER_BALLS, 
    SINGULARITY;
    
    public int requiredPower;
    
    private CondenserOutput() {
        this.requiredPower = 0;
    }
}
