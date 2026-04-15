// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.rwtema.extrautils2.gui.backend.WidgetTextData;
import com.rwtema.extrautils2.gui.backend.WidgetFluidIndicator;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import com.rwtema.extrautils2.utils.CapGetter;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import com.rwtema.extrautils2.utils.helpers.BlockStates;
import net.minecraftforge.fluids.FluidRegistry;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.ArrayList;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import com.google.common.collect.Lists;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.fluids.FluidTankSerial;
import com.rwtema.extrautils2.itemhandler.SingleStackHandlerFilter;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;

public class TransferNodeFluid extends TransferNodeBase<IFluidHandler> implements IDynamicHandler
{
    SingleStackHandlerFilter.FluidFilter filter;
    protected FluidTankSerial tank;
    
    public TransferNodeFluid() {
        this.filter = this.registerNBT("Filter", new SingleStackHandlerFilter.FluidFilter() {
            @Override
            protected void onContentsChanged() {
                TransferNodeFluid.this.holder.func_70296_d();
            }
        });
        this.tank = this.registerNBT("Buffer", new FluidTankSerial(1000) {
            @Override
            protected void onChange() {
                TransferNodeFluid.this.holder.func_70296_d();
            }
            
            @Override
            public int fill(final FluidStack resource, final boolean doFill) {
                if (resource == null || !TransferNodeFluid.this.filter.matches(resource)) {
                    return 0;
                }
                return super.fill(resource, doFill);
            }
        });
    }
    
    @Override
    public List<ItemStack> getDrops() {
        final ArrayList<ItemStack> drops = Lists.newArrayList();
        drops.add(this.getBaseDrop());
        for (final ItemStack itemStack : InventoryHelper.getItemHandlerIterator((IItemHandler)this.upgradeHandler)) {
            if (StackHelper.isNonNull(itemStack)) {
                drops.add(itemStack);
            }
        }
        if (StackHelper.isNonNull(this.filter.getStack())) {
            drops.add(this.filter.getStack());
        }
        return drops;
    }
    
    @Override
    protected boolean shouldAdvance() {
        return !this.tank.isEmpty();
    }
    
    public int getDrainAmount() {
        return (this.getUpgradeLevel(Upgrade.STACK_SIZE) > 0) ? 12800 : 200;
    }
    
    @Override
    protected void processBuffer(@Nullable final IFluidHandler attached) {
        if (attached != null) {
            final FluidStack drain = attached.drain(this.getDrainAmount(), false);
            if (drain != null) {
                final int fill = this.tank.fill(drain, false);
                if (fill > 0) {
                    this.tank.fill(attached.drain(fill, true), true);
                }
            }
        }
        else {
            final int upgradeLevel = this.getUpgradeLevel(Upgrade.MINING);
            if (upgradeLevel > 0) {
                final FluidStack fluid = this.tank.getFluid();
                if (fluid != null && (fluid.getFluid() != FluidRegistry.WATER || fluid.amount == this.tank.getCapacity())) {
                    return;
                }
                final World world = this.holder.func_145831_w();
                final BlockPos offset = this.holder.func_174877_v().func_177972_a(this.side);
                final IBlockState state = world.func_180495_p(offset);
                if (state == BlockStates.WATER_LEVEL_0) {
                    byte numWater = 0;
                    final EnumSet<EnumFacing> enumFacings = FacingHelper.horizontalOrthogonal.get(this.side);
                    for (final EnumFacing facing : enumFacings) {
                        final IBlockState blockState = world.func_180495_p(offset.func_177972_a(facing));
                        if (blockState == BlockStates.WATER_LEVEL_0) {
                            ++numWater;
                            if (numWater == 2) {
                                break;
                            }
                            continue;
                        }
                    }
                    if (numWater >= 2 && ForgeEventFactory.canCreateFluidSource(world, offset, state, true)) {
                        this.tank.fill(new FluidStack(FluidRegistry.WATER, 200), true);
                    }
                }
            }
        }
    }
    
    @Override
    protected boolean processPosition(final BlockPos pingPos, final IFluidHandler attached, final IPipe pipe) {
        if (pipe == null) {
            return true;
        }
        int maxTransfer = this.tank.getFluidAmount();
        if (maxTransfer >= 0) {
            for (final EnumFacing facing : FacingHelper.getRandomFaceOrder()) {
                final IFluidHandler capability = pipe.getCapability((IBlockAccess)this.holder.func_145831_w(), pingPos, facing, CapGetter.FluidHandler);
                if (capability == null) {
                    continue;
                }
                int fill = capability.fill(this.tank.getFluid(), false);
                if (fill <= 0) {
                    continue;
                }
                fill = Math.min(fill, maxTransfer);
                maxTransfer -= capability.fill(this.tank.drain(fill, true), true);
                if (maxTransfer == 0) {
                    break;
                }
            }
        }
        if (this.tank.isEmpty()) {
            this.ping.resetPosition();
            return false;
        }
        return true;
    }
    
    @Override
    public IFluidHandler getHandler(final TileEntity tile) {
        return CapGetter.FluidHandler.getInterface((ICapabilityProvider)tile, this.side.func_176734_d());
    }
    
    @Override
    public GrocketType getType() {
        return GrocketType.TRANSFER_NODE_FLUIDS;
    }
    
