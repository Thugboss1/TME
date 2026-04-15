// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.recipes;

import java.util.Arrays;
import java.util.List;
import net.minecraftforge.fml.client.config.HoverChecker;

public class RecipeClickableArea extends HoverChecker
{
    private final List<String> recipeCategoryUids;
    
    public RecipeClickableArea(final int top, final int bottom, final int left, final int right, final String... recipeCategoryUids) {
        super(top, bottom, left, right, 0);
        this.recipeCategoryUids = Arrays.asList(recipeCategoryUids);
    }
    
    public List<String> getRecipeCategoryUids() {
        return this.recipeCategoryUids;
    }
}
