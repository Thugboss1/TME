// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.proxy;

import net.minecraft.init.Items;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.lib.RecipeManager;
import thelm.packagedauto.item.ItemMisc;
import net.minecraftforge.fml.common.Loader;
import thelm.packageddraconic.network.PacketHandler;
import thelm.packagedauto.api.IRecipeType;
import thelm.packagedauto.api.RecipeTypeRegistry;
import thelm.packageddraconic.recipe.RecipeTypeFusion;
import thelm.packageddraconic.tile.TileMarkedInjector;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.ResourceLocation;
import thelm.packageddraconic.tile.TileFusionCrafter;
import thelm.packageddraconic.block.BlockMarkedInjector;
import thelm.packageddraconic.block.BlockFusionCrafter;
import thelm.packageddraconic.config.PackagedDraconicConfig;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.block.Block;

public class CommonProxy
{
    public void registerBlock(final Block block) {
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)block);
    }
    
    public void registerItem(final Item item) {
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)item);
    }
    
    public void register(final FMLPreInitializationEvent event) {
        this.registerConfig(event);
        this.registerBlocks();
        this.registerItems();
        this.registerModels();
        this.registerTileEntities();
        this.registerRecipeTypes();
        this.registerNetwork();
    }
    
    public void register(final FMLInitializationEvent event) {
        this.registerRecipes();
    }
    
    protected void registerConfig(final FMLPreInitializationEvent event) {
        PackagedDraconicConfig.init(event.getSuggestedConfigurationFile());
    }
    
    protected void registerBlocks() {
        this.registerBlock((Block)BlockFusionCrafter.INSTANCE);
        this.registerBlock((Block)BlockMarkedInjector.BASIC);
        this.registerBlock((Block)BlockMarkedInjector.WYVERN);
        this.registerBlock((Block)BlockMarkedInjector.DRACONIC);
        this.registerBlock((Block)BlockMarkedInjector.CHAOTIC);
    }
    
    protected void registerItems() {
        this.registerItem(BlockFusionCrafter.ITEM_INSTANCE);
        this.registerItem(BlockMarkedInjector.BASIC_ITEM);
        this.registerItem(BlockMarkedInjector.WYVERN_ITEM);
        this.registerItem(BlockMarkedInjector.DRACONIC_ITEM);
        this.registerItem(BlockMarkedInjector.CHAOTIC_ITEM);
    }
    
    protected void registerModels() {
    }
    
    protected void registerTileEntities() {
        GameRegistry.registerTileEntity((Class)TileFusionCrafter.class, new ResourceLocation("packageddraconic:conbination_crafter"));
        GameRegistry.registerTileEntity((Class)TileMarkedInjector.class, new ResourceLocation("packageddraconic:marked_injector"));
    }
    
    protected void registerRecipeTypes() {
        RecipeTypeRegistry.registerRecipeType((IRecipeType)RecipeTypeFusion.INSTANCE);
    }
    
    protected void registerNetwork() {
        PacketHandler.registerPackets();
    }
    
    protected void registerRecipes() {
        final Item component = (Item)(Loader.isModLoaded("appliedenergistics2") ? ItemMisc.ME_PACKAGE_COMPONENT : ItemMisc.PACKAGE_COMPONENT);
        RecipeManager.addFusion(RecipeManager.RecipeDifficulty.NORMAL, new ItemStack((Block)BlockFusionCrafter.INSTANCE), new ItemStack((Block)DEFeatures.fusionCraftingCore), 50000000, 1, new Object[] { "ingotDraconiumAwakened", "ingotDraconiumAwakened", DEFeatures.awakenedCore, "dragonEgg", component, "netherStar", Items.field_151079_bi, Items.field_151079_bi, Items.field_151061_bv, Items.field_151061_bv });
        RecipeManager.addFusion(RecipeManager.RecipeDifficulty.HARD, new ItemStack((Block)BlockFusionCrafter.INSTANCE), new ItemStack((Block)DEFeatures.fusionCraftingCore), 100000000, 1, new Object[] { "ingotDraconiumAwakened", "ingotDraconiumAwakened", DEFeatures.awakenedCore, DEFeatures.awakenedCore, "dragonEgg", DEFeatures.chaosShard, component, "netherStar", Items.field_151079_bi, Items.field_151079_bi, Items.field_151061_bv, Items.field_151061_bv });
    }
}
