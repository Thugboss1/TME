// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.lib;

import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementDuration;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementTypeGas;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementTypeEnergy;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementTypeFluid;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementTypeItem;
import net.minecraft.util.ResourceLocation;

public class RequirementTypesMM
{
    public static final ResourceLocation KEY_REQUIREMENT_ITEM;
    public static final ResourceLocation KEY_REQUIREMENT_FLUID;
    public static final ResourceLocation KEY_REQUIREMENT_GAS;
    public static final ResourceLocation KEY_REQUIREMENT_ENERGY;
    public static RequirementTypeItem REQUIREMENT_ITEM;
    public static RequirementTypeFluid REQUIREMENT_FLUID;
    public static RequirementTypeEnergy REQUIREMENT_ENERGY;
    public static RequirementTypeGas REQUIREMENT_GAS;
    public static final ResourceLocation KEY_REQUIREMENT_DURATION;
    public static RequirementDuration REQUIREMENT_DURATION;
    
    private RequirementTypesMM() {
    }
    
    static {
        KEY_REQUIREMENT_ITEM = new ResourceLocation("modularmachinery", "item");
        KEY_REQUIREMENT_FLUID = new ResourceLocation("modularmachinery", "fluid");
        KEY_REQUIREMENT_GAS = new ResourceLocation("modularmachinery", "gas");
        KEY_REQUIREMENT_ENERGY = new ResourceLocation("modularmachinery", "energy");
        KEY_REQUIREMENT_DURATION = new ResourceLocation("modularmachinery", "duration");
    }
}
