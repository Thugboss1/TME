// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.routing;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import WayofTime.bloodmagic.util.GhostItemHelper;
import WayofTime.bloodmagic.item.inventory.ItemInventory;
import java.util.ArrayList;
import WayofTime.bloodmagic.routing.DefaultItemFilter;
import WayofTime.bloodmagic.routing.OreDictItemFilter;
import WayofTime.bloodmagic.routing.ModIdItemFilter;
import WayofTime.bloodmagic.routing.IgnoreNBTItemFilter;
import WayofTime.bloodmagic.routing.TestItemFilter;
import WayofTime.bloodmagic.routing.IItemFilter;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.Item;

public class ItemRouterFilter extends Item implements IItemFilterProvider, IVariantProvider
{
    public static String[] names;
    
    public ItemRouterFilter() {
        this.func_77655_b("bloodmagic.itemFilter.");
        this.func_77627_a(true);
        this.func_77637_a(BloodMagic.TAB_BM);
    }
    
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + ItemRouterFilter.names[stack.func_77952_i()];
    }
    
    @SideOnly(Side.CLIENT)
    public void func_150895_a(final CreativeTabs creativeTab, final NonNullList<ItemStack> list) {
        if (!this.func_194125_a(creativeTab)) {
            return;
        }
        for (int i = 0; i < ItemRouterFilter.names.length; ++i) {
            list.add((Object)new ItemStack((Item)this, 1, i));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.add(TextHelper.localize("tooltip.bloodmagic.itemFilter." + ItemRouterFilter.names[stack.func_77952_i()], new Object[0]));
        super.func_77624_a(stack, world, (List)tooltip, flag);
    }
    
    public IItemFilter getInputItemFilter(final ItemStack filterStack, final TileEntity tile, final IItemHandler handler) {
        IItemFilter testFilter = new TestItemFilter();
        switch (filterStack.func_77960_j()) {
            case 0: {
                testFilter = new TestItemFilter();
                break;
            }
            case 1: {
                testFilter = new IgnoreNBTItemFilter();
                break;
            }
            case 2: {
                testFilter = new ModIdItemFilter();
                break;
            }
            case 3: {
                testFilter = new OreDictItemFilter();
                break;
            }
            default: {
                testFilter = new DefaultItemFilter();
                break;
            }
        }
        final List<ItemStack> filteredList = new ArrayList<ItemStack>();
        final ItemInventory inv = new ItemInventory(filterStack, 9, "");
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                final ItemStack ghostStack = GhostItemHelper.getStackFromGhost(stack);
                filteredList.add(ghostStack);
            }
        }
        testFilter.initializeFilter(filteredList, tile, handler, false);
        return testFilter;
    }
    
    public IItemFilter getOutputItemFilter(final ItemStack filterStack, final TileEntity tile, final IItemHandler handler) {
        IItemFilter testFilter = null;
        switch (filterStack.func_77960_j()) {
            case 0: {
                testFilter = new TestItemFilter();
                break;
            }
            case 1: {
                testFilter = new IgnoreNBTItemFilter();
                break;
            }
            case 2: {
                testFilter = new ModIdItemFilter();
                break;
            }
            case 3: {
                testFilter = new OreDictItemFilter();
                break;
            }
            default: {
                testFilter = new DefaultItemFilter();
                break;
            }
        }
        final List<ItemStack> filteredList = new ArrayList<ItemStack>();
        final ItemInventory inv = new ItemInventory(filterStack, 9, "");
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                final ItemStack ghostStack = GhostItemHelper.getStackFromGhost(stack);
                if (ghostStack.func_190926_b()) {
                    ghostStack.func_190920_e(Integer.MAX_VALUE);
                }
                filteredList.add(ghostStack);
            }
        }
        testFilter.initializeFilter(filteredList, tile, handler, true);
        return testFilter;
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=exact");
        variants.put(1, (Object)"type=ignorenbt");
        variants.put(2, (Object)"type=moditems");
        variants.put(3, (Object)"type=oredict");
    }
    
    public ItemStack getContainedStackForItem(final ItemStack filterStack, final ItemStack keyStack) {
        final ItemStack copyStack = keyStack.func_77946_l();
        GhostItemHelper.setItemGhostAmount(copyStack, 0);
        copyStack.func_190920_e(1);
        return copyStack;
    }
    
    static {
        ItemRouterFilter.names = new String[] { "exact", "ignoreNBT", "modItems", "oreDict" };
    }
}
