// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.core;

import com.google.common.collect.Maps;
import java.util.ArrayList;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.entity.EntitySpawnPlacementRegistry;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTBase;
import de.teamlapen.vampirism.util.REFERENCE;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.datafix.IFixableData;
import java.util.Iterator;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.init.Biomes;
import java.util.Collection;
import com.google.common.collect.Lists;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraft.world.biome.Biome;
import de.teamlapen.vampirism.entity.hunter.EntityHunterTrainerDummy;
import de.teamlapen.vampirism.entity.vampire.EntityVampireFactionVillager;
import de.teamlapen.vampirism.entity.hunter.EntityHunterFactionVillager;
import de.teamlapen.vampirism.entity.EntitySoulOrb;
import de.teamlapen.vampirism.entity.EntityDarkBloodProjectile;
import de.teamlapen.vampirism.entity.special.EntityDraculaHalloween;
import de.teamlapen.vampirism.entity.EntityThrowableItem;
import de.teamlapen.vampirism.entity.EntityAreaParticleCloud;
import de.teamlapen.vampirism.entity.EntityCrossbowArrow;
import de.teamlapen.vampirism.entity.hunter.EntityAggressiveVillager;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.entity.vampire.EntityAdvancedVampire;
import de.teamlapen.vampirism.entity.vampire.EntityDummyBittenAnimal;
import de.teamlapen.vampirism.entity.minions.vampire.EntityVampireMinionSaveable;
import de.teamlapen.vampirism.entity.vampire.EntityVampireBaron;
import de.teamlapen.vampirism.entity.hunter.EntityAdvancedHunter;
import de.teamlapen.vampirism.entity.hunter.EntityHunterTrainer;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.entity.EnumCreatureType;
import de.teamlapen.vampirism.entity.vampire.EntityBasicVampire;
import de.teamlapen.vampirism.entity.hunter.EntityBasicHunter;
import de.teamlapen.vampirism.entity.converted.EntityConvertedCreature;
import de.teamlapen.vampirism.entity.EntityGhost;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.entity.EntityLiving;
import de.teamlapen.vampirism.entity.EntityBlindingBat;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.entity.passive.EntityLlama;
import de.teamlapen.vampirism.entity.converted.EntityConvertedVillager;
import net.minecraft.entity.passive.EntityVillager;
import de.teamlapen.vampirism.entity.converted.EntityConvertedSheep;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.monster.EntityPolarBear;
import de.teamlapen.vampirism.api.entity.convertible.IConvertingHandler;
import de.teamlapen.vampirism.entity.converted.EntityConvertedHorse;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.passive.EntityCow;
import de.teamlapen.vampirism.api.entity.IVampirismEntityRegistry;
import de.teamlapen.vampirism.api.VampirismAPI;
import java.util.Map;
import java.util.List;

public class ModEntities
{
    public static final String BASIC_HUNTER_NAME = "vampire_hunter";
    public static final String BASIC_VAMPIRE_NAME = "vampire";
    public static final String DRACULA_NAME = "dracula";
    public static final String GHOST_NAME = "ghost";
    public static final String VAMPIRE_BARON = "vampire_baron";
    public static final String VAMPIRE_MINION_REMOTE_NAME = "vampire_minion_r";
    public static final String VAMPIRE_MINION_SAVEABLE_NAME = "vampire_minion_s";
    public static final String DEAD_MOB_NAME = "dead_mob";
    public static final String BLINDING_BAT_NAME = "blinding_bat";
    public static final String DUMMY_CREATURE = "dummy_creature";
    public static final String PORTAL_GUARD = "portal_guard";
    public static final String CONVERTED_CREATURE = "converted_creature";
    public static final String CONVERTED_SHEEP = "converted_sheep";
    public static final String HUNTER_TRAINER = "hunter_trainer";
    public static final String ADVANCED_HUNTER = "advanced_hunter";
    public static final String ADVANCED_VAMPIRE = "advanced_vampire";
    public static final String CROSSBOW_ARROW = "crossbow_arrow";
    public static final String PARTICLE_CLOUD = "particle_cloud";
    public static final String THROWABLE_ITEM = "throwable_item";
    public static final String SPECIAL_DRACULA_HALLOWEEN = "special_dracula_halloween";
    public static final String DARK_BLOOD_PROJECTILE = "dark_blood_projectile";
    public static final String SOUL_ORB = "soul_orb";
    public static final String VILLAGER_HUNTER_FACTION = "villager_hunter_faction";
    public static final String VILLAGER_VAMPIRE_FACTION = "villager_vampire_faction";
    public static final String VILLAGER_ANGRY = "villager_angry";
    public static final String VILLAGER_CONVERTED = "villager_converted";
    public static final String HUNTER_TRAINER_DUMMY = "hunter_trainer_dummy";
    public static final String HORSE_CONVERTED = "converted_horse";
    public static final List<String> spawnableEntityNames;
    private static final Map<String, String> OLD_TO_NEW_MAP;
    private static int modEntityId;
    
