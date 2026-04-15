// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.compat;

import javax.annotation.Nullable;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.function.Function;
import forestry.api.farming.IFarmableInfo;
import java.util.Collection;
import forestry.api.farming.ISoil;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.client.gui.FontRenderer;
import java.awt.Color;
import forestry.core.utils.Translator;
import net.minecraft.client.Minecraft;
import forestry.api.circuits.ICircuit;
import forestry.api.farming.IFarmProperties;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeWrapper;

public class FarmingInfoRecipeWrapper implements IRecipeWrapper
{
    private final ItemStack tube;
    private final IFarmProperties properties;
    private final ICircuit circuit;
    
    public FarmingInfoRecipeWrapper(final ItemStack tube, final IFarmProperties properties, final ICircuit circuit) {
        this.tube = tube;
        this.properties = properties;
        this.circuit = circuit;
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final FontRenderer fontRenderer = minecraft.field_71466_p;
        final String circuitName = Translator.translateToLocal(this.circuit.getUnlocalizedName());
        fontRenderer.func_78276_b(circuitName, (recipeWidth - fontRenderer.func_78256_a(circuitName)) / 2, 3, Color.darkGray.getRGB());
        final String soilName = Translator.translateToLocal("for.jei.farming.soil");
        fontRenderer.func_78276_b(soilName, 18 - fontRenderer.func_78256_a(soilName) / 2, 45, Color.darkGray.getRGB());
        final String germlingsName = Translator.translateToLocal("for.jei.farming.germlings");
        fontRenderer.func_78276_b(germlingsName, (recipeWidth - fontRenderer.func_78256_a(germlingsName)) / 2, 45, Color.darkGray.getRGB());
        final String productsName = Translator.translateToLocal("for.jei.farming.products");
        fontRenderer.func_78276_b(productsName, 126 - fontRenderer.func_78256_a(productsName) / 2, 45, Color.darkGray.getRGB());
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final List<List<ItemStack>> inputStacks = new ArrayList<List<ItemStack>>(9);
        final List<List<ItemStack>> outputStacks = new ArrayList<List<ItemStack>>(4);
        inputStacks.add(Collections.singletonList(this.tube));
        final List<ISoil> soils = new ArrayList<ISoil>(this.properties.getSoils());
        splitItems(inputStacks, 1, soils, ISoil::getResource);
        final Collection<IFarmableInfo> farmableInfo = this.properties.getFarmableInfo();
        final List<ItemStack> germlings = farmableInfo.stream().map((Function<? super IFarmableInfo, ?>)IFarmableInfo::getGermlings).flatMap((Function<? super Object, ? extends Stream<?>>)Collection::stream).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
        splitItems(inputStacks, 5, germlings, item -> item);
        final List<ItemStack> productions = farmableInfo.stream().map((Function<? super IFarmableInfo, ?>)IFarmableInfo::getProducts).flatMap((Function<? super Object, ? extends Stream<?>>)Collection::stream).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
        splitItems(outputStacks, 0, productions, item -> item);
        ingredients.setInputLists(VanillaTypes.ITEM, (List)inputStacks);
        ingredients.setOutputLists(VanillaTypes.ITEM, (List)outputStacks);
    }
    
    private static <T> void splitItems(final List<List<ItemStack>> items, final int startIndex, final List<T> values, final Function<T, ItemStack> itemFunction) {
        int count = values.size();
        if (count == 0 || count % 4 != 0) {
            count += 4 - count % 4;
        }
        for (int i = 0; i < count; ++i) {
            final int index = startIndex + i % 4;
            ItemStack stack;
            if (values.size() > i) {
                stack = itemFunction.apply(values.get(i));
            }
            else {
                stack = null;
            }
            addItemToList(items, index, stack);
        }
    }
    
    private static void addItemToList(final List<List<ItemStack>> items, final int index, @Nullable final ItemStack stack) {
        List<ItemStack> itemList;
        if (items.size() > index) {
            itemList = items.get(index);
            if (itemList == null) {
                itemList = new ArrayList<ItemStack>();
                items.set(index, itemList);
            }
        }
        else {
            itemList = new ArrayList<ItemStack>();
            items.add(itemList);
        }
        itemList.add(stack);
    }
}
