// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes;

import com.google.common.collect.ImmutableMap;
import net.minecraft.util.NonNullList;
import java.util.Random;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.item.ItemStack;
import forestry.api.recipes.ICentrifugeRecipe;

public class CentrifugeRecipe implements ICentrifugeRecipe
{
    private final int processingTime;
    private final ItemStack input;
    private final Map<ItemStack, Float> outputs;
    
    public CentrifugeRecipe(final int processingTime, final ItemStack input, final Map<ItemStack, Float> outputs) {
        this.processingTime = processingTime;
        this.input = input;
        this.outputs = outputs;
        for (final ItemStack item : outputs.keySet()) {
            if (item == null) {
                throw new IllegalArgumentException("Tried to register a null product of " + input);
            }
        }
    }
    
    @Override
    public ItemStack getInput() {
        return this.input;
    }
    
    @Override
    public int getProcessingTime() {
        return this.processingTime;
    }
    
    @Override
    public NonNullList<ItemStack> getProducts(final Random random) {
        final NonNullList<ItemStack> products = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final Map.Entry<ItemStack, Float> entry : this.outputs.entrySet()) {
            final float probability = entry.getValue();
            if (probability >= 1.0) {
                products.add((Object)entry.getKey().func_77946_l());
            }
            else {
                if (random.nextFloat() >= probability) {
                    continue;
                }
                products.add((Object)entry.getKey().func_77946_l());
            }
        }
        return products;
    }
    
    @Override
    public Map<ItemStack, Float> getAllProducts() {
        return (Map<ItemStack, Float>)ImmutableMap.copyOf((Map)this.outputs);
    }
}
