// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import javax.annotation.Nullable;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;
import forestry.core.config.Config;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.api.core.Tabs;
import forestry.core.items.IColoredItem;
import forestry.core.items.ItemForestry;

public class ItemHoneyComb extends ItemForestry implements IColoredItem
{
    public ItemHoneyComb() {
        this.func_77656_e(0);
        this.func_77627_a(true);
        this.func_77637_a(Tabs.tabApiculture);
    }
    
    public boolean func_77645_m() {
        return false;
    }
    
    public boolean isRepairable() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        for (int i = 0; i < EnumHoneyComb.VALUES.length; ++i) {
            manager.registerItemModel(item, i, "beecombs/" + EnumHoneyComb.get(i).name);
        }
    }
    
    public String func_77667_c(final ItemStack stack) {
        final EnumHoneyComb honeyComb = EnumHoneyComb.get(stack.func_77952_i());
        return super.func_77667_c(stack) + "." + honeyComb.name;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < EnumHoneyComb.VALUES.length; ++i) {
                final EnumHoneyComb honeyComb = EnumHoneyComb.get(i);
                if (!honeyComb.isSecret() || Config.isDebug) {
                    subItems.add((Object)new ItemStack((Item)this, 1, i));
                }
            }
        }
    }
    
    @Nullable
    private static EnumHoneyComb getRandomCombType(final Random random, final boolean includeSecret) {
        final List<EnumHoneyComb> validCombs = new ArrayList<EnumHoneyComb>(EnumHoneyComb.VALUES.length);
        for (int i = 0; i < EnumHoneyComb.VALUES.length; ++i) {
            final EnumHoneyComb honeyComb = EnumHoneyComb.get(i);
            if (!honeyComb.isSecret() || includeSecret) {
                validCombs.add(honeyComb);
            }
        }
        if (validCombs.isEmpty()) {
            return null;
        }
        return validCombs.get(random.nextInt(validCombs.size()));
    }
    
    public ItemStack getRandomComb(final int amount, final Random random, final boolean includeSecret) {
        final EnumHoneyComb honeyComb = getRandomCombType(random, includeSecret);
        if (honeyComb == null) {
            return ItemStack.field_190927_a;
        }
        return this.get(honeyComb, amount);
    }
    
    public ItemStack get(final EnumHoneyComb honeyComb, final int amount) {
        return new ItemStack((Item)this, amount, honeyComb.ordinal());
    }
    
    @Override
    public int getColorFromItemstack(final ItemStack itemstack, final int tintIndex) {
        final EnumHoneyComb honeyComb = EnumHoneyComb.get(itemstack.func_77952_i());
        if (tintIndex == 1) {
            return honeyComb.primaryColor;
        }
        return honeyComb.secondaryColor;
    }
}
