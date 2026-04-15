// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api.itemconfig;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class AOEConfigField extends IntegerConfigField
{
    public AOEConfigField(final String name, final int value, final int minValue, final int maxValue, final String description) {
        super(name, value, minValue, maxValue, description, IItemConfigField.EnumControlType.SELECTIONS);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getReadableValue() {
        return 1 + this.value * 2 + "x" + (1 + this.value * 2);
    }
    
    @Override
    public Map<Integer, String> getValues() {
        final Map<Integer, String> values = new LinkedHashMap<Integer, String>();
        for (int i = this.minValue; i <= this.maxValue; ++i) {
            final String aoe = 1 + i * 2 + "x" + (1 + i * 2);
            values.put(i, aoe);
        }
        return values;
    }
    
    @Override
    public void handleButton(final IItemConfigField.EnumButton button, final int data) {
        if (button == IItemConfigField.EnumButton.SELECTION) {
            this.value = data;
            if (this.value > this.maxValue) {
                this.value = this.maxValue;
            }
            else if (this.value < this.minValue) {
                this.value = this.minValue;
            }
        }
    }
}
