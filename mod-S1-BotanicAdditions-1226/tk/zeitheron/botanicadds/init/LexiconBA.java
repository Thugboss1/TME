// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.init;

import net.minecraft.item.Item;
import tk.zeitheron.botanicadds.lexicon.PageGaiaPlate;
import vazkii.botania.common.lexicon.page.PageMultiblock;
import tk.zeitheron.botanicadds.blocks.tiles.TileGaiaPlate;
import vazkii.botania.common.lexicon.page.PageCraftingRecipe;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import vazkii.botania.common.lexicon.page.PagePetalRecipe;
import vazkii.botania.common.lexicon.page.PageText;
import vazkii.botania.common.lexicon.BasicLexiconEntry;
import vazkii.botania.common.lexicon.page.PageElvenRecipe;
import java.util.List;
import vazkii.botania.common.lexicon.page.PageManaInfusionRecipe;
import vazkii.botania.common.lexicon.page.PageRuneRecipe;
import vazkii.botania.api.lexicon.LexiconPage;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.common.lexicon.BLexiconCategory;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.lexicon.LexiconCategory;

public class LexiconBA
{
    public static LexiconCategory categoryBotanicAdditions;
    public static LexiconEntry wither_flower;
    public static LexiconEntry rain_flower;
    public static LexiconEntry snow_flower;
    public static LexiconEntry lightning_flower;
    public static LexiconEntry mana_tesseract;
    public static LexiconEntry terra_catalyst;
    public static LexiconEntry elven_altar;
    public static LexiconEntry dreaming_pool;
    public static LexiconEntry gaia_plate;
    public static LexiconEntry terra_protector;
    public static LexiconEntry ring_aura_gaia;
    public static LexiconEntry mana_stealer_sword;
    
