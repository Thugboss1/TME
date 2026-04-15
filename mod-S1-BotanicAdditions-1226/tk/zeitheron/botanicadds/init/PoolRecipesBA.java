// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.init;

import net.minecraft.block.Block;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.common.item.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import vazkii.botania.api.recipe.RecipeManaInfusion;

public class PoolRecipesBA
{
    public static RecipeManaInfusion gaia_shard;
    public static final NonNullList<RecipeManaInfusion> mana_lapis;
    
    public static void init() {
        PoolRecipesBA.gaia_shard = registerTerraAlchemyRecipe(new ItemStack(ItemsBA.GAIA_SHARD, 8), new ItemStack(ModItems.manaResource, 1, 5), 10000);
        PoolRecipesBA.mana_lapis.set(0, (Object)BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ItemsBA.MANA_LAPIS), (Object)"gemLapis", 5000));
        PoolRecipesBA.mana_lapis.set(1, (Object)BotaniaAPI.registerManaInfusionRecipe(new ItemStack((Block)BlocksBA.MANA_LAPIS_BLOCK), (Object)"blockLapis", 45000));
    }
    
    public static RecipeManaInfusion registerTerraAlchemyRecipe(final ItemStack output, final Object input, final int mana) {
        final RecipeManaInfusion recipe = BotaniaAPI.registerManaInfusionRecipe(output, input, mana);
        recipe.setCatalyst(BlocksBA.TERRA_CATALYST.func_176223_P());
        return recipe;
    }
    
    static {
        mana_lapis = NonNullList.func_191197_a(2, (Object)new RecipeManaInfusion(ItemStack.field_190927_a, (Object)ItemStack.field_190927_a, 0));
    }
}
