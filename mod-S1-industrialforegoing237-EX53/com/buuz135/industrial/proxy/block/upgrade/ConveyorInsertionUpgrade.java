// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.block.upgrade;

import javax.annotation.Nonnull;
import com.buuz135.industrial.gui.component.TexturedStateButtonGuiComponent;
import com.buuz135.industrial.gui.component.StateButtonInfo;
import net.minecraft.util.ResourceLocation;
import com.buuz135.industrial.proxy.block.filter.IFilter;
import com.buuz135.industrial.gui.component.FilterGuiComponent;
import com.buuz135.industrial.api.conveyor.gui.IGuiComponent;
import java.util.List;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import com.buuz135.industrial.proxy.block.tile.TileEntityConveyor;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import com.buuz135.industrial.api.conveyor.ConveyorUpgradeFactory;
import com.buuz135.industrial.api.conveyor.IConveyorContainer;
import com.buuz135.industrial.proxy.block.filter.ItemStackFilter;
import com.buuz135.industrial.proxy.block.Cuboid;
import com.buuz135.industrial.api.conveyor.ConveyorUpgrade;

public class ConveyorInsertionUpgrade extends ConveyorUpgrade
{
    public static Cuboid NORTHBB;
    public static Cuboid SOUTHBB;
    public static Cuboid EASTBB;
    public static Cuboid WESTBB;
    public static Cuboid NORTHBB_BIG;
    public static Cuboid SOUTHBB_BIG;
    public static Cuboid EASTBB_BIG;
    public static Cuboid WESTBB_BIG;
    private ItemStackFilter filter;
    private boolean whitelist;
    private boolean fullArea;
    
    public ConveyorInsertionUpgrade(final IConveyorContainer container, final ConveyorUpgradeFactory factory, final EnumFacing side) {
        super(container, factory, side);
        this.filter = new ItemStackFilter(20, 20, 5, 3);
        this.whitelist = false;
        this.fullArea = false;
    }
    
    @Override
    public void handleEntity(final Entity entity) {
        if (this.getWorld().field_72995_K) {
            return;
        }
        if (entity instanceof EntityItem) {
            final IItemHandler handler = this.getHandlerCapability((net.minecraftforge.common.capabilities.Capability<IItemHandler>)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY);
            if (handler != null && this.getWorkingBox().aabb().func_186670_a(this.getPos()).func_186662_g(0.01).func_72326_a(entity.func_174813_aQ())) {
                if (this.whitelist != this.filter.matches(entity)) {
                    return;
                }
                ItemStack stack = ((EntityItem)entity).func_92059_d();
                for (int i = 0; i < handler.getSlots(); ++i) {
                    stack = handler.insertItem(i, stack, false);
                    if (stack.func_190926_b()) {
                        entity.func_70106_y();
                        break;
                    }
                    ((EntityItem)entity).func_92058_a(stack);
                }
            }
        }
    }
    
    @Override
    public void update() {
        if (this.getWorld().field_72995_K) {
            return;
        }
        if (this.getWorld().func_82737_E() % 2L == 0L && this.getContainer() instanceof TileEntityConveyor) {
            final IFluidTank tank = (IFluidTank)((TileEntityConveyor)this.getContainer()).getTank();
            final IFluidHandler fluidHandler = this.getHandlerCapability((net.minecraftforge.common.capabilities.Capability<IFluidHandler>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY);
            if (fluidHandler != null && tank.drain(50, false) != null && fluidHandler.fill(tank.drain(50, false), false) > 0 && this.whitelist == this.filter.matches(tank.drain(50, false))) {
                final FluidStack drain = tank.drain(fluidHandler.fill(tank.drain(50, false), true), true);
                if (drain != null && drain.amount > 0) {
                    this.getContainer().requestFluidSync();
                }
            }
        }
    }
    
    @Nullable
    private <T> T getHandlerCapability(final Capability<T> capability) {
        final BlockPos offsetPos = this.getPos().func_177972_a(this.getSide());
        final TileEntity tile = this.getWorld().func_175625_s(offsetPos);
        if (tile != null && tile.hasCapability((Capability)capability, this.getSide().func_176734_d())) {
            return (T)tile.getCapability((Capability)capability, this.getSide().func_176734_d());
        }
        for (final Entity entity : this.getWorld().func_175647_a((Class)Entity.class, new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0).func_186670_a(offsetPos), EntitySelectors.field_180132_d)) {
            if (entity.hasCapability((Capability)capability, (entity instanceof EntityPlayerMP) ? null : this.getSide().func_176734_d())) {
                return (T)entity.getCapability((Capability)capability, (entity instanceof EntityPlayerMP) ? null : this.getSide().func_176734_d());
            }
        }
        return null;
    }
    
