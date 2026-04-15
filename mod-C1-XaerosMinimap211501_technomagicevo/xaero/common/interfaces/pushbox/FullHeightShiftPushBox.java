// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.interfaces.pushbox;

import xaero.common.interfaces.Interface;
import xaero.common.interfaces.InterfaceInstance;

public abstract class FullHeightShiftPushBox extends PushBox
{
    protected int shift;
    
    public FullHeightShiftPushBox(final int x, final int w, final float anchorX) {
        super(x, 0, w, 0, anchorX, 0.0f, 0);
    }
    
    @Override
    public void update() {
        super.update();
        this.shift = this.getShift();
    }
    
    @Override
    public int getH(final int width, final int height) {
        return height;
    }
    
    @Override
    public void push(final InterfaceInstance ii, final Interface i, final int interfaceX, final int interfaceY, final int interfaceW, final int interfaceH, final int pushX, final int pushY, final int width, final int height) {
        int clampedShift = this.shift;
        if (clampedShift > 0) {
            final int toBottom = height - interfaceY - interfaceH;
            if (toBottom < clampedShift) {
                clampedShift = toBottom;
            }
        }
        else if (clampedShift < 0) {
            final int toTop = -interfaceY;
            if (toTop > clampedShift) {
                clampedShift = toTop;
            }
        }
        super.push(ii, i, interfaceX, interfaceY, interfaceW, interfaceH, 0, clampedShift, width, height);
    }
    
    protected abstract int getShift();
}
