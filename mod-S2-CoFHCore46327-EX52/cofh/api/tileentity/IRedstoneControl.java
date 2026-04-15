// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.tileentity;

public interface IRedstoneControl extends IRedstoneCache
{
    boolean setControl(final ControlMode p0);
    
    ControlMode getControl();
    
    public enum ControlMode
    {
        DISABLED(true), 
        LOW(false), 
        HIGH(true);
        
        private final boolean state;
        
        private ControlMode(final boolean state) {
            this.state = state;
        }
        
        public boolean isDisabled() {
            return this == ControlMode.DISABLED;
        }
        
        public boolean isLow() {
            return this == ControlMode.LOW;
        }
        
        public boolean isHigh() {
            return this == ControlMode.HIGH;
        }
        
        public boolean getState() {
            return this.state;
        }
        
        public static ControlMode stepForward(final ControlMode curControl) {
            return (curControl == ControlMode.DISABLED) ? ControlMode.LOW : ((curControl == ControlMode.HIGH) ? ControlMode.DISABLED : ControlMode.HIGH);
        }
        
        public static ControlMode stepBackward(final ControlMode curControl) {
            return (curControl == ControlMode.DISABLED) ? ControlMode.HIGH : ((curControl == ControlMode.HIGH) ? ControlMode.LOW : ControlMode.DISABLED);
        }
    }
}
