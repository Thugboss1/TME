// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common;

import com.google.common.collect.Lists;
import c4.conarm.lib.ArmoryRegistry;
import slimeknights.tconstruct.library.tools.IPattern;
import java.util.Iterator;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import slimeknights.tconstruct.library.tools.Pattern;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.tools.TinkerTools;
import slimeknights.tconstruct.library.tools.IToolPart;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import c4.conarm.common.items.ItemConarmMat;
import c4.conarm.lib.utils.ConstructUtils;
import c4.conarm.common.items.armor.Boots;
import c4.conarm.common.items.armor.Leggings;
import c4.conarm.common.items.armor.Chestplate;
import c4.conarm.common.items.armor.Helmet;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.registries.IForgeRegistry;
import c4.conarm.common.items.ItemBase;
import c4.conarm.common.items.ItemPolishingKit;
import c4.conarm.common.items.ItemArmoryBook;
import c4.conarm.lib.armor.ArmorCore;
import c4.conarm.common.blocks.BlockSoftObsidian;
import c4.conarm.common.blocks.BlockArmorStation;
import c4.conarm.common.blocks.BlockArmorForge;
import c4.conarm.common.items.AccessoryBase;
import c4.conarm.lib.armor.ArmorPart;
import net.minecraft.item.Item;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;

public class ConstructsRegistry
{
    public static List<Pair<Item, ArmorPart>> armorPartPatterns;
    public static AccessoryBase travelBelt;
    public static AccessoryBase travelPotion;
    public static AccessoryBase travelSack;
    public static AccessoryBase travelGoggles;
    public static AccessoryBase travelNight;
    public static AccessoryBase travelSoul;
    public static AccessoryBase travelSneak;
    public static AccessoryBase travelSlowFall;
    public static BlockArmorForge armorForge;
    public static BlockArmorStation armorStation;
    public static BlockSoftObsidian softObsidian;
    public static ArmorPart helmetCore;
    public static ArmorPart armorTrim;
    public static ArmorPart armorPlate;
    public static ArmorPart chestCore;
    public static ArmorPart leggingsCore;
    public static ArmorPart bootsCore;
    public static ArmorCore helmet;
    public static ArmorCore chestplate;
    public static ArmorCore leggings;
    public static ArmorCore boots;
    public static ItemArmoryBook book;
    public static ItemPolishingKit polishingKit;
    public static ItemBase invisibleInk;
    public static ItemBase resistMat;
    public static ItemBase fireResistMat;
    public static ItemBase projResistMat;
    public static ItemBase blastResistMat;
    public static ItemBase gauntletMat;
    public static ItemBase gauntletAttack;
    public static ItemBase gauntletSpeed;
    public static ItemBase gauntletReach;
    public static ItemBase frostySoles;
    public static ItemBase travelCloak;
    public static ItemBase travelBeltBase;
    public static ItemBase travelGogglesBase;
    
    public static void registerArmorParts(final IForgeRegistry<Item> registry) {
        ConstructsRegistry.helmetCore = registerArmorPart(registry, new ArmorPart(576, EntityEquipmentSlot.HEAD), "helmet_core");
        ConstructsRegistry.armorTrim = registerArmorPart(registry, new ArmorPart(144), "armor_trim");
        ConstructsRegistry.armorPlate = registerArmorPart(registry, new ArmorPart(432), "armor_plate");
        ConstructsRegistry.chestCore = registerArmorPart(registry, new ArmorPart(864, EntityEquipmentSlot.CHEST), "chest_core");
        ConstructsRegistry.leggingsCore = registerArmorPart(registry, new ArmorPart(720, EntityEquipmentSlot.LEGS), "leggings_core");
        ConstructsRegistry.bootsCore = registerArmorPart(registry, new ArmorPart(576, EntityEquipmentSlot.FEET), "boots_core");
    }
    
    public static void initModels() {
        ConstructsRegistry.travelBeltBase.initModel();
        ConstructsRegistry.travelBelt.initModel();
        ConstructsRegistry.travelPotion.initModel();
        ConstructsRegistry.travelSack.initModel();
        ConstructsRegistry.travelGogglesBase.initModel();
        ConstructsRegistry.travelGoggles.initModel();
        ConstructsRegistry.travelNight.initModel();
        ConstructsRegistry.travelSoul.initModel();
        ConstructsRegistry.travelCloak.initModel();
        ConstructsRegistry.travelSlowFall.initModel();
        ConstructsRegistry.travelSneak.initModel();
        ConstructsRegistry.book.initModel();
        ConstructsRegistry.resistMat.initModel();
        ConstructsRegistry.fireResistMat.initModel();
        ConstructsRegistry.projResistMat.initModel();
        ConstructsRegistry.blastResistMat.initModel();
        ConstructsRegistry.gauntletMat.initModel();
        ConstructsRegistry.gauntletAttack.initModel();
        ConstructsRegistry.gauntletSpeed.initModel();
        ConstructsRegistry.gauntletReach.initModel();
        ConstructsRegistry.invisibleInk.initModel();
        ConstructsRegistry.frostySoles.initModel();
    }
    
