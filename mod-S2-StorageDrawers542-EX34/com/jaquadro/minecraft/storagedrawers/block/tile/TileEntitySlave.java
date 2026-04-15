// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block.tile;

import java.util.function.Predicate;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import com.jaquadro.minecraft.storagedrawers.api.storage.Drawers;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import com.jaquadro.minecraft.chameleon.block.tiledata.TileDataShim;
import com.jaquadro.minecraft.storagedrawers.capabilities.DrawerItemHandler;
import com.jaquadro.minecraft.storagedrawers.api.capabilities.IItemRepository;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import com.jaquadro.minecraft.storagedrawers.block.tile.tiledata.ControllerData;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGroup;
import com.jaquadro.minecraft.chameleon.block.ChamTileEntity;

public class TileEntitySlave extends ChamTileEntity implements IDrawerGroup
{
    private static final int[] drawerSlots;
    public final ControllerData controllerData;
    @CapabilityInject(IItemHandler.class)
    static Capability<IItemHandler> ITEM_HANDLER_CAPABILITY;
    @CapabilityInject(IItemRepository.class)
    static Capability<IItemRepository> ITEM_REPOSITORY_CAPABILITY;
    @CapabilityInject(IDrawerGroup.class)
    static Capability<IDrawerGroup> DRAWER_GROUP_CAPABILITY;
    private DrawerItemHandler itemHandler;
    private ItemRepositoryProxy itemRepository;
    
    public TileEntitySlave() {
        this.controllerData = new ControllerData();
        this.itemHandler = new DrawerItemHandler(this);
        this.itemRepository = new ItemRepositoryProxy();
        this.injectData((TileDataShim)this.controllerData);
    }
    
    public void bindController(final BlockPos coord) {
        if (this.controllerData.bindCoord(coord)) {
            this.func_70296_d();
        }
    }
    
    public BlockPos getControllerPos() {
        return this.controllerData.getCoord();
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        return oldState.func_177230_c() != newSate.func_177230_c();
    }
    
    public TileEntityController getController() {
        return this.controllerData.getController((TileEntity)this);
    }
    
    @Nonnull
    public int[] getAccessibleDrawerSlots() {
        final TileEntityController controller = this.getController();
        if (controller == null || !controller.isValidSlave(this.func_174877_v())) {
            return TileEntitySlave.drawerSlots;
        }
        return controller.getAccessibleDrawerSlots();
    }
    
    public int getDrawerCount() {
        final TileEntityController controller = this.getController();
        if (controller == null || !controller.isValidSlave(this.func_174877_v())) {
            return 0;
        }
        return controller.getDrawerCount();
    }
    
    @Nonnull
    public IDrawer getDrawer(final int slot) {
        final TileEntityController controller = this.getController();
        if (controller == null || !controller.isValidSlave(this.func_174877_v())) {
            return Drawers.DISABLED;
        }
        return controller.getDrawer(slot);
    }
    
    public void func_70296_d() {
        final TileEntityController controller = this.getController();
        if (controller != null && controller.isValidSlave(this.func_174877_v())) {
            controller.func_70296_d();
        }
        super.func_70296_d();
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == TileEntitySlave.ITEM_HANDLER_CAPABILITY || capability == TileEntitySlave.ITEM_REPOSITORY_CAPABILITY || capability == TileEntitySlave.DRAWER_GROUP_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == TileEntitySlave.ITEM_HANDLER_CAPABILITY) {
            return (T)this.itemHandler;
        }
        if (capability == TileEntitySlave.ITEM_REPOSITORY_CAPABILITY) {
            return (T)this.itemRepository;
        }
        if (capability == TileEntitySlave.DRAWER_GROUP_CAPABILITY) {
            return (T)this;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    static {
        drawerSlots = new int[] { 0 };
        TileEntitySlave.ITEM_HANDLER_CAPABILITY = null;
        TileEntitySlave.ITEM_REPOSITORY_CAPABILITY = null;
        TileEntitySlave.DRAWER_GROUP_CAPABILITY = null;
    }
    
    private class ItemRepositoryProxy implements IItemRepository
    {
        @Nonnull
        @Override
        public NonNullList<ItemRecord> getAllItems() {
            final TileEntityController controller = TileEntitySlave.this.getController();
            if (controller == null || !controller.isValidSlave(TileEntitySlave.this.func_174877_v())) {
                return (NonNullList<ItemRecord>)NonNullList.func_191196_a();
            }
            return controller.getItemRepository().getAllItems();
        }
        
        @Nonnull
        @Override
        public ItemStack insertItem(@Nonnull final ItemStack stack, final boolean simulate, final Predicate<ItemStack> predicate) {
            final TileEntityController controller = TileEntitySlave.this.getController();
            if (controller == null || !controller.isValidSlave(TileEntitySlave.this.func_174877_v())) {
                return stack;
            }
            return controller.getItemRepository().insertItem(stack, simulate, predicate);
        }
        
        @Nonnull
        @Override
        public ItemStack extractItem(@Nonnull final ItemStack stack, final int amount, final boolean simulate, final Predicate<ItemStack> predicate) {
            final TileEntityController controller = TileEntitySlave.this.getController();
            if (controller == null || !controller.isValidSlave(TileEntitySlave.this.func_174877_v())) {
                return ItemStack.field_190927_a;
            }
            return controller.getItemRepository().extractItem(stack, amount, simulate, predicate);
        }
        
        @Override
        public int getStoredItemCount(@Nonnull final ItemStack stack, final Predicate<ItemStack> predicate) {
            final TileEntityController controller = TileEntitySlave.this.getController();
            if (controller == null || !controller.isValidSlave(TileEntitySlave.this.func_174877_v())) {
                return 0;
            }
            return controller.getItemRepository().getStoredItemCount(stack, predicate);
        }
        
        @Override
        public int getRemainingItemCapacity(@Nonnull final ItemStack stack, final Predicate<ItemStack> predicate) {
            final TileEntityController controller = TileEntitySlave.this.getController();
            if (controller == null || !controller.isValidSlave(TileEntitySlave.this.func_174877_v())) {
                return 0;
            }
            return controller.getItemRepository().getRemainingItemCapacity(stack, predicate);
        }
        
        @Override
        public int getItemCapacity(@Nonnull final ItemStack stack, final Predicate<ItemStack> predicate) {
            final TileEntityController controller = TileEntitySlave.this.getController();
            if (controller == null || !controller.isValidSlave(TileEntitySlave.this.func_174877_v())) {
                return 0;
            }
            return controller.getItemRepository().getItemCapacity(stack, predicate);
        }
    }
}
