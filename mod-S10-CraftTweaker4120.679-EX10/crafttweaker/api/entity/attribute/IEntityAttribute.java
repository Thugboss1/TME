// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity.attribute;

import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.entity.Attribute")
public interface IEntityAttribute
{
    @ZenMethod
    @ZenGetter("name")
    String getName();
    
    @ZenMethod
    double clampValue(final double p0);
    
    @ZenMethod
    @ZenGetter("defaultValue")
    double getDefaultValue();
    
    @ZenMethod
    @ZenGetter("shouldWatch")
    boolean getShouldWatch();
    
    @ZenMethod
    @ZenGetter("parent")
    IEntityAttribute getParent();
    
    Object getInternal();
}
