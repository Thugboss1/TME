// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.integration.crafttweaker;

import stanhebben.zenscript.annotations.ZenMethod;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import me.bob302.modulardecorations.common.crafting.requirment.RequirementAnimation;
import hellfirepvp.modularmachinery.common.integration.crafttweaker.RecipePrimer;
import stanhebben.zenscript.annotations.ZenExpansion;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenExpansion("mods.modularmachinery.RecipePrimer")
public class AnimationPrimer
{
    @ZenMethod
    public static RecipePrimer applyAnimation(final RecipePrimer primer) {
        primer.appendComponent((ComponentRequirement)new RequirementAnimation());
        return primer;
    }
}
