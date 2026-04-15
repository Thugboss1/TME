// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.integration.recipe;

import hellfirepvp.modularmachinery.common.integration.ModIntegrationJEI;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.util.ResourceLocation;

public class RecipeLayoutHelper
{
    static final ResourceLocation LOCATION_JEI_ICONS;
    static RecipePart PART_TANK_SHELL;
    static RecipePart PART_ENERGY_BACKGROUND;
    static RecipePart PART_ENERGY_FOREGROUND;
    static RecipePart PART_INVENTORY_CELL;
    static RecipePart PART_PROCESS_ARROW;
    static RecipePart PART_PROCESS_ARROW_ACTIVE;
    
    public static void init() {
        if (RecipeLayoutHelper.PART_TANK_SHELL != null) {
            return;
        }
        RecipeLayoutHelper.PART_TANK_SHELL = new RecipePart(RecipeLayoutHelper.LOCATION_JEI_ICONS, 0, 0, 22, 63);
        RecipeLayoutHelper.PART_ENERGY_FOREGROUND = new RecipePart(RecipeLayoutHelper.LOCATION_JEI_ICONS, 22, 0, 22, 63);
        RecipeLayoutHelper.PART_ENERGY_BACKGROUND = new RecipePart(RecipeLayoutHelper.LOCATION_JEI_ICONS, 44, 0, 22, 63);
        RecipeLayoutHelper.PART_INVENTORY_CELL = new RecipePart(RecipeLayoutHelper.LOCATION_JEI_ICONS, 66, 0, 18, 18);
        RecipeLayoutHelper.PART_PROCESS_ARROW = new RecipePart(RecipeLayoutHelper.LOCATION_JEI_ICONS, 84, 0, 22, 15);
        RecipeLayoutHelper.PART_PROCESS_ARROW_ACTIVE = new RecipePart(RecipeLayoutHelper.LOCATION_JEI_ICONS, 84, 15, 22, 15);
    }
    
    static {
        LOCATION_JEI_ICONS = new ResourceLocation("modularmachinery", "textures/gui/jeirecipeicons.png");
    }
    
    public static class RecipePart
    {
        public final IDrawable drawable;
        public final int xSize;
        public final int zSize;
        
        public RecipePart(final ResourceLocation location, final int textureX, final int textureZ, final int xSize, final int zSize) {
            this.drawable = (IDrawable)ModIntegrationJEI.jeiHelpers.getGuiHelper().createDrawable(location, textureX, textureZ, xSize, zSize);
            this.xSize = xSize;
            this.zSize = zSize;
        }
    }
}
