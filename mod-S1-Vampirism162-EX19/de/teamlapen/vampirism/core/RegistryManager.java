// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.core;

import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.entity.player.skills.SkillEvent;
import de.teamlapen.vampirism.player.hunter.skills.HunterSkills;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.world.biome.Biome;
import de.teamlapen.vampirism.entity.action.EntityActions;
import de.teamlapen.vampirism.api.entity.actions.IEntityAction;
import net.minecraftforge.registries.ObjectHolderRegistry;
import de.teamlapen.vampirism.player.hunter.actions.HunterActions;
import net.minecraftforge.registries.IForgeRegistry;
import de.teamlapen.vampirism.player.vampire.actions.VampireActions;
import de.teamlapen.vampirism.api.entity.player.actions.IAction;
import net.minecraft.util.SoundEvent;
import de.teamlapen.vampirism.player.vampire.skills.VampireSkills;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import net.minecraft.potion.Potion;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.event.FMLStateEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.client.core.RegistryManagerClient;
import de.teamlapen.lib.lib.util.IInitListener;

public class RegistryManager implements IInitListener
{
    @SideOnly(Side.CLIENT)
    private static RegistryManagerClient registryManagerClient;
    
    @SideOnly(Side.CLIENT)
    public static void setupClientRegistryManager() {
        RegistryManager.registryManagerClient = new RegistryManagerClient();
        MinecraftForge.EVENT_BUS.register((Object)RegistryManager.registryManagerClient);
    }
    
    @SideOnly(Side.CLIENT)
    public static RegistryManagerClient getRegistryManagerClient() {
        return RegistryManager.registryManagerClient;
    }
    
    @SubscribeEvent
    public void onBuildRegistries(final RegistryEvent.NewRegistry event) {
        VampirismRegistries.init();
    }
    
    @Override
    public void onInitStep(final Step step, final FMLStateEvent event) {
        switch (step) {
            case INIT: {
                ModBlocks.registerCraftingRecipes();
                ModItems.registerCraftingRecipes();
                ModItems.registerBloodConversionRates();
                ModVillages.init();
                ModAdvancements.registerAdvancements();
                ModParticles.init();
                break;
            }
            case PRE_INIT: {
                ModFluids.registerFluids();
                ModEntities.registerConvertibles();
                ModEntities.registerCustomExtendedCreatures();
                break;
            }
            case POST_INIT: {
                if (ModPotions.checkNightVision()) {
                    ModPotions.fixNightVisionPotionTypes();
                    break;
                }
                break;
            }
        }
    }
    
    @SubscribeEvent
    public void onMissingMappingsEntity(final RegistryEvent.MissingMappings<EntityEntry> event) {
        for (final RegistryEvent.MissingMappings.Mapping<EntityEntry> m : event.getMappings()) {
            ModEntities.fixMapping(m);
        }
    }
    
    @SubscribeEvent
    public void onMissingMappingsBlock(final RegistryEvent.MissingMappings<Block> event) {
        for (final RegistryEvent.MissingMappings.Mapping<Block> m : event.getMappings()) {
            ModBlocks.fixMapping(m);
        }
    }
    
    @SubscribeEvent
    public void onMissingMappingsItem(final RegistryEvent.MissingMappings<Item> event) {
        for (final RegistryEvent.MissingMappings.Mapping<Item> m : event.getMappings()) {
            if (!ModItems.fixMapping(m)) {
                ModBlocks.fixMappingItemBlock(m);
            }
        }
    }
    
    @SubscribeEvent
    public void onMissingMappingsPotion(final RegistryEvent.MissingMappings<Potion> event) {
        for (final RegistryEvent.MissingMappings.Mapping<Potion> m : event.getMappings()) {
            ModPotions.fixMapping(m);
        }
    }
    
    @SubscribeEvent
    public void onMissingMappingsSkill(final RegistryEvent.MissingMappings<ISkill> event) {
        for (final RegistryEvent.MissingMappings.Mapping<ISkill> m : event.getMappings()) {
            VampireSkills.fixMapping(m);
        }
    }
    
