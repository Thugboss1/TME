// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element;

import java.util.HashMap;
import cofh.core.gui.GuiContainerCore;
import java.util.Map;

public abstract class ElementButtonOption extends ElementButtonManaged
{
    private final Map<Integer, String> _values;
    private int _currentValue;
    private int _maxValue;
    
    public ElementButtonOption(final GuiContainerCore containerScreen, final int x, final int y, final int width, final int height) {
        super(containerScreen, x, y, width, height, "");
        this._values = new HashMap<Integer, String>();
        this._currentValue = 0;
    }
    
    public void setValue(final int value, final String label) {
        this._values.put(value, label);
        if (value > this._maxValue) {
            this._maxValue = value;
        }
    }
    
    @Override
    public void onClick() {
        int nextValue = this._currentValue;
        do {
            if (++nextValue > this._maxValue) {
                nextValue = 0;
            }
        } while (this._values.get(nextValue) == null);
        this.setSelectedIndex(nextValue);
    }
    
    @Override
    public void onRightClick() {
        int nextValue = this._currentValue;
        do {
            if (--nextValue < 0) {
                nextValue = this._maxValue;
            }
        } while (this._values.get(nextValue) == null);
        this.setSelectedIndex(nextValue);
    }
    
    public int getSelectedIndex() {
        return this._currentValue;
    }
    
    public void setSelectedIndex(final int index) {
        this._currentValue = index;
        this.setText(this._values.get(this._currentValue));
        this.onValueChanged(this._currentValue, this._values.get(this._currentValue));
    }
    
    public String getValue() {
        return this._values.get(this._currentValue);
    }
    
    public abstract void onValueChanged(final int p0, final String p1);
}
