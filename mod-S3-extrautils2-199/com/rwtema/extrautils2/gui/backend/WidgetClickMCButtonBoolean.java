// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.items.ItemIngredients;

public abstract class WidgetClickMCButtonBoolean extends WidgetClickMCButtonChoices<Boolean>
{
    public WidgetClickMCButtonBoolean(final int x, final int y, final String text, final String tooltip) {
        super(x, y);
        this.addChoice(Boolean.TRUE, text, ItemIngredients.Type.SYMBOL_TICK.newStack(), tooltip);
        this.addChoice(Boolean.FALSE, text, ItemIngredients.Type.SYMBOL_CROSS.newStack(), tooltip);
    }
    
    public static class NBTBoolean extends WidgetClickMCButtonBoolean
    {
        final NBTSerializable.NBTBoolean nbtBoolean;
        
        public NBTBoolean(final int x, final int y, final NBTSerializable.NBTBoolean nbtBoolean, final String text, final String tooltip) {
            super(x, y, text, tooltip);
            this.nbtBoolean = nbtBoolean;
        }
        
        @Override
        protected void onSelectedServer(final Boolean marker) {
            this.nbtBoolean.value = marker;
        }
        
        @Override
        public Boolean getSelectedValue() {
            return this.nbtBoolean.value;
        }
    }
}
