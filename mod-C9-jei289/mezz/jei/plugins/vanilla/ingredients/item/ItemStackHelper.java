// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.ingredients.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.client.resources.I18n;
import java.util.Locale;
import net.minecraftforge.oredict.OreDictionary;
import java.util.ArrayList;
import java.util.Collection;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import mezz.jei.color.ColorGetter;
import java.awt.Color;
import net.minecraft.util.ResourceLocation;
import mezz.jei.util.ErrorUtil;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.item.ItemBlock;
import mezz.jei.api.recipe.IFocus;
import java.util.List;
import mezz.jei.startup.StackHelper;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredientHelper;

public class ItemStackHelper implements IIngredientHelper<ItemStack>
{
    private final StackHelper stackHelper;
    
    public ItemStackHelper(final StackHelper stackHelper) {
        this.stackHelper = stackHelper;
    }
    
    @Override
    public List<ItemStack> expandSubtypes(final List<ItemStack> contained) {
        return this.stackHelper.getAllSubtypes(contained);
    }
    
    @Override
    public IFocus<?> translateFocus(final IFocus<ItemStack> focus, final IFocusFactory focusFactory) {
        final ItemStack itemStack = focus.getValue();
        final Item item = itemStack.func_77973_b();
        if (item instanceof ItemBlock) {
            final Block block = ((ItemBlock)item).func_179223_d();
            final Fluid fluid = FluidRegistry.lookupFluidForBlock(block);
            if (fluid != null) {
                final FluidStack fluidStack = new FluidStack(fluid, 1000);
                return focusFactory.createFocus(focus.getMode(), (Object)fluidStack);
            }
        }
        return focus;
    }
    
    @Nullable
    @Override
    public ItemStack getMatch(final Iterable<ItemStack> ingredients, final ItemStack toMatch) {
        return this.stackHelper.containsStack(ingredients, toMatch);
    }
    
    @Override
    public String getDisplayName(final ItemStack ingredient) {
        return ErrorUtil.checkNotNull(ingredient.func_82833_r(), "itemStack.getDisplayName()");
    }
    
    @Override
    public String getUniqueId(final ItemStack ingredient) {
        ErrorUtil.checkNotEmpty(ingredient);
        return this.stackHelper.getUniqueIdentifierForStack(ingredient);
    }
    
    @Override
    public String getWildcardId(final ItemStack ingredient) {
        ErrorUtil.checkNotEmpty(ingredient);
        return this.stackHelper.getUniqueIdentifierForStack(ingredient, StackHelper.UidMode.WILDCARD);
    }
    
    @Override
    public String getModId(final ItemStack ingredient) {
        ErrorUtil.checkNotEmpty(ingredient);
        final Item item = ingredient.func_77973_b();
        final ResourceLocation itemName = item.getRegistryName();
        if (itemName == null) {
            final String stackInfo = this.getErrorInfo(ingredient);
            throw new IllegalStateException("item.getRegistryName() returned null for: " + stackInfo);
        }
        return itemName.func_110624_b();
    }
    
    @Override
    public String getDisplayModId(final ItemStack ingredient) {
        ErrorUtil.checkNotEmpty(ingredient);
        final Item item = ingredient.func_77973_b();
        final String modId = item.getCreatorModId(ingredient);
        if (modId == null) {
            final String stackInfo = this.getErrorInfo(ingredient);
            throw new IllegalStateException("item.getCreatorModId() returned null for: " + stackInfo);
        }
        return modId;
    }
    
    @Override
    public Iterable<Color> getColors(final ItemStack ingredient) {
        return ColorGetter.getColors(ingredient, 2);
    }
    
    @Override
    public String getResourceId(final ItemStack ingredient) {
        ErrorUtil.checkNotEmpty(ingredient);
        final Item item = ingredient.func_77973_b();
        final ResourceLocation itemName = item.getRegistryName();
        if (itemName == null) {
            final String stackInfo = this.getErrorInfo(ingredient);
            throw new IllegalStateException("item.getRegistryName() returned null for: " + stackInfo);
        }
        return itemName.func_110623_a();
    }
    
    @Override
    public ItemStack getCheatItemStack(final ItemStack ingredient) {
        return ingredient;
    }
    
    @Override
    public ItemStack copyIngredient(final ItemStack ingredient) {
        return ingredient.func_77946_l();
    }
    
    @Override
    public boolean isValidIngredient(final ItemStack ingredient) {
        return !ingredient.func_190926_b();
    }
    
    @Override
    public boolean isIngredientOnServer(final ItemStack ingredient) {
        final Item item = ingredient.func_77973_b();
        return ForgeRegistries.ITEMS.containsValue((IForgeRegistryEntry)item);
    }
    
    @Override
    public Collection<String> getOreDictNames(final ItemStack ingredient) {
        final Collection<String> names = new ArrayList<String>();
        for (final int oreId : OreDictionary.getOreIDs(ingredient)) {
            final String oreNameLowercase = OreDictionary.getOreName(oreId).toLowerCase(Locale.ENGLISH);
            names.add(oreNameLowercase);
        }
        return names;
    }
    
    @Override
    public Collection<String> getCreativeTabNames(final ItemStack ingredient) {
        final Collection<String> creativeTabsStrings = new ArrayList<String>();
        final Item item = ingredient.func_77973_b();
        for (final CreativeTabs creativeTab : item.getCreativeTabs()) {
            if (creativeTab != null) {
                final String creativeTabName = I18n.func_135052_a(creativeTab.func_78024_c(), new Object[0]);
                creativeTabsStrings.add(creativeTabName);
            }
        }
        return creativeTabsStrings;
    }
    
    @Override
    public String getErrorInfo(@Nullable final ItemStack ingredient) {
        return ErrorUtil.getItemStackInfo(ingredient);
    }
}
