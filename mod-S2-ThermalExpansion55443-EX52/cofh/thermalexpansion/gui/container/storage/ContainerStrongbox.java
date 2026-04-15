// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.storage;

import net.minecraftforge.fml.common.Optional;
import invtweaks.api.container.ContainerSectionCallback;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.List;
import invtweaks.api.container.ContainerSection;
import java.util.Map;
import cofh.api.item.IInventoryContainerItem;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotValidated;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.storage.TileStrongbox;
import invtweaks.api.container.ChestContainer;
import cofh.core.gui.slot.ISlotValidator;
import cofh.core.gui.container.ContainerTileAugmentable;

@ChestContainer
public class ContainerStrongbox extends ContainerTileAugmentable implements ISlotValidator
{
    int storageIndex;
    int rowSize;
    TileStrongbox myTile;
    
    public ContainerStrongbox(final InventoryPlayer inventory, final TileEntity tile) {
        super(tile);
        (this.myTile = (TileStrongbox)tile).func_174889_b(inventory.field_70458_d);
        this.storageIndex = this.myTile.getStorageIndex();
        this.rowSize = MathHelper.clamp(this.storageIndex, 9, 14);
        final int rows = MathHelper.clamp(this.storageIndex, 2, 9);
        final int slots = this.rowSize * rows;
        final int yOffset = 17;
        this.bindPlayerInventory(inventory);
        if (this.storageIndex == 0) {
            this.func_75146_a((Slot)new SlotValidated((ISlotValidator)this, (IInventory)this.myTile, 0, 80, 26));
            this.rowSize = 1;
        }
        else {
            for (int i = 0; i < slots; ++i) {
                this.func_75146_a((Slot)new SlotValidated((ISlotValidator)this, (IInventory)this.myTile, i, 8 + i % this.rowSize * 18, yOffset + i / this.rowSize * 18));
            }
        }
    }
    
    protected int getPlayerInventoryVerticalOffset() {
        return 30 + 18 * MathHelper.clamp(this.storageIndex, 2, 9);
    }
    
    protected int getPlayerInventoryHorizontalOffset() {
        return 8 + 9 * (this.rowSize - 9);
    }
    
    public void func_75134_a(final EntityPlayer player) {
        super.func_75134_a(player);
        this.myTile.func_174886_c(player);
    }
    
    public TileStrongbox getTile() {
        return this.myTile;
    }
    
    public boolean isItemValid(final ItemStack stack) {
        return !stack.func_190926_b() && (!(stack.func_77973_b() instanceof IInventoryContainerItem) || ((IInventoryContainerItem)stack.func_77973_b()).getSizeInventory(stack) <= 0);
    }
    
    @ContainerSectionCallback
    @Optional.Method(modid = "inventorytweaks")
    public Map<ContainerSection, List<Slot>> getContainerSections() {
        final Map<ContainerSection, List<Slot>> slotRefs = (Map<ContainerSection, List<Slot>>)new Object2ObjectOpenHashMap();
        slotRefs.put(ContainerSection.INVENTORY, this.field_75151_b.subList(0, 36));
        slotRefs.put(ContainerSection.INVENTORY_NOT_HOTBAR, this.field_75151_b.subList(0, 27));
        slotRefs.put(ContainerSection.INVENTORY_HOTBAR, this.field_75151_b.subList(27, 36));
        slotRefs.put(ContainerSection.CHEST, this.field_75151_b.subList(36, this.field_75151_b.size()));
        return slotRefs;
    }
    
    @ChestContainer.RowSizeCallback
    @Optional.Method(modid = "inventorytweaks")
    public int getRowSize() {
        return this.rowSize;
    }
}
