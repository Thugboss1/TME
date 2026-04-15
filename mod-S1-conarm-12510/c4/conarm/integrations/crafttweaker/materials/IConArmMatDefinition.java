// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.crafttweaker.materials;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.conarm.IConArmMatDefinition")
@ZenRegister
public interface IConArmMatDefinition
{
    @ZenGetter("stack")
    IConArmMaterial asMaterial();
    
    @ZenGetter("name")
    String getName();
    
    @ZenGetter("displayName")
    String getDisplayName();
}
