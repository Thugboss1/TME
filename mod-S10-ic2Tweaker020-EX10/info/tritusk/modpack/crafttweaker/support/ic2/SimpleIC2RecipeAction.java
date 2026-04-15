// 
// Decompiled by Procyon v0.6.0
// 

package info.tritusk.modpack.crafttweaker.support.ic2;

import java.util.Arrays;
import java.util.Locale;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import ic2.api.recipe.IRecipeInput;
import ic2.api.recipe.IBasicMachineRecipeManager;
import crafttweaker.IAction;

final class SimpleIC2RecipeAction implements IAction
{
    private final IBasicMachineRecipeManager manager;
    private final IRecipeInput input;
    private final NBTTagCompound data;
    private final ItemStack[] output;
    
    SimpleIC2RecipeAction(final IBasicMachineRecipeManager manager, final IRecipeInput input, @Nullable final NBTTagCompound data, final ItemStack... output) {
        this.manager = manager;
        this.input = input;
        this.data = data;
        this.output = output;
    }
    
    public void apply() {
        this.manager.addRecipe(this.input, this.data, false, this.output);
    }
    
    public String describe() {
        return String.format(Locale.ENGLISH, "Add Recipe[%s, %s -> %s] to %s", this.input, this.data, Arrays.deepToString(this.output), this.manager);
    }
}