    @Override
    public boolean onActivated(final EntityPlayer playerIn, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!this.holder.func_145831_w().field_72995_K) {
            this.holder.openGui(playerIn, this);
        }
        return true;
    }
    
    @Override
    public <T> T getInterface(final TileEntity tileEntity, final CapGetter<T> capability) {
        if (capability == CapGetter.FluidHandler) {
            final IFluidHandler handler = CapGetter.FluidHandler.getInterface((ICapabilityProvider)tileEntity, this.side.func_176734_d());
            if (handler != null) {
                return (T)new IFluidHandler() {
                    public IFluidTankProperties[] getTankProperties() {
                        return handler.getTankProperties();
                    }
                    
                    public int fill(final FluidStack resource, final boolean doFill) {
                        return 0;
                    }
                    
                    @Nullable
                    public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                        if (resource == null || !TransferNodeFluid.this.filter.matches(resource)) {
                            return null;
                        }
                        return handler.drain(resource, doDrain);
                    }
                    
                    @Nullable
                    public FluidStack drain(final int maxDrain, final boolean doDrain) {
                        final FluidStack drain = handler.drain(maxDrain, false);
                        if (drain == null || !TransferNodeFluid.this.filter.matches(drain)) {
                            return null;
                        }
                        return doDrain ? handler.drain(maxDrain, true) : drain;
                    }
                };
            }
        }
        return super.getInterface(tileEntity, capability);
    }
    
    @Override
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new TransferNodeFluidContainer(player);
    }
    
    @ItemStackNonNull
    public ItemStack getItem() {
        return StackHelper.empty();
    }
    
    public FluidStack getFluid() {
        return this.tank.getFluid();
    }
    
    public IBuffer.Type getBufferType() {
        return IBuffer.Type.FLUID;
    }
    
    public static class Retrieve extends TransferNodeFluid
    {
        @Override
        protected boolean shouldAdvance() {
            return !this.tank.isFull();
        }
        
        @Override
        protected void processBuffer(@Nullable final IFluidHandler attached) {
            if (attached != null) {
                final FluidStack drain = this.tank.getFluid();
                if (drain != null) {
                    final int fill = attached.fill(drain, false);
                    if (fill > 0) {
                        attached.fill(this.tank.drain(fill, true), true);
                    }
                }
            }
        }
        
        @Override
        protected boolean processPosition(final BlockPos pingPos, final IFluidHandler attached, final IPipe pipe) {
            if (pipe == null || this.tank.isFull()) {
                return true;
            }
            int maxTransfer = this.getDrainAmount();
            for (final EnumFacing facing : FacingHelper.getRandomFaceOrder()) {
                final IFluidHandler capability = pipe.getCapability((IBlockAccess)this.holder.func_145831_w(), pingPos, facing, CapGetter.FluidHandler);
                if (capability == null) {
                    continue;
                }
                int fill = this.tank.fill(capability.drain(maxTransfer, false), false);
                if (fill <= 0) {
                    continue;
                }
                fill = Math.min(fill, maxTransfer);
                maxTransfer -= this.tank.fill(capability.drain(fill, true), true);
                if (maxTransfer == 0) {
                    break;
                }
            }
            return true;
        }
        
        @Override
        public GrocketType getType() {
            return GrocketType.TRANSFER_NODE_FLUIDS_RETRIEVE;
        }
    }
    
    public class TransferNodeFluidContainer extends DynamicContainerTile
    {
        public TransferNodeFluidContainer(final EntityPlayer player) {
            super(TransferNodeFluid.this.holder, 9, 64);
            this.addTitle("Transfer Node");
            for (int numUpgradeSlots = TransferNodeFluid.this.upgradeHandler.getSlots(), i = 0; i < numUpgradeSlots; ++i) {
                this.addWidget(new WidgetSlotItemHandler((IItemHandler)TransferNodeFluid.this.upgradeHandler, i, 85 + i * 18 - 9 * numUpgradeSlots, 80));
            }
            this.addWidget(TransferNodeFluid.this.filter.newSlot(4, 80));
            this.addWidget(new WidgetFluidIndicator(76, 31) {
                @Override
                public FluidStack getFluid() {
                    return TransferNodeFluid.this.tank.getFluid();
                }
                
                @Override
                public float getFillPercent() {
                    return 1.0f;
                }
            });
            this.addWidget(new WidgetTextData(4, 54, 154) {
                @Override
                public void addToDescription(final XUPacketBuffer packet) {
                    packet.writeFluidStack(TransferNodeFluid.this.tank.getFluid());
                    packet.writeInt(TransferNodeFluid.this.tank.getFluidAmount());
                    packet.writeInt(TransferNodeFluid.this.tank.getCapacity());
                }
                
                @Override
                protected String constructText(final XUPacketBuffer packet) {
                    final FluidStack stack = packet.readFluidStack();
                    final int i = packet.readInt();
                    final int n = packet.readInt();
                    if (stack == null) {
                        return null;
                    }
                    return String.format("%s: %s/%s mB", stack.getLocalizedName(), i, n);
                }
            }.setAlign(0));
            this.addWidget(new WidgetPingPosition(4, 68));
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
    }
}
