// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block.property;

import mekanism.api.EnumColor;
import net.minecraftforge.common.property.IUnlistedProperty;

public class PropertyColor implements IUnlistedProperty<PropertyColor>
{
    public static PropertyColor INSTANCE;
    public EnumColor color;
    
    public PropertyColor() {
    }
    
    public PropertyColor(final EnumColor c) {
        this.color = c;
    }
    
    public String getName() {
        return "color";
    }
    
    public boolean isValid(final PropertyColor value) {
        return true;
    }
    
    public Class<PropertyColor> getType() {
        return PropertyColor.class;
    }
    
    public String valueToString(final PropertyColor value) {
        return this.color.func_176610_l();
    }
    
    static {
        PropertyColor.INSTANCE = new PropertyColor();
    }
}
