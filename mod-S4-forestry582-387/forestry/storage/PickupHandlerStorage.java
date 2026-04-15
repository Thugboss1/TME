// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage;

import forestry.api.storage.IBackpackDefinition;
import java.util.Iterator;
import forestry.storage.items.ItemBackpack;
import net.minecraft.item.ItemStack;
import forestry.storage.gui.ContainerNaturalistBackpack;
import forestry.storage.gui.ContainerBackpack;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.IPickupHandler;

public class PickupHandlerStorage implements IPickupHandler
{
    @Override
    public boolean onItemPickup(final EntityPlayer player, final EntityItem entityitem) {
        final ItemStack itemstack = entityitem.func_92059_d();
        if (itemstack.func_190926_b()) {
            return false;
        }
        if (player.field_71070_bA instanceof ContainerBackpack || player.field_71070_bA instanceof ContainerNaturalistBackpack) {
            return false;
        }
        topOffPlayerInventory(player, itemstack);
        for (final ItemStack pack : player.field_71071_by.field_70462_a) {
            if (itemstack.func_190926_b()) {
                break;
            }
            if (pack.func_190926_b()) {
                continue;
            }
            if (!(pack.func_77973_b() instanceof ItemBackpack)) {
                continue;
            }
            final ItemBackpack backpack = (ItemBackpack)pack.func_77973_b();
            final IBackpackDefinition backpackDefinition = backpack.getDefinition();
            if (!backpackDefinition.getFilter().test(itemstack)) {
                continue;
            }
            ItemBackpack.tryStowing(player, pack, itemstack);
        }
        return itemstack.func_190926_b();
    }
    
    private static void topOffPlayerInventory(final EntityPlayer player, final ItemStack itemstack) {
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack inventoryStack = player.field_71071_by.func_70301_a(i);
            if (!inventoryStack.func_190926_b()) {
                if (inventoryStack.func_190916_E() < inventoryStack.func_77976_d()) {
                    if (inventoryStack.func_77969_a(itemstack) && ItemStack.func_77970_a(inventoryStack, itemstack)) {
                        final int space = inventoryStack.func_77976_d() - inventoryStack.func_190916_E();
                        if (space > itemstack.func_190916_E()) {
                            inventoryStack.func_190917_f(itemstack.func_190916_E());
                            itemstack.func_190920_e(0);
                        }
                        else {
                            inventoryStack.func_190920_e(inventoryStack.func_77976_d());
                            itemstack.func_190918_g(space);
                        }
                    }
                }
            }
        }
    }
}
