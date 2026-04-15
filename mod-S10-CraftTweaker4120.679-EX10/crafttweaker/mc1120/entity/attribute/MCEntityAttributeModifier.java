// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity.attribute;

import net.minecraft.entity.ai.attributes.AttributeModifier;
import crafttweaker.api.entity.attribute.IEntityAttributeModifier;

public class MCEntityAttributeModifier implements IEntityAttributeModifier
{
    private final AttributeModifier attributeModifier;
    
    public MCEntityAttributeModifier(final AttributeModifier attributeModifier) {
        this.attributeModifier = attributeModifier;
    }
    
    @Override
    public String getUUID() {
        return this.attributeModifier.func_111167_a().toString();
    }
    
    @Override
    public String getName() {
        return this.attributeModifier.func_111166_b();
    }
    
    @Override
    public int getOperation() {
        return this.attributeModifier.func_111169_c();
    }
    
    @Override
    public double getAmount() {
        return this.attributeModifier.func_111164_d();
    }
    
    @Override
    public Object getInternal() {
        return this.attributeModifier;
    }
}
