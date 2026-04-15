// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.crafting.requirment;

import me.bob302.modulardecorations.common.crafting.requirment.types.RequirmentTypeAnimation;
import net.minecraft.util.ResourceLocation;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementType;
import java.util.ArrayList;

public class ModularDecorationRequirements
{
    public static ArrayList<RequirementType> REQUIREMENTS;
    public static final ResourceLocation KEY_REQUIREMENT_ANIMATION;
    
    public static void initRequirements() {
        registerRequirement(new RequirmentTypeAnimation(), ModularDecorationRequirements.KEY_REQUIREMENT_ANIMATION);
    }
    
    public static void registerRequirement(final RequirementType requirement, final ResourceLocation name) {
        requirement.setRegistryName(name);
        ModularDecorationRequirements.REQUIREMENTS.add(requirement);
    }
    
    static {
        ModularDecorationRequirements.REQUIREMENTS = new ArrayList<RequirementType>();
        KEY_REQUIREMENT_ANIMATION = new ResourceLocation("modulardecorations", "animation");
    }
}
