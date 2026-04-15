// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.modules;

import binnie.botany.recipes.PigmentRecipe;
import net.minecraftforge.fml.common.registry.GameRegistry;
import binnie.core.block.TileEntityMetadata;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import binnie.botany.api.genetics.EnumFlowerColor;
import binnie.botany.items.BotanyItems;
import forestry.api.core.ForestryAPI;
import net.minecraftforge.registries.IForgeRegistryEntry;
import binnie.botany.recipes.CeramicTileRecipe;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import binnie.core.util.RecipeUtil;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import binnie.botany.items.ItemCeramicBrick;
import binnie.design.blocks.BlockDesign;
import binnie.design.items.ItemDesign;
import net.minecraft.block.Block;
import binnie.botany.items.ItemStainedGlass;
import net.minecraft.item.ItemBlock;
import binnie.botany.items.ItemCeramic;
import binnie.botany.Botany;
import binnie.core.item.IItemMiscProvider;
import binnie.botany.items.CeramicItems;
import binnie.botany.CreativeTabBotany;
import binnie.core.item.ItemMisc;
import binnie.botany.items.ItemClay;
import binnie.botany.items.ItemPigment;
import binnie.botany.blocks.BlockCeramicBrick;
import binnie.botany.blocks.BlockStainedGlass;
import binnie.botany.blocks.BlockCeramicPatterned;
import binnie.botany.blocks.BlockCeramic;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "botany.ceramic", containerID = "botany", name = "Ceramic", unlocalizedDescription = "botany.module.ceramic")
public class ModuleCeramic extends BlankModule
{
    public static BlockCeramic ceramic;
    public static BlockCeramicPatterned ceramicTile;
    public static BlockStainedGlass stained;
    public static BlockCeramicBrick ceramicBrick;
    public static ItemPigment pigment;
    public static ItemClay clay;
    public static ItemMisc misc;
    
    public ModuleCeramic() {
        super("botany", "botany.core");
    }
    
    public void registerItemsAndBlocks() {
        ModuleCeramic.ceramic = new BlockCeramic();
        ModuleCeramic.stained = new BlockStainedGlass();
        ModuleCeramic.ceramicTile = new BlockCeramicPatterned();
        ModuleCeramic.ceramicBrick = new BlockCeramicBrick();
        ModuleCeramic.misc = new ItemMisc(CreativeTabBotany.INSTANCE, CeramicItems.values(), "misc_ceramic");
        ModuleCeramic.pigment = new ItemPigment();
        ModuleCeramic.clay = new ItemClay();
        Botany.proxy.registerBlock(ModuleCeramic.ceramic, new ItemCeramic(ModuleCeramic.ceramic));
        Botany.proxy.registerBlock(ModuleCeramic.stained, new ItemStainedGlass(ModuleCeramic.stained));
        Botany.proxy.registerBlock(ModuleCeramic.ceramicTile, new ItemDesign(ModuleCeramic.ceramicTile));
        Botany.proxy.registerBlock(ModuleCeramic.ceramicBrick, new ItemCeramicBrick(ModuleCeramic.ceramicBrick));
        Botany.proxy.registerItem(ModuleCeramic.pigment);
        Botany.proxy.registerItem(ModuleCeramic.clay);
        Botany.proxy.registerItem(ModuleCeramic.misc);
        OreDictionary.registerOre("blockGlass", (Block)ModuleCeramic.stained);
        OreDictionary.registerOre("pigment", (Item)ModuleCeramic.pigment);
    }
    
    public void registerRecipes() {
        final RecipeUtil recipeUtil = new RecipeUtil("botany");
        ForgeRegistries.RECIPES.register((IForgeRegistryEntry)new CeramicTileRecipe());
        if (ForestryAPI.moduleManager.isModuleEnabled("botany", "botany.gardening")) {
            recipeUtil.addShapelessRecipe("mortar_old", CeramicItems.MORTAR.get(1), BotanyItems.MORTAR.get(1));
        }
        recipeUtil.addShapelessRecipe("pigment_black", new ItemStack((Item)ModuleCeramic.pigment, 2, EnumFlowerColor.Black.ordinal()), "pigment", "pigment", "dyeBlack");
        recipeUtil.addRecipe("mortar", CeramicItems.MORTAR.get(6), " c ", "cgc", " c ", 'c', Items.field_151119_aD, 'g', Blocks.field_150351_n);
        for (final EnumFlowerColor c : EnumFlowerColor.values()) {
            final ItemStack clay = new ItemStack((Item)ModuleCeramic.clay, 1, c.ordinal());
            final ItemStack pigment = new ItemStack((Item)ModuleCeramic.pigment, 1, c.ordinal());
            recipeUtil.addShapelessRecipe("clay_" + c.getIdent(), clay, Items.field_151119_aD, Items.field_151119_aD, Items.field_151119_aD, pigment);
            GameRegistry.addSmelting(clay, TileEntityMetadata.getItemStack(ModuleCeramic.ceramic, c.ordinal()), 0.0f);
            final ItemStack glass = TileEntityMetadata.getItemStack(ModuleCeramic.stained, c.ordinal());
            glass.func_190920_e(4);
            recipeUtil.addRecipe("mortar_" + c.getIdent(), glass, " g ", "gpg", " g ", 'g', Blocks.field_150359_w, 'p', pigment);
        }
        ForgeRegistries.RECIPES.register((IForgeRegistryEntry)new PigmentRecipe());
    }
}
