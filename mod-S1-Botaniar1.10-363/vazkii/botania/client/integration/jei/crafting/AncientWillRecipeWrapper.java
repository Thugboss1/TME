// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.crafting;

import net.minecraft.item.Item;
import java.util.Iterator;
import mezz.jei.api.gui.IGuiItemStackGroup;
import vazkii.botania.api.item.IAncientWillContainer;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.gui.IRecipeLayout;
import javax.annotation.Nullable;
import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import vazkii.botania.common.Botania;
import vazkii.botania.common.item.ModItems;
import com.google.common.collect.ImmutableList;
import vazkii.botania.common.crafting.recipe.AncientWillRecipe;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.recipe.wrapper.ICustomCraftingRecipeWrapper;

public class AncientWillRecipeWrapper implements ICustomCraftingRecipeWrapper
{
    private final ResourceLocation name;
    private final List<List<ItemStack>> inputs;
    private final List<ItemStack> output;
    
    public AncientWillRecipeWrapper(final AncientWillRecipe recipe) {
        this.name = recipe.getRegistryName();
        final ImmutableList.Builder<List<ItemStack>> builder = (ImmutableList.Builder<List<ItemStack>>)ImmutableList.builder();
        final ImmutableList.Builder<ItemStack> helmets = (ImmutableList.Builder<ItemStack>)ImmutableList.builder();
        final ImmutableList.Builder<ItemStack> wills = (ImmutableList.Builder<ItemStack>)ImmutableList.builder();
        helmets.add((Object)new ItemStack(ModItems.terrasteelHelm));
        if (Botania.thaumcraftLoaded) {
            helmets.add((Object)new ItemStack(ModItems.terrasteelHelmRevealing));
        }
        for (int i = 0; i < 6; ++i) {
            wills.add((Object)new ItemStack(ModItems.ancientWill, 1, i));
        }
        builder.add((Object)(this.output = (List<ItemStack>)helmets.build()));
        builder.add((Object)wills.build());
        this.inputs = (List<List<ItemStack>>)builder.build();
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, (List)this.inputs);
        ingredients.setOutputLists(VanillaTypes.ITEM, (List)ImmutableList.of((Object)this.output));
    }
    
    @Nullable
    public ResourceLocation getRegistryName() {
        return this.name;
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final IIngredients ingredients) {
        final IFocus<?> focus = (IFocus<?>)recipeLayout.getFocus();
        final IGuiItemStackGroup group = recipeLayout.getItemStacks();
        group.set(ingredients);
        if (focus != null) {
            final ItemStack focused = (ItemStack)focus.getValue();
            if (focus.getMode() == IFocus.Mode.INPUT && focused.func_77973_b() == ModItems.ancientWill) {
                group.set(2, new ItemStack(ModItems.ancientWill, 1, focused.func_77960_j()));
                group.set(0, (List)this.getHelmetsWithWill(focused.func_77960_j()));
            }
            else if (focused.func_77973_b() instanceof IAncientWillContainer) {
                group.set(1, new ItemStack(focused.func_77973_b()));
                group.set(0, (List)this.getWillsOnHelmet(focused.func_77973_b()));
            }
        }
    }
    
    private List<ItemStack> getHelmetsWithWill(final int meta) {
        final ImmutableList.Builder<ItemStack> builder = (ImmutableList.Builder<ItemStack>)ImmutableList.builder();
        for (final ItemStack itemStack : this.output) {
            final ItemStack toAdd = itemStack.func_77946_l();
            ((IAncientWillContainer)toAdd.func_77973_b()).addAncientWill(toAdd, meta);
            builder.add((Object)toAdd);
        }
        return (List<ItemStack>)builder.build();
    }
    
    private List<ItemStack> getWillsOnHelmet(final Item item) {
        if (item instanceof IAncientWillContainer) {
            final ImmutableList.Builder<ItemStack> builder = (ImmutableList.Builder<ItemStack>)ImmutableList.builder();
            for (int i = 0; i < 6; ++i) {
                final ItemStack stack = new ItemStack(item);
                ((IAncientWillContainer)item).addAncientWill(stack, i);
                builder.add((Object)stack);
            }
            return (List<ItemStack>)builder.build();
        }
        return (List<ItemStack>)ImmutableList.of();
    }
}
