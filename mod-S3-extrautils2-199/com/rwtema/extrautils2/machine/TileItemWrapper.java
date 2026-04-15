// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.machine;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.client.renderer.GlStateManager;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import net.minecraft.client.renderer.texture.TextureManager;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import com.google.common.collect.ImmutableList;
import java.util.List;
import com.rwtema.extrautils2.gui.backend.IWidgetServerNetwork;
import com.rwtema.extrautils2.gui.backend.WidgetBase;
import com.rwtema.extrautils2.itemhandler.IItemHandlerCompat;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.wrapper.EmptyHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.templates.EmptyFluidHandler;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.compatibility.IItemFluidHandlerCompat;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.itemhandler.IItemHandlerModifiableCompat;
import net.minecraftforge.fluids.capability.IFluidHandler;
import com.rwtema.extrautils2.itemhandler.SingleStackHandler;
import net.minecraftforge.energy.IEnergyStorage;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import com.rwtema.extrautils2.tile.XUTile;

public class TileItemWrapper extends XUTile implements IDynamicHandler
{
    public static final IEnergyStorage EMPTY_STORAGE;
    public SingleStackHandler stackSlot;
    public IEnergyStorage energyHandler;
    public IFluidHandler fluidHandler;
    public IItemHandlerModifiableCompat itemHandler;
    
    public TileItemWrapper() {
        this.stackSlot = this.registerNBT("stack", new SingleStackHandler());
        this.energyHandler = (IEnergyStorage)new IEnergyStorage() {
            public int receiveEnergy(final int maxReceive, final boolean simulate) {
                return this.getStorage().receiveEnergy(maxReceive, simulate);
            }
            
            public int extractEnergy(final int maxExtract, final boolean simulate) {
                return this.getStorage().extractEnergy(maxExtract, simulate);
            }
            
            public int getEnergyStored() {
                return this.getStorage().getEnergyStored();
            }
            
            public int getMaxEnergyStored() {
                return this.getStorage().getMaxEnergyStored();
            }
            
            public boolean canExtract() {
                return this.getStorage().canExtract();
            }
            
            public boolean canReceive() {
                return this.getStorage().canReceive();
            }
            
            @Nonnull
            public IEnergyStorage getStorage() {
                final ItemStack stack = TileItemWrapper.this.stackSlot.getStack();
                if (StackHelper.isEmpty(stack)) {
                    return TileItemWrapper.EMPTY_STORAGE;
                }
                final IEnergyStorage energyStorage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
                if (energyStorage == null) {
                    return TileItemWrapper.EMPTY_STORAGE;
                }
                return energyStorage;
            }
        };
        this.fluidHandler = (IFluidHandler)new IFluidHandler() {
            public IFluidTankProperties[] getTankProperties() {
                return this.getFluidHandler().getTankProperties();
            }
            
            public int fill(final FluidStack resource, final boolean doFill) {
                if (doFill) {
                    final IItemFluidHandlerCompat fluidHandler = this.getFluidHandler();
                    final int fill = fluidHandler.fill(resource, true);
                    TileItemWrapper.this.stackSlot.setStack(fluidHandler.getModifiedStack());
                    TileItemWrapper.this.func_70296_d();
                    return fill;
                }
                return this.getFluidHandler().fill(resource, false);
            }
            
            @Nullable
            public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                if (doDrain) {
                    final IItemFluidHandlerCompat fluidHandler = this.getFluidHandler();
                    final FluidStack drain = fluidHandler.drain(resource, true);
                    TileItemWrapper.this.stackSlot.setStack(fluidHandler.getModifiedStack());
                    TileItemWrapper.this.func_70296_d();
                    return drain;
                }
                return this.getFluidHandler().drain(resource, false);
            }
            
            @Nullable
            public FluidStack drain(final int maxDrain, final boolean doDrain) {
                if (doDrain) {
                    final IItemFluidHandlerCompat fluidHandler = this.getFluidHandler();
                    final FluidStack drain = fluidHandler.drain(maxDrain, true);
                    TileItemWrapper.this.stackSlot.setStack(fluidHandler.getModifiedStack());
                    TileItemWrapper.this.func_70296_d();
                    return drain;
                }
                return this.getFluidHandler().drain(maxDrain, false);
            }
            
            public IItemFluidHandlerCompat getFluidHandler() {
                final ItemStack stack = TileItemWrapper.this.stackSlot.getStack();
                if (StackHelper.isEmpty(stack)) {
                    return this.wrap(stack, (IFluidHandler)EmptyFluidHandler.INSTANCE);
                }
                final IItemFluidHandlerCompat itemCap = IItemFluidHandlerCompat.getFluidHandler(stack);
                if (itemCap != null) {
                    return itemCap;
                }
                final IFluidHandler fluidHandler = (IFluidHandler)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null);
                if (fluidHandler != null) {
                    return this.wrap(stack, fluidHandler);
                }
                return this.wrap(stack, (IFluidHandler)EmptyFluidHandler.INSTANCE);
            }
            
