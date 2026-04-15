// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.ingredients.enchant;

import net.minecraft.client.gui.FontRenderer;
import java.util.List;
import net.minecraft.client.util.ITooltipFlag;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.enchantment.EnchantmentData;
import mezz.jei.api.ingredients.IIngredientRenderer;

public class EnchantDataRenderer implements IIngredientRenderer<EnchantmentData>
{
    private final IIngredientRenderer<ItemStack> itemRenderer;
    private final EnchantedBookCache cache;
    
    public EnchantDataRenderer(final IIngredientRenderer<ItemStack> itemRenderer, final EnchantedBookCache cache) {
        this.itemRenderer = itemRenderer;
        this.cache = cache;
    }
    
    @Override
    public void render(final Minecraft minecraft, final int xPosition, final int yPosition, @Nullable final EnchantmentData ingredient) {
        if (ingredient != null) {
            final ItemStack enchantBook = this.cache.getEnchantedBook(ingredient);
            this.itemRenderer.render(minecraft, xPosition, yPosition, enchantBook);
        }
    }
    
    @Override
    public List<String> getTooltip(final Minecraft minecraft, final EnchantmentData ingredient, final ITooltipFlag tooltipFlag) {
        final ItemStack enchantBook = this.cache.getEnchantedBook(ingredient);
        return this.itemRenderer.getTooltip(minecraft, enchantBook, tooltipFlag);
    }
    
    @Override
    public FontRenderer getFontRenderer(final Minecraft minecraft, final EnchantmentData ingredient) {
        final ItemStack enchantBook = this.cache.getEnchantedBook(ingredient);
        return this.itemRenderer.getFontRenderer(minecraft, enchantBook);
    }
}
