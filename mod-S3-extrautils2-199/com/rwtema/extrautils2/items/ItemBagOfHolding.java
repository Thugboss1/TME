// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.IItemHandlerModifiable;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.wrapper.EmptyHandler;
import com.rwtema.extrautils2.utils.helpers.CollectionHelper;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import com.rwtema.extrautils2.utils.datastructures.AltStackStorage;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import com.rwtema.extrautils2.itemhandler.SingleStackHandlerBase;
import com.rwtema.extrautils2.itemhandler.IItemHandlerCompat;
import javax.annotation.Nullable;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import com.rwtema.extrautils2.backend.XUItemFlatMetadata;

public class ItemBagOfHolding extends XUItemFlatMetadata implements IDynamicHandler
{
    public ItemBagOfHolding() {
        super(new String[] { "bag_of_holding" });
        this.func_77625_d(1);
    }
    
    @Nonnull
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new BagHoldingItemHandler(stack);
    }
    
    @Nonnull
    @Override
    public ActionResult<ItemStack> onItemRightClickBase(@Nonnull final ItemStack itemStackIn, final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        if (!worldIn.field_72995_K) {
            this.openItemGui(playerIn);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
    }
    
    @Override
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        if (player == null) {
            return null;
        }
        final InventoryPlayer inventory = player.field_71071_by;
        final int slot = inventory.field_70461_c;
        final ItemStack heldItem = player.func_184614_ca();
        if (!StackHelper.isNull(heldItem) && heldItem.func_77973_b() == this) {
            final IItemHandler handler = (IItemHandler)heldItem.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
            return (handler != null && handler.getClass() == BagHoldingItemHandler.class) ? new ContainerBagHolding(player, slot, (BagHoldingItemHandler)handler, player.field_70170_p.field_72995_K ? Side.CLIENT : Side.SERVER) : null;
        }
        return null;
    }
    
    @Nullable
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        final NBTTagCompound compound = stack.func_77978_p();
        if (compound == null) {
            return super.getNBTShareTag(stack);
        }
        final NBTTagCompound copy = new NBTTagCompound();
        copy.func_82580_o("Items");
        return copy;
    }
    
    public class BagHoldingItemHandler implements ICapabilityProvider, IItemHandlerCompat
    {
        final ItemStack bagStack;
        
        public BagHoldingItemHandler(final ItemStack bagStack) {
            this.bagStack = bagStack;
        }
        
        public int getSlots() {
            return 54;
        }
        
        public IItemHandler getSlotHandler(final int slot) {
            return (IItemHandler)((slot >= 0 && slot < 54) ? new SingleStackHandlerBase() {
                @ItemStackNonNull
                @Override
                public ItemStack getStack() {
                    final NBTTagCompound itemsTag = NBTHelper.getOrInitTagCompound(NBTHelper.getOrInitTagCompound(BagHoldingItemHandler.this.bagStack), "Items");
                    final String key = this.getSlotKey();
                    if (itemsTag.func_150297_b(key, 7)) {
                        ItemStack itemStack = AltStackStorage.loadData(itemsTag.func_74770_j(key));
                        if (StackHelper.isNull(itemStack)) {
                            itemsTag.func_82580_o(key);
                            itemStack = StackHelper.empty();
                        }
                        return itemStack;
                    }
                    if (itemsTag.func_150297_b(key, 10)) {
                        final ItemStack itemStack = StackHelper.loadFromNBT(itemsTag.func_74775_l(key));
                        if (StackHelper.isNull(itemStack)) {
                            itemsTag.func_82580_o(key);
                        }
                        else {
                            itemsTag.func_74773_a(key, AltStackStorage.storeData(itemStack));
                        }
                        return itemStack;
                    }
                    return StackHelper.empty();
                }
                
                @Nonnull
                public String getSlotKey() {
                    return CollectionHelper.STRING_DIGITS[slot];
                }
                
                @Override
                protected int getStackLimit(@Nonnull final ItemStack stack) {
                    return (stack.func_77973_b() == ItemBagOfHolding.this) ? 0 : (stack.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null) ? 0 : super.getStackLimit(stack));
                }
                
                @Override
                public void setStack(@ItemStackNonNull final ItemStack stack) {
                    final NBTTagCompound itemsTag = NBTHelper.getOrInitTagCompound(NBTHelper.getOrInitTagCompound(BagHoldingItemHandler.this.bagStack), "Items");
                    final String key = this.getSlotKey();
                    if (StackHelper.isNull(stack)) {
                        itemsTag.func_82580_o(key);
                    }
                    else {
                        itemsTag.func_74773_a(key, AltStackStorage.storeData(stack));
                    }
                }
            } : EmptyHandler.INSTANCE);
        }
        
        @ItemStackNonNull
        public ItemStack getStackInSlot(final int slot) {
            return this.getSlotHandler(slot).getStackInSlot(slot);
        }
        
        @ItemStackNonNull
        public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
            return this.getSlotHandler(slot).insertItem(slot, stack, simulate);
        }
        
        @ItemStackNonNull
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            return this.getSlotHandler(slot).extractItem(slot, amount, simulate);
        }
        
        public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
            return facing == null && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
        }
        
        public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
            return (T)(this.hasCapability(capability, facing) ? this : null);
        }
    }
    
    public class ContainerBagHolding extends DynamicContainer
    {
        public final InventoryPlayer inventory;
        public final EntityPlayer player;
        public final int slot;
        
        public ContainerBagHolding(final EntityPlayer player, final int slot, final BagHoldingItemHandler handler, final Side side) {
            this.player = player;
            this.inventory = player.field_71071_by;
            this.slot = slot;
            this.addTitle(Lang.getItemName(ItemBagOfHolding.this), false);
            final IItemHandler clientHandler = (IItemHandler)((side == Side.CLIENT) ? new ItemStackHandler(handler.getSlots()) : null);
            for (int i = 0; i < handler.getSlots(); ++i) {
                final int f_i = i;
                final int slotX = i % 9;
                final int slotY = i / 9;
                if (side == Side.CLIENT) {
                    this.addWidget(new WidgetSlotItemHandler(clientHandler, i, 5 + slotX * 18, 15 + slotY * 18));
                }
                else {
                    this.addWidget(new WidgetSlotItemHandler(handler, f_i, 5 + slotX * 18, 15 + slotY * 18) {
                        ItemStack lastReturned;
                        
                        public boolean func_75214_a(final ItemStack stack) {
                            if (StackHelper.isNull(stack)) {
                                return false;
                            }
                            final ItemStack remainder = ContainerBagHolding.this.getHandler().insertItem(f_i, stack, true);
                            return StackHelper.isNull(remainder) || StackHelper.getStacksize(remainder) < StackHelper.getStacksize(stack);
                        }
                        
                        public ItemStack func_75211_c() {
                            return this.lastReturned = ContainerBagHolding.this.getHandler().getStackInSlot(f_i);
                        }
                        
                        public void func_75215_d(final ItemStack stack) {
                            final IItemHandler handler1 = ContainerBagHolding.this.getHandler();
                            if (handler1 instanceof BagHoldingItemHandler) {
                                ((IItemHandlerModifiable)((BagHoldingItemHandler)handler1).getSlotHandler(f_i)).setStackInSlot(f_i, stack);
                                this.lastReturned = stack;
                                this.func_75218_e();
                            }
                        }
                        
                        @Override
                        public void func_75218_e() {
                            final ItemStack lastReturned = this.lastReturned;
                            final ItemStack stack = ContainerBagHolding.this.getHandler().getStackInSlot(f_i);
                            if (StackHelper.isNonNull(lastReturned) && StackHelper.isNonNull(stack) && StackHelper.getStacksize(lastReturned) != StackHelper.getStacksize(stack) && ItemHandlerHelper.canItemStacksStack(stack, lastReturned)) {
                                this.func_75215_d(lastReturned);
                            }
                            else {
                                super.func_75218_e();
                            }
                        }
                        
                        @Override
                        public void func_75220_a(final ItemStack p_75220_1_, final ItemStack p_75220_2_) {
                            super.func_75220_a(p_75220_1_, p_75220_2_);
                        }
                        
                        public int func_178170_b(final ItemStack stack) {
                            final ItemStack maxAdd = stack.func_77946_l();
                            StackHelper.setStackSize(maxAdd, maxAdd.func_77976_d());
                            final IItemHandler itemHandler = ContainerBagHolding.this.getHandler();
                            final ItemStack currentStack = itemHandler.getStackInSlot(f_i);
                            final ItemStack remainder = itemHandler.insertItem(f_i, maxAdd, true);
                            final int current = StackHelper.isNull(currentStack) ? 0 : StackHelper.getStacksize(currentStack);
                            final int added = StackHelper.getStacksize(maxAdd) - (StackHelper.isNonNull(remainder) ? StackHelper.getStacksize(remainder) : 0);
                            return current + added;
                        }
                        
                        public boolean func_82869_a(final EntityPlayer playerIn) {
                            return StackHelper.isNonNull(ContainerBagHolding.this.getHandler().extractItem(f_i, 1, true));
                        }
                        
                        public ItemStack func_75209_a(final int amount) {
                            final ItemStack itemStack = ContainerBagHolding.this.getHandler().extractItem(f_i, amount, false);
                            this.func_75211_c();
                            return itemStack;
                        }
                    });
                }
            }
            this.cropAndAddPlayerSlots(this.inventory);
            this.validate();
        }
        
        public IItemHandler getHandler() {
            final ItemStack heldItem = this.player.func_184614_ca();
            if (!StackHelper.isNull(heldItem) && heldItem.func_77973_b() == ItemBagOfHolding.this) {
                final IItemHandler capability = (IItemHandler)heldItem.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                return (capability instanceof BagHoldingItemHandler) ? capability : EmptyHandler.INSTANCE;
            }
            return EmptyHandler.INSTANCE;
        }
        
        public boolean func_75145_c(@Nonnull final EntityPlayer playerIn) {
            return playerIn == this.player && this.inventory.field_70461_c == this.slot && this.getHandler() != EmptyHandler.INSTANCE;
        }
    }
}
