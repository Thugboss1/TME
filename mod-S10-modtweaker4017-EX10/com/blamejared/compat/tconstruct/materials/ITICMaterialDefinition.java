// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.tconstruct.materials;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("modtweaker.tconstruct.ITICMaterialDefinition")
@ZenRegister
public interface ITICMaterialDefinition
{
    @ZenGetter("stack")
    ITICMaterial asMaterial();
    
    @ZenGetter("name")
    String getName();
    
    @ZenGetter("displayName")
    String getDisplayName();
}
