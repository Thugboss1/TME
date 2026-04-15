// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.util;

import net.minecraft.util.text.TextFormatting;
import codechicken.nei.util.helper.GuiHelper;
import java.util.HashMap;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.Slot;
import java.util.HashSet;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import com.google.common.collect.ArrayListMultimap;

public class ItemInfo
{
    public static final ItemStackMap<String> nameOverrides;
    public static final ItemStackSet hiddenItems;
    public static final ItemStackSet finiteItems;
    public static final ArrayListMultimap<Item, ItemStack> itemOverrides;
    public static final ArrayListMultimap<Item, ItemStack> itemVariants;
    public static final HashSet<Class<? extends Slot>> fastTransferExemptions;
    public static final HashSet<Class<? extends GuiContainer>> fastTransferContainerExemptions;
    public static final HashMap<Item, String> itemOwners;
    public static final HashMap<ItemStack, String> itemSearchNames;
    
    public static boolean isHidden(final ItemStack stack) {
        return ItemInfo.hiddenItems.contains(stack);
    }
    
    public static boolean isHidden(final Item item) {
        return ItemInfo.hiddenItems.containsAll(item);
    }
    
    public static String getNameOverride(final ItemStack stack) {
        return ItemInfo.nameOverrides.get(stack);
    }
    
    public static boolean canBeInfinite(final ItemStack stack) {
        return !ItemInfo.finiteItems.contains(stack);
    }
    
    public static String getSearchName(final ItemStack stack) {
        final String s = ItemInfo.itemSearchNames.computeIfAbsent(stack, s1 -> TextFormatting.func_110646_a(GuiHelper.concatenatedDisplayName(s1, true).toLowerCase()));
        return s;
    }
    
    static {
        nameOverrides = new ItemStackMap<String>(null);
        hiddenItems = new ItemStackSet();
        finiteItems = new ItemStackSet();
        itemOverrides = ArrayListMultimap.create();
        itemVariants = ArrayListMultimap.create();
        fastTransferExemptions = new HashSet<Class<? extends Slot>>();
        fastTransferContainerExemptions = new HashSet<Class<? extends GuiContainer>>();
        itemOwners = new HashMap<Item, String>();
        itemSearchNames = new HashMap<ItemStack, String>();
    }
}
