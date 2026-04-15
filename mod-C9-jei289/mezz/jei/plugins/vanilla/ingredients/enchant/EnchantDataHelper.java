// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.ingredients.enchant;

import com.google.common.base.MoreObjects;
import java.awt.Color;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.recipe.IFocus;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.enchantment.EnchantmentData;
import mezz.jei.api.ingredients.IIngredientHelper;

public class EnchantDataHelper implements IIngredientHelper<EnchantmentData>
{
    private final EnchantedBookCache cache;
    private final IIngredientHelper<ItemStack> itemStackHelper;
    
    public EnchantDataHelper(final EnchantedBookCache cache, final IIngredientHelper<ItemStack> itemStackHelper) {
        this.cache = cache;
        this.itemStackHelper = itemStackHelper;
    }
    
    @Nullable
    @Override
    public EnchantmentData getMatch(final Iterable<EnchantmentData> ingredients, final EnchantmentData toMatch) {
        for (final EnchantmentData enchantData : ingredients) {
            if (enchantData.field_76302_b.getRegistryName() == toMatch.field_76302_b.getRegistryName() && enchantData.field_76303_c == toMatch.field_76303_c) {
                return enchantData;
            }
        }
        return null;
    }
    
    @Override
    public IFocus<?> translateFocus(final IFocus<EnchantmentData> focus, final IFocusFactory focusFactory) {
        final EnchantmentData enchantData = focus.getValue();
        final ItemStack itemStack = this.cache.getEnchantedBook(enchantData);
        return focusFactory.createFocus(focus.getMode(), (Object)itemStack);
    }
    
    @Override
    public String getDisplayName(final EnchantmentData ingredient) {
        return ingredient.field_76302_b.func_77316_c(ingredient.field_76303_c);
    }
    
    @Override
    public String getUniqueId(final EnchantmentData ingredient) {
        return "enchantment:" + ingredient.field_76302_b.func_77320_a() + ".lvl" + ingredient.field_76303_c;
    }
    
    @Override
    public String getWildcardId(final EnchantmentData ingredient) {
        return this.getUniqueId(ingredient);
    }
    
    @Override
    public String getModId(final EnchantmentData ingredient) {
        final ResourceLocation registryName = ingredient.field_76302_b.getRegistryName();
        if (registryName == null) {
            final String stackInfo = this.getErrorInfo(ingredient);
            throw new IllegalStateException("enchantment.getRegistryName() returned null for: " + stackInfo);
        }
        return registryName.func_110624_b();
    }
    
    @Override
    public String getDisplayModId(final EnchantmentData ingredient) {
        final ItemStack enchantedBook = this.cache.getEnchantedBook(ingredient);
        return this.itemStackHelper.getDisplayModId(enchantedBook);
    }
    
    @Override
    public Iterable<Color> getColors(final EnchantmentData ingredient) {
        final ItemStack enchantedBook = this.cache.getEnchantedBook(ingredient);
        return this.itemStackHelper.getColors(enchantedBook);
    }
    
    @Override
    public String getResourceId(final EnchantmentData ingredient) {
        final ResourceLocation registryName = ingredient.field_76302_b.getRegistryName();
        if (registryName == null) {
            final String stackInfo = this.getErrorInfo(ingredient);
            throw new IllegalStateException("enchantment.getRegistryName() returned null for: " + stackInfo);
        }
        return registryName.func_110623_a();
    }
    
    @Override
    public ItemStack getCheatItemStack(final EnchantmentData ingredient) {
        return this.cache.getEnchantedBook(ingredient);
    }
    
    @Override
    public EnchantmentData copyIngredient(final EnchantmentData ingredient) {
        return new EnchantmentData(ingredient.field_76302_b, ingredient.field_76303_c);
    }
    
    @Override
    public boolean isIngredientOnServer(final EnchantmentData ingredient) {
        final ItemStack enchantedBook = this.cache.getEnchantedBook(ingredient);
        return this.itemStackHelper.isIngredientOnServer(enchantedBook);
    }
    
    @Override
    public String getErrorInfo(@Nullable final EnchantmentData ingredient) {
        if (ingredient == null) {
            return "null";
        }
        final MoreObjects.ToStringHelper toStringHelper = MoreObjects.toStringHelper((Class)EnchantmentData.class);
        toStringHelper.add("Enchantment", (Object)ingredient.field_76302_b.func_77320_a());
        toStringHelper.add("Level", ingredient.field_76303_c);
        return toStringHelper.toString();
    }
}
