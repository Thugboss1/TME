// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.integration.recipe;

import mezz.jei.plugins.vanilla.ingredients.item.ItemStackRenderer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Optional;
import hellfirepvp.modularmachinery.common.base.Mods;
import hellfirepvp.modularmachinery.common.integration.ingredient.HybridFluidRenderer;
import hellfirepvp.modularmachinery.common.integration.ingredient.HybridFluid;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredientRenderer;
import java.awt.Point;

public abstract class RecipeLayoutPart<T>
{
    private final Point offset;
    
    protected RecipeLayoutPart(final Point offset) {
        this.offset = offset;
    }
    
    public abstract int getComponentWidth();
    
    public abstract int getComponentHeight();
    
    public final Point getOffset() {
        return this.offset;
    }
    
    public abstract Class<T> getLayoutTypeClass();
    
    public abstract IIngredientRenderer<T> provideIngredientRenderer();
    
    public abstract int getRendererPaddingX();
    
    public abstract int getRendererPaddingY();
    
    public abstract int getMaxHorizontalCount();
    
    public abstract int getComponentHorizontalGap();
    
    public abstract int getComponentVerticalGap();
    
    public abstract int getComponentHorizontalSortingOrder();
    
    @Deprecated
    public abstract boolean canBeScaled();
    
    public abstract void drawBackground(final Minecraft p0);
    
    public static class Tank extends RecipeLayoutPart<HybridFluid>
    {
        public Tank(final Point offset) {
            super(offset);
        }
        
        @Override
        public int getComponentHeight() {
            return 63;
        }
        
        @Override
        public int getComponentWidth() {
            return 22;
        }
        
        @Override
        public Class<HybridFluid> getLayoutTypeClass() {
            return HybridFluid.class;
        }
        
        @Override
        public int getComponentHorizontalGap() {
            return 4;
        }
        
        @Override
        public int getComponentVerticalGap() {
            return 4;
        }
        
        @Override
        public int getMaxHorizontalCount() {
            return 2;
        }
        
        @Override
        public int getComponentHorizontalSortingOrder() {
            return 100;
        }
        
        @Override
        public boolean canBeScaled() {
            return true;
        }
        
        @Override
        public IIngredientRenderer<HybridFluid> provideIngredientRenderer() {
            HybridFluidRenderer<HybridFluid> copy = new HybridFluidRenderer<HybridFluid>().copyPrepareFluidRender(this.getComponentWidth(), this.getComponentHeight(), 1000, false, RecipeLayoutHelper.PART_TANK_SHELL.drawable);
            if (Mods.MEKANISM.isPresent()) {
                copy = this.addGasRenderer(copy);
            }
            return (IIngredientRenderer<HybridFluid>)copy;
        }
        
        @Override
        public int getRendererPaddingX() {
            return 0;
        }
        
        @Override
        public int getRendererPaddingY() {
            return 0;
        }
        
        @Optional.Method(modid = "mekanism")
        private HybridFluidRenderer<HybridFluid> addGasRenderer(final HybridFluidRenderer<HybridFluid> copy) {
            return copy.copyPrepareGasRender(this.getComponentWidth(), this.getComponentHeight(), 1000, false, RecipeLayoutHelper.PART_TANK_SHELL.drawable);
        }
        
        @Override
        public void drawBackground(final Minecraft mc) {
        }
    }
    
    public static class Energy extends RecipeLayoutPart<Long>
    {
        public Energy(final Point offset) {
            super(offset);
        }
        
        @Override
        public int getComponentWidth() {
            return 22;
        }
        
        @Override
        public int getComponentHeight() {
            return 63;
        }
        
        @Override
        public Class<Long> getLayoutTypeClass() {
            return Long.class;
        }
        
        @Override
        public int getMaxHorizontalCount() {
            return 1;
        }
        
        @Override
        public int getComponentHorizontalGap() {
            return 0;
        }
        
        @Override
        public int getComponentVerticalGap() {
            return 4;
        }
        
        @Override
        public int getComponentHorizontalSortingOrder() {
            return 1000;
        }
        
        @Override
        public boolean canBeScaled() {
            return true;
        }
        
        @Override
        public IIngredientRenderer<Long> provideIngredientRenderer() {
            throw new UnsupportedOperationException("Cannot provide Energy ingredientrenderer as this is no ingredient!");
        }
        
        @Override
        public int getRendererPaddingX() {
            return 0;
        }
        
        @Override
        public int getRendererPaddingY() {
            return 0;
        }
        
        @Override
        public void drawBackground(final Minecraft mc) {
            RecipeLayoutHelper.PART_ENERGY_BACKGROUND.drawable.draw(mc, this.getOffset().x, this.getOffset().y);
        }
        
        public void drawEnergy(final Minecraft mc, final Long energy) {
            if (energy > 0L) {
                RecipeLayoutHelper.PART_ENERGY_FOREGROUND.drawable.draw(mc, this.getOffset().x, this.getOffset().y);
            }
        }
    }
    
    public static class Item extends RecipeLayoutPart<ItemStack>
    {
        public Item(final Point offset) {
            super(offset);
        }
        
        @Override
        public int getComponentHeight() {
            return 18;
        }
        
        @Override
        public int getComponentWidth() {
            return 18;
        }
        
        @Override
        public Class<ItemStack> getLayoutTypeClass() {
            return ItemStack.class;
        }
        
        @Override
        public int getMaxHorizontalCount() {
            return 3;
        }
        
        @Override
        public int getComponentVerticalGap() {
            return 0;
        }
        
        @Override
        public int getComponentHorizontalGap() {
            return 0;
        }
        
        @Override
        public int getComponentHorizontalSortingOrder() {
            return 10;
        }
        
        @Override
        public boolean canBeScaled() {
            return false;
        }
        
        @Override
        public IIngredientRenderer<ItemStack> provideIngredientRenderer() {
            return (IIngredientRenderer<ItemStack>)new ItemStackRenderer();
        }
        
        @Override
        public int getRendererPaddingX() {
            return 1;
        }
        
        @Override
        public int getRendererPaddingY() {
            return 1;
        }
        
        @Override
        public void drawBackground(final Minecraft mc) {
            RecipeLayoutHelper.PART_INVENTORY_CELL.drawable.draw(mc, this.getOffset().x, this.getOffset().y);
        }
    }
}
