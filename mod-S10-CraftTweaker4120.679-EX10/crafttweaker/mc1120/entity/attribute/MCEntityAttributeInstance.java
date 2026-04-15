// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity.attribute;

import java.util.function.Consumer;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.api.entity.attribute.IEntityAttributeModifier;
import java.util.List;
import crafttweaker.api.entity.attribute.IEntityAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import crafttweaker.api.entity.attribute.IEntityAttributeInstance;

public class MCEntityAttributeInstance implements IEntityAttributeInstance
{
    private final IAttributeInstance attributeInstance;
    
    public MCEntityAttributeInstance(final IAttributeInstance attributeInstance) {
        this.attributeInstance = attributeInstance;
    }
    
    @Override
    public IEntityAttribute getAttribute() {
        return new MCEntityAttribute(this.attributeInstance.func_111123_a());
    }
    
    @Override
    public double getBaseValue() {
        return this.attributeInstance.func_111125_b();
    }
    
    @Override
    public void setBaseValue(final double baseValue) {
        this.attributeInstance.func_111128_a(baseValue);
    }
    
    @Override
    public List<IEntityAttributeModifier> getModifiersByOperation(final int operation) {
        return this.attributeInstance.func_111130_a(operation).stream().map((Function<? super Object, ?>)MCEntityAttributeModifier::new).collect((Collector<? super Object, ?, List<IEntityAttributeModifier>>)Collectors.toList());
    }
    
    @Override
    public List<IEntityAttributeModifier> getModifiers() {
        return this.attributeInstance.func_111122_c().stream().map((Function<? super Object, ?>)MCEntityAttributeModifier::new).collect((Collector<? super Object, ?, List<IEntityAttributeModifier>>)Collectors.toList());
    }
    
    @Override
    public boolean hasModifier(final IEntityAttributeModifier modifier) {
        return this.attributeInstance.func_180374_a((AttributeModifier)modifier.getInternal());
    }
    
    @Override
    public IEntityAttributeModifier getModifier(final String uuid) {
        return Optional.ofNullable(this.attributeInstance.func_111127_a(UUID.fromString(uuid))).map((Function<? super AttributeModifier, ? extends IEntityAttributeModifier>)MCEntityAttributeModifier::new).orElse(null);
    }
    
    @Override
    public void applyModifier(final IEntityAttributeModifier modifier) {
        this.attributeInstance.func_111121_a((AttributeModifier)modifier.getInternal());
    }
    
    @Override
    public void removeModifier(final IEntityAttributeModifier modifier) {
        this.attributeInstance.func_188479_b((UUID)modifier.getInternal());
    }
    
    @Override
    public void removeModifier(final String uuid) {
        this.attributeInstance.func_188479_b(UUID.fromString(uuid));
    }
    
    @Override
    public void removeAllModifiers() {
        this.attributeInstance.func_111122_c().forEach(this.attributeInstance::func_111124_b);
    }
    
    @Override
    public double getAttributeValue() {
        return this.attributeInstance.func_111126_e();
    }
    
    @Override
    public Object getInternal() {
        return this.attributeInstance;
    }
}
