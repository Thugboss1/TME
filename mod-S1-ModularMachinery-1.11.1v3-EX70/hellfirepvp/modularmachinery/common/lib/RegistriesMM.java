// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.lib;

import hellfirepvp.modularmachinery.common.crafting.tooltip.RequirementTip;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementType;
import hellfirepvp.modularmachinery.common.crafting.ComponentType;
import hellfirepvp.modularmachinery.common.crafting.adapter.RecipeAdapter;
import net.minecraftforge.registries.ForgeRegistry;
import net.minecraft.util.ResourceLocation;

public class RegistriesMM
{
    public static ResourceLocation ADAPTER_REGISTRY_NAME;
    public static ResourceLocation COMPONENT_TYPE_REGISTRY_NAME;
    public static ResourceLocation REQUIREMENT_TYPE_REGISTRY_NAME;
    public static ResourceLocation REQUIREMENT_TIPS_REGISTRY_NAME;
    public static ForgeRegistry<RecipeAdapter> ADAPTER_REGISTRY;
    public static ForgeRegistry<ComponentType> COMPONENT_TYPE_REGISTRY;
    public static ForgeRegistry<RequirementType<?, ?>> REQUIREMENT_TYPE_REGISTRY;
    public static ForgeRegistry<RequirementTip> REQUIREMENT_TIPS_REGISTRY;
    
    private RegistriesMM() {
    }
    
    static {
        RegistriesMM.ADAPTER_REGISTRY_NAME = new ResourceLocation("modularmachinery", "recipeadapters");
        RegistriesMM.COMPONENT_TYPE_REGISTRY_NAME = new ResourceLocation("modularmachinery", "componenttypes");
        RegistriesMM.REQUIREMENT_TYPE_REGISTRY_NAME = new ResourceLocation("modularmachinery", "requirementtypes");
        RegistriesMM.REQUIREMENT_TIPS_REGISTRY_NAME = new ResourceLocation("modularmachinery", "requirementtips");
    }
}
