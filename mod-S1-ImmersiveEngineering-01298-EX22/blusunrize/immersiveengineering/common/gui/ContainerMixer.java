// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import java.util.Iterator;
import blusunrize.immersiveengineering.api.crafting.MixerRecipe;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMultiblockMetal;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMixer;

public class ContainerMixer extends ContainerIEBase<TileEntityMixer> implements IESlot.ICallbackContainer
{
    public ContainerMixer(final InventoryPlayer inventoryPlayer, final TileEntityMixer tile) {
        super(inventoryPlayer, tile);
        final IItemHandler inv = tile.getCapability((net.minecraftforge.common.capabilities.Capability<IItemHandler>)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null);
        for (int i = 0; i < 8; ++i) {
            this.func_75146_a((Slot)new IESlot.ContainerCallback(this, inv, i, 7 + i % 2 * 21, 7 + i / 2 * 18));
        }
        this.slotCount = 8;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 86 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 144));
        }
    }
    
    @Override
    public boolean canInsert(final ItemStack stack, final int slotNumer, final Slot slotObject) {
        for (final TileEntityMultiblockMetal.MultiblockProcess<MixerRecipe> process : ((TileEntityMixer)this.tile).processQueue) {
            if (process instanceof TileEntityMultiblockMetal.MultiblockProcessInMachine) {
                for (final int s : ((TileEntityMultiblockMetal.MultiblockProcessInMachine)process).getInputSlots()) {
                    if (s == slotNumer) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    public boolean canTake(final ItemStack stack, final int slotNumer, final Slot slotObject) {
        for (final TileEntityMultiblockMetal.MultiblockProcess<MixerRecipe> process : ((TileEntityMixer)this.tile).processQueue) {
            if (process instanceof TileEntityMultiblockMetal.MultiblockProcessInMachine) {
                for (final int s : ((TileEntityMultiblockMetal.MultiblockProcessInMachine)process).getInputSlots()) {
                    if (s == slotNumer) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
