// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.inventory;

import net.minecraftforge.fml.common.FMLCommonHandler;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.inventory.SlotCrafting;

public class SlotCraftingCustom extends SlotCrafting
{
    private final InventoryCrafting craftMatrix;
    private final IContainerCraftingCustom callback;
    
    public SlotCraftingCustom(final IContainerCraftingCustom callback, final EntityPlayer player, final InventoryCrafting craftingInventory, final IInventory craftResult, final int slotIndex, final int xPosition, final int yPosition) {
        super(player, craftingInventory, craftResult, slotIndex, xPosition, yPosition);
        this.craftMatrix = craftingInventory;
        this.callback = callback;
    }
    
    @Nonnull
    public ItemStack func_190901_a(final EntityPlayer playerIn, @Nonnull final ItemStack stack) {
        FMLCommonHandler.instance().firePlayerCraftingEvent(playerIn, stack, (IInventory)this.craftMatrix);
        this.func_75208_c(stack);
        this.callback.onCrafting(playerIn, stack, (IInventory)this.craftMatrix);
        return stack;
    }
}
