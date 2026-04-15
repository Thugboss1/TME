// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import java.util.HashMap;
import slimeknights.tconstruct.library.traits.ITrait;
import slimeknights.tconstruct.tools.modifiers.ModExtraTrait;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import slimeknights.tconstruct.library.tools.IToolPart;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import c4.conarm.lib.armor.ArmorCore;
import java.util.function.Consumer;
import java.util.Iterator;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.TinkerRegistry;
import c4.conarm.lib.materials.ArmorMaterialType;
import com.google.common.collect.Lists;
import slimeknights.tconstruct.tools.TinkerModifiers;
import c4.conarm.lib.ArmoryRegistry;
import c4.conarm.common.armor.modifiers.accessories.ModTravelSneak;
import c4.conarm.common.armor.modifiers.accessories.ModTravelSlowFall;
import c4.conarm.common.armor.modifiers.accessories.ModTravelSoul;
import c4.conarm.common.armor.modifiers.accessories.ModTravelNight;
import c4.conarm.common.armor.modifiers.accessories.ModTravelGoggles;
import c4.conarm.common.armor.modifiers.accessories.ModTravelSack;
import c4.conarm.common.armor.modifiers.accessories.ModTravelPotion;
import c4.conarm.common.armor.modifiers.accessories.ModTravelBelt;
import net.minecraft.enchantment.EnchantmentProtection;
import slimeknights.tconstruct.shared.TinkerCommons;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import slimeknights.mantle.util.RecipeMatch;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import c4.conarm.common.ConstructsRegistry;
import slimeknights.tconstruct.library.modifiers.IModifier;
import c4.conarm.lib.utils.RecipeMatchHolder;
import java.util.Map;
import java.util.List;
import c4.conarm.lib.modifiers.AccessoryModifier;
import slimeknights.tconstruct.library.modifiers.Modifier;

public class ArmorModifiers
{
    public static Modifier modSpeedy;
    public static Modifier modParasitic;
    public static Modifier modPowerful;
    public static Modifier modTelekinetic;
    public static Modifier modDexterous;
    public static Modifier modEmerald;
    public static Modifier modDiamond;
    public static Modifier modAmphibious;
    public static Modifier modWaterwalk;
    public static Modifier modSticky;
    public static Modifier modShulkerweight;
    public static Modifier modHighStride;
    public static Modifier modGlowing;
    public static Modifier modConcealed;
    public static Modifier modMending;
    public static Modifier modFireResist;
    public static Modifier modProjResist;
    public static Modifier modBlastResist;
    public static Modifier modResist;
    public static Modifier modReinforced;
    public static Modifier modSoulbound;
    public static Modifier modPolished;
    public static Modifier modExtraTrait;
    public static AccessoryModifier modTravelBelt;
    public static AccessoryModifier modTravelPotion;
    public static AccessoryModifier modTravelSack;
    public static AccessoryModifier modTravelGoggles;
    public static AccessoryModifier modTravelNight;
    public static AccessoryModifier modTravelSoul;
    public static AccessoryModifier modTravelSneak;
    public static AccessoryModifier modTravelSlowFall;
    static List<Modifier> polishedMods;
    static List<Modifier> extraTraitMods;
    private static Map<String, ModExtraArmorTrait> extraTraitLookup;
    
