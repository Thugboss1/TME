// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.fluids.fluid;

import net.minecraft.util.ResourceLocation;
import com.rwtema.extrautils2.fluids.XUFluid;

public class FluidDemonAcid extends XUFluid
{
    public static ResourceLocation TEXTURE;
    
    public FluidDemonAcid(final String fluidName, final ResourceLocation still, final ResourceLocation flowing) {
        super("Demon Acid", "demon_acid", FluidDemonAcid.TEXTURE, FluidDemonAcid.TEXTURE);
    }
    
    static {
        FluidDemonAcid.TEXTURE = new ResourceLocation("extrautils2:plasma");
    }
}
