// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thaumcraft.handlers.aspects;

import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ModOnly("thaumcraft")
@ZenClass("thaumcraft.aspect.CTAspectStack")
public class CTAspectStack
{
    private final CTAspect internal;
    private final int amount;
    
    public CTAspectStack(final CTAspect internal, final int amount) {
        this.internal = internal;
        this.amount = amount;
    }
    
    @ZenOperator(OperatorType.MUL)
    @ZenMethod
    public CTAspectStack setAmount(final int amount) {
        return new CTAspectStack(this.internal, amount);
    }
    
    @ZenGetter("internal")
    public CTAspect getInternal() {
        return this.internal;
    }
    
    @ZenGetter("amount")
    public int getAmount() {
        return this.amount;
    }
}