    public static void registerArmorPieces(final IForgeRegistry<Item> registry) {
        ConstructsRegistry.helmet = registerArmorPiece(registry, new Helmet("classic"), "helmet");
        ConstructsRegistry.chestplate = registerArmorPiece(registry, new Chestplate("classic"), "chestplate");
        ConstructsRegistry.leggings = registerArmorPiece(registry, new Leggings("classic"), "leggings");
        ConstructsRegistry.boots = registerArmorPiece(registry, new Boots("classic"), "boots");
    }
    
    public static void registerItems(final IForgeRegistry<Item> registry) {
        ConstructsRegistry.book = ConstructUtils.registerItem(registry, new ItemArmoryBook(), "book");
        ConstructsRegistry.invisibleInk = ConstructUtils.registerItem(registry, new ItemConarmMat(), "invisible_ink");
        ConstructsRegistry.resistMat = ConstructUtils.registerItem(registry, new ItemConarmMat(), "resist_mat");
        ConstructsRegistry.fireResistMat = ConstructUtils.registerItem(registry, new ItemConarmMat(), "resist_mat_fire");
        ConstructsRegistry.projResistMat = ConstructUtils.registerItem(registry, new ItemConarmMat(), "resist_mat_proj");
        ConstructsRegistry.blastResistMat = ConstructUtils.registerItem(registry, new ItemConarmMat(), "resist_mat_blast");
        ConstructsRegistry.gauntletMat = ConstructUtils.registerItem(registry, new ItemBase(), "gauntlet_mat");
        ConstructsRegistry.gauntletSpeed = ConstructUtils.registerItem(registry, new ItemConarmMat(), "gauntlet_mat_speed");
        ConstructsRegistry.gauntletAttack = ConstructUtils.registerItem(registry, new ItemConarmMat(), "gauntlet_mat_attack");
        ConstructsRegistry.gauntletReach = ConstructUtils.registerItem(registry, new ItemConarmMat(), "gauntlet_mat_reach");
        ConstructsRegistry.frostySoles = ConstructUtils.registerItem(registry, new ItemConarmMat(), "frosty_soles");
        ConstructsRegistry.travelBeltBase = ConstructUtils.registerItem(registry, new ItemBase(), "travel_belt_base");
        ConstructsRegistry.travelBelt = ConstructUtils.registerItem(registry, new AccessoryBase(EntityEquipmentSlot.LEGS), "travel_belt");
        ConstructsRegistry.travelPotion = ConstructUtils.registerItem(registry, new AccessoryBase(EntityEquipmentSlot.LEGS), "travel_potion");
        ConstructsRegistry.travelSack = ConstructUtils.registerItem(registry, new AccessoryBase(EntityEquipmentSlot.CHEST), "travel_sack");
        ConstructsRegistry.travelGogglesBase = ConstructUtils.registerItem(registry, new ItemBase(), "travel_goggles_base");
        ConstructsRegistry.travelGoggles = ConstructUtils.registerItem(registry, new AccessoryBase(EntityEquipmentSlot.HEAD), "travel_goggles");
        ConstructsRegistry.travelNight = ConstructUtils.registerItem(registry, new AccessoryBase(EntityEquipmentSlot.HEAD), "travel_night");
        ConstructsRegistry.travelCloak = ConstructUtils.registerItem(registry, new ItemBase(), "travel_cloak");
        ConstructsRegistry.travelSneak = ConstructUtils.registerItem(registry, new AccessoryBase(EntityEquipmentSlot.CHEST), "travel_sneak");
        ConstructsRegistry.travelSlowFall = ConstructUtils.registerItem(registry, new AccessoryBase(EntityEquipmentSlot.CHEST), "travel_slowfall");
        ConstructsRegistry.travelSoul = ConstructUtils.registerItem(registry, new AccessoryBase(EntityEquipmentSlot.HEAD), "travel_soul");
        (ConstructsRegistry.polishingKit = (ItemPolishingKit)registerArmorPart(registry, new ItemPolishingKit(), "polishing_kit")).func_77637_a((CreativeTabs)TinkerRegistry.tabParts);
        TinkerRegistry.registerToolPart((IToolPart)ConstructsRegistry.polishingKit);
        TinkerRegistry.registerStencilTableCrafting(Pattern.setTagForPart(new ItemStack((Item)TinkerTools.pattern), (Item)ConstructsRegistry.polishingKit));
    }
    
    private static <T extends ArmorCore> T registerArmorPiece(final IForgeRegistry<Item> registry, final T item, final String name) {
        for (final PartMaterialType pmt : item.getRequiredComponents()) {
            for (final IToolPart ap : pmt.getPossibleParts()) {
                TinkerRegistry.registerToolPart(ap);
            }
        }
        return ConstructUtils.registerItem(registry, item, name);
    }
    
    private static ArmorPart registerArmorPart(final IForgeRegistry<Item> registry, final ArmorPart part, final String name) {
        return registerArmorPart(registry, part, name, TinkerTools.pattern);
    }
    
    private static <T extends Item & IPattern> ArmorPart registerArmorPart(final IForgeRegistry<Item> registry, final ArmorPart part, final String name, final T pattern) {
        final ArmorPart ret = ConstructUtils.registerItem(registry, part, name);
        ArmoryRegistry.armorParts.add(ret);
        if (pattern != null) {
            ConstructsRegistry.armorPartPatterns.add((Pair<Item, ArmorPart>)Pair.of((Object)pattern, (Object)ret));
        }
        return ret;
    }
    
    static {
        ConstructsRegistry.armorPartPatterns = Lists.newLinkedList();
    }
}
