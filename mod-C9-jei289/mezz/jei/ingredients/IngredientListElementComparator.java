// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.ingredients;

import net.minecraft.item.ItemStack;
import mezz.jei.gui.ingredients.IIngredientListElement;
import java.util.Comparator;

public final class IngredientListElementComparator implements Comparator<IIngredientListElement>
{
    public static final IngredientListElementComparator INSTANCE;
    
    private IngredientListElementComparator() {
    }
    
    @Override
    public int compare(final IIngredientListElement o1, final IIngredientListElement o2) {
        final String modName1 = o1.getModNameForSorting();
        final String modName2 = o2.getModNameForSorting();
        if (modName1.equals(modName2)) {
            final boolean isItemStack1 = o1.getIngredient() instanceof ItemStack;
            final boolean isItemStack2 = o2.getIngredient() instanceof ItemStack;
            if (isItemStack1 && !isItemStack2) {
                return -1;
            }
            if (!isItemStack1 && isItemStack2) {
                return 1;
            }
            final int orderIndex1 = o1.getOrderIndex();
            final int orderIndex2 = o2.getOrderIndex();
            return Integer.compare(orderIndex1, orderIndex2);
        }
        else {
            if (modName1.equals("Minecraft")) {
                return -1;
            }
            if (modName2.equals("Minecraft")) {
                return 1;
            }
            return modName1.compareTo(modName2);
        }
    }
    
    static {
        INSTANCE = new IngredientListElementComparator();
    }
}
