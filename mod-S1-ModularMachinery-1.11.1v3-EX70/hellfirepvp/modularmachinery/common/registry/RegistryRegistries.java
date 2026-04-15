// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.registry;

import net.minecraftforge.registries.ForgeRegistry;
import net.minecraftforge.registries.RegistryBuilder;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.RegistryManager;
import hellfirepvp.modularmachinery.common.crafting.tooltip.RequirementTip;
import hellfirepvp.modularmachinery.common.crafting.adapter.RecipeAdapter;
import hellfirepvp.modularmachinery.common.crafting.ComponentType;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementType;
import hellfirepvp.modularmachinery.common.lib.RegistriesMM;

public class RegistryRegistries
{
    private RegistryRegistries() {
    }
    
    public static void buildRegistries() {
        makeRegistry(RegistriesMM.REQUIREMENT_TYPE_REGISTRY_NAME, RequirementType.class).create();
        makeRegistry(RegistriesMM.COMPONENT_TYPE_REGISTRY_NAME, ComponentType.class).create();
        makeRegistry(RegistriesMM.ADAPTER_REGISTRY_NAME, RecipeAdapter.class).create();
        makeRegistry(RegistriesMM.REQUIREMENT_TIPS_REGISTRY_NAME, RequirementTip.class).create();
        RegistriesMM.ADAPTER_REGISTRY = (ForgeRegistry<RecipeAdapter>)RegistryManager.ACTIVE.getRegistry(RegistriesMM.ADAPTER_REGISTRY_NAME);
        RegistriesMM.COMPONENT_TYPE_REGISTRY = (ForgeRegistry<ComponentType>)RegistryManager.ACTIVE.getRegistry(RegistriesMM.COMPONENT_TYPE_REGISTRY_NAME);
        RegistriesMM.REQUIREMENT_TYPE_REGISTRY = (ForgeRegistry<RequirementType<?, ?>>)RegistryManager.ACTIVE.getRegistry(RegistriesMM.REQUIREMENT_TYPE_REGISTRY_NAME);
        RegistriesMM.REQUIREMENT_TIPS_REGISTRY = (ForgeRegistry<RequirementTip>)RegistryManager.ACTIVE.getRegistry(RegistriesMM.REQUIREMENT_TIPS_REGISTRY_NAME);
    }
    
    private static <T extends IForgeRegistryEntry<T>> RegistryBuilder<T> makeRegistry(final ResourceLocation name, final Class<T> type) {
        return (RegistryBuilder<T>)new RegistryBuilder().setName(name).setType((Class)type).setMaxID(32767).disableSaving().allowModification();
    }
}
