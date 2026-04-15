// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.init;

import net.minecraft.potion.PotionEffect;
import artifacts.common.item.BaubleStarCloak;
import artifacts.common.item.AttributeModifierBauble;
import artifacts.common.item.BaubleBottledCloud;
import artifacts.common.item.BaubleWhoopieCushion;
import artifacts.common.item.BaubleObsidianSkull;
import artifacts.client.model.ModelUltimatePendant;
import net.minecraft.client.model.ModelBase;
import artifacts.client.model.ModelPanicNecklace;
import artifacts.common.item.BaubleAmulet;
import net.minecraft.util.ResourceLocation;
import artifacts.common.item.BaublePotionEffect;
import net.minecraft.init.MobEffects;
import baubles.api.BaubleType;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.init.SoundEvents;
import artifacts.common.item.BaubleTinyShirt;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistry;
import artifacts.common.item.ItemEverlastingFood;
import artifacts.common.item.BaubleBase;

public class ModItems
{
    public static final BaubleBase SHINY_RED_BALLOON;
    public static final BaubleBase SNORKEL;
    public static final BaubleBase SHOCK_PENDANT;
    public static final BaubleBase FLAME_PENDANT;
    public static final BaubleBase THORN_PENDANT;
    public static final BaubleBase PANIC_NECKLACE;
    public static final BaubleBase ULTIMATE_PENDANT;
    public static final BaubleBase LUCKY_HORSESHOE;
    public static final BaubleBase COBALT_SHIELD;
    public static final BaubleBase OBSIDIAN_SKULL;
    public static final BaubleBase WHOOPIE_CUSHION;
    public static final BaubleBase BOTTLED_CLOUD;
    public static final BaubleBase BOTTLED_FART;
    public static final BaubleBase MAGMA_STONE;
    public static final BaubleBase FERAL_CLAWS;
    public static final BaubleBase POWER_GLOVE;
    public static final BaubleBase MECHANICAL_GLOVE;
    public static final BaubleBase FIRE_GAUNTLET;
    public static final BaubleBase DRINKING_HAT;
    public static final BaubleBase STAR_CLOAK;
    public static final BaubleBase POCKET_PISTON;
    public static final BaubleBase NIGHT_VISION_GOGGLES;
    public static BaubleBase TINY_SHIRT;
    public static final ItemEverlastingFood EVERLASTING_PORKCHOP;
    public static final ItemEverlastingFood EVERLASTING_COOKED_PORKCHOP;
    public static final ItemEverlastingFood EVERLASTING_BEEF;
    public static final ItemEverlastingFood EVERLASTING_COOKED_BEEF;
    public static final ItemEverlastingFood EVERLASTING_CHICKEN;
    public static final ItemEverlastingFood EVERLASTING_COOKED_CHICKEN;
    public static final ItemEverlastingFood EVERLASTING_ROTTEN_FLESH;
    public static final ItemEverlastingFood EVERLASTING_SPIDER_EYE;
    public static final ItemEverlastingFood EVERLASTING_RABBIT;
    public static final ItemEverlastingFood EVERLASTING_COOKED_RABBIT;
    public static final ItemEverlastingFood EVERLASTING_MUTTON;
    public static final ItemEverlastingFood EVERLASTING_COOKED_MUTTON;
    public static final ItemEverlastingFood EVERLASTING_RABBIT_STEW;
    public static final ItemEverlastingFood EVERLASTING_COD;
    public static final ItemEverlastingFood EVERLASTING_COOKED_COD;
    public static final ItemEverlastingFood EVERLASTING_SALMON;
    public static final ItemEverlastingFood EVERLASTING_COOKED_SALMON;
    public static final ItemEverlastingFood EVERLASTING_CLOWNFISH;
    
