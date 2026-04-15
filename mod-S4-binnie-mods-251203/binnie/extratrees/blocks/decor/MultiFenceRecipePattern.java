// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks.decor;

import binnie.extratrees.wood.WoodManager;
import net.minecraft.item.ItemStack;
import binnie.extratrees.wood.planks.IPlankType;

public class MultiFenceRecipePattern
{
    public static final MultiFenceRecipePattern[] VALUES;
    private final String pattern;
    private final int size;
    private final int typeCount;
    
    private MultiFenceRecipePattern(final int size, final int typeCount, final String pattern) {
        this.size = size;
        this.typeCount = typeCount;
        this.pattern = pattern;
    }
    
    public String getPattern() {
        return this.pattern;
    }
    
    public int getTypeCount() {
        return this.typeCount;
    }
    
    public boolean matches(final String recipePattern) {
        return this.pattern.contains(recipePattern);
    }
    
    public ItemStack createFence(final IPlankType plank, final IPlankType plankSecondary) {
        return WoodManager.getFence(plank, plankSecondary, new FenceType(this.size, false, false), 3);
    }
    
    static {
        VALUES = new MultiFenceRecipePattern[] { new MultiFenceRecipePattern(0, 2, "0100 0   "), new MultiFenceRecipePattern(0, 1, "0000 0   "), new MultiFenceRecipePattern(1, 2, "0100 0 1 "), new MultiFenceRecipePattern(1, 1, "0000 0 0 "), new MultiFenceRecipePattern(2, 2, " 1 0 0010"), new MultiFenceRecipePattern(2, 1, " 0 0 0000") };
    }
}
