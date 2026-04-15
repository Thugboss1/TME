// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting;

import net.minecraft.util.ResourceLocation;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementType;
import java.util.Iterator;
import java.util.List;
import hellfirepvp.modularmachinery.ModularMachinery;
import net.minecraftforge.fml.common.Loader;
import hellfirepvp.modularmachinery.common.lib.RegistriesMM;
import java.util.ArrayList;

public class IntegrationTypeHelper
{
    public static void filterModIdComponents() {
        final List<ComponentType> removableTypes = new ArrayList<ComponentType>();
        final Iterator iterator = RegistriesMM.COMPONENT_TYPE_REGISTRY.iterator();
        ComponentType type = null;
        while (iterator.hasNext()) {
            type = (ComponentType)iterator.next();
            final String modid = type.requiresModid();
            if (modid != null && !Loader.isModLoaded(modid)) {
                ModularMachinery.log.info("[Modular Machinery] Removing componentType " + type.getRegistryName() + " because " + modid + " is not loaded!");
                removableTypes.add(type);
            }
        }
        RegistriesMM.COMPONENT_TYPE_REGISTRY.unfreeze();
        removableTypes.forEach(type -> {
            final ComponentType componentType = (ComponentType)RegistriesMM.COMPONENT_TYPE_REGISTRY.remove(type.getRegistryName());
        });
    }
    
    public static void filterModIdRequirementTypes() {
        final List<RequirementType<?, ?>> removableTypes = new ArrayList<RequirementType<?, ?>>();
        final Iterator iterator = RegistriesMM.REQUIREMENT_TYPE_REGISTRY.iterator();
        RequirementType<?, ?> type = null;
        while (iterator.hasNext()) {
            type = (RequirementType<?, ?>)iterator.next();
            final String modid = type.requiresModid();
            if (modid != null && !Loader.isModLoaded(modid)) {
                ModularMachinery.log.info("[Modular Machinery] Removing requirementType " + type.getRegistryName() + " because " + modid + " is not loaded!");
                removableTypes.add(type);
            }
        }
        RegistriesMM.REQUIREMENT_TYPE_REGISTRY.unfreeze();
        removableTypes.forEach(type -> {
            final RequirementType requirementType = (RequirementType)RegistriesMM.REQUIREMENT_TYPE_REGISTRY.remove(type.getRegistryName());
        });
    }
    
    public static RequirementType<?, ?> searchRequirementType(final String name) {
        for (final RequirementType<?, ?> type : RegistriesMM.REQUIREMENT_TYPE_REGISTRY) {
            final ResourceLocation key = type.getRegistryName();
            if (key.func_110623_a().equalsIgnoreCase(name)) {
                return type;
            }
        }
        return null;
    }
}
