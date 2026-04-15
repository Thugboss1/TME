// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.transposer;

import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.plugins.jei.Drawables;
import cofh.thermalexpansion.gui.client.machine.GuiTransposer;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategory;
import cofh.thermalexpansion.ThermalExpansion;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeCategory;

public abstract class TransposerRecipeCategory extends BaseRecipeCategory<TransposerRecipeWrapper>
{
    public static boolean enable;
    protected IDrawableStatic speed;
    protected IDrawableStatic tankOverlay;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        final String category = "Plugins.JEI";
        if (!(TransposerRecipeCategory.enable = ThermalExpansion.CONFIG_CLIENT.get(category, "Machine.Transposer", TransposerRecipeCategory.enable))) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new TransposerRecipeCategoryFill(guiHelper) });
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new TransposerRecipeCategoryExtract(guiHelper) });
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!TransposerRecipeCategory.enable) {
            return;
        }
        TransposerRecipeCategoryFill.initialize(registry);
        TransposerRecipeCategoryExtract.initialize(registry);
        registry.addRecipeClickArea((Class)GuiTransposer.class, 112, 19, 24, 16, new String[] { "thermalexpansion.transposer_fill", "thermalexpansion.transposer_extract" });
    }
    
    public TransposerRecipeCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(GuiTransposer.TEXTURE, 73, 8, 96, 62, 0, 0, 24, 44);
        this.energyMeter = Drawables.getDrawables(guiHelper).getEnergyEmpty();
        this.speed = Drawables.getDrawables(guiHelper).getScale(1);
        this.tankOverlay = Drawables.getDrawables(guiHelper).getTankLargeOverlay(0);
        this.localizedName = StringHelper.localize("tile.thermalexpansion.machine.transposer.name");
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        this.speed.draw(minecraft, 68, 41);
        this.energyMeter.draw(minecraft, 2, 8);
    }
    
    static {
        TransposerRecipeCategory.enable = true;
    }
}
