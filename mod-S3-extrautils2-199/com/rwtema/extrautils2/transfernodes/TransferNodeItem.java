// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import com.rwtema.extrautils2.itemhandler.IItemHandlerCompat;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.utils.CapGetter;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.monster.EntitySnowman;
import net.minecraft.init.Items;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.init.Blocks;
import com.rwtema.extrautils2.utils.helpers.BlockStates;
import java.util.Iterator;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.itemhandler.SingleStackHandler;
import com.rwtema.extrautils2.itemhandler.SingleStackHandlerFilter;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import net.minecraftforge.items.IItemHandler;

public class TransferNodeItem extends TransferNodeBase<IItemHandler> implements IDynamicHandler
{
    protected SingleStackHandlerFilter.ItemFilter filter;
    protected SingleStackHandler stack;
    
    public TransferNodeItem() {
        this.filter = this.registerNBT("Filter", new SingleStackHandlerFilter.ItemFilter() {
            @Override
            protected void onContentsChanged() {
                TransferNodeItem.this.holder.func_70296_d();
            }
        });
        this.stack = this.registerNBT("Buffer", new SingleStackHandler() {
            @Override
            protected int getStackLimit(@Nonnull final ItemStack stack) {
                if (!TransferNodeItem.this.filter.matches(stack)) {
                    return 0;
                }
                return stack.func_77976_d();
            }
            
            @Override
            protected void onContentsChanged() {
                TransferNodeItem.this.holder.func_70296_d();
            }
        });
    }
    
    @Override
    public List<ItemStack> getDrops() {
        final List<ItemStack> drops = new ArrayList<ItemStack>();
        drops.add(this.getBaseDrop());
        if (!this.stack.isEmpty()) {
            drops.add(this.stack.getStack());
        }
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
        return !this.stack.isEmpty();
    }
    
