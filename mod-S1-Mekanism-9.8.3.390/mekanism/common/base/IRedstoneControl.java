// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import mekanism.common.util.LangUtils;

public interface IRedstoneControl
{
    RedstoneControl getControlType();
    
    void setControlType(final RedstoneControl p0);
    
    boolean isPowered();
    
    boolean wasPowered();
    
    boolean canPulse();
    
    public enum RedstoneControl
    {
        DISABLED("control.disabled"), 
        HIGH("control.high"), 
        LOW("control.low"), 
        PULSE("control.pulse");
        
        private String display;
        
        private RedstoneControl(final String s) {
            this.display = s;
        }
        
        public String getDisplay() {
            return LangUtils.localize(this.display);
        }
    }
}
