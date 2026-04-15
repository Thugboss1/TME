// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.recipe;

import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;

public class RecipeManaInfusion
{
    private final ItemStack output;
    private final Object input;
    private final int mana;
    @Nullable
    private IBlockState catalystState;
    public static IBlockState alchemyState;
    public static IBlockState conjurationState;
    
    public RecipeManaInfusion(final ItemStack output, final Object input, final int mana) {
        this.output = output;
        this.input = input;
        this.mana = mana;
    }
    
    public boolean matches(final ItemStack stack) {
        if (this.input instanceof ItemStack) {
            return OreDictionary.itemMatches((ItemStack)this.input, stack, false);
        }
        if (this.input instanceof String) {
            for (final ItemStack ostack : OreDictionary.getOres((String)this.input, false)) {
                if (OreDictionary.itemMatches(ostack, stack, false)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public IBlockState getCatalyst() {
        return this.catalystState;
    }
    
    public void setCatalyst(final IBlockState catalyst) {
        this.catalystState = catalyst;
    }
    
    public Object getInput() {
        return this.input;
    }
    
    public ItemStack getOutput() {
        return this.output;
    }
    
    public int getManaToConsume() {
        return this.mana;
    }
    
    @Deprecated
    public void setAlchemy(final boolean alchemy) {
        this.catalystState = (alchemy ? RecipeManaInfusion.alchemyState : null);
    }
    
    @Deprecated
    public boolean isAlchemy() {
        return this.catalystState == RecipeManaInfusion.alchemyState;
    }
    
    @Deprecated
    public void setConjuration(final boolean conjuration) {
        this.catalystState = (conjuration ? RecipeManaInfusion.conjurationState : null);
    }
    
    @Deprecated
    public boolean isConjuration() {
        return this.catalystState == RecipeManaInfusion.conjurationState;
    }
}
