// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import net.minecraft.nbt.NBTTagCompound;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraft.item.crafting.Ingredient;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IIngredientFactory;

public class IngredientFactoryStackableNBT implements IIngredientFactory
{
    @Nonnull
    public Ingredient parse(final JsonContext context, final JsonObject json) {
        return new IngredientStackableNBT(CraftingHelper.getItemStack(json, context));
    }
    
    public static class IngredientStackableNBT extends Ingredient
    {
        @Nonnull
        private final ItemStack stack;
        
        public IngredientStackableNBT(@Nonnull final ItemStack match) {
            super(new ItemStack[] { match });
            this.stack = match;
        }
        
        public boolean apply(@Nullable final ItemStack input) {
            if (input == null || !super.apply(input)) {
                return false;
            }
            final Optional<NBTTagCompound> tag1 = Optional.ofNullable(this.stack.func_77978_p());
            final Optional<NBTTagCompound> tag2 = Optional.ofNullable(input.func_77978_p());
            return tag1.equals(tag2);
        }
        
        public boolean isSimple() {
            return false;
        }
    }
}
