// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import java.util.Iterator;
import blusunrize.immersiveengineering.api.IEApi;
import blusunrize.immersiveengineering.api.ApiUtils;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.Map;
import blusunrize.immersiveengineering.api.crafting.ArcFurnaceRecipe;

public class ArcRecyclingRecipe extends ArcFurnaceRecipe
{
    private Map<ItemStack, Double> outputs;
    
    public ArcRecyclingRecipe(final Map<ItemStack, Double> outputs, final Object input, final int time, final int energyPerTick) {
        super(null, input, ItemStack.field_190927_a, time, energyPerTick, new Object[0]);
        this.outputs = outputs;
        this.setSpecialRecipeType("Recycling");
        this.outputList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final Map.Entry<ItemStack, Double> e : outputs.entrySet()) {
            final double scaledOut = e.getValue();
            if (scaledOut >= 1.0) {
                this.outputList.add((Object)Utils.copyStackWithAmount(e.getKey(), (int)scaledOut));
            }
            final int nuggetOut = (int)((scaledOut - (int)scaledOut) * 9.0);
            if (nuggetOut > 0) {
                final String[] type = ApiUtils.getMetalComponentTypeAndMetal(e.getKey(), "ingot");
                if (type == null) {
                    continue;
                }
                final ItemStack nuggets = IEApi.getPreferredOreStack("nugget" + type[1]);
                this.outputList.add((Object)Utils.copyStackWithAmount(nuggets, nuggetOut));
            }
        }
    }
    
    @Override
    public NonNullList<ItemStack> getOutputs(final ItemStack input, final NonNullList<ItemStack> additives) {
        if (this.outputs == null) {
            return (NonNullList<ItemStack>)NonNullList.func_191196_a();
        }
        final float mod = input.func_77984_f() ? ((input.func_77958_k() - input.func_77952_i()) / (float)input.func_77958_k()) : 1.0f;
        final NonNullList<ItemStack> outs = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final Map.Entry<ItemStack, Double> e : this.outputs.entrySet()) {
            final double scaledOut = mod * e.getValue();
            if (scaledOut >= 1.0) {
                outs.add((Object)Utils.copyStackWithAmount(e.getKey(), (int)scaledOut));
            }
            final int nuggetOut = (int)((scaledOut - (int)scaledOut) * 9.0);
            if (nuggetOut > 0) {
                final String[] type = ApiUtils.getMetalComponentTypeAndMetal(e.getKey(), "ingot");
                if (type == null) {
                    continue;
                }
                final ItemStack nuggets = IEApi.getPreferredOreStack("nugget" + type[1]);
                outs.add((Object)Utils.copyStackWithAmount(nuggets, nuggetOut));
            }
        }
        return outs;
    }
    
    @Override
    public boolean matches(final ItemStack input, final NonNullList<ItemStack> additives) {
        return !input.func_190926_b() && this.input.matchesItemStack(input);
    }
}