    @SubscribeEvent
    public void onMissingMappingsSoundEvent(final RegistryEvent.MissingMappings<SoundEvent> event) {
        for (final RegistryEvent.MissingMappings.Mapping<SoundEvent> m : event.getMappings()) {
            m.ignore();
        }
    }
    
    @SubscribeEvent
    public void onRegisterActions(final RegistryEvent.Register<IAction> event) {
        VampireActions.registerDefaultActions((IForgeRegistry<IAction>)event.getRegistry());
        HunterActions.registerDefaultActions((IForgeRegistry<IAction>)event.getRegistry());
        ObjectHolderRegistry.INSTANCE.applyObjectHolders();
    }
    
    @SubscribeEvent
    public void onRegisterEntityActions(final RegistryEvent.Register<IEntityAction> event) {
        EntityActions.registerDefaultActions((IForgeRegistry<IEntityAction>)event.getRegistry());
    }
    
    @SubscribeEvent
    public void onRegisterBiomes(final RegistryEvent.Register<Biome> event) {
        ModBiomes.registerBiomes((IForgeRegistry<Biome>)event.getRegistry());
    }
    
    @SubscribeEvent
    public void onRegisterBlocks(final RegistryEvent.Register<Block> event) {
        ModBlocks.registerBlocks((IForgeRegistry<Block>)event.getRegistry());
    }
    
    @SubscribeEvent
    public void onRegisterEnchantments(final RegistryEvent.Register<Enchantment> event) {
        ModEnchantments.registerEnchantments((IForgeRegistry<Enchantment>)event.getRegistry());
    }
    
    @SubscribeEvent
    public void onRegisterEntities(final RegistryEvent.Register<EntityEntry> event) {
        ModEntities.registerEntities((IForgeRegistry<EntityEntry>)event.getRegistry());
    }
    
    @SubscribeEvent
    public void onRegisterItems(final RegistryEvent.Register<Item> event) {
        ModItems.registerItems((IForgeRegistry<Item>)event.getRegistry());
        ModBlocks.registerItemBlocks((IForgeRegistry<Item>)event.getRegistry());
    }
    
    @SubscribeEvent
    public void onRegisterPotions(final RegistryEvent.Register<Potion> event) {
        ModPotions.registerPotions((IForgeRegistry<Potion>)event.getRegistry());
    }
    
    @SubscribeEvent
    public void onRegisterProfessions(final RegistryEvent.Register<VillagerRegistry.VillagerProfession> event) {
        ModVillages.registerProfessions((IForgeRegistry<VillagerRegistry.VillagerProfession>)event.getRegistry());
    }
    
    @SubscribeEvent
    public void onRegisterRecipe(final RegistryEvent.Register<IRecipe> event) {
        ModRecipes.registerRecipes((IForgeRegistry<IRecipe>)event.getRegistry());
    }
    
    @SubscribeEvent
    public void onRegisterSkills(final RegistryEvent.Register<ISkill> event) {
        HunterSkills.registerHunterSkills((IForgeRegistry<ISkill>)event.getRegistry());
        VampireSkills.registerVampireSkills((IForgeRegistry<ISkill>)event.getRegistry());
    }
    
    @SubscribeEvent
    public void onRegisterSounds(final RegistryEvent.Register<SoundEvent> event) {
        ModSounds.registerSounds((IForgeRegistry<SoundEvent>)event.getRegistry());
    }
    
    @SubscribeEvent
    public void onSkillNodeCreated(final SkillEvent.CreatedNode event) {
        if (event.getNode().isRoot()) {
            if (event.getNode().getFaction().equals(VReference.HUNTER_FACTION)) {
                HunterSkills.buildSkillTree(event.getNode());
            }
            else if (event.getNode().getFaction().equals(VReference.VAMPIRE_FACTION)) {
                VampireSkills.buildSkillTree(event.getNode());
            }
        }
    }
}
