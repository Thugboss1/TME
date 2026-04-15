// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.init;

import vazkii.botania.api.BotaniaAPI;
import net.minecraftforge.fml.common.ModContainer;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.common.lib.LibOreDict;
import net.minecraft.item.Item;
import com.zeitheron.hammercore.internal.SimpleRegistration;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import tk.zeitheron.botanicadds.recipes.RecipeLinkTesseract;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.fml.common.Loader;
import vazkii.botania.api.recipe.RecipePureDaisy;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.utils.recipes.helper.RegisterRecipes;
import com.zeitheron.hammercore.utils.recipes.helper.RecipeRegistry;

@RegisterRecipes(modid = "botanicadds")
public class RecipesBA extends RecipeRegistry
{
    public static final ResourceLocation terra_catalyst;
    public static final ResourceLocation mana_lapis_block;
    public static final ResourceLocation mana_lapis;
    public static final ResourceLocation elven_lapis_block;
    public static final ResourceLocation elven_lapis;
    public static final ResourceLocation elven_altar;
    public static final ResourceLocation dreaming_pool;
    public static final ResourceLocation gaia_plate;
    public static final ResourceLocation terra_protector;
    public static final ResourceLocation ring_aura_gaia;
    public static final ResourceLocation mana_stealer_sword;
    public static final ResourceLocation gaiasteel_block;
    public static final ResourceLocation gaiasteel_ingot;
    public static RecipePureDaisy dreamwood;
    