    @Override
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound compound = (super.serializeNBT() == null) ? new NBTTagCompound() : super.serializeNBT();
        compound.func_74782_a("Filter", (NBTBase)this.filter.serializeNBT());
        compound.func_74757_a("Whitelist", this.whitelist);
        compound.func_74757_a("FullArea", this.fullArea);
        return compound;
    }
    
    @Override
    public void deserializeNBT(final NBTTagCompound nbt) {
        super.deserializeNBT(nbt);
        if (nbt.func_74764_b("Filter")) {
            this.filter.deserializeNBT(nbt.func_74775_l("Filter"));
        }
        this.whitelist = nbt.func_74767_n("Whitelist");
        this.fullArea = nbt.func_74767_n("FullArea");
    }
    
    @Override
    public Cuboid getBoundingBox() {
        switch (this.getSide()) {
            default: {
                return ConveyorInsertionUpgrade.NORTHBB;
            }
            case SOUTH: {
                return ConveyorInsertionUpgrade.SOUTHBB;
            }
            case EAST: {
                return ConveyorInsertionUpgrade.EASTBB;
            }
            case WEST: {
                return ConveyorInsertionUpgrade.WESTBB;
            }
        }
    }
    
    private Cuboid getWorkingBox() {
        if (!this.fullArea) {
            return this.getBoundingBox();
        }
        switch (this.getSide()) {
            default: {
                return ConveyorInsertionUpgrade.NORTHBB_BIG;
            }
            case SOUTH: {
                return ConveyorInsertionUpgrade.SOUTHBB_BIG;
            }
            case EAST: {
                return ConveyorInsertionUpgrade.EASTBB_BIG;
            }
            case WEST: {
                return ConveyorInsertionUpgrade.WESTBB_BIG;
            }
        }
    }
    
    @Override
    public boolean hasGui() {
        return true;
    }
    
    @Override
    public void handleButtonInteraction(final int buttonId, final NBTTagCompound compound) {
        super.handleButtonInteraction(buttonId, compound);
        if (buttonId >= 0 && buttonId < this.filter.getFilter().length) {
            this.filter.setFilter(buttonId, new ItemStack(compound));
            this.getContainer().requestSync();
        }
        if (buttonId == 16) {
            this.whitelist = !this.whitelist;
            this.getContainer().requestSync();
        }
        if (buttonId == 17) {
            this.fullArea = !this.fullArea;
            this.getContainer().requestSync();
        }
    }
    
    @Override
    public void addComponentsToGui(final List<IGuiComponent> componentList) {
        super.addComponentsToGui(componentList);
        componentList.add(new FilterGuiComponent(this.filter.getLocX(), this.filter.getLocY(), this.filter.getSizeX(), this.filter.getSizeY()) {
            @Override
            public IFilter getFilter() {
                return ConveyorInsertionUpgrade.this.filter;
            }
        });
        final ResourceLocation res = new ResourceLocation("industrialforegoing", "textures/gui/machines.png");
        componentList.add(new TexturedStateButtonGuiComponent(16, 133, 20, 18, 18, new StateButtonInfo[] { new StateButtonInfo(0, res, 1, 214, new String[] { "whitelist" }), new StateButtonInfo(1, res, 20, 214, new String[] { "blacklist" }) }) {
            @Override
            public int getState() {
                return ConveyorInsertionUpgrade.this.whitelist ? 0 : 1;
            }
        });
        componentList.add(new TexturedStateButtonGuiComponent(17, 133, 55, 18, 18, new StateButtonInfo[] { new StateButtonInfo(0, res, 39, 214, new String[] { "insert_near" }), new StateButtonInfo(1, res, 58, 214, new String[] { "insert_all" }) }) {
            @Override
            public int getState() {
                return ConveyorInsertionUpgrade.this.fullArea ? 1 : 0;
            }
        });
    }
    
    static {
        ConveyorInsertionUpgrade.NORTHBB = new Cuboid(0.125, 0.0, -0.125, 0.875, 0.5625, 0.125, EnumFacing.NORTH.func_176745_a());
        ConveyorInsertionUpgrade.SOUTHBB = new Cuboid(0.125, 0.0, 0.875, 0.875, 0.5625, 1.125, EnumFacing.SOUTH.func_176745_a());
        ConveyorInsertionUpgrade.EASTBB = new Cuboid(0.875, 0.0, 0.125, 1.125, 0.5625, 0.875, EnumFacing.EAST.func_176745_a());
        ConveyorInsertionUpgrade.WESTBB = new Cuboid(-0.125, 0.0, 0.125, 0.125, 0.5625, 0.875, EnumFacing.WEST.func_176745_a());
        ConveyorInsertionUpgrade.NORTHBB_BIG = new Cuboid(0.125, 0.0, -0.125, 0.875, 0.5625, 0.875, EnumFacing.NORTH.func_176745_a());
        ConveyorInsertionUpgrade.SOUTHBB_BIG = new Cuboid(0.125, 0.0, 0.125, 0.875, 0.5625, 1.125, EnumFacing.SOUTH.func_176745_a());
        ConveyorInsertionUpgrade.EASTBB_BIG = new Cuboid(0.125, 0.0, 0.125, 1.125, 0.5625, 0.875, EnumFacing.EAST.func_176745_a());
        ConveyorInsertionUpgrade.WESTBB_BIG = new Cuboid(-0.125, 0.0, 0.125, 0.875, 0.5625, 0.875, EnumFacing.WEST.func_176745_a());
    }
    
    public static class Factory extends ConveyorUpgradeFactory
    {
        public Factory() {
            this.setRegistryName("insertion");
        }
        
        @Override
        public ConveyorUpgrade create(final IConveyorContainer container, final EnumFacing face) {
            return new ConveyorInsertionUpgrade(container, this, face);
        }
        
        @Nonnull
        @Override
        public ResourceLocation getModel(final EnumFacing upgradeSide, final EnumFacing conveyorFacing) {
            return new ResourceLocation("industrialforegoing", "block/conveyor_upgrade_inserter_" + upgradeSide.func_176610_l().toLowerCase());
        }
        
        @Nonnull
        @Override
        public ResourceLocation getItemModel() {
            return new ResourceLocation("industrialforegoing", "conveyor_insertion_upgrade");
        }
    }
}
