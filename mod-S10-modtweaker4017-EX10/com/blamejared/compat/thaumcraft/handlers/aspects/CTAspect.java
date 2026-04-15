// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thaumcraft.handlers.aspects;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import thaumcraft.api.aspects.Aspect;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ModOnly("thaumcraft")
@ZenClass("thaumcraft.aspect.CTAspect")
public class CTAspect
{
    private final Aspect internal;
    
    public CTAspect(final Aspect internal) {
        this.internal = internal;
    }
    
    @ZenGetter("name")
    public String getName() {
        return this.internal.getName();
    }
    
    @ZenSetter("chatColour")
    public void setChatColour(final String chatColour) {
        this.internal.setChatcolor(chatColour);
    }
    
    @ZenGetter("chatColour")
    public String getChatColour() {
        return this.internal.getChatcolor();
    }
    
    public Aspect getInternal() {
        return this.internal;
    }
}