    public static void setupModifiers() {
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modSpeedy = (Modifier)new ModSpeedy(50)), "dustRedstone");
        RecipeMatchHolder.addItem((IModifier)ArmorModifiers.modSpeedy, "blockRedstone", 1, 9);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modConcealed = (Modifier)new ModConcealed()), ConstructsRegistry.invisibleInk);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modPowerful = (Modifier)new ModPowerful()), ConstructsRegistry.gauntletAttack);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modDexterous = (Modifier)new ModDexterous()), ConstructsRegistry.gauntletSpeed);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modTelekinetic = (Modifier)new ModTelekinetic()), ConstructsRegistry.gauntletReach);
        RecipeMatchHolder.addRecipeMatch((IModifier)(ArmorModifiers.modGlowing = (Modifier)new ModGlowing()), (RecipeMatch)new RecipeMatch.ItemCombination(1, new ItemStack[] { new ItemStack(Items.field_151114_aO), new ItemStack(Items.field_151061_bv), new ItemStack(Items.field_151114_aO) }));
        RecipeMatchHolder.addRecipeMatch((IModifier)(ArmorModifiers.modHighStride = (Modifier)new ModHighStride()), (RecipeMatch)new RecipeMatch.ItemCombination(1, new ItemStack[] { new ItemStack((Block)Blocks.field_150331_J), new ItemStack((Block)Blocks.field_150331_J) }));
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modShulkerweight = (Modifier)new ModShulkerweight(20)), Items.field_185162_cT);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modSticky = (Modifier)new ModSticky()), Blocks.field_150321_G, 1);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modParasitic = (Modifier)new ModParasitic()), "boneWithered");
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modDiamond = (Modifier)new ModDiamond()), "gemDiamond");
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modEmerald = (Modifier)new ModEmerald()), "gemEmerald");
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modSoulbound = (Modifier)new ModSoulbound()), Items.field_151156_bN);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modMending = (Modifier)new ModMending()), TinkerCommons.matMendingMoss, 1, 1);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modReinforced = (Modifier)new ModReinforced()), TinkerCommons.matReinforcement, 1, 1);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modFireResist = (Modifier)new ModResistantType("fire_resistant", 15375922, EnchantmentProtection.Type.FIRE)), ConstructsRegistry.fireResistMat);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modBlastResist = (Modifier)new ModResistantType("blast_resistant", 8793389, EnchantmentProtection.Type.EXPLOSION)), ConstructsRegistry.blastResistMat);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modProjResist = (Modifier)new ModResistantType("projectile_resistant", 1070923, EnchantmentProtection.Type.PROJECTILE)), ConstructsRegistry.projResistMat);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modResist = (Modifier)new ModResistantType("resistant", 16774902, EnchantmentProtection.Type.ALL)), ConstructsRegistry.resistMat);
        RecipeMatchHolder.addRecipeMatch((IModifier)(ArmorModifiers.modAmphibious = (Modifier)new ModAmphibious()), (RecipeMatch)new RecipeMatch.ItemCombination(1, new ItemStack[] { new ItemStack(Blocks.field_150359_w), new ItemStack(Items.field_179563_cD), new ItemStack(Blocks.field_150359_w) }));
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modWaterwalk = (Modifier)new ModFrostWalker()), ConstructsRegistry.frostySoles);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modTravelBelt = new ModTravelBelt()), ConstructsRegistry.travelBelt);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modTravelPotion = new ModTravelPotion()), ConstructsRegistry.travelPotion);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modTravelSack = new ModTravelSack()), ConstructsRegistry.travelSack);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modTravelGoggles = new ModTravelGoggles()), ConstructsRegistry.travelGoggles);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modTravelNight = new ModTravelNight()), ConstructsRegistry.travelNight);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modTravelSoul = new ModTravelSoul()), ConstructsRegistry.travelSoul);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modTravelSlowFall = new ModTravelSlowFall()), ConstructsRegistry.travelSlowFall);
        RecipeMatchHolder.addItem((IModifier)(ArmorModifiers.modTravelSneak = new ModTravelSneak()), ConstructsRegistry.travelSneak);
        ArmoryRegistry.registerModifier((IModifier)(ArmorModifiers.modPolished = new ModPolishedDisplay()));
        ArmoryRegistry.registerModifier((IModifier)(ArmorModifiers.modExtraTrait = new ModExtraArmorTraitDisplay()));
        ArmoryRegistry.registerModifier(TinkerModifiers.modCreative.getIdentifier(), (IModifier)TinkerModifiers.modCreative);
        RecipeMatchHolder.addItem((IModifier)TinkerModifiers.modCreative, TinkerCommons.matCreativeModifier, 1, 1);
    }
    
    public static void registerPolishedModifiers() {
        ArmorModifiers.polishedMods = Lists.newArrayList();
        for (final Material mat : TinkerRegistry.getAllMaterialsWithStats(ArmorMaterialType.PLATES)) {
            final ModPolished mod = new ModPolished(mat);
            ArmorModifiers.polishedMods.add((Modifier)mod);
            ArmoryRegistry.registerModifier((IModifier)mod);
        }
    }
    
    public static void registerExtraTraitModifiers() {
        TinkerRegistry.getAllMaterials().forEach(ArmorModifiers::registerExtraTraitModifiers);
        ArmorModifiers.extraTraitMods = Lists.newArrayList((Iterable)ArmorModifiers.extraTraitLookup.values());
    }
    
    private static void registerExtraTraitModifiers(final Material material) {
        ArmoryRegistry.getArmor().forEach(armor -> registerExtraTraitModifiers(material, armor));
    }
    
    private static void registerExtraTraitModifiers(final Material material, final ArmorCore armor) {
        armor.getRequiredComponents().forEach(pmt -> registerExtraTraitModifiers(material, armor, pmt));
    }
    
    private static void registerExtraTraitModifiers(final Material material, final ArmorCore armor, final PartMaterialType partMaterialType) {
        partMaterialType.getPossibleParts().forEach(part -> registerExtraTraitModifiers(material, armor, partMaterialType, part));
    }
    
    private static <T extends Item & IToolPart> void registerExtraTraitModifiers(final Material material, final ArmorCore armor, final PartMaterialType partMaterialType, final IToolPart armorPart) {
        if (armorPart instanceof Item) {
            final Collection<ITrait> traits = partMaterialType.getApplicableTraitsForMaterial(material);
            if (!traits.isEmpty()) {
                final Collection<ITrait> traits2 = (Collection<ITrait>)ImmutableSet.copyOf((Collection)traits);
                final String identifier = ModExtraTrait.generateIdentifier(material, (Collection)traits2);
                final ModExtraArmorTrait mod = ArmorModifiers.extraTraitLookup.computeIfAbsent(identifier, id -> new ModExtraArmorTrait(material, traits2, identifier));
                mod.addCombination(armor, (Item)armorPart);
            }
        }
    }
    
    static {
        ArmorModifiers.extraTraitLookup = new HashMap<String, ModExtraArmorTrait>();
    }
}
