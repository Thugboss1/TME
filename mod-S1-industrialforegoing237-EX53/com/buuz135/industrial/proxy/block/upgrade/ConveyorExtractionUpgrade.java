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
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.fluids.FluidTank;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import com.buuz135.industrial.proxy.block.tile.TileEntityConveyor;
import net.minecraft.entity.Entity;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import com.google.common.collect.Sets;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.buuz135.industrial.registry.IFRegistries;
import com.buuz135.industrial.proxy.ItemRegistry;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import com.buuz135.industrial.api.conveyor.ConveyorUpgradeFactory;
import com.buuz135.industrial.api.conveyor.IConveyorContainer;
import net.minecraft.entity.item.EntityItem;
import java.util.List;
import com.buuz135.industrial.proxy.block.filter.ItemStackFilter;
import com.buuz135.industrial.proxy.block.Cuboid;
import com.buuz135.industrial.api.conveyor.ConveyorUpgrade;

public class ConveyorExtractionUpgrade extends ConveyorUpgrade
{
    public static Cuboid NORTHBB;
    public static Cuboid SOUTHBB;
    public static Cuboid EASTBB;
    public static Cuboid WESTBB;
    private boolean fast;
    private ItemStackFilter filter;
    private boolean whitelist;
    private List<EntityItem> items;
    
    public ConveyorExtractionUpgrade(final IConveyorContainer container, final ConveyorUpgradeFactory factory, final EnumFacing side) {
        super(container, factory, side);
        this.fast = false;
        this.filter = new ItemStackFilter(20, 20, 5, 3);
        this.whitelist = false;
        this.items = new ArrayList<EntityItem>();
    }
    
    @Override
    public Cuboid getBoundingBox() {
        switch (this.getSide()) {
            default: {
                return ConveyorExtractionUpgrade.NORTHBB;
            }
            case SOUTH: {
                return ConveyorExtractionUpgrade.SOUTHBB;
            }
            case EAST: {
                return ConveyorExtractionUpgrade.EASTBB;
            }
            case WEST: {
                return ConveyorExtractionUpgrade.WESTBB;
            }
        }
    }
    
