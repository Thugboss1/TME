// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api;

import com.google.common.collect.Sets;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.village.Village;
import net.minecraft.entity.EntityCreature;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.api.entity.actions.IEntityActionManager;
import de.teamlapen.vampirism.api.entity.player.actions.IActionManager;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillManager;
import java.util.Set;
import de.teamlapen.vampirism.api.items.IAlchemicalCauldronCraftingManager;
import de.teamlapen.vampirism.api.world.IGarlicChunkHandler;
import de.teamlapen.vampirism.api.items.IBloodPotionRegistry;
import de.teamlapen.vampirism.api.items.IHunterWeaponCraftingManager;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampireVisionRegistry;
import de.teamlapen.vampirism.api.entity.IVampirismEntityRegistry;
import de.teamlapen.vampirism.api.entity.ISundamageRegistry;
import de.teamlapen.vampirism.api.entity.factions.IFactionRegistry;
import de.teamlapen.vampirism.api.world.IVampirismVillage;
import de.teamlapen.vampirism.api.entity.factions.IFactionPlayerHandler;
import net.minecraftforge.common.capabilities.CapabilityInject;
import de.teamlapen.vampirism.api.entity.IExtendedCreatureVampirism;
import net.minecraftforge.common.capabilities.Capability;

public class VampirismAPI
{
    @CapabilityInject(IExtendedCreatureVampirism.class)
    private static final Capability<IExtendedCreatureVampirism> CAP_CREATURE;
    @CapabilityInject(IFactionPlayerHandler.class)
    private static final Capability<IFactionPlayerHandler> CAP_FACTION_HANDLER_PLAYER;
    @CapabilityInject(IVampirismVillage.class)
    private static final Capability<IVampirismVillage> CAP_VILLAGE;
    private static IFactionRegistry factionRegistry;
    private static ISundamageRegistry sundamageRegistry;
    private static IVampirismEntityRegistry entityRegistry;
    private static IVampireVisionRegistry vampireVisionRegistry;
    private static IHunterWeaponCraftingManager weaponCraftingManager;
    private static IBloodPotionRegistry bloodPotionRegistry;
    private static IGarlicChunkHandler.Provider garlicHandlerProvider;
    private static IAlchemicalCauldronCraftingManager alchemicalCauldronCraftingManager;
    private static Set<Integer> worldGenDimensions;
    private static ISkillManager skillManager;
    private static IActionManager actionManager;
    private static IEntityActionManager entityActionManager;
    
    public static ISkillManager skillManager() {
        return VampirismAPI.skillManager;
    }
    
    public static IActionManager actionManager() {
        return VampirismAPI.actionManager;
    }
    
    public static IEntityActionManager entityActionManager() {
        return VampirismAPI.entityActionManager;
    }
    
    public static IVampireVisionRegistry vampireVisionRegistry() {
        return VampirismAPI.vampireVisionRegistry;
    }
    
    public static IFactionRegistry factionRegistry() {
        return VampirismAPI.factionRegistry;
    }
    
    public static ISundamageRegistry sundamageRegistry() {
        return VampirismAPI.sundamageRegistry;
    }
    
    public static IVampirismEntityRegistry entityRegistry() {
        return VampirismAPI.entityRegistry;
    }
    
    @Deprecated
    public static IVampirismEntityRegistry biteableRegistry() {
        return VampirismAPI.entityRegistry;
    }
    
    public static IHunterWeaponCraftingManager weaponCraftingManager() {
        return VampirismAPI.weaponCraftingManager;
    }
    
    public static IBloodPotionRegistry bloodPotionRegistry() {
        return VampirismAPI.bloodPotionRegistry;
    }
    
    public static IAlchemicalCauldronCraftingManager alchemicalCauldronCraftingManager() {
        return VampirismAPI.alchemicalCauldronCraftingManager;
    }
    
    public static void addDimensionForWorldgen(final int id) {
        VampirismAPI.worldGenDimensions.add(id);
    }
    
    public static void removeDimensionFromWorldgen(final int id) {
        VampirismAPI.worldGenDimensions.remove(id);
    }
    
    public static boolean isWorldGenEnabledFor(final int dim) {
        return VampirismAPI.worldGenDimensions.contains(dim);
    }
    
    public static void setUpRegistries(final IFactionRegistry factionReg, final ISundamageRegistry sundamageReg, final IVampirismEntityRegistry biteableReg, final IActionManager actionMan, final ISkillManager skillMan, final IVampireVisionRegistry vampireVisionReg, final IBloodPotionRegistry bloodPotionReg, final IEntityActionManager entityActionMan) {
        VampirismAPI.factionRegistry = factionReg;
        VampirismAPI.sundamageRegistry = sundamageReg;
        VampirismAPI.entityRegistry = biteableReg;
        VampirismAPI.actionManager = actionMan;
        VampirismAPI.skillManager = skillMan;
        VampirismAPI.vampireVisionRegistry = vampireVisionReg;
        VampirismAPI.bloodPotionRegistry = bloodPotionReg;
        VampirismAPI.entityActionManager = entityActionMan;
    }
    
    public static void setUpAccessors(final IHunterWeaponCraftingManager weaponCraftingMan, final IGarlicChunkHandler.Provider garlicChunkHandlerProv, final IAlchemicalCauldronCraftingManager alchemicalCauldronCraftingMan) {
        VampirismAPI.weaponCraftingManager = weaponCraftingMan;
        VampirismAPI.garlicHandlerProvider = garlicChunkHandlerProv;
        VampirismAPI.alchemicalCauldronCraftingManager = alchemicalCauldronCraftingMan;
    }
    
    public static IFactionPlayerHandler getFactionPlayerHandler(final EntityPlayer player) {
        return (IFactionPlayerHandler)player.getCapability((Capability)VampirismAPI.CAP_FACTION_HANDLER_PLAYER, (EnumFacing)null);
    }
    
    public static IExtendedCreatureVampirism getExtendedCreatureVampirism(final EntityCreature creature) {
        return (IExtendedCreatureVampirism)creature.getCapability((Capability)VampirismAPI.CAP_CREATURE, (EnumFacing)null);
    }
    
    public static IVampirismVillage getVampirismVillage(final Village village) {
        return (IVampirismVillage)village.getCapability((Capability)VampirismAPI.CAP_VILLAGE, (EnumFacing)null);
    }
    
    @Nonnull
    public static IGarlicChunkHandler getGarlicChunkHandler(final World world) {
        return VampirismAPI.garlicHandlerProvider.getHandler(world);
    }
    
    static {
        CAP_CREATURE = null;
        CAP_FACTION_HANDLER_PLAYER = null;
        CAP_VILLAGE = null;
        VampirismAPI.worldGenDimensions = Sets.newHashSet();
    }
}