            private IItemFluidHandlerCompat wrap(final ItemStack stack, final IFluidHandler instance) {
                return new IItemFluidHandlerCompat() {
                    @Nonnull
                    @Override
                    public ItemStack getModifiedStack() {
                        return stack;
                    }
                    
                    public IFluidTankProperties[] getTankProperties() {
                        return instance.getTankProperties();
                    }
                    
                    public int fill(final FluidStack resource, final boolean doFill) {
                        return instance.fill(resource, doFill);
                    }
                    
                    @Nullable
                    public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                        return instance.drain(resource, doDrain);
                    }
                    
                    @Nullable
                    public FluidStack drain(final int maxDrain, final boolean doDrain) {
                        return instance.drain(maxDrain, doDrain);
                    }
                };
            }
        };
        this.itemHandler = new IItemHandlerModifiableCompat() {
            @Override
            public void setStackInSlot(final int slot, @ItemStackNonNull final ItemStack stack) {
                if (slot == 0) {
                    TileItemWrapper.this.stackSlot.setStackInSlot(0, stack);
                }
                else {
                    final IItemHandler handler = this.getHandler();
                    if (handler instanceof IItemHandlerModifiable) {
                        ((IItemHandlerModifiable)handler).setStackInSlot(slot - 1, stack);
                    }
                }
            }
            
            public int getSlots() {
                return this.getHandler().getSlots() + 1;
            }
            
            @Nonnull
            public ItemStack getStackInSlot(final int slot) {
                if (slot == 0) {
                    return TileItemWrapper.this.stackSlot.getStack();
                }
                return this.getHandler().getStackInSlot(slot - 1);
            }
            
            @Nonnull
            public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
                TileItemWrapper.this.func_70296_d();
                if (slot == 0) {
                    return TileItemWrapper.this.stackSlot.insertItem(0, stack, simulate);
                }
                return this.getHandler().insertItem(slot - 1, stack, simulate);
            }
            
            @Nonnull
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                TileItemWrapper.this.func_70296_d();
                if (slot == 0) {
                    return TileItemWrapper.this.stackSlot.extractItem(0, amount, simulate);
                }
                return this.getHandler().extractItem(slot - 1, amount, simulate);
            }
            
            @Nonnull
            public IItemHandler getHandler() {
                final ItemStack stack = TileItemWrapper.this.stackSlot.getStack();
                if (StackHelper.isEmpty(stack)) {
                    return EmptyHandler.INSTANCE;
                }
                final IItemHandler capability = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                if (capability == null) {
                    return EmptyHandler.INSTANCE;
                }
                return capability;
            }
        };
    }
    
    @Nullable
    @Override
    public IFluidHandler getFluidHandler(final EnumFacing facing) {
        return this.fluidHandler;
    }
    
    @Override
    protected Iterable<ItemStack> getDropHandler() {
        return InventoryHelper.getItemHandlerIterator((IItemHandler)this.stackSlot);
    }
    
    @Nullable
    @Override
    public IEnergyStorage getEnergyHandler(final EnumFacing facing) {
        return this.energyHandler;
    }
    
    @Override
    public IItemHandler getItemHandler(final EnumFacing facing) {
        return (IItemHandler)this.itemHandler;
    }
    
    @Override
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new ContainerWrapper(this, player);
    }
    
    static {
        EMPTY_STORAGE = (IEnergyStorage)new IEnergyStorage() {
            public int receiveEnergy(final int maxReceive, final boolean simulate) {
                return 0;
            }
            
            public int extractEnergy(final int maxExtract, final boolean simulate) {
                return 0;
            }
            
            public int getEnergyStored() {
                return 0;
            }
            
            public int getMaxEnergyStored() {
                return 0;
            }
            
            public boolean canExtract() {
                return false;
            }
            
            public boolean canReceive() {
                return false;
            }
        };
    }
    
    public static class ContainerWrapper extends DynamicContainerTile
    {
        public ContainerWrapper(final TileItemWrapper tile, final EntityPlayer player) {
            super(tile);
            final int y = 18;
            final int y_dist = 12;
            this.addWidget(new WidgetSlotItemHandler((IItemHandler)tile.stackSlot, 0, 76, 18));
            final int x = 98;
            this.addTitle(tile);
            this.addWidget(new WidgetProgresSHorizScrollColored(Lang.translate("Contained Inventory"), 98, 18, 16766976) {
                @Override
                public int[] getData() {
                    final ItemStack stack = tile.stackSlot.getStack();
                    if (StackHelper.isEmpty(stack)) {
                        return null;
                    }
                    final IItemHandler capability = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                    if (capability == null) {
                        return null;
                    }
                    final IItemHandlerCompat itemHandler = CompatHelper.wrapItemHandlerCompat(capability);
                    if (itemHandler == null) {
                        return null;
                    }
                    int num = 0;
                    int max = 0;
                    for (int i = 0; i < itemHandler.getSlots(); ++i) {
                        final ItemStack stackInSlot = itemHandler.getStackInSlot(i);
                        if (StackHelper.isEmpty(stackInSlot)) {
                            max += itemHandler.getSlotLimit(i);
                        }
                        else {
                            max += itemHandler.getSlotLimit(i);
                            num += StackHelper.getStacksize(stackInSlot) * itemHandler.getSlotLimit(i) / stackInSlot.func_77976_d();
                        }
                    }
                    return new int[] { num, max };
                }
            });
            this.addWidget(new WidgetProgresSHorizScrollColored(Lang.translate("Contained Fluids"), 98, 30, 4718847) {
                @Override
                public int[] getData() {
                    final ItemStack stack = tile.stackSlot.getStack();
                    if (StackHelper.isNull(stack)) {
                        return null;
                    }
                    final IItemFluidHandlerCompat fluidHandler = IItemFluidHandlerCompat.getFluidHandler(stack);
                    if (fluidHandler == null) {
                        return null;
                    }
                    int num = 0;
                    int max = 0;
                    for (final IFluidTankProperties iFluidTankProperties : fluidHandler.getTankProperties()) {
                        final FluidStack contents = iFluidTankProperties.getContents();
                        if (contents != null) {
                            num += contents.amount;
                        }
                        max += iFluidTankProperties.getCapacity();
                    }
                    return new int[] { num, max };
                }
            });
            this.addWidget(new WidgetProgresSHorizScrollColored(Lang.translate("Contained Energy"), 98, 42, 16725793) {
                @Override
                public int[] getData() {
                    final ItemStack stack = tile.stackSlot.getStack();
                    if (StackHelper.isEmpty(stack)) {
                        return null;
                    }
                    final IEnergyStorage energyStorage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
                    if (energyStorage == null) {
                        return null;
                    }
                    return new int[] { energyStorage.getEnergyStored(), energyStorage.getMaxEnergyStored() };
                }
            });
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
    }
    
    public abstract static class WidgetProgresSHorizScrollColored extends WidgetBase implements IWidgetServerNetwork
    {
        final String text;
        final int color;
        int max;
        int val;
        
        public WidgetProgresSHorizScrollColored(final String text, final int x, final int y, final int color) {
            super(x, y, 52, 11);
            this.max = 0;
            this.val = 0;
            this.text = text;
            this.color = color;
        }
        
        @Override
        public List<String> getToolTip() {
            if (this.max == 0) {
                return (List<String>)ImmutableList.of((Object)this.text);
            }
            return (List<String>)ImmutableList.of((Object)(this.text + ": " + StringHelper.format(this.val) + " / " + StringHelper.format(this.max)));
        }
        
        public abstract int[] getData();
        
        @Override
        public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
            gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY(), 0, 150, 52, 11);
            if (this.max > 0) {
                GlStateManager.func_179131_c(ColorHelper.getRF(this.color), ColorHelper.getGF(this.color), ColorHelper.getBF(this.color), 1.0f);
                gui.func_73729_b(guiLeft + this.getX() + 1, guiTop + this.getY() + 1, 0, 161, 50, 9);
                final int displayValue = Math.round(this.val * 50.0f / this.max);
                gui.func_73729_b(guiLeft + this.getX() + 1, guiTop + this.getY() + 1, 0, 170, displayValue, 9);
            }
            else {
                GlStateManager.func_179131_c(ColorHelper.getRF(this.color) / 2.0f, ColorHelper.getGF(this.color) / 2.0f, ColorHelper.getBF(this.color) / 2.0f, 1.0f);
                gui.func_73729_b(guiLeft + this.getX() + 1, guiTop + this.getY() + 1, 0, 161, 50, 9);
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        
        @Override
        public void addToDescription(final XUPacketBuffer packet) {
            final int[] data = this.getData();
            if (data == null) {
                packet.writeVarInt(0);
                packet.writeVarInt(0);
            }
            else {
                packet.writeVarInt(data[0]);
                packet.writeVarInt(data[1]);
            }
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void handleDescriptionPacket(final XUPacketBuffer packet) {
            this.val = packet.readVarInt();
            this.max = packet.readVarInt();
        }
    }
}