    public static void registerItems(final IForgeRegistry<Item> registry) {
        ModItems.TINY_SHIRT = new BaubleTinyShirt().setEquipSound(SoundEvents.field_187719_p);
        registry.registerAll((IForgeRegistryEntry[])new Item[] { ModItems.SHINY_RED_BALLOON, ModItems.OBSIDIAN_SKULL, ModItems.SNORKEL, ModItems.SHOCK_PENDANT, ModItems.FLAME_PENDANT, ModItems.THORN_PENDANT, ModItems.ULTIMATE_PENDANT, ModItems.PANIC_NECKLACE, ModItems.LUCKY_HORSESHOE, ModItems.COBALT_SHIELD, ModItems.WHOOPIE_CUSHION, ModItems.BOTTLED_CLOUD, ModItems.BOTTLED_FART, ModItems.MAGMA_STONE, ModItems.FERAL_CLAWS, ModItems.POWER_GLOVE, ModItems.MECHANICAL_GLOVE, ModItems.FIRE_GAUNTLET, ModItems.DRINKING_HAT, ModItems.STAR_CLOAK, ModItems.POCKET_PISTON, ModItems.NIGHT_VISION_GOGGLES, ModItems.TINY_SHIRT, ModItems.EVERLASTING_PORKCHOP, ModItems.EVERLASTING_COOKED_PORKCHOP, ModItems.EVERLASTING_BEEF, ModItems.EVERLASTING_COOKED_BEEF, ModItems.EVERLASTING_CHICKEN, ModItems.EVERLASTING_COOKED_CHICKEN, ModItems.EVERLASTING_ROTTEN_FLESH, ModItems.EVERLASTING_SPIDER_EYE, ModItems.EVERLASTING_RABBIT, ModItems.EVERLASTING_COOKED_RABBIT, ModItems.EVERLASTING_MUTTON, ModItems.EVERLASTING_COOKED_MUTTON, ModItems.EVERLASTING_RABBIT_STEW, ModItems.EVERLASTING_COD, ModItems.EVERLASTING_COOKED_COD, ModItems.EVERLASTING_SALMON, ModItems.EVERLASTING_COOKED_SALMON, ModItems.EVERLASTING_CLOWNFISH });
    }
    
    public static void registerModels() {
        ModItems.SHINY_RED_BALLOON.registerModel();
        ModItems.OBSIDIAN_SKULL.registerModel();
        ModItems.SNORKEL.registerModel();
        ModItems.SHOCK_PENDANT.registerModel();
        ModItems.FLAME_PENDANT.registerModel();
        ModItems.THORN_PENDANT.registerModel();
        ModItems.ULTIMATE_PENDANT.registerModel();
        ModItems.LUCKY_HORSESHOE.registerModel();
        ModItems.COBALT_SHIELD.registerModel();
        ModItems.PANIC_NECKLACE.registerModel();
        ModItems.WHOOPIE_CUSHION.registerModel();
        ModItems.BOTTLED_CLOUD.registerModel();
        ModItems.BOTTLED_FART.registerModel();
        ModItems.MAGMA_STONE.registerModel();
        ModItems.FERAL_CLAWS.registerModel();
        ModItems.POWER_GLOVE.registerModel();
        ModItems.MECHANICAL_GLOVE.registerModel();
        ModItems.FIRE_GAUNTLET.registerModel();
        ModItems.DRINKING_HAT.registerModel();
        ModItems.STAR_CLOAK.registerModel();
        ModItems.POCKET_PISTON.registerModel();
        ModItems.NIGHT_VISION_GOGGLES.registerModel();
        ModItems.TINY_SHIRT.registerModel();
        ModItems.EVERLASTING_PORKCHOP.registerModel();
        ModItems.EVERLASTING_COOKED_PORKCHOP.registerModel();
        ModItems.EVERLASTING_BEEF.registerModel();
        ModItems.EVERLASTING_COOKED_BEEF.registerModel();
        ModItems.EVERLASTING_CHICKEN.registerModel();
        ModItems.EVERLASTING_COOKED_CHICKEN.registerModel();
        ModItems.EVERLASTING_ROTTEN_FLESH.registerModel();
        ModItems.EVERLASTING_SPIDER_EYE.registerModel();
        ModItems.EVERLASTING_RABBIT.registerModel();
        ModItems.EVERLASTING_COOKED_RABBIT.registerModel();
        ModItems.EVERLASTING_MUTTON.registerModel();
        ModItems.EVERLASTING_COOKED_MUTTON.registerModel();
        ModItems.EVERLASTING_RABBIT_STEW.registerModel();
        ModItems.EVERLASTING_COD.registerModel();
        ModItems.EVERLASTING_COOKED_COD.registerModel();
        ModItems.EVERLASTING_SALMON.registerModel();
        ModItems.EVERLASTING_COOKED_SALMON.registerModel();
        ModItems.EVERLASTING_CLOWNFISH.registerModel();
    }
    
