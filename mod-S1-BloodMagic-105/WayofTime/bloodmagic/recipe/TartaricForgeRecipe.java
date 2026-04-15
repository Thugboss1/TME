// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.recipe;

import org.apache.commons.lang3.builder.ToStringBuilder;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.oredict.OreDictionary;
import java.util.ArrayList;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import java.util.List;
import net.minecraft.item.ItemStack;

public class TartaricForgeRecipe
{
    protected ItemStack output;
    protected List<Object> input;
    protected double minimumSouls;
    protected double soulsDrained;
    
    public TartaricForgeRecipe(final Block result, final double minSouls, final double drain, final Object... recipe) {
        this(new ItemStack(result), minSouls, drain, recipe);
    }
    
    public TartaricForgeRecipe(final Item result, final double minSouls, final double drain, final Object... recipe) {
        this(new ItemStack(result), minSouls, drain, recipe);
    }
    
    public TartaricForgeRecipe(final ItemStack result, final double minSouls, final double drain, final Object... recipe) {
        this.output = null;
        this.input = new ArrayList<Object>();
        this.output = result.func_77946_l();
        this.minimumSouls = minSouls;
        this.soulsDrained = drain;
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
                    final StringBuilder ret = new StringBuilder("Invalid soul forge recipe: ");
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
    
    public ItemStack getRecipeOutput() {
        return this.output.func_77946_l();
    }
    
    public boolean matches(final List<ItemStack> checkedList, final World world, final BlockPos pos) {
        final ArrayList<Object> required = new ArrayList<Object>(this.input);
        for (final ItemStack slot : checkedList) {
            if (slot != null) {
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
        return this.input;
    }
    
    public double getMinimumSouls() {
        return this.minimumSouls;
    }
    
    public double getSoulsDrained() {
        return this.soulsDrained;
    }
    
    @Override
    public String toString() {
        return new ToStringBuilder((Object)this).append("output", (Object)this.output).append("input", (Object)this.input).append("minimumSouls", this.minimumSouls).append("soulsDrained", this.soulsDrained).append("recipeSize", this.getRecipeSize()).append("recipeOutput", (Object)this.getRecipeOutput()).toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TartaricForgeRecipe)) {
            return false;
        }
        final TartaricForgeRecipe that = (TartaricForgeRecipe)o;
        if (Double.compare(that.minimumSouls, this.minimumSouls) != 0) {
            return false;
        }
        if (Double.compare(that.soulsDrained, this.soulsDrained) != 0) {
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
        long temp = Double.doubleToLongBits(this.minimumSouls);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(this.soulsDrained);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        return result;
    }
}
