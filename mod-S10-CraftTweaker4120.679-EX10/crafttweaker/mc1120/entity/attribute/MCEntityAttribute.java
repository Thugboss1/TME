// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity.attribute;

import net.minecraft.entity.ai.attributes.IAttribute;
import crafttweaker.api.entity.attribute.IEntityAttribute;

public class MCEntityAttribute implements IEntityAttribute
{
    private IAttribute attribute;
    
    public MCEntityAttribute(final IAttribute attribute) {
        this.attribute = attribute;
    }
    
    @Override
    public String getName() {
        return this.attribute.func_111108_a();
    }
    
    @Override
    public double clampValue(final double value) {
        return this.attribute.func_111109_a(value);
    }
    
    @Override
    public double getDefaultValue() {
        return this.attribute.func_111110_b();
    }
    
    @Override
    public boolean getShouldWatch() {
        return this.attribute.func_111111_c();
    }
    
    @Override
    public IEntityAttribute getParent() {
        return new MCEntityAttribute(this.attribute.func_180372_d());
    }
    
    @Override
    public Object getInternal() {
        return this.attribute;
    }
}