    static {
        SHINY_RED_BALLOON = new BaublePotionEffect("shiny_red_balloon", BaubleType.CHARM, MobEffects.field_76430_j, 1).setEquipSound(SoundEvents.field_187638_cR, 0.5f);
        SNORKEL = new BaublePotionEffect("snorkel", BaubleType.HEAD, MobEffects.field_76427_o, 0).setEquipSound(SoundEvents.field_187728_s);
        SHOCK_PENDANT = new BaubleAmulet("shock_pendant", new ResourceLocation("artifacts", "textures/entity/layer/shock_pendant.png")).setEquipSound(SoundEvents.field_187713_n);
        FLAME_PENDANT = new BaubleAmulet("flame_pendant", new ResourceLocation("artifacts", "textures/entity/layer/flame_pendant.png")).setEquipSound(SoundEvents.field_187713_n);
        THORN_PENDANT = new BaubleAmulet("thorn_pendant", new ResourceLocation("artifacts", "textures/entity/layer/thorn_pendant.png")).setEquipSound(SoundEvents.field_187713_n);
        PANIC_NECKLACE = new BaubleAmulet("panic_necklace", new ResourceLocation("artifacts", "textures/entity/layer/panic_necklace.png")).setModel(new ModelPanicNecklace()).setEquipSound(SoundEvents.field_187713_n);
        ULTIMATE_PENDANT = new BaubleAmulet("ultimate_pendant", new ResourceLocation("artifacts", "textures/entity/layer/ultimate_pendant.png")).setModel(new ModelUltimatePendant()).setEquipSound(SoundEvents.field_187713_n);
        LUCKY_HORSESHOE = new BaubleBase("lucky_horseshoe", BaubleType.CHARM).setEquipSound(SoundEvents.field_187722_q);
        COBALT_SHIELD = new BaubleBase("cobalt_shield", BaubleType.CHARM).setEquipSound(SoundEvents.field_187725_r);
        OBSIDIAN_SKULL = new BaubleObsidianSkull();
        WHOOPIE_CUSHION = new BaubleWhoopieCushion().setEquipSound(ModSoundEvents.FART);
        BOTTLED_CLOUD = new BaubleBottledCloud("bottled_cloud", false).setEquipSound(SoundEvents.field_187618_I);
        BOTTLED_FART = new BaubleBottledCloud("bottled_fart", true).setEquipSound(SoundEvents.field_187618_I);
        MAGMA_STONE = new BaubleBase("magma_stone", BaubleType.RING).setEquipSound(SoundEvents.field_187728_s);
        FERAL_CLAWS = new AttributeModifierBauble("feral_claws", BaubleType.RING, new AttributeModifierBauble.ExtendedAttributeModifier[] { AttributeModifierBauble.ExtendedAttributeModifier.ATTACK_SPEED }).setEquipSound(SoundEvents.field_187719_p);
        POWER_GLOVE = new AttributeModifierBauble("power_glove", BaubleType.RING, new AttributeModifierBauble.ExtendedAttributeModifier[] { AttributeModifierBauble.ExtendedAttributeModifier.ATTACK_DAMAGE }).setEquipSound(SoundEvents.field_187728_s);
        MECHANICAL_GLOVE = new AttributeModifierBauble("mechanical_glove", BaubleType.RING, new AttributeModifierBauble.ExtendedAttributeModifier[] { AttributeModifierBauble.ExtendedAttributeModifier.ATTACK_SPEED, AttributeModifierBauble.ExtendedAttributeModifier.ATTACK_DAMAGE }).setEquipSound(SoundEvents.field_187725_r);
        FIRE_GAUNTLET = new AttributeModifierBauble("fire_gauntlet", BaubleType.RING, new AttributeModifierBauble.ExtendedAttributeModifier[] { AttributeModifierBauble.ExtendedAttributeModifier.ATTACK_SPEED, AttributeModifierBauble.ExtendedAttributeModifier.ATTACK_DAMAGE }).setEquipSound(SoundEvents.field_187725_r);
        DRINKING_HAT = new BaubleBase("drinking_hat", BaubleType.HEAD).setEquipSound(SoundEvents.field_187615_H);
        STAR_CLOAK = new BaubleStarCloak().setEquipSound(SoundEvents.field_187728_s);
        POCKET_PISTON = new BaubleBase("pocket_piston", BaubleType.RING).setEquipSound(SoundEvents.field_187715_dR, SoundEvents.field_187712_dQ);
        NIGHT_VISION_GOGGLES = new BaublePotionEffect("night_vision_goggles", BaubleType.HEAD, MobEffects.field_76439_r, 0, 300).setEquipSound(SoundEvents.field_187728_s);
        EVERLASTING_PORKCHOP = new ItemEverlastingFood("everlasting_porkchop", 3, 0.3f);
        EVERLASTING_COOKED_PORKCHOP = new ItemEverlastingFood("everlasting_cooked_porkchop", 8, 0.8f);
        EVERLASTING_BEEF = new ItemEverlastingFood("everlasting_beef", 3, 0.3f);
        EVERLASTING_COOKED_BEEF = new ItemEverlastingFood("everlasting_cooked_beef", 8, 0.8f);
        EVERLASTING_CHICKEN = new ItemEverlastingFood("everlasting_chicken", 2, 0.3f).setPotionEffect(new PotionEffect(MobEffects.field_76438_s, 600, 0), 0.3f);
        EVERLASTING_COOKED_CHICKEN = new ItemEverlastingFood("everlasting_cooked_chicken", 6, 0.6f);
        EVERLASTING_ROTTEN_FLESH = new ItemEverlastingFood("everlasting_rotten_flesh", 4, 0.1f).setPotionEffect(new PotionEffect(MobEffects.field_76438_s, 600, 0), 0.8f);
        EVERLASTING_SPIDER_EYE = new ItemEverlastingFood("everlasting_spider_eye", 2, 0.8f).setPotionEffect(new PotionEffect(MobEffects.field_76436_u, 100, 0), 1.0f);
        EVERLASTING_RABBIT = new ItemEverlastingFood("everlasting_rabbit", 3, 0.3f);
        EVERLASTING_COOKED_RABBIT = new ItemEverlastingFood("everlasting_cooked_rabbit", 5, 0.6f);
        EVERLASTING_MUTTON = new ItemEverlastingFood("everlasting_mutton", 2, 0.3f);
        EVERLASTING_COOKED_MUTTON = new ItemEverlastingFood("everlasting_cooked_mutton", 6, 0.8f);
        EVERLASTING_RABBIT_STEW = new ItemEverlastingFood("everlasting_rabbit_stew", 10, 0.6f);
        EVERLASTING_COD = new ItemEverlastingFood("everlasting_cod", 2, 0.1f);
        EVERLASTING_COOKED_COD = new ItemEverlastingFood("everlasting_cooked_cod", 5, 0.6f);
        EVERLASTING_SALMON = new ItemEverlastingFood("everlasting_salmon", 2, 0.1f);
        EVERLASTING_COOKED_SALMON = new ItemEverlastingFood("everlasting_cooked_salmon", 6, 0.8f);
        EVERLASTING_CLOWNFISH = new ItemEverlastingFood("everlasting_clownfish", 1, 0.1f);
    }
}
