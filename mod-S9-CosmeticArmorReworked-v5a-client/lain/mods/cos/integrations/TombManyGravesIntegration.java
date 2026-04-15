// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.integrations;

import net.minecraft.item.ItemStack;
import com.m4thg33k.tombmanygraves.api.GraveInventoryHelper;
import lain.mods.cos.api.inventory.CAStacksBase;
import lain.mods.cos.api.CosArmorAPI;
import com.m4thg33k.tombmanygraves.api.TempInventory;
import net.minecraft.entity.player.EntityPlayer;
import com.m4thg33k.tombmanygraves.api.GraveRegistry;
import com.m4thg33k.tombmanygraves.api.IGraveInventory;

@GraveRegistry(id = "cosmeticarmor", name = "Cosmetic Armor", overridable = false, reqMod = "cosmeticarmorreworked")
public class TombManyGravesIntegration implements IGraveInventory
{
    public TempInventory getItems(final EntityPlayer player) {
        final CAStacksBase stacks = CosArmorAPI.getCAStacks(player.func_110124_au());
        final TempInventory copy = new TempInventory(stacks.getSlots());
        for (int i = 0; i < stacks.getSlots(); ++i) {
            copy.func_70299_a(i, stacks.getStackInSlot(i).func_77946_l());
        }
        return copy;
    }
    
    public void insertInventory(final EntityPlayer player, final TempInventory graveItems, final boolean shouldForce) {
        final CAStacksBase stacks = CosArmorAPI.getCAStacks(player.func_110124_au());
        for (int i = 0; i < graveItems.func_70302_i_(); ++i) {
            final ItemStack graveItem = graveItems.func_70301_a(i);
            if (!graveItem.func_190926_b()) {
                final ItemStack playerItem = stacks.getStackInSlot(i).func_77946_l();
                if (playerItem.func_190926_b()) {
                    stacks.setStackInSlot(i, graveItem);
                }
                else if (shouldForce) {
                    stacks.setStackInSlot(i, graveItem);
                    GraveInventoryHelper.dropItem(player, playerItem);
                }
                else {
                    GraveInventoryHelper.dropItem(player, graveItem);
                }
            }
        }
    }
    
    public boolean pregrabLogic(final EntityPlayer player) {
        return true;
    }
}
