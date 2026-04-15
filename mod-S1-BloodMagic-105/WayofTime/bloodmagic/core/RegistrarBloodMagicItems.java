// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.core;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.Items;
import java.util.Set;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.block.Block;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.HashSet;
import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import java.util.function.Consumer;
import com.google.common.collect.Sets;
import WayofTime.bloodmagic.client.IMeshProvider;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import java.util.Collection;
import WayofTime.bloodmagic.item.soulBreath.ItemFlightScroll;
import WayofTime.bloodmagic.item.ItemAlchemicVial;
import WayofTime.bloodmagic.item.ItemPotionFlask;
import WayofTime.bloodmagic.item.ItemDemonWillGauge;
import WayofTime.bloodmagic.item.alchemy.ItemLivingArmourPointsUpgrade;
import WayofTime.bloodmagic.item.ItemSanguineBook;
import WayofTime.bloodmagic.item.alchemy.ItemCuttingFluid;
import WayofTime.bloodmagic.item.routing.ItemFluidRouterFilter;
import WayofTime.bloodmagic.item.routing.ItemRouterFilter;
import WayofTime.bloodmagic.item.routing.ItemNodeRouter;
import WayofTime.bloodmagic.item.soul.ItemSentientShovel;
import WayofTime.bloodmagic.item.soul.ItemSentientPickaxe;
import WayofTime.bloodmagic.item.soul.ItemSentientAxe;
import WayofTime.bloodmagic.item.soul.ItemSentientArmourGem;
import WayofTime.bloodmagic.item.soul.ItemSentientBow;
import WayofTime.bloodmagic.item.soul.ItemSentientSword;
import WayofTime.bloodmagic.item.soul.ItemSoulSnare;
import WayofTime.bloodmagic.item.soul.ItemSoulGem;
import WayofTime.bloodmagic.item.soul.ItemMonsterSoul;
import WayofTime.bloodmagic.item.ItemArcaneAshes;
import WayofTime.bloodmagic.item.ItemUpgradeTrainer;
import WayofTime.bloodmagic.item.ItemUpgradeTome;
import WayofTime.bloodmagic.item.ItemAltarMaker;
import WayofTime.bloodmagic.item.armour.ItemSentientArmour;
import WayofTime.bloodmagic.item.armour.ItemLivingArmour;
import net.minecraft.inventory.EntityEquipmentSlot;
import WayofTime.bloodmagic.item.types.ShardType;
import WayofTime.bloodmagic.item.ItemExperienceBook;
import WayofTime.bloodmagic.item.ItemTelepositionFocus;
import WayofTime.bloodmagic.item.ItemDemonCrystal;
import WayofTime.bloodmagic.item.ItemEnum;
import WayofTime.bloodmagic.item.types.ComponentTypes;
import WayofTime.bloodmagic.item.sigil.ItemSigilFrost;
import WayofTime.bloodmagic.item.sigil.ItemSigilBounce;
import WayofTime.bloodmagic.item.sigil.ItemSigilClaw;
import WayofTime.bloodmagic.item.sigil.ItemSigilTransposition;
import WayofTime.bloodmagic.item.sigil.ItemSigilTeleposition;
import WayofTime.bloodmagic.item.sigil.ItemSigilHolding;
import WayofTime.bloodmagic.item.sigil.ItemSigilEnderSeverance;
import WayofTime.bloodmagic.item.sigil.ItemSigilCompression;
import WayofTime.bloodmagic.item.sigil.ItemSigilWhirlwind;
import WayofTime.bloodmagic.item.sigil.ItemSigilPhantomBridge;
import WayofTime.bloodmagic.item.sigil.ItemSigilFastMiner;
import WayofTime.bloodmagic.item.sigil.ItemSigilHaste;
import WayofTime.bloodmagic.item.sigil.ItemSigilSuppression;
import WayofTime.bloodmagic.item.sigil.ItemSigilMagnetism;
import WayofTime.bloodmagic.item.sigil.ItemSigilElementalAffinity;
import WayofTime.bloodmagic.item.sigil.ItemSigilBloodLight;
import WayofTime.bloodmagic.item.sigil.ItemSigilGreenGrove;
import WayofTime.bloodmagic.item.sigil.ItemSigilVoid;
import WayofTime.bloodmagic.item.sigil.ItemSigilLava;
import WayofTime.bloodmagic.item.sigil.ItemSigilWater;
import WayofTime.bloodmagic.item.sigil.ItemSigilAir;
import WayofTime.bloodmagic.item.sigil.ItemSigilDivination;
import WayofTime.bloodmagic.item.ItemBoundShovel;
import WayofTime.bloodmagic.item.ItemBoundAxe;
import WayofTime.bloodmagic.item.ItemBoundPickaxe;
import WayofTime.bloodmagic.item.ItemBoundSword;
import WayofTime.bloodmagic.item.ItemLavaCrystal;
import WayofTime.bloodmagic.item.ItemRitualReader;
import WayofTime.bloodmagic.item.ItemRitualDismantler;
import WayofTime.bloodmagic.item.ItemRitualDiviner;
import WayofTime.bloodmagic.item.ItemDaggerOfSacrifice;
import WayofTime.bloodmagic.item.gear.ItemPackSelfSacrifice;
import WayofTime.bloodmagic.item.gear.ItemPackSacrifice;
import WayofTime.bloodmagic.item.ItemSacrificialDagger;
import WayofTime.bloodmagic.item.ItemInscriptionTool;
import WayofTime.bloodmagic.item.ItemSlate;
import WayofTime.bloodmagic.item.ItemActivationCrystal;
import WayofTime.bloodmagic.item.ItemBloodOrb;
import WayofTime.bloodmagic.block.IBMBlock;
import com.google.common.collect.Lists;
import net.minecraftforge.event.RegistryEvent;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "bloodmagic")
@GameRegistry.ObjectHolder("bloodmagic")
public class RegistrarBloodMagicItems
{
    public static final Item BLOOD_ORB;
    public static final Item ACTIVATION_CRYSTAL;
    public static final Item SLATE;
    public static final Item INSCRIPTION_TOOL;
    public static final Item SACRIFICIAL_DAGGER;
    public static final Item PACK_SELF_SACRIFICE;
    public static final Item PACK_SACRIFICE;
    public static final Item DAGGER_OF_SACRIFICE;
    public static final Item RITUAL_DIVINER;
    public static final Item RITUAL_DISMANTLER;
    public static final Item RITUAL_READER;
    public static final Item LAVA_CRYSTAL;
    public static final Item BOUND_SWORD;
    public static final Item BOUND_PICKAXE;
    public static final Item BOUND_AXE;
    public static final Item BOUND_SHOVEL;
    public static final Item SIGIL_DIVINATION;
    public static final Item SIGIL_AIR;
    public static final Item SIGIL_WATER;
    public static final Item SIGIL_LAVA;
    public static final Item SIGIL_VOID;
    public static final Item SIGIL_GREEN_GROVE;
    public static final Item SIGIL_BLOOD_LIGHT;
    public static final Item SIGIL_ELEMENTAL_AFFINITY;
    public static final Item SIGIL_HASTE;
    public static final Item SIGIL_MAGNETISM;
    public static final Item SIGIL_SUPPRESSION;
    public static final Item SIGIL_FAST_MINER;
    public static final Item SIGIL_SEER;
    public static final Item SIGIL_ENDER_SEVERANCE;
    public static final Item SIGIL_WHIRLWIND;
    public static final Item SIGIL_PHANTOM_BRIDGE;
    public static final Item SIGIL_COMPRESSION;
    public static final Item SIGIL_HOLDING;
    public static final Item SIGIL_TELEPOSITION;
    public static final Item SIGIL_TRANSPOSITION;
    public static final Item SIGIL_CLAW;
    public static final Item SIGIL_BOUNCE;
    public static final Item SIGIL_FROST;
    public static final Item COMPONENT;
    public static final Item ITEM_DEMON_CRYSTAL;
    public static final Item TELEPOSITION_FOCUS;
    public static final Item EXPERIENCE_TOME;
    public static final Item BLOOD_SHARD;
    public static final Item LIVING_ARMOUR_HELMET;
    public static final Item LIVING_ARMOUR_CHEST;
    public static final Item LIVING_ARMOUR_LEGGINGS;
    public static final Item LIVING_ARMOUR_BOOTS;
    public static final Item SENTIENT_ARMOUR_HELMET;
    public static final Item SENTIENT_ARMOUR_CHEST;
    public static final Item SENTIENT_ARMOUR_LEGGINGS;
    public static final Item SENTIENT_ARMOUR_BOOTS;
    public static final Item ALTAR_MAKER;
    public static final Item UPGRADE_TOME;
    public static final Item UPGRADE_TRAINER;
    public static final Item ARCANE_ASHES;
    public static final Item MONSTER_SOUL;
    public static final Item SOUL_GEM;
    public static final Item SOUL_SNARE;
    public static final Item SENTIENT_SWORD;
    public static final Item SENTIENT_BOW;
    public static final Item SENTIENT_ARMOUR_GEM;
    public static final Item SENTIENT_AXE;
    public static final Item SENTIENT_PICKAXE;
    public static final Item SENTIENT_SHOVEL;
    public static final Item NODE_ROUTER;
    public static final Item BASE_ITEM_FILTER;
    public static final Item BASE_FLUID_FILTER;
    public static final Item CUTTING_FLUID;
    public static final Item SANGUINE_BOOK;
    public static final Item POINTS_UPGRADE;
    public static final Item DEMON_WILL_GAUGE;
    public static final Item POTION_FLASK;
    public static final Item ALCHEMIC_VIAL;
    public static final Item ICARUS_SCROLL;
    public static Item.ToolMaterial BOUND_TOOL_MATERIAL;
    public static Item.ToolMaterial SOUL_TOOL_MATERIAL;
    public static List<Item> items;
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> event) {
        RegistrarBloodMagicItems.items = Lists.newArrayList();
        RegistrarBloodMagicBlocks.blocks.stream().filter(block -> block instanceof IBMBlock && ((IBMBlock)block).getItem() != null).forEach(block -> {
            final IBMBlock bmBlock = (IBMBlock)block;
            RegistrarBloodMagicItems.items.add((Item)bmBlock.getItem().setRegistryName(block.getRegistryName()));
            return;
        });
        RegistrarBloodMagicItems.items.addAll(Lists.newArrayList((Object[])new Item[] { (Item)new ItemBloodOrb().setRegistryName("blood_orb"), (Item)new ItemActivationCrystal().setRegistryName("activation_crystal"), (Item)new ItemSlate().setRegistryName("slate"), (Item)new ItemInscriptionTool().setRegistryName("inscription_tool"), (Item)new ItemSacrificialDagger().setRegistryName("sacrificial_dagger"), (Item)new ItemPackSacrifice().setRegistryName("pack_sacrifice"), (Item)new ItemPackSelfSacrifice().setRegistryName("pack_self_sacrifice"), (Item)new ItemDaggerOfSacrifice().setRegistryName("dagger_of_sacrifice"), (Item)new ItemRitualDiviner().setRegistryName("ritual_diviner"), (Item)new ItemRitualDismantler().setRegistryName("ritual_dismantler"), (Item)new ItemRitualReader().setRegistryName("ritual_reader"), (Item)new ItemLavaCrystal().setRegistryName("lava_crystal"), (Item)new ItemBoundSword().setRegistryName("bound_sword"), (Item)new ItemBoundPickaxe().setRegistryName("bound_pickaxe"), (Item)new ItemBoundAxe().setRegistryName("bound_axe"), (Item)new ItemBoundShovel().setRegistryName("bound_shovel"), (Item)new ItemSigilDivination(true).setRegistryName("sigil_divination"), (Item)new ItemSigilAir().setRegistryName("sigil_air"), (Item)new ItemSigilWater().setRegistryName("sigil_water"), (Item)new ItemSigilLava().setRegistryName("sigil_lava"), (Item)new ItemSigilVoid().setRegistryName("sigil_void"), (Item)new ItemSigilGreenGrove().setRegistryName("sigil_green_grove"), (Item)new ItemSigilBloodLight().setRegistryName("sigil_blood_light"), (Item)new ItemSigilElementalAffinity().setRegistryName("sigil_elemental_affinity"), (Item)new ItemSigilMagnetism().setRegistryName("sigil_magnetism"), (Item)new ItemSigilSuppression().setRegistryName("sigil_suppression"), (Item)new ItemSigilHaste().setRegistryName("sigil_haste"), (Item)new ItemSigilFastMiner().setRegistryName("sigil_fast_miner"), (Item)new ItemSigilDivination(false).setRegistryName("sigil_seer"), (Item)new ItemSigilPhantomBridge().setRegistryName("sigil_phantom_bridge"), (Item)new ItemSigilWhirlwind().setRegistryName("sigil_whirlwind"), (Item)new ItemSigilCompression().setRegistryName("sigil_compression"), (Item)new ItemSigilEnderSeverance().setRegistryName("sigil_ender_severance"), (Item)new ItemSigilHolding().setRegistryName("sigil_holding"), (Item)new ItemSigilTeleposition().setRegistryName("sigil_teleposition"), (Item)new ItemSigilTransposition().setRegistryName("sigil_transposition"), (Item)new ItemSigilClaw().setRegistryName("sigil_claw"), (Item)new ItemSigilBounce().setRegistryName("sigil_bounce"), (Item)new ItemSigilFrost().setRegistryName("sigil_frost"), (Item)new ItemEnum.Variant(ComponentTypes.class, "baseComponent").setRegistryName("component"), (Item)new ItemDemonCrystal().setRegistryName("item_demon_crystal"), (Item)new ItemTelepositionFocus().setRegistryName("teleposition_focus"), (Item)new ItemExperienceBook().setRegistryName("experience_tome"), (Item)new ItemEnum.Variant(ShardType.class, "blood_shard").setRegistryName("blood_shard"), (Item)new ItemLivingArmour(EntityEquipmentSlot.HEAD).setRegistryName("living_armour_helmet"), (Item)new ItemLivingArmour(EntityEquipmentSlot.CHEST).setRegistryName("living_armour_chest"), (Item)new ItemLivingArmour(EntityEquipmentSlot.LEGS).setRegistryName("living_armour_leggings"), (Item)new ItemLivingArmour(EntityEquipmentSlot.FEET).setRegistryName("living_armour_boots"), (Item)new ItemSentientArmour(EntityEquipmentSlot.HEAD).setRegistryName("sentient_armour_helmet"), (Item)new ItemSentientArmour(EntityEquipmentSlot.CHEST).setRegistryName("sentient_armour_chest"), (Item)new ItemSentientArmour(EntityEquipmentSlot.LEGS).setRegistryName("sentient_armour_leggings"), (Item)new ItemSentientArmour(EntityEquipmentSlot.FEET).setRegistryName("sentient_armour_boots"), (Item)new ItemAltarMaker().setRegistryName("altar_maker"), (Item)new ItemUpgradeTome().setRegistryName("upgrade_tome"), (Item)new ItemUpgradeTrainer().setRegistryName("upgrade_trainer"), (Item)new ItemArcaneAshes().setRegistryName("arcane_ashes"), (Item)new ItemMonsterSoul().setRegistryName("monster_soul"), (Item)new ItemSoulGem().setRegistryName("soul_gem"), (Item)new ItemSoulSnare().setRegistryName("soul_snare"), (Item)new ItemSentientSword().setRegistryName("sentient_sword"), (Item)new ItemSentientBow().setRegistryName("sentient_bow"), (Item)new ItemSentientArmourGem().setRegistryName("sentient_armour_gem"), (Item)new ItemSentientAxe().setRegistryName("sentient_axe"), (Item)new ItemSentientPickaxe().setRegistryName("sentient_pickaxe"), (Item)new ItemSentientShovel().setRegistryName("sentient_shovel"), (Item)new ItemNodeRouter().setRegistryName("node_router"), (Item)new ItemRouterFilter().setRegistryName("base_item_filter"), (Item)new ItemFluidRouterFilter().setRegistryName("base_fluid_filter"), (Item)new ItemCuttingFluid().setRegistryName("cutting_fluid"), (Item)new ItemSanguineBook().setRegistryName("sanguine_book"), (Item)new ItemLivingArmourPointsUpgrade().setRegistryName("points_upgrade"), (Item)new ItemDemonWillGauge().setRegistryName("demon_will_gauge"), (Item)new ItemPotionFlask().setRegistryName("potion_flask"), (Item)new ItemAlchemicVial().setRegistryName("alchemic_vial"), (Item)new ItemFlightScroll().setRegistryName("icarus_scroll") }));
        event.getRegistry().registerAll((IForgeRegistryEntry[])RegistrarBloodMagicItems.items.toArray((IForgeRegistryEntry[])new Item[0]));
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void registerRenders(final ModelRegistryEvent event) {
        RegistrarBloodMagicItems.items.stream().filter(i -> i instanceof IVariantProvider).forEach(i -> {
            final Int2ObjectOpenHashMap variants = new Int2ObjectOpenHashMap();
            ((IVariantProvider)i).gatherVariants((Int2ObjectMap<String>)variants);
            ((Int2ObjectMap)variants).int2ObjectEntrySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Int2ObjectMap.Entry variant = (Int2ObjectMap.Entry)iterator.next();
                ModelLoader.setCustomModelResourceLocation(i, variant.getIntKey(), new ModelResourceLocation(i.getRegistryName(), (String)variant.getValue()));
            }
            return;
        });
        RegistrarBloodMagicItems.items.stream().filter(i -> i instanceof IMeshProvider).forEach(i -> {
            final IMeshProvider mesh = (IMeshProvider)i;
            ResourceLocation loc = mesh.getCustomLocation();
            if (loc == null) {
                loc = i.getRegistryName();
            }
            final HashSet variants2 = Sets.newHashSet();
            mesh.gatherVariants((Consumer<String>)variants2::add);
            variants2.iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final String variant2 = iterator2.next();
                ModelLoader.registerItemVariants(i, new ResourceLocation[] { (ResourceLocation)new ModelResourceLocation(loc, variant2) });
            }
            ModelLoader.setCustomMeshDefinition(i, mesh.getMeshDefinition());
            return;
        });
        RegistrarBloodMagicBlocks.blocks.stream().filter(b -> b instanceof IVariantProvider).forEach(b -> {
            final Int2ObjectOpenHashMap variants3 = new Int2ObjectOpenHashMap();
            ((IVariantProvider)b).gatherVariants((Int2ObjectMap<String>)variants3);
            ((Int2ObjectMap)variants3).int2ObjectEntrySet().iterator();
            final Iterator iterator3;
            while (iterator3.hasNext()) {
                final Int2ObjectMap.Entry variant3 = (Int2ObjectMap.Entry)iterator3.next();
                ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(b), variant3.getIntKey(), new ModelResourceLocation(b.getRegistryName(), (String)variant3.getValue()));
            }
        });
    }
    
    static {
        BLOOD_ORB = Items.field_190931_a;
        ACTIVATION_CRYSTAL = Items.field_190931_a;
        SLATE = Items.field_190931_a;
        INSCRIPTION_TOOL = Items.field_190931_a;
        SACRIFICIAL_DAGGER = Items.field_190931_a;
        PACK_SELF_SACRIFICE = Items.field_190931_a;
        PACK_SACRIFICE = Items.field_190931_a;
        DAGGER_OF_SACRIFICE = Items.field_190931_a;
        RITUAL_DIVINER = Items.field_190931_a;
        RITUAL_DISMANTLER = Items.field_190931_a;
        RITUAL_READER = Items.field_190931_a;
        LAVA_CRYSTAL = Items.field_190931_a;
        BOUND_SWORD = Items.field_190931_a;
        BOUND_PICKAXE = Items.field_190931_a;
        BOUND_AXE = Items.field_190931_a;
        BOUND_SHOVEL = Items.field_190931_a;
        SIGIL_DIVINATION = Items.field_190931_a;
        SIGIL_AIR = Items.field_190931_a;
        SIGIL_WATER = Items.field_190931_a;
        SIGIL_LAVA = Items.field_190931_a;
        SIGIL_VOID = Items.field_190931_a;
        SIGIL_GREEN_GROVE = Items.field_190931_a;
        SIGIL_BLOOD_LIGHT = Items.field_190931_a;
        SIGIL_ELEMENTAL_AFFINITY = Items.field_190931_a;
        SIGIL_HASTE = Items.field_190931_a;
        SIGIL_MAGNETISM = Items.field_190931_a;
        SIGIL_SUPPRESSION = Items.field_190931_a;
        SIGIL_FAST_MINER = Items.field_190931_a;
        SIGIL_SEER = Items.field_190931_a;
        SIGIL_ENDER_SEVERANCE = Items.field_190931_a;
        SIGIL_WHIRLWIND = Items.field_190931_a;
        SIGIL_PHANTOM_BRIDGE = Items.field_190931_a;
        SIGIL_COMPRESSION = Items.field_190931_a;
        SIGIL_HOLDING = Items.field_190931_a;
        SIGIL_TELEPOSITION = Items.field_190931_a;
        SIGIL_TRANSPOSITION = Items.field_190931_a;
        SIGIL_CLAW = Items.field_190931_a;
        SIGIL_BOUNCE = Items.field_190931_a;
        SIGIL_FROST = Items.field_190931_a;
        COMPONENT = Items.field_190931_a;
        ITEM_DEMON_CRYSTAL = Items.field_190931_a;
        TELEPOSITION_FOCUS = Items.field_190931_a;
        EXPERIENCE_TOME = Items.field_190931_a;
        BLOOD_SHARD = Items.field_190931_a;
        LIVING_ARMOUR_HELMET = Items.field_190931_a;
        LIVING_ARMOUR_CHEST = Items.field_190931_a;
        LIVING_ARMOUR_LEGGINGS = Items.field_190931_a;
        LIVING_ARMOUR_BOOTS = Items.field_190931_a;
        SENTIENT_ARMOUR_HELMET = Items.field_190931_a;
        SENTIENT_ARMOUR_CHEST = Items.field_190931_a;
        SENTIENT_ARMOUR_LEGGINGS = Items.field_190931_a;
        SENTIENT_ARMOUR_BOOTS = Items.field_190931_a;
        ALTAR_MAKER = Items.field_190931_a;
        UPGRADE_TOME = Items.field_190931_a;
        UPGRADE_TRAINER = Items.field_190931_a;
        ARCANE_ASHES = Items.field_190931_a;
        MONSTER_SOUL = Items.field_190931_a;
        SOUL_GEM = Items.field_190931_a;
        SOUL_SNARE = Items.field_190931_a;
        SENTIENT_SWORD = Items.field_190931_a;
        SENTIENT_BOW = Items.field_190931_a;
        SENTIENT_ARMOUR_GEM = Items.field_190931_a;
        SENTIENT_AXE = Items.field_190931_a;
        SENTIENT_PICKAXE = Items.field_190931_a;
        SENTIENT_SHOVEL = Items.field_190931_a;
        NODE_ROUTER = Items.field_190931_a;
        BASE_ITEM_FILTER = Items.field_190931_a;
        BASE_FLUID_FILTER = Items.field_190931_a;
        CUTTING_FLUID = Items.field_190931_a;
        SANGUINE_BOOK = Items.field_190931_a;
        POINTS_UPGRADE = Items.field_190931_a;
        DEMON_WILL_GAUGE = Items.field_190931_a;
        POTION_FLASK = Items.field_190931_a;
        ALCHEMIC_VIAL = Items.field_190931_a;
        ICARUS_SCROLL = Items.field_190931_a;
        RegistrarBloodMagicItems.BOUND_TOOL_MATERIAL = EnumHelper.addToolMaterial("bound", 4, 1, 10.0f, 8.0f, 50);
        RegistrarBloodMagicItems.SOUL_TOOL_MATERIAL = EnumHelper.addToolMaterial("demonic", 4, 520, 7.0f, 8.0f, 50);
    }
}
