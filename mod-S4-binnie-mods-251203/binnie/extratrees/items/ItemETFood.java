// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.items;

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
import forestry.api.core.Tabs;
import binnie.core.item.IItemMiscProvider;
import forestry.api.core.IItemModelRegister;
import net.minecraft.item.ItemFood;

public class ItemETFood extends ItemFood implements IItemModelRegister
{
    static final IItemMiscProvider[] items;
    private static final int MINIMUM_USE_DURATION = 8;
    
    public ItemETFood() {
        super(0, 0.0f, false);
        this.func_77655_b("food");
        this.func_77637_a(Tabs.tabArboriculture);
        this.func_77627_a(true);
        this.setRegistryName("food");
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final IItemMiscProvider item : ItemETFood.items) {
                if (item.isActive()) {
                    items.add((Object)this.getStack(item, 1));
                }
            }
        }
    }
    
    private IItemMiscProvider getItem(final int damage) {
        return (damage >= ItemETFood.items.length) ? ItemETFood.items[0] : ItemETFood.items[damage];
    }
    
    public ItemStack getStack(final IItemMiscProvider type, final int size) {
        return new ItemStack((Item)this, size, type.ordinal());
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final IItemMiscProvider item = this.getItem(stack.func_77952_i());
        item.addInformation(tooltip);
    }
    
    public String func_77653_i(final ItemStack itemStack) {
        final IItemMiscProvider item = this.getItem(itemStack.func_77952_i());
        return item.getDisplayName(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (final IItemMiscProvider provider : ItemETFood.items) {
            manager.registerItemModel(item, provider.ordinal(), "foods/" + provider.getModelPath());
        }
    }
    
    private Food getFood(final ItemStack itemStack) {
        return Food.VALUES[itemStack.func_77952_i()];
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 8 + this.getFood(stack).getHealth() * 2;
    }
    
    public int func_150905_g(final ItemStack itemStack) {
        return this.getFood(itemStack).getHealth();
    }
    
    public float func_150906_h(final ItemStack itemStack) {
        return this.getFood(itemStack).getHealth() / 10.0f;
    }
    
    static {
        items = Food.VALUES;
    }
}
