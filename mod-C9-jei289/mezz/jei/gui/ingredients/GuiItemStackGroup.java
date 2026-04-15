// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.ingredients;

import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nullable;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.plugins.vanilla.ingredients.item.ItemStackRenderer;
import mezz.jei.api.gui.IGuiItemStackGroup;
import net.minecraft.item.ItemStack;

public class GuiItemStackGroup extends GuiIngredientGroup<ItemStack> implements IGuiItemStackGroup
{
    private static final int baseWidth = 16;
    private static final int baseHeight = 16;
    private static final ItemStackRenderer renderer;
    
    public GuiItemStackGroup(@Nullable final IFocus<ItemStack> focus, final int cycleOffset) {
        super(VanillaTypes.ITEM, focus, cycleOffset);
    }
    
    public static int getWidth(final int padding) {
        return 16 + 2 * padding;
    }
    
    public static int getHeight(final int padding) {
        return 16 + 2 * padding;
    }
    
    @Override
    public void init(final int slotIndex, final boolean input, final int xPosition, final int yPosition) {
        this.init(slotIndex, input, GuiItemStackGroup.renderer, xPosition, yPosition, getWidth(1), getHeight(1), 1, 1);
    }
    
    static {
        renderer = new ItemStackRenderer();
    }
}
