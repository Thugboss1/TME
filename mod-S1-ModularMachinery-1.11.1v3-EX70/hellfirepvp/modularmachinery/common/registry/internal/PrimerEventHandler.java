// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.registry.internal;

import java.util.List;
import hellfirepvp.modularmachinery.common.registry.RegistryRequirementTypes;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementType;
import hellfirepvp.modularmachinery.common.registry.RegistryRequirementTips;
import hellfirepvp.modularmachinery.common.crafting.tooltip.RequirementTip;
import hellfirepvp.modularmachinery.common.registry.RegistryComponentTypes;
import hellfirepvp.modularmachinery.common.crafting.ComponentType;
import hellfirepvp.modularmachinery.common.registry.RegistryRecipeAdapters;
import hellfirepvp.modularmachinery.common.crafting.adapter.RecipeAdapter;
import hellfirepvp.modularmachinery.common.registry.RegistryBlocks;
import net.minecraft.block.Block;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import hellfirepvp.modularmachinery.common.registry.RegistryItems;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import hellfirepvp.modularmachinery.common.registry.RegistryRegistries;
import net.minecraftforge.event.RegistryEvent;

public class PrimerEventHandler
{
    private final InternalRegistryPrimer registry;
    
    public PrimerEventHandler(final InternalRegistryPrimer registry) {
        this.registry = registry;
    }
    
    @SubscribeEvent
    public void registerRegistries(final RegistryEvent.NewRegistry event) {
        RegistryRegistries.buildRegistries();
    }
    
    @SubscribeEvent
    public void registerItems(final RegistryEvent.Register<Item> event) {
        this.registry.wipe(event.getGenericType());
        RegistryItems.initialize();
        this.fillRegistry(event.getRegistry().getRegistrySuperType(), (net.minecraftforge.registries.IForgeRegistry<IForgeRegistryEntry>)event.getRegistry());
    }
    
    @SubscribeEvent
    public void registerBlocks(final RegistryEvent.Register<Block> event) {
        this.registry.wipe(event.getGenericType());
        RegistryBlocks.initialize();
        this.fillRegistry(event.getRegistry().getRegistrySuperType(), (net.minecraftforge.registries.IForgeRegistry<IForgeRegistryEntry>)event.getRegistry());
    }
    
    @SubscribeEvent
    public void registerAdapters(final RegistryEvent.Register<RecipeAdapter> event) {
        this.registry.wipe(event.getGenericType());
        RegistryRecipeAdapters.initialize();
        this.fillRegistry(event.getRegistry().getRegistrySuperType(), (net.minecraftforge.registries.IForgeRegistry<IForgeRegistryEntry>)event.getRegistry());
    }
    
    @SubscribeEvent
    public void registerComponentTypes(final RegistryEvent.Register<ComponentType> event) {
        this.registry.wipe(event.getGenericType());
        RegistryComponentTypes.initialize();
        this.fillRegistry(event.getRegistry().getRegistrySuperType(), (net.minecraftforge.registries.IForgeRegistry<IForgeRegistryEntry>)event.getRegistry());
    }
    
    @SubscribeEvent
    public void registerRequirementTips(final RegistryEvent.Register<RequirementTip> event) {
        this.registry.wipe(event.getGenericType());
        RegistryRequirementTips.initialize();
        this.fillRegistry(event.getRegistry().getRegistrySuperType(), (net.minecraftforge.registries.IForgeRegistry<IForgeRegistryEntry>)event.getRegistry());
    }
    
    @SubscribeEvent
    public void registerComponentRequirementTypes(final RegistryEvent.Register event) {
        if (RequirementType.class != event.getGenericType()) {
            return;
        }
        this.registry.wipe(event.getGenericType());
        RegistryRequirementTypes.initialize();
        this.fillRegistry(event.getRegistry().getRegistrySuperType(), (net.minecraftforge.registries.IForgeRegistry<IForgeRegistryEntry>)event.getRegistry());
    }
    
    private <T extends IForgeRegistryEntry<T>> void fillRegistry(final Class<T> registrySuperType, final IForgeRegistry<T> forgeRegistry) {
        final List<?> entries = this.registry.getEntries(registrySuperType);
        if (entries != null) {
            entries.forEach(e -> forgeRegistry.register((IForgeRegistryEntry)e));
        }
    }
}
