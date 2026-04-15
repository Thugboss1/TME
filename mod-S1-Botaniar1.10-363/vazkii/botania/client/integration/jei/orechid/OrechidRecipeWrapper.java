// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.orechid;

import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import vazkii.botania.client.integration.jei.JEIBotaniaPlugin;
import vazkii.botania.api.BotaniaAPI;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.oredict.OreDictionary;
import java.util.Map;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class OrechidRecipeWrapper implements IRecipeWrapper, Comparable<OrechidRecipeWrapper>
{
    private final int weight;
    private final List<List<ItemStack>> outputStacks;
    
    protected ItemStack getInputStack() {
        return new ItemStack(Blocks.field_150348_b, 64);
    }
    
    public OrechidRecipeWrapper(final Map.Entry<String, Integer> entry) {
        this.weight = entry.getValue();
        final int amount = Math.max(1, Math.round(this.weight * 64.0f / this.getTotalOreWeight()));
        final List<ItemStack> stackList = OreDictionary.getOres((String)entry.getKey()).stream().filter(s -> s.func_77973_b() instanceof ItemBlock).map((Function<? super Object, ?>)ItemStack::func_77946_l).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
        stackList.forEach(s -> s.func_190920_e(amount));
        this.outputStacks = Collections.singletonList(stackList);
    }
    
    public Map<String, Integer> getOreWeights() {
        return BotaniaAPI.oreWeights;
    }
    
    private float getTotalOreWeight() {
        return this.getOreWeights().entrySet().stream().filter(e -> JEIBotaniaPlugin.doesOreExist(e.getKey())).map((Function<? super Object, ? extends Integer>)Map.Entry::getValue).reduce(Integer::sum).orElse(this.weight * 64 * 64);
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setInput(VanillaTypes.ITEM, (Object)this.getInputStack());
        ingredients.setOutputLists(VanillaTypes.ITEM, (List)this.outputStacks);
    }
    
    public int compareTo(@Nonnull final OrechidRecipeWrapper o) {
        return Integer.compare(o.weight, this.weight);
    }
}
