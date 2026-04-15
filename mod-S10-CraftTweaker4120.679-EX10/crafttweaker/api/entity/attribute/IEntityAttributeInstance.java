// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity.attribute;

import java.util.List;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.entity.AttributeInstance")
public interface IEntityAttributeInstance
{
    @ZenMethod
    @ZenGetter("attribute")
    IEntityAttribute getAttribute();
    
    @ZenMethod
    @ZenGetter("baseValue")
    double getBaseValue();
    
    @ZenMethod
    @ZenSetter("baseValue")
    void setBaseValue(final double p0);
    
    @ZenMethod
    List<IEntityAttributeModifier> getModifiersByOperation(final int p0);
    
    @ZenMethod
    @ZenGetter("modifiers")
    List<IEntityAttributeModifier> getModifiers();
    
    @ZenMethod
    boolean hasModifier(final IEntityAttributeModifier p0);
    
    @ZenMethod
    IEntityAttributeModifier getModifier(final String p0);
    
    @ZenMethod
    void applyModifier(final IEntityAttributeModifier p0);
    
    @ZenMethod
    void removeModifier(final IEntityAttributeModifier p0);
    
    @ZenMethod
    void removeModifier(final String p0);
    
    @ZenMethod
    void removeAllModifiers();
    
    @ZenMethod
    @ZenGetter("attributeValue")
    double getAttributeValue();
    
    Object getInternal();
}