    public static void init() {
        BotaniaAPI.addCategory(LexiconBA.categoryBotanicAdditions = (LexiconCategory)new BLexiconCategory("botanicadds", 6));
        LexiconData.runicAltar.setLexiconPages(new LexiconPage[] { (LexiconPage)new PageRuneRecipe(".ba_tp_rune", AltarRecipesBA.rune_tp), (LexiconPage)new PageRuneRecipe(".ba_energy_rune", AltarRecipesBA.rune_energy) });
        LexiconData.pool.setLexiconPages(new LexiconPage[] { (LexiconPage)new PageManaInfusionRecipe(".ba_mana_lapis", (List)PoolRecipesBA.mana_lapis) });
        LexiconData.elvenResources.setLexiconPages(new LexiconPage[] { (LexiconPage)new PageElvenRecipe(".ba_elven_lapis", (List)ElvenTradesBA.elven_lapis), (LexiconPage)new PageElvenRecipe(".ba_elven_log", ElvenTradesBA.elvenwood_log), (LexiconPage)new PageElvenRecipe(".ba_dreamrock", ElvenTradesBA.dreamrock) });
        (LexiconBA.wither_flower = new BasicLexiconEntry("ba_wither_flower", LexiconBA.categoryBotanicAdditions).setPriority().setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("1"), (LexiconPage)new PagePetalRecipe("2", PetalRecipesBA.wither_flower) })).setIcon(ItemBlockSpecialFlower.ofType("ba_wither_flower"));
        (LexiconBA.rain_flower = new BasicLexiconEntry("ba_rain_flower", LexiconBA.categoryBotanicAdditions).setPriority().setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("1"), (LexiconPage)new PagePetalRecipe("2", PetalRecipesBA.rain_flower) })).setIcon(ItemBlockSpecialFlower.ofType("ba_rain_flower"));
        (LexiconBA.snow_flower = new BasicLexiconEntry("ba_snow_flower", LexiconBA.categoryBotanicAdditions).setPriority().setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("1"), (LexiconPage)new PagePetalRecipe("2", PetalRecipesBA.snow_flower) })).setIcon(ItemBlockSpecialFlower.ofType("ba_snow_flower"));
        (LexiconBA.lightning_flower = new BasicLexiconEntry("ba_lightning_flower", LexiconBA.categoryBotanicAdditions).setPriority().setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("1"), (LexiconPage)new PagePetalRecipe("2", PetalRecipesBA.lightning_flower) })).setIcon(ItemBlockSpecialFlower.ofType("ba_lightning_flower"));
        (LexiconBA.mana_tesseract = new BasicLexiconEntry("ba_mana_tesseract", LexiconBA.categoryBotanicAdditions).setPriority().setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("1"), (LexiconPage)new PageRuneRecipe("2", AltarRecipesBA.mana_tesseract) })).setIcon(new ItemStack((Block)BlocksBA.MANA_TESSERACT));
        (LexiconBA.terra_catalyst = new BasicLexiconEntry("ba_terra_catalyst", LexiconBA.categoryBotanicAdditions).setPriority().setKnowledgeType(BotaniaAPI.elvenKnowledge).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("1"), (LexiconPage)new PageCraftingRecipe("2", RecipesBA.terra_catalyst), (LexiconPage)new PageManaInfusionRecipe("3", PoolRecipesBA.gaia_shard) })).setIcon(new ItemStack((Block)BlocksBA.TERRA_CATALYST));
        (LexiconBA.elven_altar = new BasicLexiconEntry("ba_elven_altar", LexiconBA.categoryBotanicAdditions).setPriority().setKnowledgeType(BotaniaAPI.elvenKnowledge).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("1"), (LexiconPage)new PageCraftingRecipe("2", RecipesBA.elven_altar) })).setIcon(new ItemStack((Block)BlocksBA.ELVEN_ALTAR));
        (LexiconBA.dreaming_pool = new BasicLexiconEntry("ba_dreaming_pool", LexiconBA.categoryBotanicAdditions).setPriority().setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("1"), (LexiconPage)new PageCraftingRecipe("2", RecipesBA.dreaming_pool) })).setIcon(new ItemStack((Block)BlocksBA.DREAMING_POOL));
        (LexiconBA.gaia_plate = new BasicLexiconEntry("ba_gaia_plate", LexiconBA.categoryBotanicAdditions).setPriority().setKnowledgeType(BotaniaAPI.elvenKnowledge).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("1"), (LexiconPage)new PageCraftingRecipe("2", RecipesBA.gaia_plate), (LexiconPage)new PageMultiblock("3", TileGaiaPlate.makeMultiblockSet()), (LexiconPage)new PageGaiaPlate("4", GaiaPlateRecipesBA.TERRA_STEEL), (LexiconPage)new PageGaiaPlate("5", GaiaPlateRecipesBA.GAIA_STEEL) })).setIcon(new ItemStack((Block)BlocksBA.GAIA_PLATE));
        (LexiconBA.terra_protector = new BasicLexiconEntry("ba_terra_protector", LexiconBA.categoryBotanicAdditions).setPriority().setKnowledgeType(BotaniaAPI.elvenKnowledge).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("1"), (LexiconPage)new PageCraftingRecipe("2", RecipesBA.terra_protector) })).setIcon(new ItemStack((Item)ItemsBA.TERRA_PROTECTOR));
        (LexiconBA.ring_aura_gaia = new BasicLexiconEntry("ba_ring_aura_gaia", LexiconBA.categoryBotanicAdditions).setPriority().setKnowledgeType(BotaniaAPI.elvenKnowledge).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("1"), (LexiconPage)new PageCraftingRecipe("2", RecipesBA.ring_aura_gaia) })).setIcon(new ItemStack((Item)ItemsBA.RING_AURA_GAIA));
        (LexiconBA.mana_stealer_sword = new BasicLexiconEntry("ba_mana_stealer_sword", LexiconBA.categoryBotanicAdditions).setPriority().setKnowledgeType(BotaniaAPI.elvenKnowledge).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("1"), (LexiconPage)new PageCraftingRecipe("2", RecipesBA.mana_stealer_sword) })).setIcon(new ItemStack((Item)ItemsBA.MANA_STEALER_SWORD));
    }
}