    static void registerCustomExtendedCreatures() {
        final IVampirismEntityRegistry registry = VampirismAPI.entityRegistry();
    }
    
    static void registerConvertibles() {
        final String base = "vampirism:textures/entity/vanilla/%s_overlay.png";
        final IVampirismEntityRegistry registry = VampirismAPI.entityRegistry();
        registry.addConvertible((Class<? extends EntityCreature>)EntityCow.class, String.format(base, "cow"));
        registry.addConvertible((Class<? extends EntityCreature>)EntityPig.class, String.format(base, "pig"));
        registry.addConvertible((Class<? extends EntityCreature>)EntityOcelot.class, String.format(base, "cat"));
        registry.addConvertible((Class<? extends EntityCreature>)EntityHorse.class, String.format(base, "horse"), new EntityConvertedHorse.ConvertingHandler());
        registry.addConvertible((Class<? extends EntityCreature>)EntityPolarBear.class, String.format(base, "polarbear"));
        registry.addConvertible((Class<? extends EntityCreature>)EntityRabbit.class, String.format(base, "rabbit"));
        registry.addConvertible((Class<? extends EntityCreature>)EntitySheep.class, String.format(base, "sheep"), new EntityConvertedSheep.ConvertingHandler());
        registry.addConvertible((Class<? extends EntityCreature>)EntityVillager.class, null, new EntityConvertedVillager.ConvertingHandler());
        registry.addConvertible((Class<? extends EntityCreature>)EntityLlama.class, String.format(base, "llama"));
    }
    
