// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.jei.enchantment;

import java.util.Iterator;
import jeresources.util.TranslationHelper;
import jeresources.util.Font;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.client.gui.GuiScreen;
import javax.annotation.Nullable;
import java.util.Collection;
import java.util.LinkedList;
import jeresources.registry.EnchantmentRegistry;
import javax.annotation.Nonnull;
import jeresources.entry.EnchantmentEntry;
import java.util.List;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeWrapper;

public class EnchantmentWrapper implements IRecipeWrapper
{
    private static final int ENTRIES_PER_PAGE = 11;
    private static final int ENCHANT_X = 35;
    private static final int FIRST_ENCHANT_Y = 7;
    private static final int SPACING_Y = 10;
    private static final int PAGE_X = 55;
    private static final int PAGE_Y = 120;
    private static final int CYCLE_TIME = 2;
    private final ItemStack itemStack;
    private final List<EnchantmentEntry> enchantments;
    private final int lastSet;
    private int set;
    private int nextCycle;
    
    @Nullable
    public static EnchantmentWrapper create(@Nonnull final ItemStack itemStack) {
        final List<EnchantmentEntry> enchantments = new LinkedList<EnchantmentEntry>(EnchantmentRegistry.getInstance().getEnchantments(itemStack));
        if (enchantments.isEmpty()) {
            return null;
        }
        return new EnchantmentWrapper(itemStack, enchantments);
    }
    
    private EnchantmentWrapper(@Nonnull final ItemStack itemStack, @Nonnull final List<EnchantmentEntry> enchantments) {
        this.itemStack = itemStack;
        this.enchantments = enchantments;
        this.set = 0;
        this.lastSet = this.enchantments.size() / 12;
        this.nextCycle = (int)System.currentTimeMillis() / 1000 + 2;
    }
    
    public List<EnchantmentEntry> getEnchantments() {
        this.doCycle();
        int last = this.set * 11 + 11;
        if (last >= this.enchantments.size()) {
            last = this.enchantments.size();
        }
        return this.enchantments.subList(this.set * 11, last);
    }
    
    private void doCycle() {
        if ((int)System.currentTimeMillis() / 1000 > this.nextCycle) {
            if (!GuiScreen.func_146272_n()) {
                this.set = ((this.set == this.lastSet) ? 0 : (this.set + 1));
            }
            this.nextCycle = (int)System.currentTimeMillis() / 1000 + 2;
        }
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setInput(VanillaTypes.ITEM, (Object)this.itemStack);
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        int y = 7;
        for (final EnchantmentEntry enchantment : this.getEnchantments()) {
            Font.normal.print(enchantment.getTranslatedWithLevels(), 35, y);
            y += 10;
        }
        if (this.lastSet > 0) {
            final String toPrint = TranslationHelper.getLocalPageInfo(this.set, this.lastSet);
            Font.normal.print(toPrint, 55, 120);
        }
    }
}
