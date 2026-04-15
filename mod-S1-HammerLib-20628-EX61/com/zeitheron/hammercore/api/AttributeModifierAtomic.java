// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api;

import java.util.UUID;
import java.util.function.DoubleSupplier;
import net.minecraft.entity.ai.attributes.AttributeModifier;

public class AttributeModifierAtomic extends AttributeModifier
{
    public final DoubleSupplier amountGet;
    
    public AttributeModifierAtomic(final UUID idIn, final String nameIn, final DoubleSupplier amountIn, final int operationIn) {
        super(idIn, nameIn, amountIn.getAsDouble(), operationIn);
        this.amountGet = amountIn;
    }
    
    public double func_111164_d() {
        return this.amountGet.getAsDouble();
    }
}
