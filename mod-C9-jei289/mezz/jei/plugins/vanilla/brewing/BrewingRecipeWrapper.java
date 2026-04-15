// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.brewing;

import net.minecraft.util.ResourceLocation;
import java.awt.Color;
import mezz.jei.util.Translator;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.potion.PotionType;
import com.google.common.base.Objects;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.potion.PotionUtils;
import java.util.Collections;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class BrewingRecipeWrapper implements IRecipeWrapper
{
    private static final BrewingRecipeUtil UTIL;
    private final List<ItemStack> ingredients;
    private final ItemStack potionInput;
    private final ItemStack potionOutput;
    private final List<List<ItemStack>> inputs;
    private final int hashCode;
    
    public BrewingRecipeWrapper(final List<ItemStack> ingredients, final ItemStack potionInput, final ItemStack potionOutput) {
        this.ingredients = ingredients;
        this.potionInput = potionInput;
        this.potionOutput = potionOutput;
        BrewingRecipeWrapper.UTIL.addRecipe(potionInput, potionOutput);
        (this.inputs = new ArrayList<List<ItemStack>>()).add(Collections.singletonList(potionInput));
        this.inputs.add(Collections.singletonList(potionInput));
        this.inputs.add(Collections.singletonList(potionInput));
        this.inputs.add(ingredients);
        final ItemStack firstIngredient = ingredients.get(0);
        final PotionType typeIn = PotionUtils.func_185191_c(potionInput);
        final PotionType typeOut = PotionUtils.func_185191_c(potionOutput);
        this.hashCode = Objects.hashCode(new Object[] { potionInput.func_77973_b(), ForgeRegistries.POTION_TYPES.getKey((IForgeRegistryEntry)typeIn), potionOutput.func_77973_b(), ForgeRegistries.POTION_TYPES.getKey((IForgeRegistryEntry)typeOut), firstIngredient.func_77973_b(), firstIngredient.func_77960_j() });
    }
    
    @Override
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, this.inputs);
        ingredients.setOutput(VanillaTypes.ITEM, this.potionOutput);
    }
    
    public List getInputs() {
        return this.inputs;
    }
    
    @Override
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final int brewingSteps = this.getBrewingSteps();
        if (brewingSteps < Integer.MAX_VALUE) {
            final String steps = Translator.translateToLocalFormatted("gui.jei.category.brewing.steps", brewingSteps);
            minecraft.field_71466_p.func_78276_b(steps, 70, 28, Color.gray.getRGB());
        }
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof BrewingRecipeWrapper)) {
            return false;
        }
        final BrewingRecipeWrapper other = (BrewingRecipeWrapper)obj;
        if (!arePotionsEqual(other.potionInput, this.potionInput)) {
            return false;
        }
        if (!arePotionsEqual(other.potionOutput, this.potionOutput)) {
            return false;
        }
        if (this.ingredients.size() != other.ingredients.size()) {
            return false;
        }
        for (int i = 0; i < this.ingredients.size(); ++i) {
            if (!ItemStack.func_77989_b((ItemStack)this.ingredients.get(i), (ItemStack)other.ingredients.get(i))) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean arePotionsEqual(final ItemStack potion1, final ItemStack potion2) {
        if (potion1.func_77973_b() != potion2.func_77973_b()) {
            return false;
        }
        final PotionType type1 = PotionUtils.func_185191_c(potion1);
        final PotionType type2 = PotionUtils.func_185191_c(potion2);
        final ResourceLocation key1 = ForgeRegistries.POTION_TYPES.getKey((IForgeRegistryEntry)type1);
        final ResourceLocation key2 = ForgeRegistries.POTION_TYPES.getKey((IForgeRegistryEntry)type2);
        return java.util.Objects.equals(key1, key2);
    }
    
    public int getBrewingSteps() {
        return BrewingRecipeWrapper.UTIL.getBrewingSteps(this.potionOutput);
    }
    
    @Override
    public int hashCode() {
        return this.hashCode;
    }
    
    @Override
    public String toString() {
        final PotionType inputType = PotionUtils.func_185191_c(this.potionInput);
        final PotionType outputType = PotionUtils.func_185191_c(this.potionOutput);
        return this.ingredients + " + [" + this.potionInput.func_77973_b() + " " + inputType.func_185174_b("") + "] = [" + this.potionOutput + " " + outputType.func_185174_b("") + "]";
    }
    
    static {
        UTIL = new BrewingRecipeUtil();
    }
}
