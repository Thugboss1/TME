// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity.attribute;

import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.entity.AttributeModifier")
public interface IEntityAttributeModifier
{
    @ZenMethod
    @ZenGetter("uuid")
    String getUUID();
    
    @ZenMethod
    @ZenGetter("name")
    String getName();
    
    @ZenMethod
    @ZenGetter("operation")
    int getOperation();
    
    @ZenMethod
    @ZenGetter("amount")
    double getAmount();
    
    Object getInternal();
}
