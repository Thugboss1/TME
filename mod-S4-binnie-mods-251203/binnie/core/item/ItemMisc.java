// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.item;

import forestry.api.core.IModelManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;

public class ItemMisc extends ItemCore
{
    private final IItemMiscProvider[] items;
    
    public ItemMisc(final CreativeTabs tab, final IItemMiscProvider[] items, final String name) {
        super(name);
        this.func_77637_a(tab);
        this.func_77627_a(true);
        this.func_77655_b(name);
        this.items = items;
    }
    
    public ItemMisc(final CreativeTabs tab, final IItemMiscProvider[] items) {
        this(tab, items, "misc");
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final IItemMiscProvider item : this.items) {
                if (item.isActive()) {
                    items.add((Object)this.getStack(item, 1));
                }
            }
        }
    }
    
    private IItemMiscProvider getItem(final int damage) {
        return (damage >= this.items.length) ? this.items[0] : this.items[damage];
    }
    
    public ItemStack getStack(final IItemMiscProvider type, final int size) {
        return new ItemStack((Item)this, size, type.ordinal());
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        final IItemMiscProvider item = this.getItem(stack.func_77952_i());
        item.addInformation(tooltip);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        for (final IItemMiscProvider type : this.items) {
            manager.registerItemModel(item, type.ordinal(), "misc/" + type.getModelPath());
        }
    }
    
    public String func_77653_i(final ItemStack stack) {
        final IItemMiscProvider item = this.getItem(stack.func_77952_i());
        return item.getDisplayName(stack);
    }
}
