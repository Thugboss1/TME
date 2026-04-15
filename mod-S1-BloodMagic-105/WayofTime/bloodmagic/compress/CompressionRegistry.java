// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compress;

import java.util.HashMap;
import java.util.ArrayList;
import WayofTime.bloodmagic.util.Utils;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.world.World;
import net.minecraft.util.Tuple;
import net.minecraft.item.ItemStack;
import java.util.Map;
import java.util.List;

public class CompressionRegistry
{
    private static List<CompressionHandler> compressionRegistry;
    public static Map<ItemStack, Integer> thresholdMap;
    static Map<ItemStack, Tuple<ItemStack, Integer>> compressionMap;
    
    public static void registerHandler(final CompressionHandler handler) {
        CompressionRegistry.compressionRegistry.add(handler);
    }
    
    public static void registerItemThreshold(final ItemStack stack, final int threshold) {
        CompressionRegistry.thresholdMap.put(stack, threshold);
    }
    
    public static ItemStack compressInventory(final ItemStack[] inv, final World world) {
        for (final CompressionHandler handler : CompressionRegistry.compressionRegistry) {
            final ItemStack stack = handler.compressInventory(inv, world);
            if (!stack.func_190926_b()) {
                return stack;
            }
        }
        return null;
    }
    
    public static Pair<ItemStack, Boolean> compressInventory(final TileEntity tile, final World world) {
        if (tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)) {
            final IItemHandler itemHandler = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
            final ItemStack[] inventory = new ItemStack[itemHandler.getSlots()];
            final ItemStack[] copyInventory = new ItemStack[itemHandler.getSlots()];
            for (int slot = 0; slot < itemHandler.getSlots(); ++slot) {
                inventory[slot] = itemHandler.extractItem(slot, 64, true);
                copyInventory[slot] = inventory[slot].func_77946_l();
            }
            for (final CompressionHandler handler : CompressionRegistry.compressionRegistry) {
                final ItemStack stack = handler.compressInventory(copyInventory, world);
                if (!stack.func_190926_b()) {
                    for (int slot2 = 0; slot2 < itemHandler.getSlots(); ++slot2) {
                        if (inventory[slot2] != null && !ItemStack.func_77989_b(inventory[slot2], copyInventory[slot2])) {
                            itemHandler.extractItem(slot2, inventory[slot2].func_190916_E(), false);
                            if (copyInventory[slot2] != null) {
                                itemHandler.insertItem(slot2, copyInventory[slot2], false);
                            }
                        }
                    }
                    return (Pair<ItemStack, Boolean>)Pair.of((Object)Utils.insertStackIntoTile(stack, itemHandler), (Object)true);
                }
            }
        }
        return (Pair<ItemStack, Boolean>)Pair.of((Object)ItemStack.field_190927_a, (Object)false);
    }
    
    public static int getItemThreshold(final ItemStack stack, final int needed) {
        final Integer threshold = CompressionRegistry.thresholdMap.get(stack);
        if (threshold != null) {
            return threshold;
        }
        return stack.func_77976_d() - needed;
    }
    
    public static int getItemThreshold(final ItemStack stack) {
        final Integer threshold = CompressionRegistry.thresholdMap.get(stack);
        if (threshold != null) {
            return threshold;
        }
        return stack.func_77976_d();
    }
    
    public static boolean areItemStacksEqual(final ItemStack stack, final ItemStack compressedStack) {
        return stack.func_77969_a(compressedStack) && !((stack.func_77978_p() != null) ? (!stack.func_77978_p().equals((Object)compressedStack.func_77978_p())) : compressedStack.func_77942_o());
    }
    
    static {
        CompressionRegistry.compressionRegistry = new ArrayList<CompressionHandler>();
        CompressionRegistry.thresholdMap = new HashMap<ItemStack, Integer>();
        CompressionRegistry.compressionMap = new HashMap<ItemStack, Tuple<ItemStack, Integer>>();
    }
}
