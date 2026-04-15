// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.transfer;

import java.util.ArrayList;
import net.minecraft.inventory.Slot;
import java.util.List;
import mezz.jei.api.recipe.transfer.IRecipeTransferInfo;
import net.minecraft.inventory.Container;

public class BasicRecipeTransferInfo<C extends Container> implements IRecipeTransferInfo<C>
{
    private final Class<C> containerClass;
    private final String recipeCategoryUid;
    private final int recipeSlotStart;
    private final int recipeSlotCount;
    private final int inventorySlotStart;
    private final int inventorySlotCount;
    
    public BasicRecipeTransferInfo(final Class<C> containerClass, final String recipeCategoryUid, final int recipeSlotStart, final int recipeSlotCount, final int inventorySlotStart, final int inventorySlotCount) {
        this.containerClass = containerClass;
        this.recipeCategoryUid = recipeCategoryUid;
        this.recipeSlotStart = recipeSlotStart;
        this.recipeSlotCount = recipeSlotCount;
        this.inventorySlotStart = inventorySlotStart;
        this.inventorySlotCount = inventorySlotCount;
    }
    
    @Override
    public Class<C> getContainerClass() {
        return this.containerClass;
    }
    
    @Override
    public String getRecipeCategoryUid() {
        return this.recipeCategoryUid;
    }
    
    @Override
    public boolean canHandle(final C container) {
        return true;
    }
    
    @Override
    public List<Slot> getRecipeSlots(final C container) {
        final List<Slot> slots = new ArrayList<Slot>();
        for (int i = this.recipeSlotStart; i < this.recipeSlotStart + this.recipeSlotCount; ++i) {
            final Slot slot = container.func_75139_a(i);
            slots.add(slot);
        }
        return slots;
    }
    
    @Override
    public List<Slot> getInventorySlots(final C container) {
        final List<Slot> slots = new ArrayList<Slot>();
        for (int i = this.inventorySlotStart; i < this.inventorySlotStart + this.inventorySlotCount; ++i) {
            final Slot slot = container.func_75139_a(i);
            slots.add(slot);
        }
        return slots;
    }
}
