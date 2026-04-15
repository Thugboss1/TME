// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.crafting.requirment.types;

import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import com.google.gson.JsonObject;
import hellfirepvp.modularmachinery.common.machine.IOType;
import me.bob302.modulardecorations.common.crafting.requirment.RequirementAnimation;
import me.bob302.modulardecorations.common.integration.jei.ingredient.Animation;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementType;

public class RequirmentTypeAnimation extends RequirementType<Animation, RequirementAnimation>
{
    public ComponentRequirement<Animation, ? extends RequirementType<Animation, RequirementAnimation>> createRequirement(final IOType type, final JsonObject json) {
        return (ComponentRequirement<Animation, ? extends RequirementType<Animation, RequirementAnimation>>)new RequirementAnimation();
    }
    
    public String requiresModid() {
        return null;
    }
}