    static void registerEntities(final IForgeRegistry<EntityEntry> registry) {
        final Biome[] biomes = getZombieBiomes();
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityBlindingBat.class, "blinding_bat", "blinding_bat", EntityLiving.SpawnPlacementType.IN_AIR, false).build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityGhost.class, "ghost", "ghost", EntityLiving.SpawnPlacementType.ON_GROUND, true).build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityConvertedCreature.class, "converted_creature", "converted.creature", EntityLiving.SpawnPlacementType.ON_GROUND, false).build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityConvertedSheep.class, "converted_sheep", "converted.sheep", EntityLiving.SpawnPlacementType.ON_GROUND, false).build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityBasicHunter.class, "vampire_hunter", "vampireHunter", EntityLiving.SpawnPlacementType.ON_GROUND, true).build());
        final EntityEntryBuilder<EntityBasicVampire> basicVampire = prepareEntityEntry(EntityBasicVampire.class, "vampire", "vampire", EntityLiving.SpawnPlacementType.ON_GROUND, true);
        addSpawn(basicVampire, EnumCreatureType.MONSTER, Balance.mobProps.VAMPIRE_SPAWN_CHANCE, 1, 2, biomes);
        registry.register((IForgeRegistryEntry)basicVampire.build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityHunterTrainer.class, "hunter_trainer", "hunter_trainer", EntityLiving.SpawnPlacementType.ON_GROUND, true).build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityAdvancedHunter.class, "advanced_hunter", "advanced_hunter", EntityLiving.SpawnPlacementType.ON_GROUND, true).build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityVampireBaron.class, "vampire_baron", "vampireBaron", EntityLiving.SpawnPlacementType.ON_GROUND, true).build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityVampireMinionSaveable.class, "vampire_minion_s", "vampireMinionS", EntityLiving.SpawnPlacementType.ON_GROUND, false).build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityDummyBittenAnimal.class, "dummy_creature", "dummy_creature", EntityLiving.SpawnPlacementType.ON_GROUND, false).build());
        final EntityEntryBuilder<EntityAdvancedVampire> advancedVampire = prepareEntityEntry(EntityAdvancedVampire.class, "advanced_vampire", "advanced_vampire", EntityLiving.SpawnPlacementType.ON_GROUND, true);
        addSpawn(advancedVampire, EnumCreatureType.MONSTER, Balance.mobProps.ADVANCED_VAMPIRE_SPAWN_PROBE, 1, 1, biomes);
        registry.register((IForgeRegistryEntry)advancedVampire.build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityConvertedVillager.class, "villager_converted", "converted.villager", EntityLiving.SpawnPlacementType.ON_GROUND, false).build());
        ModEntities.OLD_TO_NEW_MAP.put(new ResourceLocation("vampirism", "converted_villager").toString(), new ResourceLocation("vampirism", "villager_converted").toString());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityAggressiveVillager.class, "villager_angry", "hunter_villager", EntityLiving.SpawnPlacementType.ON_GROUND, false).build());
        ModEntities.OLD_TO_NEW_MAP.put(new ResourceLocation("vampirism", "hunter_villager").toString(), new ResourceLocation("vampirism", "villager_angry").toString());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityCrossbowArrow.class, "crossbow_arrow", "crossbow_arrow", EntityLiving.SpawnPlacementType.IN_AIR, false).build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityAreaParticleCloud.class, "particle_cloud", "particle_cloud", EntityLiving.SpawnPlacementType.IN_AIR, false).build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityThrowableItem.class, "throwable_item", "throwable_item", EntityLiving.SpawnPlacementType.IN_AIR, false).build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityDraculaHalloween.class, "special_dracula_halloween", null, EntityLiving.SpawnPlacementType.ON_GROUND, false).build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityDarkBloodProjectile.class, "dark_blood_projectile", null, EntityLiving.SpawnPlacementType.IN_AIR, false).build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntitySoulOrb.class, "soul_orb", null, EntityLiving.SpawnPlacementType.ON_GROUND, false).build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityHunterFactionVillager.class, "villager_hunter_faction", null, EntityLiving.SpawnPlacementType.ON_GROUND, false).build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityVampireFactionVillager.class, "villager_vampire_faction", null, EntityLiving.SpawnPlacementType.ON_GROUND, false).build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityHunterTrainerDummy.class, "hunter_trainer_dummy", "hunter_trainer_dummy", EntityLiving.SpawnPlacementType.ON_GROUND, false).build());
        registry.register((IForgeRegistryEntry)prepareEntityEntry(EntityConvertedHorse.class, "converted_horse", null, EntityLiving.SpawnPlacementType.ON_GROUND, false).build());
    }
    
    static Biome[] getZombieBiomes() {
        final List<Biome> allBiomes = ForgeRegistries.BIOMES.getValues();
        final List<Biome> zombieBiomes = Lists.newArrayList();
        zombieBiomes.addAll(allBiomes);
        zombieBiomes.remove(Biomes.field_76789_p);
        zombieBiomes.remove(Biomes.field_76788_q);
        zombieBiomes.remove(Biomes.field_76778_j);
        zombieBiomes.remove(Biomes.field_76779_k);
        final Iterator<Biome> iterator = zombieBiomes.iterator();
        while (iterator.hasNext()) {
            final Biome b = iterator.next();
            if (b != null && !b.func_150562_l().getName().startsWith("net.minecraft.") && !b.func_150562_l().getName().startsWith("de.teamlapen.")) {
                final Iterator<Biome.SpawnListEntry> iterator2 = b.func_76747_a(EnumCreatureType.MONSTER).iterator();
                boolean zombie = false;
                while (iterator2.hasNext()) {
                    if (iterator2.next().field_76300_b.equals(EntityZombie.class)) {
                        zombie = true;
                        break;
                    }
                }
                if (zombie) {
                    continue;
                }
                VampirismMod.log.d("ModEntities", "In biome %s no vampire will spawn", b);
                iterator.remove();
            }
        }
        return zombieBiomes.toArray(new Biome[zombieBiomes.size()]);
    }
    
    public static IFixableData getEntityIDFixer() {
        return (IFixableData)new IFixableData() {
            @Nonnull
            public NBTTagCompound func_188217_a(@Nonnull final NBTTagCompound compound) {
                final String s = ModEntities.OLD_TO_NEW_MAP.get(compound.func_74779_i("id"));
                if (s != null) {
                    compound.func_74778_a("id", s);
                }
                return compound;
            }
            
            public int func_188216_a() {
                return 5;
            }
        };
    }
    
    public static IFixableData getPlayerCapabilityFixer() {
        return (IFixableData)new IFixableData() {
            @Nonnull
            public NBTTagCompound func_188217_a(@Nonnull final NBTTagCompound compound) {
                if (compound.func_74764_b("ForgeCaps")) {
                    final NBTTagCompound caps = compound.func_74775_l("ForgeCaps");
                    if (caps.func_74764_b("vampirism:IVampirePlayer")) {
                        final NBTTagCompound vampire = caps.func_74775_l("vampirism:IVampirePlayer");
                        caps.func_74782_a(REFERENCE.VAMPIRE_PLAYER_KEY.toString(), (NBTBase)vampire);
                        caps.func_82580_o("vampirism:IVampirePlayer");
                    }
                    if (caps.func_74764_b("vampirism:IHunterPlayer")) {
                        final NBTTagCompound vampire = compound.func_74775_l("vampirism:IHunterPlayer");
                        compound.func_74782_a(REFERENCE.HUNTER_PLAYER_KEY.toString(), (NBTBase)vampire);
                        compound.func_82580_o("vampirism:IHunterPlayer");
                    }
                    if (caps.func_74764_b("vampirism:IFactionPlayerHandler")) {
                        final NBTTagCompound vampire = caps.func_74775_l("vampirism:IFactionPlayerHandler");
                        caps.func_74782_a(REFERENCE.FACTION_PLAYER_HANDLER_KEY.toString(), (NBTBase)vampire);
                        caps.func_82580_o("vampirism:IFactionPlayerHandler");
                    }
                }
                return compound;
            }
            
            public int func_188216_a() {
                return 1;
            }
        };
    }
    
    public static IFixableData getEntityCapabilityFixer() {
        return (IFixableData)new IFixableData() {
            @Nonnull
            public NBTTagCompound func_188217_a(@Nonnull final NBTTagCompound compound) {
                if (compound.func_74764_b("ForgeCaps")) {
                    final NBTTagCompound caps = compound.func_74775_l("ForgeCaps");
                    if (caps.func_74764_b("vampirism:IExtendedCreature")) {
                        final NBTTagCompound vampire = caps.func_74775_l("vampirism:IExtendedCreature");
                        caps.func_74782_a(REFERENCE.EXTENDED_CREATURE_KEY.toString(), (NBTBase)vampire);
                        caps.func_82580_o("vampirism:IExtendedCreature");
                    }
                }
                return compound;
            }
            
            public int func_188216_a() {
                return 1;
            }
        };
    }
    
    private static <T extends Entity> EntityEntryBuilder<T> addSpawn(final EntityEntryBuilder<T> builder, final EnumCreatureType type, final int weight, final int min, final int max, final Biome... biomes) {
        return (EntityEntryBuilder<T>)builder.spawn(type, weight, min, max, biomes);
    }
    
    private static <T extends Entity> EntityEntryBuilder<T> prepareEntityEntry(final Class<T> clazz, final String id, @Nullable final String oldName, final EntityLiving.SpawnPlacementType placementType, final boolean egg) {
        final ResourceLocation n = new ResourceLocation("vampirism", id);
        if (oldName != null) {
            ModEntities.OLD_TO_NEW_MAP.put("vampirism." + oldName, n.toString());
        }
        final EntityEntryBuilder<T> builder = (EntityEntryBuilder<T>)EntityEntryBuilder.create().entity((Class)clazz).id(n, ModEntities.modEntityId++).name("vampirism." + id).tracker(80, 1, true);
        if (egg) {
            builder.egg(9115043, id.hashCode());
        }
        EntitySpawnPlacementRegistry.setPlacementType((Class)clazz, placementType);
        return builder;
    }
    
    static void fixMapping(final RegistryEvent.MissingMappings.Mapping<EntityEntry> m) {
        if (new ResourceLocation("vampirism", "hunter_villager").equals((Object)m.key)) {
            m.ignore();
        }
        else if (new ResourceLocation("vampirism", "converted_villager").equals((Object)m.key)) {
            m.ignore();
        }
    }
    
    static {
        spawnableEntityNames = new ArrayList<String>();
        OLD_TO_NEW_MAP = Maps.newHashMap();
        ModEntities.modEntityId = 0;
    }
}
