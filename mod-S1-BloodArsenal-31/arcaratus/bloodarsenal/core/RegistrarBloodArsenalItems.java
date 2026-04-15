// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.core;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.Items;
import java.util.Set;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.block.Block;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import java.util.HashSet;
import java.util.Iterator;
import net.minecraft.client.renderer.block.statemap.StateMap;
import arcaratus.bloodarsenal.util.IComplexVariantProvider;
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
import arcaratus.bloodarsenal.item.baubles.ItemSoulPendant;
import arcaratus.bloodarsenal.item.baubles.ItemVampireRing;
import arcaratus.bloodarsenal.item.baubles.ItemSelfSacrificeAmulet;
import arcaratus.bloodarsenal.item.baubles.ItemSacrificeAmulet;
import arcaratus.bloodarsenal.item.tool.ItemWarpBlade;
import arcaratus.bloodarsenal.item.ItemModifierTome;
import arcaratus.bloodarsenal.item.stasis.ItemStasisSword;
import arcaratus.bloodarsenal.item.stasis.ItemStasisShovel;
import arcaratus.bloodarsenal.item.stasis.ItemStasisPickaxe;
import arcaratus.bloodarsenal.item.stasis.ItemStasisAxe;
import arcaratus.bloodarsenal.item.tool.ItemBoundShears;
import arcaratus.bloodarsenal.item.tool.ItemBoundIgniter;
import arcaratus.bloodarsenal.item.tool.ItemBoundSickle;
import arcaratus.bloodarsenal.item.tool.ItemBoundStick;
import arcaratus.bloodarsenal.item.sigil.ItemSigilSentience;
import arcaratus.bloodarsenal.item.sigil.ItemSigilDivinity;
import arcaratus.bloodarsenal.item.sigil.ItemSigilLightning;
import arcaratus.bloodarsenal.item.sigil.ItemSigilAugmentedHolding;
import arcaratus.bloodarsenal.item.sigil.ItemSigilEnder;
import arcaratus.bloodarsenal.item.sigil.ItemSigilSwimming;
import arcaratus.bloodarsenal.item.ItemGem;
import arcaratus.bloodarsenal.item.tool.ItemGlassDaggerOfSacrifice;
import arcaratus.bloodarsenal.item.tool.ItemGlassSacrificialDagger;
import arcaratus.bloodarsenal.item.tool.ItemBloodInfusedIronSword;
import arcaratus.bloodarsenal.item.tool.ItemBloodInfusedIronSickle;
import arcaratus.bloodarsenal.item.tool.ItemBloodInfusedIronShovel;
import arcaratus.bloodarsenal.item.tool.ItemBloodInfusedIronAxe;
import arcaratus.bloodarsenal.item.tool.ItemBloodInfusedIronPickaxe;
import arcaratus.bloodarsenal.item.tool.ItemBloodInfusedWoodenSword;
import arcaratus.bloodarsenal.item.tool.ItemBloodInfusedWoodenSickle;
import arcaratus.bloodarsenal.item.tool.ItemBloodInfusedWoodenShovel;
import arcaratus.bloodarsenal.item.tool.ItemBloodInfusedWoodenAxe;
import arcaratus.bloodarsenal.item.tool.ItemBloodInfusedWoodenPickaxe;
import arcaratus.bloodarsenal.item.ItemBloodOrange;
import arcaratus.bloodarsenal.item.block.ItemBlockBloodBurnedString;
import arcaratus.bloodarsenal.item.ItemBloodArsenalBase;
import arcaratus.bloodarsenal.item.ItemBloodDiamond;
import arcaratus.bloodarsenal.block.IBABlock;
import com.google.common.collect.Lists;
import net.minecraftforge.event.RegistryEvent;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "bloodarsenal")
@GameRegistry.ObjectHolder("bloodarsenal")
public class RegistrarBloodArsenalItems
{
    public static final Item BLOOD_DIAMOND;
    public static final Item BASE_ITEM;
    public static final Item BLOOD_BURNED_STRING;
    public static final Item BLOOD_ORANGE;
    public static final Item BLOOD_INFUSED_WOODEN_PICKAXE;
    public static final Item BLOOD_INFUSED_WOODEN_AXE;
    public static final Item BLOOD_INFUSED_WOODEN_SHOVEL;
    public static final Item BLOOD_INFUSED_WOODEN_SICKLE;
    public static final Item BLOOD_INFUSED_WOODEN_SWORD;
    public static final Item BLOOD_INFUSED_IRON_PICKAXE;
    public static final Item BLOOD_INFUSED_IRON_AXE;
    public static final Item BLOOD_INFUSED_IRON_SHOVEL;
    public static final Item BLOOD_INFUSED_IRON_SICKLE;
    public static final Item BLOOD_INFUSED_IRON_SWORD;
    public static final Item GLASS_SACRIFICIAL_DAGGER;
    public static final Item GLASS_DAGGER_OF_SACRIFICE;
    public static final Item GEM;
    public static final Item SIGIL_SWIMMING;
    public static final Item SIGIL_ENDER;
    public static final Item SIGIL_AUGMENTED_HOLDING;
    public static final Item SIGIL_LIGHTNING;
    public static final Item SIGIL_DIVINITY;
    public static final Item SIGIL_SENTIENCE;
    public static final Item BOUND_STICK;
    public static final Item BOUND_SICKLE;
    public static final Item BOUND_IGNITER;
    public static final Item BOUND_SHEARS;
    public static final Item STASIS_PICKAXE;
    public static final Item STASIS_AXE;
    public static final Item STASIS_SHOVEL;
    public static final Item STASIS_SWORD;
    public static final Item MODIFIER_TOME;
    public static final Item WARP_BLADE;
    public static final Item SACRIFICE_AMULET;
    public static final Item SELF_SACRIFICE_AMULET;
    public static final Item VAMPIRE_RING;
    public static final Item SOUL_PENDANT;
    public static Item.ToolMaterial BLOOD_INFUSED_WOOD;
    public static Item.ToolMaterial BLOOD_INFUSED_IRON;
    public static Item.ToolMaterial STASIS;
    public static List<Item> items;
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> event) {
        RegistrarBloodArsenalItems.items = Lists.newArrayList();
        RegistrarBloodArsenalBlocks.blocks.stream().filter(block -> block instanceof IBABlock).forEach(block -> RegistrarBloodArsenalItems.items.add((Item)((IBABlock)block).getItemBlock(block)));
        RegistrarBloodArsenalItems.items.addAll(Lists.newArrayList((Object[])new Item[] { (Item)new ItemBloodDiamond("blood_diamond"), (Item)new ItemBloodArsenalBase("base_item"), (Item)new ItemBlockBloodBurnedString("blood_burned_string"), (Item)new ItemBloodOrange("blood_orange"), (Item)new ItemBloodInfusedWoodenPickaxe(), (Item)new ItemBloodInfusedWoodenAxe(), (Item)new ItemBloodInfusedWoodenShovel(), (Item)new ItemBloodInfusedWoodenSickle(), (Item)new ItemBloodInfusedWoodenSword(), (Item)new ItemBloodInfusedIronPickaxe(), (Item)new ItemBloodInfusedIronAxe(), (Item)new ItemBloodInfusedIronShovel(), (Item)new ItemBloodInfusedIronSickle(), (Item)new ItemBloodInfusedIronSword(), new ItemGlassSacrificialDagger("glass_sacrificial_dagger"), new ItemGlassDaggerOfSacrifice("glass_dagger_of_sacrifice"), (Item)new ItemGem("gem"), (Item)new ItemSigilSwimming(), (Item)new ItemSigilEnder(), (Item)new ItemSigilAugmentedHolding(), (Item)new ItemSigilLightning(), (Item)new ItemSigilDivinity(), (Item)new ItemSigilSentience(), (Item)new ItemBoundStick("bound_stick"), (Item)new ItemBoundSickle(), new ItemBoundIgniter("bound_igniter"), (Item)new ItemBoundShears("bound_shears"), (Item)new ItemStasisAxe(), (Item)new ItemStasisPickaxe(), (Item)new ItemStasisShovel(), (Item)new ItemStasisSword(), new ItemModifierTome("modifier_tome"), (Item)new ItemWarpBlade("warp_blade"), new ItemSacrificeAmulet("sacrifice_amulet"), new ItemSelfSacrificeAmulet("self_sacrifice_amulet"), new ItemVampireRing("vampire_ring"), new ItemSoulPendant("soul_pendant") }));
        event.getRegistry().registerAll((IForgeRegistryEntry[])RegistrarBloodArsenalItems.items.toArray((IForgeRegistryEntry[])new Item[0]));
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void registerRenders(final ModelRegistryEvent event) {
        RegistrarBloodArsenalItems.items.stream().filter(i -> i instanceof IVariantProvider).forEach(i -> {
            final Int2ObjectOpenHashMap variants = new Int2ObjectOpenHashMap();
            ((IVariantProvider)i).gatherVariants((Int2ObjectMap)variants);
            ((Int2ObjectMap)variants).int2ObjectEntrySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Int2ObjectMap.Entry variant = (Int2ObjectMap.Entry)iterator.next();
                ModelLoader.setCustomModelResourceLocation(i, variant.getIntKey(), new ModelResourceLocation(i.getRegistryName(), (String)variant.getValue()));
            }
            return;
        });
        RegistrarBloodArsenalItems.items.stream().filter(i -> i instanceof IMeshProvider).forEach(i -> {
            final IMeshProvider mesh = (IMeshProvider)i;
            ResourceLocation loc = mesh.getCustomLocation();
            if (loc == null) {
                loc = i.getRegistryName();
            }
            final HashSet variants2 = Sets.newHashSet();
            mesh.gatherVariants((Consumer)variants2::add);
            variants2.iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final String variant2 = iterator2.next();
                ModelLoader.registerItemVariants(i, new ResourceLocation[] { (ResourceLocation)new ModelResourceLocation(loc, variant2) });
            }
            ModelLoader.setCustomMeshDefinition(i, mesh.getMeshDefinition());
            return;
        });
        RegistrarBloodArsenalBlocks.blocks.stream().filter(b -> b instanceof IVariantProvider).forEach(b -> {
            final Int2ObjectOpenHashMap variants3 = new Int2ObjectOpenHashMap();
            ((IVariantProvider)b).gatherVariants((Int2ObjectMap)variants3);
            ((Int2ObjectMap)variants3).int2ObjectEntrySet().iterator();
            final Iterator iterator3;
            while (iterator3.hasNext()) {
                final Int2ObjectMap.Entry variant3 = (Int2ObjectMap.Entry)iterator3.next();
                ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(b), variant3.getIntKey(), new ModelResourceLocation(b.getRegistryName(), (String)variant3.getValue()));
            }
            return;
        });
        RegistrarBloodArsenalBlocks.blocks.stream().filter(b -> b instanceof IComplexVariantProvider).forEach(b -> {
            final IComplexVariantProvider complexVariantProvider = (IComplexVariantProvider)b;
            if (complexVariantProvider.getIgnoredProperties() != null) {
                final IStateMapper customMapper = (IStateMapper)new StateMap.Builder().func_178442_a(complexVariantProvider.getIgnoredProperties()).func_178441_a();
                ModelLoader.setCustomStateMapper(b, customMapper);
            }
        });
    }
    
    static {
        BLOOD_DIAMOND = Items.field_190931_a;
        BASE_ITEM = Items.field_190931_a;
        BLOOD_BURNED_STRING = Items.field_190931_a;
        BLOOD_ORANGE = Items.field_190931_a;
        BLOOD_INFUSED_WOODEN_PICKAXE = Items.field_190931_a;
        BLOOD_INFUSED_WOODEN_AXE = Items.field_190931_a;
        BLOOD_INFUSED_WOODEN_SHOVEL = Items.field_190931_a;
        BLOOD_INFUSED_WOODEN_SICKLE = Items.field_190931_a;
        BLOOD_INFUSED_WOODEN_SWORD = Items.field_190931_a;
        BLOOD_INFUSED_IRON_PICKAXE = Items.field_190931_a;
        BLOOD_INFUSED_IRON_AXE = Items.field_190931_a;
        BLOOD_INFUSED_IRON_SHOVEL = Items.field_190931_a;
        BLOOD_INFUSED_IRON_SICKLE = Items.field_190931_a;
        BLOOD_INFUSED_IRON_SWORD = Items.field_190931_a;
        GLASS_SACRIFICIAL_DAGGER = Items.field_190931_a;
        GLASS_DAGGER_OF_SACRIFICE = Items.field_190931_a;
        GEM = Items.field_190931_a;
        SIGIL_SWIMMING = Items.field_190931_a;
        SIGIL_ENDER = Items.field_190931_a;
        SIGIL_AUGMENTED_HOLDING = Items.field_190931_a;
        SIGIL_LIGHTNING = Items.field_190931_a;
        SIGIL_DIVINITY = Items.field_190931_a;
        SIGIL_SENTIENCE = Items.field_190931_a;
        BOUND_STICK = Items.field_190931_a;
        BOUND_SICKLE = Items.field_190931_a;
        BOUND_IGNITER = Items.field_190931_a;
        BOUND_SHEARS = Items.field_190931_a;
        STASIS_PICKAXE = Items.field_190931_a;
        STASIS_AXE = Items.field_190931_a;
        STASIS_SHOVEL = Items.field_190931_a;
        STASIS_SWORD = Items.field_190931_a;
        MODIFIER_TOME = Items.field_190931_a;
        WARP_BLADE = Items.field_190931_a;
        SACRIFICE_AMULET = Items.field_190931_a;
        SELF_SACRIFICE_AMULET = Items.field_190931_a;
        VAMPIRE_RING = Items.field_190931_a;
        SOUL_PENDANT = Items.field_190931_a;
        RegistrarBloodArsenalItems.BLOOD_INFUSED_WOOD = EnumHelper.addToolMaterial("bloodinfusedwood", 1, 186, 5.5f, 1.0f, 13);
        RegistrarBloodArsenalItems.BLOOD_INFUSED_IRON = EnumHelper.addToolMaterial("bloodinfusediron", 3, 954, 7.25f, 2.7f, 21);
        RegistrarBloodArsenalItems.STASIS = EnumHelper.addToolMaterial("stasis", 4, 0, 9.0f, 4.2f, 0);
    }
}
