// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage;

import java.util.List;
import java.util.Collection;
import java.util.LinkedList;
import net.minecraftforge.fml.common.eventhandler.Event;
import forestry.core.inventory.ItemInventory;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.inventory.IInventory;
import forestry.api.storage.BackpackResupplyEvent;
import forestry.storage.inventory.ItemInventoryBackpack;
import net.minecraft.inventory.ContainerPlayer;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import forestry.storage.items.ItemBackpack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.core.IResupplyHandler;

public class ResupplyHandler implements IResupplyHandler
{
    private static NonNullList<ItemStack> getBackpacks(final InventoryPlayer playerInventory) {
        final NonNullList<ItemStack> backpacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final ItemStack itemStack : playerInventory.field_70462_a) {
            if (itemStack.func_77973_b() instanceof ItemBackpack) {
                backpacks.add((Object)itemStack);
            }
        }
        return backpacks;
    }
    
    @Override
    public void resupply(final EntityPlayer player) {
        if (!(player.field_71070_bA instanceof ContainerPlayer)) {
            return;
        }
        for (final ItemStack backpack : getBackpacks(player.field_71071_by)) {
            if (ItemBackpack.getMode(backpack) == BackpackMode.RESUPPLY) {
                final ItemBackpack backpackItem = (ItemBackpack)backpack.func_77973_b();
                final ItemInventory backpackInventory = new ItemInventoryBackpack(player, backpackItem.getBackpackSize(), backpack);
                final Event event = new BackpackResupplyEvent(player, backpackItem.getDefinition(), (IInventory)backpackInventory);
                if (MinecraftForge.EVENT_BUS.post(event)) {
                    continue;
                }
                for (int i = 0; i < backpackInventory.func_70302_i_(); ++i) {
                    final ItemStack itemStack = backpackInventory.func_70301_a(i);
                    if (topOffPlayerInventory(player, itemStack)) {
                        backpackInventory.func_70299_a(i, itemStack);
                        break;
                    }
                }
            }
        }
    }
    
    private static boolean topOffPlayerInventory(final EntityPlayer player, final ItemStack itemstack) {
        if (itemstack.func_190926_b()) {
            return false;
        }
        final InventoryPlayer playerInventory = player.field_71071_by;
        final List<ItemStack> inventory = new LinkedList<ItemStack>();
        inventory.addAll((Collection<? extends ItemStack>)playerInventory.field_70462_a);
        inventory.addAll((Collection<? extends ItemStack>)playerInventory.field_184439_c);
        for (final ItemStack inventoryStack : inventory) {
            if (playerInventory.func_184436_a(inventoryStack, itemstack)) {
                inventoryStack.func_190917_f(1);
                inventoryStack.func_190915_d(5);
                itemstack.func_190918_g(1);
                return true;
            }
        }
        return false;
    }
}
