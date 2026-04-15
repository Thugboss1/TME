// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.init;

import vazkii.botania.api.BotaniaAPI;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import vazkii.botania.api.recipe.RecipeElvenTrade;

public class ElvenTradesBA
{
    public static RecipeElvenTrade dreamrock;
    public static RecipeElvenTrade elvenwood_log;
    public static final NonNullList<RecipeElvenTrade> elven_lapis;
    
    public static void init() {
        ElvenTradesBA.dreamrock = BotaniaAPI.registerElvenTradeRecipe(new ItemStack((Block)BlocksBA.DREAMROCK), new Object[] { "livingrock" });
        ElvenTradesBA.elvenwood_log = BotaniaAPI.registerElvenTradeRecipe(new ItemStack((Block)BlocksBA.ELVENWOOD_LOG), new Object[] { "logWood" });
        ElvenTradesBA.elven_lapis.set(0, (Object)BotaniaAPI.registerElvenTradeRecipe(new ItemStack(ItemsBA.ELVEN_LAPIS), new Object[] { new ItemStack(ItemsBA.MANA_LAPIS), new ItemStack(ItemsBA.MANA_LAPIS) }));
        ElvenTradesBA.elven_lapis.set(1, (Object)BotaniaAPI.registerElvenTradeRecipe(new ItemStack((Block)BlocksBA.ELVEN_LAPIS_BLOCK), new Object[] { new ItemStack((Block)BlocksBA.MANA_LAPIS_BLOCK), new ItemStack((Block)BlocksBA.MANA_LAPIS_BLOCK) }));
    }
    
    static {
        elven_lapis = NonNullList.func_191197_a(2, (Object)new RecipeElvenTrade(new ItemStack[0], new Object[0]));
    }
}