    @Override
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74757_a("fast", this.fast);
        compound.func_74782_a("Filter", (NBTBase)this.filter.serializeNBT());
        compound.func_74757_a("Whitelist", this.whitelist);
        return compound;
    }
    
    @Override
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.fast = nbt.func_74767_n("fast");
        if (nbt.func_74764_b("Filter")) {
            this.filter.deserializeNBT(nbt.func_74775_l("Filter"));
        }
        this.whitelist = nbt.func_74767_n("Whitelist");
    }
    
    @Override
    public boolean onUpgradeActivated(final EntityPlayer player, final EnumHand hand) {
        final ItemStack held = player.func_184586_b(hand);
        if (held.func_77973_b() == Items.field_151114_aO && !this.fast) {
            this.fast = true;
            held.func_190918_g(1);
            return true;
        }
        return false;
    }
    
    @Override
    public Collection<ItemStack> getDrops() {
        if (!this.fast) {
            return super.getDrops();
        }
        return Sets.newHashSet((Object[])new ItemStack[] { new ItemStack((Item)ItemRegistry.conveyorUpgradeItem, 1, IFRegistries.CONVEYOR_UPGRADE_REGISTRY.getID((IForgeRegistryEntry)this.getFactory()) - 1), new ItemStack(Items.field_151114_aO) });
    }
    
    @Override
    public void update() {
        if (this.getWorld().field_72995_K) {
            return;
        }
        this.items.removeIf(entityItem -> entityItem.func_92059_d().func_190926_b() || entityItem.field_70128_L);
        if (this.items.size() >= 20) {
            return;
        }
        if (this.getWorld().func_82737_E() % (this.fast ? 10 : 20) == 0L) {
            final IItemHandler itemHandler = this.getHandlerCapability((net.minecraftforge.common.capabilities.Capability<IItemHandler>)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY);
            if (itemHandler != null) {
                int i = 0;
                while (i < itemHandler.getSlots()) {
                    final ItemStack stack = itemHandler.extractItem(i, 4, true);
                    if (!stack.func_190926_b() && this.whitelist == this.filter.matches(stack)) {
                        final EntityItem item = new EntityItem(this.getWorld(), this.getPos().func_177958_n() + 0.5, this.getPos().func_177956_o() + 0.5, this.getPos().func_177952_p() + 0.5);
                        item.field_70159_w = 0.0;
                        item.field_70181_x = 0.0;
                        item.field_70179_y = 0.0;
                        item.func_174867_a(40);
                        item.func_92058_a(itemHandler.extractItem(i, 4, false));
                        if (this.getWorld().func_72838_d((Entity)item)) {
                            this.items.add(item);
                            break;
                        }
                        break;
                    }
                    else {
                        ++i;
                    }
                }
            }
        }
        if (this.getContainer() instanceof TileEntityConveyor) {
            final IFluidTank tank = (IFluidTank)((TileEntityConveyor)this.getContainer()).getTank();
            final IFluidHandler fluidHandler = this.getHandlerCapability((net.minecraftforge.common.capabilities.Capability<IFluidHandler>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY);
            if (fluidHandler != null && fluidHandler.drain(250, false) != null && ((FluidTank)tank).canFillFluidType(fluidHandler.drain(250, false)) && this.whitelist == this.filter.matches(fluidHandler.drain(250, false))) {
                final FluidStack drain = fluidHandler.drain(tank.fill(fluidHandler.drain(250, false), true), true);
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
            if (entity instanceof EntityMob) {
                continue;
            }
            if (entity.hasCapability((Capability)capability, (entity instanceof EntityPlayerMP) ? null : this.getSide().func_176734_d())) {
                return (T)entity.getCapability((Capability)capability, (entity instanceof EntityPlayerMP) ? null : this.getSide().func_176734_d());
            }
        }
        return null;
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
    }
    
    @Override
    public void addComponentsToGui(final List<IGuiComponent> componentList) {
        super.addComponentsToGui(componentList);
        componentList.add(new FilterGuiComponent(this.filter.getLocX(), this.filter.getLocY(), this.filter.getSizeX(), this.filter.getSizeY()) {
            @Override
            public IFilter getFilter() {
                return ConveyorExtractionUpgrade.this.filter;
            }
        });
        final ResourceLocation res = new ResourceLocation("industrialforegoing", "textures/gui/machines.png");
        componentList.add(new TexturedStateButtonGuiComponent(16, 133, 20, 18, 18, new StateButtonInfo[] { new StateButtonInfo(0, res, 1, 214, new String[] { "whitelist" }), new StateButtonInfo(1, res, 20, 214, new String[] { "blacklist" }) }) {
            @Override
            public int getState() {
                return ConveyorExtractionUpgrade.this.whitelist ? 0 : 1;
            }
        });
    }
    
    static {
        ConveyorExtractionUpgrade.NORTHBB = new Cuboid(0.25, 0.1875, -0.125, 0.75, 0.6875, 0.1875, EnumFacing.NORTH.func_176745_a());
        ConveyorExtractionUpgrade.SOUTHBB = new Cuboid(0.25, 0.1875, 0.8125, 0.75, 0.6875, 1.125, EnumFacing.SOUTH.func_176745_a());
        ConveyorExtractionUpgrade.EASTBB = new Cuboid(0.8125, 0.1875, 0.25, 1.125, 0.6875, 0.75, EnumFacing.EAST.func_176745_a());
        ConveyorExtractionUpgrade.WESTBB = new Cuboid(-0.125, 0.1875, 0.25, 0.1875, 0.6875, 0.75, EnumFacing.WEST.func_176745_a());
    }
    
    public static class Factory extends ConveyorUpgradeFactory
    {
        public Factory() {
            this.setRegistryName("extraction");
        }
        
        @Override
        public ConveyorUpgrade create(final IConveyorContainer container, final EnumFacing face) {
            return new ConveyorExtractionUpgrade(container, this, face);
        }
        
        @Nonnull
        @Override
        public ResourceLocation getModel(final EnumFacing upgradeSide, final EnumFacing conveyorFacing) {
            return new ResourceLocation("industrialforegoing", "block/conveyor_upgrade_extractor_" + upgradeSide.func_176610_l().toLowerCase());
        }
        
        @Nonnull
        @Override
        public ResourceLocation getItemModel() {
            return new ResourceLocation("industrialforegoing", "conveyor_extraction_upgrade");
        }
    }
}
