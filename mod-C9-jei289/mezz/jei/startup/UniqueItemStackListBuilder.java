// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.startup;

import mezz.jei.util.Log;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class UniqueItemStackListBuilder
{
    private final StackHelper stackHelper;
    private final NonNullList<ItemStack> ingredients;
    private final Set<String> ingredientUids;
    
    public UniqueItemStackListBuilder(final StackHelper stackHelper) {
        this.ingredients = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        this.ingredientUids = new HashSet<String>();
        this.stackHelper = stackHelper;
    }
    
    public void add(final ItemStack itemStack) {
        if (itemStack.func_190926_b()) {
            return;
        }
        try {
            final String uid = this.stackHelper.getUniqueIdentifierForStack(itemStack);
            if (!this.ingredientUids.contains(uid)) {
                this.ingredientUids.add(uid);
                this.ingredients.add((Object)itemStack);
            }
        }
        catch (final RuntimeException | LinkageError e) {
            Log.get().error("Failed to get unique identifier for stack.", e);
        }
    }
    
    public NonNullList<ItemStack> build() {
        return this.ingredients;
    }
}
