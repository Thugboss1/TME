// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketSetSlot;
import net.minecraft.entity.player.EntityPlayerMP;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.common.util.IELogger;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.util.inventory.IEItemStackHandler;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public abstract class ItemInternalStorage extends ItemIEBase
{
    public ItemInternalStorage(final String name, final int stackSize, final String... subNames) {
        super(name, stackSize, subNames);
    }
    
    public abstract int getSlotCount(final ItemStack p0);
    
    @Nullable
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        if (!stack.func_190926_b()) {
            return (ICapabilityProvider)new IEItemStackHandler(stack);
        }
        return null;
    }
    
    public void setContainedItems(final ItemStack stack, final NonNullList<ItemStack> inventory) {
        final IItemHandler handler = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        if (handler instanceof IItemHandlerModifiable) {
            if (inventory.size() != handler.getSlots()) {
                throw new IllegalArgumentException("Parameter inventory has " + inventory.size() + " slots, capability inventory has " + handler.getSlots());
            }
            for (int i = 0; i < handler.getSlots(); ++i) {
                ((IItemHandlerModifiable)handler).setStackInSlot(i, (ItemStack)inventory.get(i));
            }
        }
        else {
            IELogger.warn((Object)("No valid inventory handler found for " + stack));
        }
    }
    
    public NonNullList<ItemStack> getContainedItems(final ItemStack stack) {
        final IItemHandler handler = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        if (handler instanceof IEItemStackHandler) {
            return ((IEItemStackHandler)handler).getContainedItems();
        }
        if (handler != null) {
            IELogger.warn((Object)("Inefficiently getting contained items. Why does " + stack + " have a non-IE IItemHandler?"));
            final NonNullList<ItemStack> inv = (NonNullList<ItemStack>)NonNullList.func_191197_a(handler.getSlots(), (Object)ItemStack.field_190927_a);
            for (int i = 0; i < handler.getSlots(); ++i) {
                inv.set(i, (Object)handler.getStackInSlot(i));
            }
            return inv;
        }
        IELogger.info((Object)("No valid inventory handler found for " + stack));
        return (NonNullList<ItemStack>)NonNullList.func_191196_a();
    }
    
    public void func_77663_a(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        super.func_77663_a(stack, worldIn, entityIn, itemSlot, isSelected);
        if (ItemNBTHelper.hasKey(stack, "Inv")) {
            final NBTTagList list = ItemNBTHelper.getTag(stack).func_150295_c("Inv", 10);
            this.setContainedItems(stack, Utils.readInventory(list, this.getSlotCount(stack)));
            ItemNBTHelper.remove(stack, "Inv");
            if (entityIn instanceof EntityPlayerMP && !worldIn.field_72995_K) {
                ((EntityPlayerMP)entityIn).field_71135_a.func_147359_a((Packet)new SPacketSetSlot(-2, itemSlot, stack));
            }
        }
    }
}
