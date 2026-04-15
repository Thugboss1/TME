// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.init;

import net.minecraft.inventory.EntityEquipmentSlot;
import com.zeitheron.thaumicadditions.items.ItemZeithScale;
import com.zeitheron.thaumicadditions.items.ItemCrystalBag;
import com.zeitheron.thaumicadditions.items.ItemDisenchantingFabric;
import com.zeitheron.thaumicadditions.items.ItemKnowledgeTome;
import com.zeitheron.thaumicadditions.items.ItemChester;
import com.zeitheron.thaumicadditions.items.seed.ItemVoidSeed;
import com.zeitheron.thaumicadditions.items.seed.ItemVisSeeds;
import com.zeitheron.thaumicadditions.items.ItemVisPod;
import com.zeitheron.thaumicadditions.items.ItemSealSymbol;
import com.zeitheron.thaumicadditions.items.ItemSaltEssence;
import com.zeitheron.thaumicadditions.items.ItemEntityCell;
import com.zeitheron.thaumicadditions.items.armor.ItemMithminiteDress;
import com.zeitheron.thaumicadditions.items.armor.ItemAdaminiteDress;
import com.zeitheron.thaumicadditions.items.weapons.ItemEssentiaPistol;
import com.zeitheron.thaumicadditions.items.weapons.ItemShadowBeamStaff;
import com.zeitheron.thaumicadditions.items.tools.ItemVoidElementalHoe;
import com.zeitheron.thaumicadditions.items.tools.ItemWormholeMirror;
import com.zeitheron.thaumicadditions.items.tools.ItemVoidThaumometer;
import com.zeitheron.thaumicadditions.items.tools.ItemVisScribingTools;
import com.zeitheron.thaumicadditions.items.tools.ItemBoneEye;
import com.zeitheron.thaumicadditions.items.baubles.ItemRechargeCharm;
import com.zeitheron.thaumicadditions.items.baubles.ItemFragnantPendant;
import com.zeitheron.thaumicadditions.items.ItemMaterial;

public class ItemsTAR
{
    public static final ItemMaterial MITHRILLIUM_NUGGET;
    public static final ItemMaterial ADAMINITE_NUGGET;
    public static final ItemMaterial MITHRILLIUM_INGOT;
    public static final ItemMaterial ADAMINITE_INGOT;
    public static final ItemMaterial MITHMINITE_INGOT;
    public static final ItemMaterial MITHRILLIUM_PLATE;
    public static final ItemMaterial ADAMINITE_PLATE;
    public static final ItemMaterial MITHMINITE_PLATE;
    public static final ItemMaterial ADAMINITE_FABRIC;
    public static final ItemMaterial MITHMINITE_FABRIC;
    public static final ItemMaterial MITHRILLIUM_RESONATOR;
    public static final ItemMaterial LEVITATION_DEVICE;
    public static final ItemMaterial SEAL_GLOBE;
    public static final ItemMaterial ODOUR_POWDER;
    public static final ItemMaterial PHANTOM_INK_PHIAL;
    public static final ItemMaterial ZEITH_SCALES;
    public static final ItemFragnantPendant FRAGNANT_PENDANT;
    public static final ItemRechargeCharm RECHARGE_CHARM;
    public static final ItemBoneEye BONE_EYE;
    public static final ItemVisScribingTools VIS_SCRIBING_TOOLS;
    public static final ItemVoidThaumometer VOID_THAUMOMETER;
    public static final ItemWormholeMirror WORMHOLE_MIRROR;
    public static final ItemVoidElementalHoe VOID_ELEMENTAL_HOE;
    public static final ItemShadowBeamStaff SHADOW_BEAM_STAFF;
    public static final ItemEssentiaPistol ESSENTIA_PISTOL;
    public static final ItemAdaminiteDress ADAMINITE_HOOD;
    public static final ItemAdaminiteDress ADAMINITE_ROBE;
    public static final ItemAdaminiteDress ADAMINITE_BELT;
    public static final ItemAdaminiteDress ADAMINITE_BOOTS;
    public static final ItemMithminiteDress MITHMINITE_HOOD;
    public static final ItemMithminiteDress MITHMINITE_ROBE;
    public static final ItemMithminiteDress MITHMINITE_BELT;
    public static final ItemMithminiteDress MITHMINITE_BOOTS;
    public static final ItemEntityCell ENTITY_CELL;
    public static final ItemSaltEssence SALT_ESSENCE;
    public static final ItemSealSymbol SEAL_SYMBOL;
    public static final ItemVisPod VIS_POD;
    public static final ItemVisSeeds VIS_SEEDS;
    public static final ItemVoidSeed VOID_SEED;
    public static final ItemChester CHESTER;
    public static final ItemKnowledgeTome KNOWLEDGE_TOME;
    public static final ItemDisenchantingFabric DISENCHANT_FABRIC;
    public static final ItemCrystalBag CRYSTAL_BAG;
    
