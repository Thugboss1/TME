// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.jei.dungeon;

import jeresources.registry.DungeonRegistry;
import jeresources.util.TranslationHelper;
import jeresources.util.Font;
import jeresources.util.RenderHelper;
import net.minecraft.client.Minecraft;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.List;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import jeresources.entry.DungeonEntry;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.ITooltipCallback;
import mezz.jei.api.recipe.IRecipeWrapper;

public class DungeonWrapper implements IRecipeWrapper, ITooltipCallback<ItemStack>
{
    public final DungeonEntry chest;
    private boolean done;
    private int lidStart;
    
    public DungeonWrapper(final DungeonEntry chest) {
        this.chest = chest;
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setOutputs(VanillaTypes.ITEM, (List)this.chest.getItemStacks(null));
    }
    
    public int amountOfItems(final IFocus<ItemStack> focus) {
        return this.chest.getItemStacks(focus).size();
    }
    
    public List<ItemStack> getItems(final IFocus<ItemStack> focus, final int slot, final int slots) {
        final List<ItemStack> list = this.chest.getItemStacks(focus).subList(slot, slot + 1);
        for (int n = 1; n < this.amountOfItems(focus) / slots + 1; ++n) {
            list.add((this.amountOfItems(focus) <= slot + slots * n) ? null : this.chest.getItemStacks(focus).get(slot + slots * n));
        }
        list.removeIf(Objects::isNull);
        return list;
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        RenderHelper.renderChest(15.0f, 20.0f, -40.0f, 20.0f, this.getLidAngle());
        Font.normal.print(TranslationHelper.translateToLocal(this.chest.getName()), 60, 7);
        Font.small.print(DungeonRegistry.getInstance().getNumStacks(this.chest), 60, 20);
    }
    
    public void onTooltip(final int slotIndex, final boolean input, @Nonnull final ItemStack ingredient, @Nonnull final List<String> tooltip) {
        tooltip.add(this.chest.getChestDrop(ingredient).toString());
    }
    
    private float getLidAngle() {
        float angle = (float)(((int)System.currentTimeMillis() / 100 - this.lidStart) % 80);
        if (angle > 50.0f || this.done) {
            this.done = true;
            angle = 50.0f;
        }
        return angle;
    }
    
    public void resetLid() {
        this.lidStart = (int)System.currentTimeMillis() / 100;
    }
}