    @Override
    protected void processBuffer(final IItemHandler attached) {
        if (attached == null) {
            final int upgradeLevel = this.getUpgradeLevel(Upgrade.MINING);
            if (upgradeLevel > 0) {
                if (this.stack.isFull()) {
                    return;
                }
                final World world = this.holder.func_145831_w();
                final BlockPos offset = this.holder.func_174877_v().func_177972_a(this.side);
                final IBlockState state = world.func_180495_p(offset);
                if (state == BlockStates.COBBLESTONE) {
                    final ItemStack b = new ItemStack(Blocks.field_150347_e, upgradeLevel);
                    if (!this.stack.isEmpty() && !ItemHandlerHelper.canItemStacksStack(this.stack.getStack(), b)) {
                        return;
                    }
                    boolean lava = false;
                    boolean water = false;
                    final EnumSet<EnumFacing> enumFacings = FacingHelper.horizontalOrthogonal.get(this.side);
                    for (final EnumFacing facing : enumFacings) {
                        final IBlockState blockState = world.func_180495_p(offset.func_177972_a(facing));
                        if (blockState == BlockStates.LAVA_LEVEL_0) {
                            lava = true;
                        }
                        else {
                            if (blockState != BlockStates.WATER_LEVEL_0) {
                                continue;
                            }
                            water = true;
                        }
                    }
                    if (water && lava) {
                        this.stack.insertItem(0, b, false);
                    }
                }
                else if (state == BlockStates.SNOW_LEVEL_0) {
                    final ItemStack b = new ItemStack(Items.field_151126_ay, upgradeLevel * 8);
                    if (!this.stack.isEmpty() && !ItemHandlerHelper.canItemStacksStack(this.stack.getStack(), b)) {
                        return;
                    }
                    if (world.func_180494_b(offset).func_180626_a(offset) >= 0.8f) {
                        return;
                    }
                    final List<EntitySnowman> entities = world.func_72872_a((Class)EntitySnowman.class, new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0).func_186670_a(offset));
                    for (final EntitySnowman entity : entities) {
                        if (!entity.field_70128_L) {
                            this.stack.insertItem(0, b, false);
                        }
                    }
                }
                else if (state.func_177230_c().isAir(state, (IBlockAccess)world, offset)) {
                    AxisAlignedBB aabb = new AxisAlignedBB(offset);
                    aabb = aabb.func_111270_a(new AxisAlignedBB(offset.func_177967_a(this.side, 4)));
                    for (final EnumFacing facing2 : FacingHelper.orthogonal.get(this.side)) {
                        aabb = aabb.func_111270_a(new AxisAlignedBB(offset.func_177967_a(facing2, 4)));
                    }
                    for (final EntityItem item : world.func_72872_a((Class)EntityItem.class, aabb)) {
                        final ItemStack insertItem = item.func_92059_d();
                        final ItemStack result = this.stack.insertItem(0, insertItem, false);
                        if (insertItem != result) {
                            item.func_92058_a(result);
                        }
                    }
                }
            }
        }
        else {
            for (int i = 0; i < attached.getSlots() && !this.stack.isFull(); ++i) {
                InventoryHelper.transferSlotAtoSlotB(attached, i, (IItemHandler)this.stack, 0, this.getMaxTransfer());
            }
        }
    }
    
    protected int getMaxTransfer() {
        return (this.getUpgradeLevel(Upgrade.STACK_SIZE) > 0) ? 64 : 1;
    }
    
    @Override
    protected boolean processPosition(final BlockPos pingPos, final IItemHandler attached, final IPipe pipe) {
        if (pipe == null) {
            return true;
        }
        int maxTransfer = this.stack.getStackLevel();
        for (final EnumFacing facing : FacingHelper.getRandomFaceOrder()) {
            final IItemHandler capability = pipe.getCapability((IBlockAccess)this.holder.func_145831_w(), pingPos, facing, CapGetter.ItemHandler);
            if (capability == null) {
                continue;
            }
            maxTransfer -= InventoryHelper.transfer((IItemHandler)this.stack, 0, capability, maxTransfer, true);
            if (maxTransfer == 0) {
                break;
            }
        }
        if (this.stack.isEmpty()) {
            this.ping.resetPosition();
            return false;
        }
        return true;
    }
    
    @Override
    public boolean onActivated(final EntityPlayer playerIn, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!this.holder.func_145831_w().field_72995_K) {
            this.holder.openGui(playerIn, this);
        }
        return true;
    }
    
    @Override
    public IItemHandler getHandler(final TileEntity tile) {
        return CapGetter.ItemHandler.getInterface((ICapabilityProvider)tile, this.side.func_176734_d());
    }
    
    @Override
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new TransferNodeItemContainer(player);
    }
    
    @Override
    public <T> T getInterface(final TileEntity tileEntity, final CapGetter<T> capability) {
        if (capability == CapGetter.ItemHandler) {
            final IItemHandler handler = CapGetter.ItemHandler.getInterface((ICapabilityProvider)tileEntity, this.side.func_176734_d());
            if (handler != null) {
                return (T)new IItemHandlerCompat() {
                    @Override
                    public int getSlots() {
                        return handler.getSlots();
                    }
                    
                    @ItemStackNonNull
                    @Override
                    public ItemStack getStackInSlot(final int slot) {
                        return handler.getStackInSlot(slot);
                    }
                    
                    @ItemStackNonNull
                    @Override
                    public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
                        return stack;
                    }
                    
                    @ItemStackNonNull
                    @Override
                    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                        return StackHelper.empty();
                    }
                };
            }
        }
        return super.getInterface(tileEntity, capability);
    }
    
    @Override
    public GrocketType getType() {
        return GrocketType.TRANSFER_NODE_ITEMS;
    }
    
    @ItemStackNonNull
    public ItemStack getItem() {
        return this.stack.getStack();
    }
    
    public FluidStack getFluid() {
        return null;
    }
    
    public IBuffer.Type getBufferType() {
        return IBuffer.Type.ITEM;
    }
    
    public static class Retrieve extends TransferNodeItem
    {
        @Override
        public GrocketType getType() {
            return GrocketType.TRANSFER_NODE_ITEMS_RETRIEVE;
        }
        
        @Override
        protected boolean shouldAdvance() {
            return !this.stack.isFull();
        }
        
        @Override
        protected void processBuffer(final IItemHandler attached) {
            if (attached == null || this.stack.isEmpty()) {
                return;
            }
            for (int i = 0; i < attached.getSlots() && !this.stack.isEmpty(); ++i) {
                InventoryHelper.transferSlotAtoSlotB((IItemHandler)this.stack, 0, attached, i, 64);
            }
        }
        
        @Override
        protected boolean processPosition(final BlockPos pingPos, final IItemHandler attached, final IPipe pipe) {
            if (pipe == null || this.stack.isFull()) {
                return true;
            }
            final int maxTransfer = this.getMaxTransfer();
            for (final EnumFacing facing : FacingHelper.getRandomFaceOrder()) {
                final IItemHandler capability = pipe.getCapability((IBlockAccess)this.holder.func_145831_w(), pingPos, facing, CapGetter.ItemHandler);
                if (capability == null) {
                    continue;
                }
                for (int i = 0; i < capability.getSlots() && !this.stack.isFull(); ++i) {
                    if (this.filter.matches(capability.getStackInSlot(i))) {
                        InventoryHelper.transferSlotAtoSlotB(capability, i, (IItemHandler)this.stack, 0, maxTransfer);
                    }
                }
                if (this.stack.isFull()) {
                    break;
                }
            }
            return true;
        }
    }
    
    public class TransferNodeItemContainer extends DynamicContainerTile
    {
        public TransferNodeItemContainer(final EntityPlayer player) {
            super(TransferNodeItem.this.holder, 9, 64);
            this.addTitle("Transfer Node");
            for (int numUpgradeSlots = TransferNodeItem.this.upgradeHandler.getSlots(), i = 0; i < numUpgradeSlots; ++i) {
                this.addWidget(new WidgetSlotItemHandler((IItemHandler)TransferNodeItem.this.upgradeHandler, i, 85 + i * 18 - 9 * numUpgradeSlots, 80));
            }
            this.addWidget(TransferNodeItem.this.filter.newSlot(4, 80));
            this.addWidget(new WidgetSlotItemHandler((IItemHandler)TransferNodeItem.this.stack, 0, 76, 31));
            this.addWidget(new WidgetPingPosition(4, 68));
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
    }
}
