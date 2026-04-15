// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import javax.annotation.Nonnull;
import java.util.Iterator;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.resources.I18n;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemEngineersBlueprint extends ItemIEBase
{
    public ItemEngineersBlueprint() {
        super("blueprint", 1, new String[0]);
    }
    
    @Override
    public String func_77667_c(final ItemStack stack) {
        return this.func_77658_a();
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        final String key = ItemNBTHelper.getString(stack, "blueprint");
        if (key != null && !key.isEmpty() && BlueprintCraftingRecipe.blueprintCategories.contains(key)) {
            final String formatKey = "desc.immersiveengineering.info.blueprint." + key;
            final String formatted = I18n.func_135052_a(formatKey, new Object[0]);
            list.add(formatKey.equals(formatted) ? key : formatted);
            if (Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54)) {
                list.add(I18n.func_135052_a("desc.immersiveengineering.info.blueprint.creates1", new Object[0]));
                final BlueprintCraftingRecipe[] recipes = BlueprintCraftingRecipe.findRecipes(key);
                if (recipes.length > 0) {
                    for (int i = 0; i < recipes.length; ++i) {
                        list.add(" " + recipes[i].output.func_82833_r());
                    }
                }
            }
            else {
                list.add(I18n.func_135052_a("desc.immersiveengineering.info.blueprint.creates0", new Object[0]));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            for (final String key : BlueprintCraftingRecipe.blueprintCategories) {
                final ItemStack stack = new ItemStack((Item)this);
                ItemNBTHelper.setString(stack, "blueprint", key);
                list.add((Object)stack);
            }
        }
    }
    
    @Nonnull
    public BlueprintCraftingRecipe[] getRecipes(final ItemStack stack) {
        return BlueprintCraftingRecipe.findRecipes(ItemNBTHelper.getString(stack, "blueprint"));
    }
}
