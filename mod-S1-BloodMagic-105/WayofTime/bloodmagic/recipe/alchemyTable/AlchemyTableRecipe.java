// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.recipe.alchemyTable;

import org.apache.commons.lang3.builder.ToStringBuilder;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.List;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;

public class AlchemyTableRecipe
{
    protected ItemStack output;
    protected ArrayList<Object> input;
    protected int lpDrained;
    protected int ticksRequired;
    protected int tierRequired;
    
    public AlchemyTableRecipe(final Block result, final int lpDrained, final int ticksRequired, final int tierRequired, final Object... recipe) {
        this(new ItemStack(result), lpDrained, ticksRequired, tierRequired, recipe);
    }
    
    public AlchemyTableRecipe(final Item result, final int lpDrained, final int ticksRequired, final int tierRequired, final Object... recipe) {
        this(new ItemStack(result), lpDrained, ticksRequired, tierRequired, recipe);
    }
    
    public AlchemyTableRecipe(final ItemStack result, final int lpDrained, final int ticksRequired, final int tierRequired, final Object... recipe) {
        this.output = ItemStack.field_190927_a;
        this.input = new ArrayList<Object>();
        this.output = result.func_77946_l();
        this.lpDrained = lpDrained;
        this.ticksRequired = ticksRequired;
        this.tierRequired = tierRequired;
        for (final Object in : recipe) {
            if (in instanceof ItemStack) {
                this.input.add(((ItemStack)in).func_77946_l());
            }
            else if (in instanceof Item) {
                this.input.add(new ItemStack((Item)in));
            }
            else if (in instanceof Block) {
                this.input.add(new ItemStack((Block)in));
            }
            else {
                if (!(in instanceof String)) {
                    final StringBuilder ret = new StringBuilder("Invalid alchemy recipe: ");
                    for (final Object tmp : recipe) {
                        ret.append(tmp).append(", ");
                    }
                    ret.append(this.output);
                    throw new RuntimeException(ret.toString());
                }
                this.input.add(OreDictionary.getOres((String)in));
            }
        }
    }
    
    public int getRecipeSize() {
        return this.input.size();
    }
    
    public ItemStack getRecipeOutput(final List<ItemStack> inputList) {
        return this.output.func_77946_l();
    }
    
    public boolean matches(final List<ItemStack> checkedList, final World world, final BlockPos pos) {
        final ArrayList<Object> required = new ArrayList<Object>(this.input);
        for (final ItemStack slot : checkedList) {
            if (!slot.func_190926_b()) {
                boolean inRecipe = false;
                for (final Object aRequired : required) {
                    boolean match = false;
                    if (aRequired instanceof ItemStack) {
                        match = OreDictionary.itemMatches((ItemStack)aRequired, slot, false);
                    }
                    else if (aRequired instanceof List) {
                        for (Iterator<ItemStack> itr = ((List)aRequired).iterator(); itr.hasNext() && !match; match = OreDictionary.itemMatches((ItemStack)itr.next(), slot, false)) {}
                    }
                    if (match) {
                        inRecipe = true;
                        required.remove(aRequired);
                        break;
                    }
                }
                if (!inRecipe) {
                    return false;
                }
                continue;
            }
        }
        return required.isEmpty();
    }
    
    public List<Object> getInput() {
        return (List<Object>)ImmutableList.copyOf((Collection)this.input);
    }
    
    public ItemStack[] getRemainingItems(final ItemStack[] inventory) {
        final ItemStack[] ret = inventory.clone();
        for (int i = 0; i < ret.length; ++i) {
            ret[i] = this.getContainerItem(inventory[i]);
        }
        return ret;
    }
    
    protected ItemStack getContainerItem(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack copyStack = stack.func_77946_l();
        if (copyStack.func_77973_b().hasContainerItem(stack)) {
            return copyStack.func_77973_b().getContainerItem(copyStack);
        }
        copyStack.func_190918_g(1);
        if (copyStack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        return copyStack;
    }
    
    public int getLpDrained() {
        return this.lpDrained;
    }
    
    public int getTicksRequired() {
        return this.ticksRequired;
    }
    
    public int getTierRequired() {
        return this.tierRequired;
    }
    
    @Override
    public String toString() {
        return new ToStringBuilder((Object)this).append("output", (Object)this.output).append("input", (Object)this.input).append("lpDrained", this.lpDrained).append("ticksRequired", this.ticksRequired).append("tierRequired", this.tierRequired).append("recipeSize", this.getRecipeSize()).toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AlchemyTableRecipe)) {
            return false;
        }
        final AlchemyTableRecipe that = (AlchemyTableRecipe)o;
        if (this.lpDrained != that.lpDrained) {
            return false;
        }
        if (this.ticksRequired != that.ticksRequired) {
            return false;
        }
        if (this.tierRequired != that.tierRequired) {
            return false;
        }
        if (this.output != null) {
            if (this.output.equals(that.output)) {
                return (this.input != null) ? this.input.equals(that.input) : (that.input == null);
            }
        }
        else if (that.output == null) {
            return (this.input != null) ? this.input.equals(that.input) : (that.input == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.output != null) ? this.output.hashCode() : 0;
        result = 31 * result + ((this.input != null) ? this.input.hashCode() : 0);
        result = 31 * result + this.lpDrained;
        result = 31 * result + this.ticksRequired;
        result = 31 * result + this.tierRequired;
        return result;
    }
}