    static {
        MITHRILLIUM_NUGGET = new ItemMaterial("mithrillium_nugget", new String[] { "nuggetMithrillium" });
        ADAMINITE_NUGGET = new ItemMaterial("adaminite_nugget", new String[] { "nuggetAdaminite" });
        MITHRILLIUM_INGOT = new ItemMaterial("mithrillium_ingot", new String[] { "ingotMithrillium" });
        ADAMINITE_INGOT = new ItemMaterial("adaminite_ingot", new String[] { "ingotAdaminite" });
        MITHMINITE_INGOT = new ItemMaterial("mithminite_ingot", new String[] { "ingotMithminite" });
        MITHRILLIUM_PLATE = new ItemMaterial("mithrillium_plate", new String[] { "plateMithrillium" });
        ADAMINITE_PLATE = new ItemMaterial("adaminite_plate", new String[] { "plateAdaminite" });
        MITHMINITE_PLATE = new ItemMaterial("mithminite_plate", new String[] { "plateMithminite" });
        ADAMINITE_FABRIC = new ItemMaterial("adaminite_fabric");
        MITHMINITE_FABRIC = new ItemMaterial("mithminite_fabric");
        MITHRILLIUM_RESONATOR = new ItemMaterial("mithrillium_resonator");
        LEVITATION_DEVICE = new ItemMaterial("levitation_device");
        SEAL_GLOBE = new ItemMaterial("seal_globe");
        ODOUR_POWDER = new ItemMaterial("odour_powder");
        PHANTOM_INK_PHIAL = new ItemMaterial("phantom_ink_phial");
        ZEITH_SCALES = new ItemZeithScale();
        FRAGNANT_PENDANT = new ItemFragnantPendant();
        RECHARGE_CHARM = new ItemRechargeCharm();
        BONE_EYE = new ItemBoneEye();
        VIS_SCRIBING_TOOLS = new ItemVisScribingTools();
        VOID_THAUMOMETER = new ItemVoidThaumometer();
        WORMHOLE_MIRROR = new ItemWormholeMirror();
        VOID_ELEMENTAL_HOE = new ItemVoidElementalHoe();
        SHADOW_BEAM_STAFF = new ItemShadowBeamStaff();
        ESSENTIA_PISTOL = new ItemEssentiaPistol();
        ADAMINITE_HOOD = new ItemAdaminiteDress(EntityEquipmentSlot.HEAD).setTranslationKey("adaminite_hood");
        ADAMINITE_ROBE = new ItemAdaminiteDress(EntityEquipmentSlot.CHEST).setTranslationKey("adaminite_robe");
        ADAMINITE_BELT = new ItemAdaminiteDress(EntityEquipmentSlot.LEGS).setTranslationKey("adaminite_belt");
        ADAMINITE_BOOTS = new ItemAdaminiteDress(EntityEquipmentSlot.FEET).setTranslationKey("adaminite_boots");
        MITHMINITE_HOOD = new ItemMithminiteDress(EntityEquipmentSlot.HEAD).setTranslationKey("mithminite_hood");
        MITHMINITE_ROBE = new ItemMithminiteDress(EntityEquipmentSlot.CHEST).setTranslationKey("mithminite_robe");
        MITHMINITE_BELT = new ItemMithminiteDress(EntityEquipmentSlot.LEGS).setTranslationKey("mithminite_belt");
        MITHMINITE_BOOTS = new ItemMithminiteDress(EntityEquipmentSlot.FEET).setTranslationKey("mithminite_boots");
        ENTITY_CELL = new ItemEntityCell();
        SALT_ESSENCE = new ItemSaltEssence();
        SEAL_SYMBOL = new ItemSealSymbol();
        VIS_POD = new ItemVisPod();
        VIS_SEEDS = new ItemVisSeeds();
        VOID_SEED = new ItemVoidSeed();
        CHESTER = new ItemChester();
        KNOWLEDGE_TOME = new ItemKnowledgeTome();
        DISENCHANT_FABRIC = new ItemDisenchantingFabric();
        CRYSTAL_BAG = new ItemCrystalBag();
    }
}