    public void crafting() {
        final ModContainer prev = Loader.instance().activeModContainer();
        Loader.instance().setActiveModContainer(this.getOwner());
        this.recipe((IRecipe)new RecipeLinkTesseract().setRegistryName("mana_tesseract_bind"));
        this.recipe((IRecipe)SimpleRegistration.parseShapedRecipe(new ItemStack((Block)BlocksBA.TERRA_CATALYST), new Object[] { "sgs", "tct", "sts", 's', new ItemStack(ModBlocks.shimmerrock), 't', "ingotTerrasteel", 'g', "eternalLifeEssence", 'c', new ItemStack(ModBlocks.alchemyCatalyst) }).setRegistryName(RecipesBA.terra_catalyst));
        this.recipe((IRecipe)SimpleRegistration.parseShapedRecipe(new ItemStack((Block)BlocksBA.MANA_LAPIS_BLOCK), new Object[] { "lll", "lll", "lll", 'l', new ItemStack(ItemsBA.MANA_LAPIS) }).setRegistryName(RecipesBA.mana_lapis_block));
        this.recipe((IRecipe)SimpleRegistration.parseShapelessRecipe(new ItemStack(ItemsBA.MANA_LAPIS, 9), new Object[] { new ItemStack((Block)BlocksBA.MANA_LAPIS_BLOCK) }).setRegistryName(RecipesBA.mana_lapis));
        this.recipe((IRecipe)SimpleRegistration.parseShapedRecipe(new ItemStack((Block)BlocksBA.ELVEN_LAPIS_BLOCK), new Object[] { "lll", "lll", "lll", 'l', new ItemStack(ItemsBA.ELVEN_LAPIS) }).setRegistryName(RecipesBA.elven_lapis_block));
        this.recipe((IRecipe)SimpleRegistration.parseShapelessRecipe(new ItemStack(ItemsBA.ELVEN_LAPIS, 9), new Object[] { new ItemStack((Block)BlocksBA.ELVEN_LAPIS_BLOCK) }).setRegistryName(RecipesBA.elven_lapis));
        this.recipe((IRecipe)SimpleRegistration.parseShapedRecipe(new ItemStack((Block)BlocksBA.ELVEN_ALTAR), new Object[] { "ddd", "dsd", "dad", 'd', new ItemStack((Block)BlocksBA.DREAMROCK), 's', "elvenDragonstone", 'a', new ItemStack(ModBlocks.runeAltar) }).setRegistryName(RecipesBA.elven_altar));
        this.recipe((IRecipe)SimpleRegistration.parseShapedRecipe(new ItemStack((Block)BlocksBA.DREAMING_POOL), new Object[] { "ddd", "dpd", "ttt", 'd', new ItemStack((Block)BlocksBA.DREAMROCK), 'p', new ItemStack(ModBlocks.pool), 't', "nuggetTerrasteel" }).setRegistryName(RecipesBA.dreaming_pool));
        this.recipe((IRecipe)SimpleRegistration.parseShapedRecipe(new ItemStack((Block)BlocksBA.GAIA_PLATE), new Object[] { "lll", "etp", "ggg", 'l', new ItemStack((Block)BlocksBA.ELVEN_LAPIS_BLOCK), 'e', new ItemStack(ItemsBA.RUNE_ENERGY), 't', new ItemStack(ModBlocks.terraPlate), 'p', new ItemStack(ItemsBA.RUNE_TP), 'g', new ItemStack(ItemsBA.GAIA_SHARD) }).setRegistryName(RecipesBA.gaia_plate));
        this.recipe((IRecipe)SimpleRegistration.parseShapedRecipe(new ItemStack((Item)ItemsBA.TERRA_PROTECTOR), new Object[] { "ggg", "tst", " t ", 'g', new ItemStack(ItemsBA.GAIASTEEL_INGOT), 't', "nuggetTerrasteel", 's', LibOreDict.RUNE[4] }).setRegistryName(RecipesBA.terra_protector));
        this.recipe((IRecipe)SimpleRegistration.parseShapelessRecipe(new ItemStack((Item)ItemsBA.RING_AURA_GAIA), new Object[] { new ItemStack(ModItems.auraRingGreater), new ItemStack(ItemsBA.GAIASTEEL_INGOT) }).setRegistryName(RecipesBA.ring_aura_gaia));
        this.recipe((IRecipe)SimpleRegistration.parseShapedRecipe(new ItemStack((Item)ItemsBA.MANA_STEALER_SWORD), new Object[] { "g", "g", "s", 'g', new ItemStack(ItemsBA.GAIASTEEL_INGOT), 's', new ItemStack(ModItems.terraSword) }).setRegistryName(RecipesBA.mana_stealer_sword));
        this.recipe((IRecipe)SimpleRegistration.parseShapedRecipe(new ItemStack((Block)BlocksBA.GAIASTEEL_BLOCK), new Object[] { "iii", "iii", "iii", 'i', "ingotGaiasteel" }).setRegistryName(RecipesBA.gaiasteel_block));
        this.recipe((IRecipe)SimpleRegistration.parseShapelessRecipe(new ItemStack(ItemsBA.GAIASTEEL_INGOT, 9), new Object[] { "blockGaiasteel" }).setRegistryName(RecipesBA.gaiasteel_ingot));
        Loader.instance().setActiveModContainer(prev);
    }
    
    public static void init() {
        RecipesBA.dreamwood = BotaniaAPI.registerPureDaisyRecipe((Object)"logElvenwood", ModBlocks.dreamwood.func_176223_P());
    }
    
    static {
        terra_catalyst = new ResourceLocation("botanicadds", "terra_catalyst");
        mana_lapis_block = new ResourceLocation("botanicadds", "mana_lapis_block");
        mana_lapis = new ResourceLocation("botanicadds", "mana_lapis");
        elven_lapis_block = new ResourceLocation("botanicadds", "elven_lapis_block");
        elven_lapis = new ResourceLocation("botanicadds", "elven_lapis");
        elven_altar = new ResourceLocation("botanicadds", "elven_altar");
        dreaming_pool = new ResourceLocation("botanicadds", "dreaming_pool");
        gaia_plate = new ResourceLocation("botanicadds", "gaia_plate");
        terra_protector = new ResourceLocation("botanicadds", "terra_protector");
        ring_aura_gaia = new ResourceLocation("botanicadds", "ring_aura_gaia");
        mana_stealer_sword = new ResourceLocation("botanicadds", "mana_stealer_sword");
        gaiasteel_block = new ResourceLocation("botanicadds", "gaiasteel_block");
        gaiasteel_ingot = new ResourceLocation("botanicadds", "gaiasteel_ingot");
    }
}
