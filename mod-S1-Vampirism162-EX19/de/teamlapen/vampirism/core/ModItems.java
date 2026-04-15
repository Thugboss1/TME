// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.core;

import java.util.Iterator;
import java.util.Map;
import de.teamlapen.vampirism.api.general.BloodConversionRegistry;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.config.BloodGrinderValueLoader;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.items.VampirismItemBloodFood;
import de.teamlapen.vampirism.items.VampirismHunterArmor;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import javax.annotation.Nonnull;
import net.minecraftforge.common.brewing.BrewingRecipe;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.potion.PotionUtils;
import net.minecraft.init.PotionTypes;
import de.teamlapen.vampirism.api.items.IItemWithTier;
import de.teamlapen.vampirism.player.hunter.skills.HunterSkills;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.inventory.AlchemicalCauldronCraftingManager;
import de.teamlapen.vampirism.inventory.HunterWeaponCraftingManager;
import de.teamlapen.vampirism.items.ItemGarlicBread;
import de.teamlapen.vampirism.items.ItemVampireCloak;
import de.teamlapen.vampirism.items.ItemHeartStriker;
import de.teamlapen.vampirism.items.ItemHeartSeeker;
import de.teamlapen.vampirism.items.ItemHunterAxe;
import de.teamlapen.vampirism.items.ItemHunterHat;
import de.teamlapen.vampirism.items.ItemObsidianArmor;
import de.teamlapen.vampirism.items.ItemHunterCoat;
import de.teamlapen.vampirism.items.ItemArmorOfSwiftness;
import de.teamlapen.vampirism.items.ItemAlchemicalFire;
import de.teamlapen.vampirism.items.ItemHolyWaterSplashBottle;
import de.teamlapen.vampirism.items.ItemHolyWaterBottle;
import de.teamlapen.vampirism.items.ItemVampireBook;
import de.teamlapen.vampirism.items.VampirismItem;
import de.teamlapen.vampirism.items.ItemTechCrossbow;
import de.teamlapen.vampirism.items.ItemBloodPotion;
import de.teamlapen.vampirism.items.ItemVampireBloodBottle;
import de.teamlapen.vampirism.items.ItemStake;
import de.teamlapen.vampirism.items.ItemCrossbowArrow;
import de.teamlapen.vampirism.items.ItemDoubleCrossbow;
import de.teamlapen.vampirism.items.ItemSimpleCrossbow;
import de.teamlapen.vampirism.items.ItemPitchfork;
import de.teamlapen.vampirism.items.ItemMedChair;
import de.teamlapen.vampirism.items.ItemInjection;
import de.teamlapen.vampirism.items.ItemGarlic;
import de.teamlapen.vampirism.items.ItemHunterIntel;
import de.teamlapen.vampirism.items.ItemPureBlood;
import de.teamlapen.vampirism.items.ItemCoffin;
import de.teamlapen.vampirism.items.ItemTent;
import de.teamlapen.vampirism.items.ItemBloodBottle;
import de.teamlapen.vampirism.items.ItemHumanHeartWeak;
import de.teamlapen.vampirism.items.ItemHumanHeart;
import de.teamlapen.vampirism.items.ItemVampireFang;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("vampirism")
public class ModItems
{
    public static final ItemVampireFang vampire_fang;
    public static final ItemHumanHeart human_heart;
    public static final ItemHumanHeartWeak weak_human_heart;
    public static final ItemBloodBottle blood_bottle;
    public static final ItemTent item_tent;
    public static final ItemCoffin item_coffin;
    public static final ItemPureBlood pure_blood;
    public static final ItemHunterIntel hunter_intel;
    public static final ItemGarlic item_garlic;
    public static final ItemInjection injection;
    public static final ItemMedChair item_med_chair;
    public static final ItemPitchfork pitchfork;
    public static final ItemSimpleCrossbow basic_crossbow;
    public static final ItemDoubleCrossbow basic_double_crossbow;
    public static final ItemSimpleCrossbow enhanced_crossbow;
    public static final ItemDoubleCrossbow enhanced_double_crossbow;
    public static final ItemCrossbowArrow crossbow_arrow;
    public static final ItemStake stake;
    public static final ItemVampireBloodBottle vampire_blood_bottle;
    public static final ItemBloodPotion blood_potion;
    public static final ItemTechCrossbow basic_tech_crossbow;
    public static final ItemTechCrossbow enhanced_tech_crossbow;
    public static final VampirismItem tech_crossbow_ammo_package;
    public static final ItemVampireBook vampire_book;
    public static final ItemHolyWaterBottle holy_water_bottle;
    public static final ItemHolyWaterSplashBottle holy_water_splash_bottle;
    public static final VampirismItem holy_salt;
    public static final VampirismItem holy_salt_water;
    public static final ItemAlchemicalFire item_alchemical_fire;
    public static final VampirismItem garlic_beacon_core;
    public static final VampirismItem garlic_beacon_core_improved;
    public static final VampirismItem purified_garlic;
    public static final VampirismItem pure_salt;
    public static final ItemArmorOfSwiftness armor_of_swiftness_head;
    public static final ItemArmorOfSwiftness armor_of_swiftness_chest;
    public static final ItemArmorOfSwiftness armor_of_swiftness_legs;
    public static final ItemArmorOfSwiftness armor_of_swiftness_feet;
    public static final ItemHunterCoat hunter_coat_head;
    public static final ItemHunterCoat hunter_coat_chest;
    public static final ItemHunterCoat hunter_coat_legs;
    public static final ItemHunterCoat hunter_coat_feet;
    public static final ItemObsidianArmor obsidian_armor_head;
    public static final ItemObsidianArmor obsidian_armor_chest;
    public static final ItemObsidianArmor obsidian_armor_legs;
    public static final ItemObsidianArmor obsidian_armor_feet;
    public static final ItemHunterHat hunter_hat0_head;
    public static final ItemHunterHat hunter_hat1_head;
    public static final ItemHunterAxe hunter_axe;
    public static final ItemHeartSeeker heart_seeker;
    public static final ItemHeartStriker heart_striker;
    public static final VampirismItem blood_infused_iron_ingot;
    public static final VampirismItem blood_infused_enhanced_iron_ingot;
    public static final VampirismItem soul_orb_vampire;
    public static final ItemVampireCloak vampire_cloak;
    public static final ItemGarlicBread garlic_bread;
    
