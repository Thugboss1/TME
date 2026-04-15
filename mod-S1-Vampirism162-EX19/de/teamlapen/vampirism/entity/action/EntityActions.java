// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.action;

import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.api.entity.EntityClassType;
import de.teamlapen.vampirism.api.entity.actions.EntityActionTier;
import de.teamlapen.vampirism.api.entity.actions.IEntityAction;
import net.minecraftforge.registries.IForgeRegistry;
import de.teamlapen.vampirism.entity.action.vampire.IgnoreSunDamageEntityAction;
import de.teamlapen.vampirism.entity.action.hunter.GarlicAOFEntityAction;
import de.teamlapen.vampirism.entity.action.vampire.SunscreenEntityAction;
import de.teamlapen.vampirism.entity.action.vampire.DarkProjectileEntityAction;
import de.teamlapen.vampirism.entity.action.vampire.BatsSpawnEntityAction;
import de.teamlapen.vampirism.entity.action.vampire.SpeedEntityAction;
import de.teamlapen.vampirism.entity.action.vampire.RegenerationEntityAction;
import de.teamlapen.vampirism.entity.action.vampire.RegenerationAOFEntityAction;
import de.teamlapen.vampirism.entity.action.vampire.HealEntityAction;
import de.teamlapen.vampirism.entity.action.vampire.InvisibleEntityAction;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("vampirism")
public class EntityActions
{
    public static final InvisibleEntityAction<?> entity_invisible;
    public static final HealEntityAction<?> entity_heal;
    public static final RegenerationAOFEntityAction<?> entity_regeneration_areaofeffect;
    public static final RegenerationEntityAction<?> entity_regeneration;
    public static final SpeedEntityAction<?> entity_speed;
    public static final BatsSpawnEntityAction<?> entity_bat_spawn;
    public static final DarkProjectileEntityAction<?> entity_dark_projectile;
    public static final SunscreenEntityAction<?> entity_sunscreen;
    public static final GarlicAOFEntityAction<?> entity_garlic_areaofeffect;
    public static final IgnoreSunDamageEntityAction<?> entity_ignoresundamage;
    
    public static void registerDefaultActions(final IForgeRegistry<IEntityAction> registry) {
        registry.register(new InvisibleEntityAction(EntityActionTier.Medium, new EntityClassType[] { EntityClassType.Assassin }).setRegistryName("vampirism", "entity_invisible"));
        registry.register(new HealEntityAction(EntityActionTier.High, new EntityClassType[] { EntityClassType.Fighter }).setRegistryName("vampirism", "entity_heal"));
        registry.register(new RegenerationAOFEntityAction(EntityActionTier.Medium, new EntityClassType[] { EntityClassType.Support }).setRegistryName("vampirism", "entity_regeneration_areaofeffect"));
        registry.register(new RegenerationEntityAction(EntityActionTier.Medium, new EntityClassType[] { EntityClassType.Fighter }).setRegistryName("vampirism", "entity_regeneration"));
        registry.register(new SpeedEntityAction(EntityActionTier.Medium, new EntityClassType[] { EntityClassType.Assassin, EntityClassType.Fighter }).setRegistryName("vampirism", "entity_speed"));
        registry.register(new BatsSpawnEntityAction(EntityActionTier.Medium, new EntityClassType[] { EntityClassType.Caster }).setRegistryName("vampirism", "entity_bat_spawn"));
        registry.register(new DarkProjectileEntityAction(EntityActionTier.High, new EntityClassType[] { EntityClassType.Caster }).setRegistryName("vampirism", "entity_dark_projectile"));
        registry.register(new SunscreenEntityAction(EntityActionTier.Medium, new EntityClassType[] { EntityClassType.Tank }).setRegistryName("vampirism", "entity_sunscreen"));
        registry.register(new GarlicAOFEntityAction(EntityActionTier.High, new EntityClassType[] { EntityClassType.Caster }).setRegistryName("vampirism", "entity_garlic_areaofeffect"));
        registry.register(new IgnoreSunDamageEntityAction(EntityActionTier.High, new EntityClassType[] { EntityClassType.Fighter }).setRegistryName("vampirism", "entity_ignoresundamage"));
    }
    
    static {
        entity_invisible = UtilLib.getNull();
        entity_heal = UtilLib.getNull();
        entity_regeneration_areaofeffect = UtilLib.getNull();
        entity_regeneration = UtilLib.getNull();
        entity_speed = UtilLib.getNull();
        entity_bat_spawn = UtilLib.getNull();
        entity_dark_projectile = UtilLib.getNull();
        entity_sunscreen = UtilLib.getNull();
        entity_garlic_areaofeffect = UtilLib.getNull();
        entity_ignoresundamage = UtilLib.getNull();
    }
}
