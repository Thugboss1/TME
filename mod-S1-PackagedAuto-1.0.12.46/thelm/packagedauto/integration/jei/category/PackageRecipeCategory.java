// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.integration.jei.category;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import java.awt.Color;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.List;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import thelm.packagedauto.api.IRecipeType;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import thelm.packagedauto.block.BlockEncoder;
import thelm.packagedauto.integration.jei.PackagedAutoJEIPlugin;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class PackageRecipeCategory implements IRecipeCategory<PackageRecipeWrapper>
{
    public static final String UID = "packagedauto:package_recipe";
    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawable slotBackground;
    
    public PackageRecipeCategory(final IGuiHelper guiHelper) {
        this.background = (IDrawable)guiHelper.createDrawable(PackagedAutoJEIPlugin.BACKGROUND, 0, 0, 162, 208);
        this.icon = guiHelper.createDrawableIngredient((Object)new ItemStack((Block)BlockEncoder.INSTANCE));
        this.slotBackground = (IDrawable)guiHelper.createDrawable(PackagedAutoJEIPlugin.BACKGROUND, 162, 118, 16, 16);
    }
    
    public String getUid() {
        return "packagedauto:package_recipe";
    }
    
    public String getTitle() {
        return I18n.func_74838_a("jei.category.packagedauto.package_recipe");
    }
    
    public String getModName() {
        return "PackagedAuto";
    }
    
    public IDrawable getBackground() {
        return this.background;
    }
    
    public IDrawable getIcon() {
        return this.icon;
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final PackageRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup stacks = recipeLayout.getItemStacks();
        final IRecipeType recipeType = recipeWrapper.recipe.getRecipeType();
        final Int2ObjectMap<ItemStack> map = recipeWrapper.recipe.getEncoderStacks();
        final List<ItemStack> outputs = recipeWrapper.recipe.getOutputs();
        for (int i = 0; i < 9; ++i) {
            for (int j = 0; j < 9; ++j) {
                final int index = i * 9 + j;
                stacks.init(index, true, j * 18, 10 + i * 18);
                stacks.setBackground(index, (IDrawable)new ColoredSlot(recipeType.getSlotColor(index)));
                if (map.containsKey(index)) {
                    stacks.set(index, (ItemStack)map.get(index));
                }
            }
        }
        for (int index2 = 0; index2 < 9; ++index2) {
            final int slot = 81 + index2;
            stacks.init(slot, false, index2 * 18, 190);
            if (index2 < outputs.size()) {
                stacks.set(slot, (ItemStack)outputs.get(index2));
            }
        }
    }
    
    class ColoredSlot implements IDrawable
    {
        private Color color;
        
        public ColoredSlot(final Color color) {
            this.color = color;
        }
        
        public int getWidth() {
            return 18;
        }
        
        public int getHeight() {
            return 18;
        }
        
        public void draw(final Minecraft minecraft, final int xOffset, final int yOffset) {
            GlStateManager.func_179131_c(this.color.getRed() / 255.0f, this.color.getGreen() / 255.0f, this.color.getBlue() / 255.0f, 1.0f);
            PackageRecipeCategory.this.slotBackground.draw(minecraft, xOffset + 1, yOffset + 1);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }
}
