// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.proxy;

import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.tools.Pattern;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import c4.conarm.lib.armor.ArmorCore;
import net.minecraft.entity.Entity;
import c4.conarm.common.armor.traits.TraitSuperhot;
import net.minecraft.potion.Potion;
import c4.conarm.common.ShapelessPotionRecipe;
import net.minecraft.util.NonNullList;
import net.minecraft.potion.PotionUtils;
import net.minecraft.init.PotionTypes;
import net.minecraft.init.Items;
import c4.conarm.common.RepairRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;
import java.util.Locale;
import net.minecraft.item.crafting.Ingredient;
import slimeknights.tconstruct.tools.common.TableRecipeFactory;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.oredict.OreIngredient;
import net.minecraft.util.ResourceLocation;
import slimeknights.tconstruct.smeltery.TinkerSmeltery;
import java.util.Collection;
import slimeknights.tconstruct.tools.TinkerTools;
import net.minecraft.item.crafting.IRecipe;
import java.util.Iterator;
import c4.conarm.lib.armor.ArmorPart;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.item.ItemBlock;
import slimeknights.tconstruct.tools.common.item.ItemBlockTable;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import c4.conarm.common.tileentities.TileArmorForge;
import net.minecraftforge.fml.common.registry.GameRegistry;
import c4.conarm.common.tileentities.TileArmorStation;
import c4.conarm.common.blocks.BlockSoftObsidian;
import c4.conarm.common.blocks.BlockArmorStation;
import c4.conarm.common.ConstructsRegistry;
import c4.conarm.lib.utils.ConstructUtils;
import c4.conarm.common.blocks.BlockArmorForge;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.init.Blocks;
import c4.conarm.integrations.tinkertoolleveling.ModArmorLeveling;
import c4.conarm.common.armor.modifiers.ArmorModifiers;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import c4.conarm.integrations.contenttweaker.materials.CoTConArmMaterial;
import c4.conarm.integrations.contenttweaker.materials.CoTConArmMaterialBuilder;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.network.IGuiHandler;
import c4.conarm.client.utils.GuiHandler;
import c4.conarm.ConstructsArmory;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import c4.conarm.common.events.PlayerDataEvents;
import c4.conarm.lib.capabilities.ArmorAbilityHandler;
import c4.conarm.common.events.ArmorEvents;
import net.minecraftforge.common.MinecraftForge;
import c4.conarm.lib.ArmoryRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import c4.conarm.lib.materials.ArmorMaterials;
import c4.conarm.common.network.ConstructsNetwork;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class CommonProxy
{
    public void preInit(final FMLPreInitializationEvent evt) {
        ConstructsNetwork.init();
        ArmorMaterials.registerArmorMaterialStats();
    }
    
    public void init(final FMLInitializationEvent evt) {
        ArmoryRegistry.registerAllArmorForging();
        ArmorMaterials.setupArmorMaterials();
        MinecraftForge.EVENT_BUS.register((Object)new ArmorEvents());
        MinecraftForge.EVENT_BUS.register((Object)new ArmorAbilityHandler());
        MinecraftForge.EVENT_BUS.register((Object)new PlayerDataEvents());
        CapabilityManager.INSTANCE.register((Class)ArmorAbilityHandler.IArmorAbilities.class, (Capability.IStorage)new ArmorAbilityHandler.Storage(), (Callable)ArmorAbilityHandler.ArmorAbilities::new);
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)ConstructsArmory.instance, (IGuiHandler)new GuiHandler());
        if (Loader.isModLoaded("contenttweaker")) {
            CoTConArmMaterialBuilder.addedMaterials.forEach(CoTConArmMaterial::registerTraits);
        }
    }
    
    public void postInit(final FMLPostInitializationEvent evt) {
        ArmorModifiers.registerPolishedModifiers();
        ArmorModifiers.registerExtraTraitModifiers();
        if (Loader.isModLoaded("tinkertoolleveling")) {
            ModArmorLeveling.modArmorLeveling = new ModArmorLeveling();
        }
        OreDictionary.registerOre("lilypad", Blocks.field_150392_bi);
        if (Loader.isModLoaded("biomesoplenty")) {
            final Block lily = Block.func_149684_b("biomesoplenty:waterlily");
            if (lily != null) {
                OreDictionary.registerOre("lilypad", new ItemStack(lily, 1, 32767));
            }
        }
    }
    
    @SubscribeEvent
    public static void registerBlocks(final RegistryEvent.Register<Block> evt) {
        final IForgeRegistry<Block> registry = (IForgeRegistry<Block>)evt.getRegistry();
        ConstructsRegistry.armorForge = ConstructUtils.registerBlock(registry, new BlockArmorForge(), "armorforge");
        ConstructsRegistry.armorStation = ConstructUtils.registerBlock(registry, new BlockArmorStation(), "armorstation");
        ConstructsRegistry.softObsidian = ConstructUtils.registerBlock(registry, new BlockSoftObsidian(), "soft_obsidian");
        GameRegistry.registerTileEntity((Class)TileArmorStation.class, ConstructUtils.getResource("armorstation"));
        GameRegistry.registerTileEntity((Class)TileArmorForge.class, ConstructUtils.getResource("armorforge"));
    }
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> evt) {
        final IForgeRegistry<Item> registry = (IForgeRegistry<Item>)evt.getRegistry();
        ConstructsRegistry.registerArmorParts(registry);
        ConstructsRegistry.registerArmorPieces(registry);
        ConstructsRegistry.registerItems(registry);
        ArmorModifiers.setupModifiers();
        ConstructsRegistry.armorForge = ConstructUtils.registerItemBlock(registry, (ItemBlock)new ItemBlockTable((Block)ConstructsRegistry.armorForge));
        ConstructsRegistry.armorStation = ConstructUtils.registerItemBlock(registry, (ItemBlock)new ItemBlockTable((Block)ConstructsRegistry.armorStation));
        for (final Pair<Item, ArmorPart> armorPartPattern : ConstructsRegistry.armorPartPatterns) {
            registerStencil((Item)armorPartPattern.getLeft(), (ArmorPart)armorPartPattern.getRight());
        }
    }
    
    @SubscribeEvent
    public static void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        final IForgeRegistry<IRecipe> registry = (IForgeRegistry<IRecipe>)event.getRegistry();
        if (ConstructsRegistry.armorForge != null) {
            ConstructsRegistry.armorForge.baseBlocks.addAll(TinkerTools.toolForge.baseBlocks);
            for (final String oredict : ConstructsRegistry.armorForge.baseBlocks) {
                Block brick = (Block)TinkerSmeltery.searedBlock;
                if (brick == null) {
                    brick = Blocks.field_150417_aV;
                }
                final TableRecipeFactory.TableRecipe recipe = new TableRecipeFactory.TableRecipe(new ResourceLocation("conarm", "armorforge"), (Ingredient)new OreIngredient(oredict), new ItemStack((Block)ConstructsRegistry.armorForge), CraftingHelper.parseShaped(new Object[] { "BBB", "MTM", "M M", 'B', brick, 'M', oredict, 'T', ConstructsRegistry.armorStation }));
                recipe.setRegistryName("armorforge_" + oredict.toLowerCase(Locale.US));
                registry.register((IForgeRegistryEntry)recipe);
            }
        }
        registry.register((IForgeRegistryEntry)new RepairRecipe());
        registry.register(new ShapelessPotionRecipe((NonNullList<Ingredient>)NonNullList.func_193580_a((Object)Ingredient.field_193370_a, (Object[])new Ingredient[] { Ingredient.func_193369_a(new ItemStack[] { PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionTypes.field_185234_f) }), Ingredient.func_193367_a(Items.field_151150_bK), Ingredient.func_193367_a(Items.field_151033_d), Ingredient.func_193369_a(new ItemStack[] { new ItemStack((Item)ConstructsRegistry.travelGogglesBase) }) }), new ItemStack((Item)ConstructsRegistry.travelNight)).setRegistryName("travel_night"));
        registry.register(new ShapelessPotionRecipe((NonNullList<Ingredient>)NonNullList.func_193580_a((Object)Ingredient.field_193370_a, (Object[])new Ingredient[] { Ingredient.func_193369_a(new ItemStack[] { PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionTypes.field_185236_h) }), Ingredient.func_193367_a(Items.field_151150_bK), Ingredient.func_193367_a(Items.field_151061_bv), Ingredient.func_193367_a(Items.field_151071_bq), Ingredient.func_193369_a(new ItemStack[] { new ItemStack((Item)ConstructsRegistry.travelCloak) }) }), new ItemStack((Item)ConstructsRegistry.travelSneak)).setRegistryName("travel_sneak"));
    }
    
    @SubscribeEvent
    public static void registerPotions(final RegistryEvent.Register<Potion> evt) {
        evt.getRegistry().registerAll((IForgeRegistryEntry[])new Potion[] { (Potion)TraitSuperhot.superhotPotion });
    }
    
    public void generateParticle(final Entity entity) {
    }
    
    private static void registerStencil(final Item pattern, final ArmorPart armorPart) {
        for (final ArmorCore armorCore : ArmoryRegistry.getArmor()) {
            for (final PartMaterialType partMaterialType : armorCore.getRequiredComponents()) {
                if (partMaterialType.getPossibleParts().contains(armorPart)) {
                    final ItemStack stencil = new ItemStack(pattern);
                    Pattern.setTagForPart(stencil, (Item)armorPart);
                    TinkerRegistry.registerStencilTableCrafting(stencil);
                }
            }
        }
    }
}