    static void registerCraftingRecipes() {
        final HunterWeaponCraftingManager weaponCraftingManager = HunterWeaponCraftingManager.getInstance();
        final AlchemicalCauldronCraftingManager cauldronCraftingManager = AlchemicalCauldronCraftingManager.getInstance();
        weaponCraftingManager.addRecipe(new ItemStack((Item)ModItems.basic_crossbow), 1, (ISkill)null, 1, "YXXY", " ZZ ", " ZZ ", 'X', Items.field_151042_j, 'Y', Items.field_151007_F, 'Z', Blocks.field_150344_f);
        weaponCraftingManager.addRecipe(new ItemStack((Item)ModItems.basic_double_crossbow), 1, HunterSkills.double_crossbow, 1, "YXXY", "YXXY", " ZZ ", " ZZ ", 'X', Items.field_151042_j, 'Y', Items.field_151007_F, 'Z', Blocks.field_150344_f);
        weaponCraftingManager.addRecipe(new ItemStack((Item)ModItems.enhanced_crossbow), 1, HunterSkills.enhanced_crossbow, 2, "YXXY", " XX ", " XX ", 'X', Items.field_151042_j, 'Y', Items.field_151007_F);
        weaponCraftingManager.addRecipe(new ItemStack((Item)ModItems.enhanced_double_crossbow), 1, new ISkill[] { HunterSkills.double_crossbow, HunterSkills.enhanced_crossbow }, 3, "YXXY", "YXXY", " XX ", " XX ", 'X', Items.field_151042_j, 'Y', Items.field_151007_F);
        weaponCraftingManager.addRecipe(ItemCrossbowArrow.setType(new ItemStack((Item)ModItems.crossbow_arrow, 3), ItemCrossbowArrow.EnumArrowType.VAMPIRE_KILLER), 1, (ISkill)null, 1, " X  ", "XYX ", " Z  ", " W  ", 'X', ModItems.item_garlic, 'Y', Items.field_151043_k, 'Z', Items.field_151055_y, 'W', Items.field_151008_G);
        weaponCraftingManager.addRecipe(new ItemStack((Item)ModItems.tech_crossbow_ammo_package), 1, (ISkill)null, 1, " XZ ", "YYYY", "YYYY", "YYYY", 'X', Items.field_151042_j, 'Y', ModItems.crossbow_arrow, 'Z', Blocks.field_150344_f);
        weaponCraftingManager.addRecipe(new ItemStack((Item)ModItems.basic_tech_crossbow), 1, HunterSkills.tech_weapons, 5, "XYYX", "YZZY", " YY ", " YY ", 'X', Items.field_151007_F, 'Y', Items.field_151042_j, 'Z', Items.field_151045_i);
        weaponCraftingManager.addRecipe(new ItemStack((Item)ModItems.enhanced_tech_crossbow), 1, HunterSkills.tech_weapons, 5, "XYYX", "YZZY", "YZZY", " YY ", 'X', Items.field_151007_F, 'Y', Items.field_151042_j, 'Z', Items.field_151045_i);
        weaponCraftingManager.addRecipe(new ItemStack((Item)ModItems.pitchfork), 1, (ISkill)null, 0, "X X ", "YYY ", " Y  ", " Y  ", 'X', Items.field_151042_j, 'Y', Items.field_151055_y);
        weaponCraftingManager.addRecipe(createStack(ModItems.armor_of_swiftness_head, IItemWithTier.TIER.NORMAL), 1, (ISkill)null, 0, "XXXX", "XYYX", "XZZX", "    ", 'X', Items.field_151116_aA, 'Y', ModItems.item_garlic, 'Z', PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionTypes.field_185243_o));
        weaponCraftingManager.addRecipe(createStack(ModItems.armor_of_swiftness_chest, IItemWithTier.TIER.NORMAL), 1, (ISkill)null, 0, "XZZX", "XXXX", "XYYX", "XXXX", 'X', Items.field_151116_aA, 'Y', ModItems.item_garlic, 'Z', PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionTypes.field_185243_o));
        weaponCraftingManager.addRecipe(createStack(ModItems.armor_of_swiftness_legs, IItemWithTier.TIER.NORMAL), 1, (ISkill)null, 0, "XXXX", "XYYX", "XZZX", "X  X", 'X', Items.field_151116_aA, 'Y', ModItems.item_garlic, 'Z', PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionTypes.field_185243_o));
        weaponCraftingManager.addRecipe(createStack(ModItems.armor_of_swiftness_feet, IItemWithTier.TIER.NORMAL), 1, (ISkill)null, 0, "    ", "XXXX", "XYYX", "XZZX", 'X', Items.field_151116_aA, 'Y', ModItems.item_garlic, 'Z', PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionTypes.field_185243_o));
        weaponCraftingManager.addRecipe(createStack(ModItems.armor_of_swiftness_head, IItemWithTier.TIER.ENHANCED), 1, HunterSkills.enhanced_armor, 3, "XXXX", "XYYX", "XZZX", "    ", 'X', Items.field_151116_aA, 'Y', ModItems.item_garlic, 'Z', Items.field_151043_k);
        weaponCraftingManager.addRecipe(createStack(ModItems.armor_of_swiftness_chest, IItemWithTier.TIER.ENHANCED), 1, HunterSkills.enhanced_armor, 3, "XZZX", "XXXX", "XYYX", "XXXX", 'X', Items.field_151116_aA, 'Y', ModItems.item_garlic, 'Z', Items.field_151043_k);
        weaponCraftingManager.addRecipe(createStack(ModItems.armor_of_swiftness_legs, IItemWithTier.TIER.ENHANCED), 1, HunterSkills.enhanced_armor, 3, "XXXX", "XYYX", "XZZX", "X  X", 'X', Items.field_151116_aA, 'Y', ModItems.item_garlic, 'Z', Items.field_151043_k);
        weaponCraftingManager.addRecipe(createStack(ModItems.armor_of_swiftness_feet, IItemWithTier.TIER.ENHANCED), 1, HunterSkills.enhanced_armor, 3, "    ", "XXXX", "XYYX", "XZZX", 'X', Items.field_151116_aA, 'Y', ModItems.item_garlic, 'Z', Items.field_151043_k);
        weaponCraftingManager.addRecipe(new ItemStack((Item)ModItems.hunter_hat0_head), 1, (ISkill)null, 0, "    ", " XX ", "YYYY", "    ", 'X', new ItemStack(Blocks.field_150325_L, 1, EnumDyeColor.BLACK.func_176765_a()), 'Y', Items.field_151042_j);
        weaponCraftingManager.addRecipe(new ItemStack((Item)ModItems.hunter_hat1_head), 1, (ISkill)null, 0, "    ", " XX ", " XX ", "YYYY", 'X', new ItemStack(Blocks.field_150325_L, 1, EnumDyeColor.BLACK.func_176765_a()), 'Y', Items.field_151042_j);
        weaponCraftingManager.addRecipe(createStack(ModItems.hunter_axe, IItemWithTier.TIER.NORMAL), 1, (ISkill)null, 3, "XYX ", "XYX ", "XYX ", " Y  ", 'X', Items.field_151042_j, 'Y', Items.field_151055_y);
        weaponCraftingManager.addRecipe(createStack(ModItems.hunter_axe, IItemWithTier.TIER.ENHANCED), 1, (ISkill)null, 5, "XZX ", "XZX ", "XYX ", " Y  ", 'X', Items.field_151042_j, 'Y', Items.field_151055_y, 'Z', Items.field_151045_i);
        weaponCraftingManager.addRecipe(createStack(ModItems.hunter_coat_head, IItemWithTier.TIER.NORMAL), 1, (ISkill)null, 2, "YXXY", "YZZY", "YZZY", "    ", 'X', Items.field_151116_aA, 'Y', Items.field_151042_j, 'Z', ModItems.item_garlic);
        weaponCraftingManager.addRecipe(createStack(ModItems.hunter_coat_chest, IItemWithTier.TIER.NORMAL), 1, (ISkill)null, 2, "YWWY", "YZZY", "YZZY", "YXXY", 'X', Items.field_151116_aA, 'Y', Items.field_151042_j, 'Z', ModItems.item_garlic, 'W', ModItems.vampire_fang);
        weaponCraftingManager.addRecipe(createStack(ModItems.hunter_coat_legs, IItemWithTier.TIER.NORMAL), 1, (ISkill)null, 2, "YYYY", "YZZY", "YZZY", "Y  Y", 'X', Items.field_151116_aA, 'Y', Items.field_151042_j, 'Z', ModItems.item_garlic);
        weaponCraftingManager.addRecipe(createStack(ModItems.hunter_coat_feet, IItemWithTier.TIER.NORMAL), 1, (ISkill)null, 2, "    ", "Y  Y", "YZZY", "YXXY", 'X', Items.field_151116_aA, 'Y', Items.field_151042_j, 'Z', ModItems.item_garlic);
        weaponCraftingManager.addRecipe(createStack(ModItems.hunter_coat_head, IItemWithTier.TIER.ENHANCED), 1, HunterSkills.enhanced_armor, 5, "YXXY", "YZZY", "YZZY", "    ", 'X', Items.field_151045_i, 'Y', Items.field_151042_j, 'Z', ModItems.item_garlic);
        weaponCraftingManager.addRecipe(createStack(ModItems.hunter_coat_chest, IItemWithTier.TIER.ENHANCED), 1, HunterSkills.enhanced_armor, 5, "YWWY", "YZZY", "YXXY", "YXXY", 'X', Items.field_151045_i, 'Y', Items.field_151042_j, 'Z', ModItems.item_garlic, 'W', ModItems.vampire_fang);
        weaponCraftingManager.addRecipe(createStack(ModItems.hunter_coat_legs, IItemWithTier.TIER.ENHANCED), 1, HunterSkills.enhanced_armor, 5, "YWWY", "YZZY", "YZZY", "YWWY", 'X', Items.field_151116_aA, 'Y', Items.field_151042_j, 'Z', ModItems.item_garlic, 'W', Items.field_151045_i);
        weaponCraftingManager.addRecipe(createStack(ModItems.hunter_coat_feet, IItemWithTier.TIER.ENHANCED), 1, HunterSkills.enhanced_armor, 5, "    ", "Y  Y", "YZZY", "YXXY", 'X', Items.field_151045_i, 'Y', Items.field_151042_j, 'Z', ModItems.item_garlic);
        weaponCraftingManager.addRecipe(createStack(ModItems.obsidian_armor_head, IItemWithTier.TIER.NORMAL), 1, (ISkill)null, 5, "XXXX", "XYYX", "XYYX", "    ", 'X', Items.field_151042_j, 'Y', Blocks.field_150343_Z);
        weaponCraftingManager.addRecipe(createStack(ModItems.obsidian_armor_chest, IItemWithTier.TIER.NORMAL), 1, (ISkill)null, 5, "ZXXZ", "XYYX", "XYYX", "XYYX", 'X', Items.field_151042_j, 'Y', Blocks.field_150343_Z, 'Z', Items.field_151116_aA);
        weaponCraftingManager.addRecipe(createStack(ModItems.obsidian_armor_legs, IItemWithTier.TIER.NORMAL), 1, (ISkill)null, 5, "XXXX", "XYYX", "XYYX", "XYYX", 'X', Items.field_151042_j, 'Y', Blocks.field_150343_Z);
        weaponCraftingManager.addRecipe(createStack(ModItems.obsidian_armor_feet, IItemWithTier.TIER.NORMAL), 1, (ISkill)null, 5, "    ", "X  X", "XYYX", "XYYX", 'X', Items.field_151042_j, 'Y', Blocks.field_150343_Z);
        weaponCraftingManager.addRecipe(createStack(ModItems.obsidian_armor_head, IItemWithTier.TIER.ENHANCED), 1, HunterSkills.enhanced_armor, 5, "XDDX", "XYYX", "XYYX", "    ", 'X', Items.field_151042_j, 'Y', Blocks.field_150343_Z, 'D', Items.field_151045_i);
        weaponCraftingManager.addRecipe(createStack(ModItems.obsidian_armor_chest, IItemWithTier.TIER.ENHANCED), 1, HunterSkills.enhanced_armor, 5, "ZXXZ", "DYYD", "XYYX", "DYYD", 'X', Items.field_151042_j, 'Y', Blocks.field_150343_Z, 'Z', Items.field_151116_aA, 'D', Items.field_151045_i);
        weaponCraftingManager.addRecipe(createStack(ModItems.obsidian_armor_legs, IItemWithTier.TIER.ENHANCED), 1, HunterSkills.enhanced_armor, 5, "XDDX", "XYYX", "XYYX", "XYYX", 'X', Items.field_151042_j, 'Y', Blocks.field_150343_Z, 'D', Items.field_151045_i);
        weaponCraftingManager.addRecipe(createStack(ModItems.obsidian_armor_feet, IItemWithTier.TIER.ENHANCED), 1, HunterSkills.enhanced_armor, 5, "    ", "XDDX", "XYYX", "XYYX", 'X', Items.field_151042_j, 'Y', Blocks.field_150343_Z, 'D', Items.field_151045_i);
        weaponCraftingManager.addShapelessRecipe(ItemCrossbowArrow.setType(new ItemStack((Item)ModItems.crossbow_arrow, 3), ItemCrossbowArrow.EnumArrowType.SPITFIRE), 1, (ISkill)null, 1, ModItems.crossbow_arrow, ModItems.item_alchemical_fire, ModItems.crossbow_arrow, ModItems.crossbow_arrow);
        cauldronCraftingManager.registerLiquidColor(ModItems.holy_water_bottle, 6711039);
        cauldronCraftingManager.registerLiquidColor(ModItems.item_garlic, 12303291);
        cauldronCraftingManager.addRecipe(new ItemStack((Item)ModItems.item_alchemical_fire, 4), ModItems.holy_water_bottle.getStack(IItemWithTier.TIER.NORMAL), Items.field_151016_H).setRequirements(1, HunterSkills.basic_alchemy);
        cauldronCraftingManager.addRecipe(new ItemStack((Item)ModItems.item_alchemical_fire, 5), ModItems.holy_water_bottle.getStack(IItemWithTier.TIER.ENHANCED), Items.field_151016_H).setRequirements(1, HunterSkills.basic_alchemy);
        cauldronCraftingManager.addRecipe(new ItemStack((Item)ModItems.item_alchemical_fire, 6), ModItems.holy_water_bottle.getStack(IItemWithTier.TIER.ULTIMATE), Items.field_151016_H).setRequirements(1, HunterSkills.basic_alchemy);
        cauldronCraftingManager.addRecipe(new ItemStack((Item)ModItems.purified_garlic, 2), ModItems.holy_water_bottle.getStack(IItemWithTier.TIER.NORMAL), new ItemStack((Item)ModItems.item_garlic, 4)).setRequirements(1, HunterSkills.purified_garlic);
        cauldronCraftingManager.addRecipe(new ItemStack((Item)ModItems.garlic_beacon_core), ModItems.item_garlic, Blocks.field_150325_L).setRequirements(1, HunterSkills.garlic_beacon);
        cauldronCraftingManager.addRecipe(ModItems.garlic_beacon_core_improved, ModItems.holy_water_bottle.getStack(IItemWithTier.TIER.ULTIMATE), ModItems.garlic_beacon_core).setRequirements(1, HunterSkills.garlic_beacon_improved).setExperience(2.0f);
        cauldronCraftingManager.addRecipe(new ItemStack((Item)ModItems.pure_salt, 4), new FluidStack(FluidRegistry.WATER, 1000), null).setRequirements(1, HunterSkills.basic_alchemy).setCookingTime(1200);
        BrewingRecipeRegistry.addRecipe(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionTypes.field_185230_b), new ItemStack((Item)ModItems.holy_salt), new ItemStack((Item)ModItems.holy_salt_water));
        BrewingRecipeRegistry.addRecipe((IBrewingRecipe)new BrewingRecipe(ModItems.holy_water_bottle.setTier(new ItemStack((Item)ModItems.holy_water_bottle), IItemWithTier.TIER.NORMAL), new ItemStack(Items.field_151016_H), ModItems.holy_water_splash_bottle.setTier(new ItemStack((Item)ModItems.holy_water_splash_bottle), IItemWithTier.TIER.NORMAL)) {
            public boolean isInput(@Nonnull final ItemStack stack) {
                return ModItems.holy_water_bottle.equals(stack.func_77973_b()) && ModItems.holy_water_bottle.getTier(stack) == IItemWithTier.TIER.NORMAL;
            }
        });
        BrewingRecipeRegistry.addRecipe((IBrewingRecipe)new BrewingRecipe(ModItems.holy_water_bottle.setTier(new ItemStack((Item)ModItems.holy_water_bottle), IItemWithTier.TIER.ENHANCED), new ItemStack(Items.field_151016_H), ModItems.holy_water_splash_bottle.setTier(new ItemStack((Item)ModItems.holy_water_splash_bottle), IItemWithTier.TIER.ENHANCED)) {
            public boolean isInput(@Nonnull final ItemStack stack) {
                return ModItems.holy_water_bottle.equals(stack.func_77973_b()) && ModItems.holy_water_bottle.getTier(stack) == IItemWithTier.TIER.ENHANCED;
            }
        });
        BrewingRecipeRegistry.addRecipe((IBrewingRecipe)new BrewingRecipe(ModItems.holy_water_bottle.setTier(new ItemStack((Item)ModItems.holy_water_bottle), IItemWithTier.TIER.ULTIMATE), new ItemStack(Items.field_151016_H), ModItems.holy_water_splash_bottle.setTier(new ItemStack((Item)ModItems.holy_water_splash_bottle), IItemWithTier.TIER.ULTIMATE)) {
            public boolean isInput(@Nonnull final ItemStack stack) {
                return ModItems.holy_water_bottle.equals(stack.func_77973_b()) && ModItems.holy_water_bottle.getTier(stack) == IItemWithTier.TIER.ULTIMATE;
            }
        });
    }
    
    public static ItemStack createStack(final IItemWithTier item, final IItemWithTier.TIER tier) {
        return item.setTier(new ItemStack((Item)item), tier);
    }
    
    static void registerItems(final IForgeRegistry<Item> registry) {
        registry.register((IForgeRegistryEntry)new ItemVampireFang());
        registry.register((IForgeRegistryEntry)new ItemHumanHeart());
        registry.register((IForgeRegistryEntry)new ItemHumanHeartWeak());
        registry.register((IForgeRegistryEntry)new ItemBloodBottle());
        registry.register((IForgeRegistryEntry)new ItemTent());
        registry.register((IForgeRegistryEntry)new ItemCoffin());
        registry.register((IForgeRegistryEntry)new ItemPureBlood());
        registry.register((IForgeRegistryEntry)new ItemHunterIntel());
        registry.register((IForgeRegistryEntry)new ItemGarlic());
        registry.register((IForgeRegistryEntry)new ItemMedChair());
        registry.register((IForgeRegistryEntry)new ItemInjection());
        registry.register((IForgeRegistryEntry)new ItemPitchfork());
        final ItemSimpleCrossbow basic_crossbow = new ItemSimpleCrossbow("basic_crossbow", 1.0f, 20, 300);
        basic_crossbow.setEnchantability(Item.ToolMaterial.WOOD);
        registry.register((IForgeRegistryEntry)basic_crossbow);
        final ItemDoubleCrossbow basic_double_crossbow = new ItemDoubleCrossbow("basic_double_crossbow", 1.0f, 20, 300);
        basic_double_crossbow.setEnchantability(Item.ToolMaterial.WOOD);
        registry.register((IForgeRegistryEntry)basic_double_crossbow);
        final ItemSimpleCrossbow enhanced_crossbow = new ItemSimpleCrossbow("enhanced_crossbow", 1.5f, 15, 350);
        enhanced_crossbow.setEnchantability(Item.ToolMaterial.IRON);
        registry.register((IForgeRegistryEntry)enhanced_crossbow);
        final ItemDoubleCrossbow enhanced_double_crossbow = new ItemDoubleCrossbow("enhanced_double_crossbow", 1.5f, 15, 350);
        enhanced_double_crossbow.setEnchantability(Item.ToolMaterial.IRON);
        registry.register((IForgeRegistryEntry)enhanced_double_crossbow);
        registry.register((IForgeRegistryEntry)new ItemCrossbowArrow());
        registry.register((IForgeRegistryEntry)new ItemStake());
        registry.register((IForgeRegistryEntry)new ItemVampireBloodBottle());
        registry.register((IForgeRegistryEntry)new ItemBloodPotion());
        final ItemTechCrossbow basic_tech_crossbow = new ItemTechCrossbow("basic_tech_crossbow", 1.6f, 6, 300);
        basic_tech_crossbow.setEnchantability(Item.ToolMaterial.DIAMOND);
        registry.register((IForgeRegistryEntry)basic_tech_crossbow);
        final ItemTechCrossbow enhanced_tech_crossbow = new ItemTechCrossbow("enhanced_tech_crossbow", 1.7f, 4, 450);
        enhanced_tech_crossbow.setEnchantability(Item.ToolMaterial.DIAMOND);
        registry.register((IForgeRegistryEntry)enhanced_tech_crossbow);
        registry.register((IForgeRegistryEntry)new VampirismItem("tech_crossbow_ammo_package") {
            @SideOnly(Side.CLIENT)
            public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
                tooltip.add(UtilLib.translateFormatted("item.vampirism." + this.regName + ".tooltip", basic_tech_crossbow.getLocalizedName()));
            }
        });
        registry.register((IForgeRegistryEntry)new ItemVampireBook());
        registry.register((IForgeRegistryEntry)new ItemHolyWaterBottle("holy_water_bottle"));
        registry.register((IForgeRegistryEntry)new ItemHolyWaterSplashBottle("holy_water_splash_bottle"));
        registry.register((IForgeRegistryEntry)new VampirismItem("holy_salt") {
            public boolean func_77636_d(final ItemStack stack) {
                return true;
            }
        });
        registry.register((IForgeRegistryEntry)new VampirismItem("pure_salt"));
        registry.register((IForgeRegistryEntry)new VampirismItem("holy_salt_water") {
            public boolean func_77636_d(final ItemStack stack) {
                return true;
            }
        }.func_77625_d(1));
        registry.register((IForgeRegistryEntry)new ItemAlchemicalFire());
        registry.register((IForgeRegistryEntry)new VampirismItem("garlic_beacon_core"));
        registry.register((IForgeRegistryEntry)new VampirismItem("garlic_beacon_core_improved"));
        registry.register((IForgeRegistryEntry)new VampirismItem("purified_garlic"));
        registry.register((IForgeRegistryEntry)new ItemArmorOfSwiftness(EntityEquipmentSlot.HEAD));
        registry.register((IForgeRegistryEntry)new ItemArmorOfSwiftness(EntityEquipmentSlot.CHEST));
        registry.register((IForgeRegistryEntry)new ItemArmorOfSwiftness(EntityEquipmentSlot.LEGS));
        registry.register((IForgeRegistryEntry)new ItemArmorOfSwiftness(EntityEquipmentSlot.FEET));
        registry.register((IForgeRegistryEntry)new ItemHunterHat(0));
        registry.register((IForgeRegistryEntry)new ItemHunterHat(1));
        registry.register((IForgeRegistryEntry)new ItemHunterAxe());
        registry.register((IForgeRegistryEntry)new ItemHunterCoat(EntityEquipmentSlot.HEAD));
        registry.register((IForgeRegistryEntry)new ItemHunterCoat(EntityEquipmentSlot.CHEST));
        registry.register((IForgeRegistryEntry)new ItemHunterCoat(EntityEquipmentSlot.LEGS));
        registry.register((IForgeRegistryEntry)new ItemHunterCoat(EntityEquipmentSlot.FEET));
        registry.register((IForgeRegistryEntry)new ItemObsidianArmor(EntityEquipmentSlot.HEAD));
        registry.register((IForgeRegistryEntry)new ItemObsidianArmor(EntityEquipmentSlot.CHEST));
        registry.register((IForgeRegistryEntry)new ItemObsidianArmor(EntityEquipmentSlot.LEGS));
        registry.register((IForgeRegistryEntry)new ItemObsidianArmor(EntityEquipmentSlot.FEET));
        registry.register((IForgeRegistryEntry)new ItemHeartSeeker());
        registry.register((IForgeRegistryEntry)new ItemHeartStriker());
        registry.register((IForgeRegistryEntry)new VampirismItem("blood_infused_iron_ingot"));
        registry.register((IForgeRegistryEntry)new VampirismItem("blood_infused_enhanced_iron_ingot"));
        registry.register((IForgeRegistryEntry)new VampirismItem("soul_orb_vampire"));
        registry.register((IForgeRegistryEntry)new ItemVampireCloak());
        registry.register((IForgeRegistryEntry)new ItemGarlicBread());
    }
    
    static boolean fixMapping(final RegistryEvent.MissingMappings.Mapping<Item> mapping) {
        if ("battleaxe".equals(mapping.key.func_110623_a())) {
            mapping.ignore();
            return true;
        }
        final String old = mapping.key.func_110623_a();
        boolean r = checkMapping(mapping, old, (Item)ModItems.armor_of_swiftness_feet, (Item)ModItems.armor_of_swiftness_chest, (Item)ModItems.armor_of_swiftness_head, (Item)ModItems.armor_of_swiftness_legs, ModItems.basic_crossbow, ModItems.basic_double_crossbow, ModItems.basic_tech_crossbow, ModItems.blood_bottle, ModItems.blood_potion, ModItems.crossbow_arrow, ModItems.enhanced_crossbow, ModItems.enhanced_double_crossbow);
        if (!r) {
            r = checkMapping(mapping, old, ModItems.enhanced_tech_crossbow, (Item)ModItems.human_heart, (Item)ModItems.weak_human_heart, ModItems.hunter_axe, (Item)ModItems.hunter_coat_feet, (Item)ModItems.hunter_coat_chest, (Item)ModItems.hunter_coat_head, (Item)ModItems.hunter_coat_legs, (Item)ModItems.hunter_hat0_head, (Item)ModItems.hunter_hat1_head, ModItems.hunter_intel, ModItems.injection, ModItems.item_alchemical_fire, ModItems.item_coffin, ModItems.item_garlic, ModItems.item_med_chair);
        }
        if (!r) {
            r = checkMapping(mapping, old, ModItems.item_tent, (Item)ModItems.obsidian_armor_feet, (Item)ModItems.obsidian_armor_chest, (Item)ModItems.obsidian_armor_head, (Item)ModItems.obsidian_armor_legs, ModItems.pitchfork, ModItems.pure_blood, ModItems.tech_crossbow_ammo_package, ModItems.vampire_blood_bottle, ModItems.vampire_book, ModItems.vampire_fang);
        }
        return r;
    }
    
    private static boolean checkMapping(final RegistryEvent.MissingMappings.Mapping<Item> mapping, final String name, final Item... items) {
        for (final Item i : items) {
            Label_0146: {
                String oldRegisteredName;
                if (i instanceof VampirismHunterArmor) {
                    oldRegisteredName = ((VampirismHunterArmor)i).getOldRegisteredName();
                }
                else {
                    final String newRegisteredName = (i instanceof VampirismItem) ? ((VampirismItem)i).getRegisteredName() : ((i instanceof VampirismItemBloodFood) ? ((VampirismItemBloodFood)i).getRegisteredName() : null);
                    if (newRegisteredName == null) {
                        VampirismMod.log.w("ModItems", "Unknown item class. Unable to determine new registered name during mapping fix", i.getClass());
                        break Label_0146;
                    }
                    oldRegisteredName = newRegisteredName.replaceAll("_", "");
                }
                if (oldRegisteredName.equals(name)) {
                    mapping.remap((IForgeRegistryEntry)i);
                    return true;
                }
            }
        }
        return false;
    }
    
    static void registerBloodConversionRates() {
        final Map<ResourceLocation, Integer> valuesIn = BloodGrinderValueLoader.getBloodGrinderValues();
        for (final ResourceLocation e : valuesIn.keySet()) {
            BloodConversionRegistry.registerItem(e, valuesIn.get(e) * 100);
        }
    }
    
    static {
        vampire_fang = UtilLib.getNull();
        human_heart = UtilLib.getNull();
        weak_human_heart = UtilLib.getNull();
        blood_bottle = UtilLib.getNull();
        item_tent = UtilLib.getNull();
        item_coffin = UtilLib.getNull();
        pure_blood = UtilLib.getNull();
        hunter_intel = UtilLib.getNull();
        item_garlic = UtilLib.getNull();
        injection = UtilLib.getNull();
        item_med_chair = UtilLib.getNull();
        pitchfork = UtilLib.getNull();
        basic_crossbow = UtilLib.getNull();
        basic_double_crossbow = UtilLib.getNull();
        enhanced_crossbow = UtilLib.getNull();
        enhanced_double_crossbow = UtilLib.getNull();
        crossbow_arrow = UtilLib.getNull();
        stake = UtilLib.getNull();
        vampire_blood_bottle = UtilLib.getNull();
        blood_potion = UtilLib.getNull();
        basic_tech_crossbow = UtilLib.getNull();
        enhanced_tech_crossbow = UtilLib.getNull();
        tech_crossbow_ammo_package = UtilLib.getNull();
        vampire_book = UtilLib.getNull();
        holy_water_bottle = UtilLib.getNull();
        holy_water_splash_bottle = UtilLib.getNull();
        holy_salt = UtilLib.getNull();
        holy_salt_water = UtilLib.getNull();
        item_alchemical_fire = UtilLib.getNull();
        garlic_beacon_core = UtilLib.getNull();
        garlic_beacon_core_improved = UtilLib.getNull();
        purified_garlic = UtilLib.getNull();
        pure_salt = UtilLib.getNull();
        armor_of_swiftness_head = UtilLib.getNull();
        armor_of_swiftness_chest = UtilLib.getNull();
        armor_of_swiftness_legs = UtilLib.getNull();
        armor_of_swiftness_feet = UtilLib.getNull();
        hunter_coat_head = UtilLib.getNull();
        hunter_coat_chest = UtilLib.getNull();
        hunter_coat_legs = UtilLib.getNull();
        hunter_coat_feet = UtilLib.getNull();
        obsidian_armor_head = UtilLib.getNull();
        obsidian_armor_chest = UtilLib.getNull();
        obsidian_armor_legs = UtilLib.getNull();
        obsidian_armor_feet = UtilLib.getNull();
        hunter_hat0_head = UtilLib.getNull();
        hunter_hat1_head = UtilLib.getNull();
        hunter_axe = UtilLib.getNull();
        heart_seeker = UtilLib.getNull();
        heart_striker = UtilLib.getNull();
        blood_infused_iron_ingot = UtilLib.getNull();
        blood_infused_enhanced_iron_ingot = UtilLib.getNull();
        soul_orb_vampire = UtilLib.getNull();
        vampire_cloak = UtilLib.getNull();
        garlic_bread = UtilLib.getNull();
    }
}
