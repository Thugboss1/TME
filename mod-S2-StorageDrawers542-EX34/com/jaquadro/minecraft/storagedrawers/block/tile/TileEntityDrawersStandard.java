// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block.tile;

import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import com.jaquadro.minecraft.storagedrawers.api.event.DrawerPopulatedEvent;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import com.jaquadro.minecraft.storagedrawers.block.tile.tiledata.StandardDrawerGroup;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import com.jaquadro.minecraft.storagedrawers.core.ModBlocks;
import net.minecraft.tileentity.TileEntity;
import com.jaquadro.minecraft.chameleon.block.tiledata.TileDataShim;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.jaquadro.minecraft.storagedrawers.config.ConfigManager;
import net.minecraft.block.state.IBlockState;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import net.minecraft.block.properties.IProperty;
import com.jaquadro.minecraft.storagedrawers.api.storage.EnumBasicDrawer;
import com.jaquadro.minecraft.storagedrawers.block.BlockStandardDrawers;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGroup;
import net.minecraftforge.common.capabilities.CapabilityInject;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributes;
import net.minecraftforge.common.capabilities.Capability;

public class TileEntityDrawersStandard extends TileEntityDrawers
{
    @CapabilityInject(IDrawerAttributes.class)
    static Capability<IDrawerAttributes> DRAWER_ATTRIBUTES_CAPABILITY;
    private static final String[] GUI_IDS;
    private int capacity;
    
    public TileEntityDrawersStandard() {
        this.capacity = 0;
    }
    
    public static TileEntityDrawersStandard createEntity(final int slotCount) {
        switch (slotCount) {
            case 1: {
                return new Slot1();
            }
            case 2: {
                return new Slot2();
            }
            case 4: {
                return new Slot4();
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public IDrawerGroup getGroup() {
        return null;
    }
    
    @Override
    public int getDrawerCapacity() {
        if (this.func_145831_w() == null || this.func_145831_w().field_72995_K) {
            return super.getDrawerCapacity();
        }
        if (this.capacity == 0) {
            final IBlockState blockState = this.func_145831_w().func_180495_p(this.field_174879_c);
            if (!blockState.func_177227_a().contains(BlockStandardDrawers.BLOCK)) {
                return 1;
            }
            final EnumBasicDrawer type = (EnumBasicDrawer)blockState.func_177229_b((IProperty)BlockStandardDrawers.BLOCK);
            final ConfigManager config = StorageDrawers.config;
            switch (type) {
                case FULL1: {
                    this.capacity = config.getBlockBaseStorage("fulldrawers1");
                    break;
                }
                case FULL2: {
                    this.capacity = config.getBlockBaseStorage("fulldrawers2");
                    break;
                }
                case FULL4: {
                    this.capacity = config.getBlockBaseStorage("fulldrawers4");
                    break;
                }
                case HALF2: {
                    this.capacity = config.getBlockBaseStorage("halfdrawers2");
                    break;
                }
                case HALF4: {
                    this.capacity = config.getBlockBaseStorage("halfdrawers4");
                    break;
                }
                default: {
                    this.capacity = 1;
                    break;
                }
            }
            if (this.capacity <= 0) {
                this.capacity = 1;
            }
        }
        return this.capacity;
    }
    
    static {
        TileEntityDrawersStandard.DRAWER_ATTRIBUTES_CAPABILITY = null;
        GUI_IDS = new String[] { null, "storagedrawers:basicDrawers1", "storagedrawers:basicDrawers2", null, "storagedrawers:basicDrawers4" };
    }
    
    public static class Slot1 extends TileEntityDrawersStandard
    {
        private GroupData groupData;
        
        public Slot1() {
            (this.groupData = new GroupData(1)).setCapabilityProvider((ICapabilityProvider)this);
            this.injectPortableData((TileDataShim)this.groupData);
        }
        
        @Override
        public IDrawerGroup getGroup() {
            return this.groupData;
        }
        
        @Override
        protected void onAttributeChanged() {
            this.groupData.syncAttributes();
        }
    }
    
    public static class Slot2 extends TileEntityDrawersStandard
    {
        private GroupData groupData;
        
        public Slot2() {
            (this.groupData = new GroupData(2)).setCapabilityProvider((ICapabilityProvider)this);
            this.injectPortableData((TileDataShim)this.groupData);
        }
        
        @Override
        public IDrawerGroup getGroup() {
            return this.groupData;
        }
        
        @Override
        protected void onAttributeChanged() {
            this.groupData.syncAttributes();
        }
    }
    
    public static class Slot4 extends TileEntityDrawersStandard
    {
        private GroupData groupData;
        
        public Slot4() {
            (this.groupData = new GroupData(4)).setCapabilityProvider((ICapabilityProvider)this);
            this.injectPortableData((TileDataShim)this.groupData);
        }
        
        @Override
        public IDrawerGroup getGroup() {
            return this.groupData;
        }
        
        @Override
        protected void onAttributeChanged() {
            this.groupData.syncAttributes();
        }
    }
    
    public static class Legacy extends TileEntityDrawersStandard
    {
        private GroupData groupData;
        
        public Legacy() {
            (this.groupData = new GroupData(4)).setCapabilityProvider((ICapabilityProvider)this);
            this.injectPortableData((TileDataShim)this.groupData);
        }
        
        @Override
        public IDrawerGroup getGroup() {
            return this.groupData;
        }
        
        @Override
        protected void onAttributeChanged() {
            this.groupData.syncAttributes();
        }
        
        public void replaceWithCurrent() {
            final TileEntityDrawersStandard replacement = TileEntityDrawersStandard.createEntity(this.groupData.getDrawerCount());
            if (replacement != null) {
                replacement.deserializeNBT(this.serializeNBT());
                this.func_145831_w().func_175690_a(this.func_174877_v(), (TileEntity)replacement);
                replacement.func_70296_d();
            }
        }
        
        public void func_145829_t() {
            super.func_145829_t();
            this.func_145831_w().func_180497_b(this.func_174877_v(), (Block)ModBlocks.basicDrawers, 1, 0);
        }
        
        @Override
        public NBTTagCompound writeToPortableNBT(final NBTTagCompound tag) {
            return super.writeToPortableNBT(tag);
        }
    }
    
    private class GroupData extends StandardDrawerGroup
    {
        public GroupData(final int slotCount) {
            super(slotCount);
        }
        
        @Nonnull
        @Override
        protected DrawerData createDrawer(final int slot) {
            return new StandardDrawerData(this, slot);
        }
        
        @Override
        public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == TileEntityDrawersStandard.DRAWER_ATTRIBUTES_CAPABILITY || super.hasCapability(capability, facing);
        }
        
        @Nullable
        @Override
        public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
            if (capability == TileEntityDrawersStandard.DRAWER_ATTRIBUTES_CAPABILITY) {
                return (T)TileEntityDrawersStandard.this.getDrawerAttributes();
            }
            return super.getCapability(capability, facing);
        }
    }
    
    private class StandardDrawerData extends StandardDrawerGroup.DrawerData
    {
        private int slot;
        
        public StandardDrawerData(final StandardDrawerGroup group, final int slot) {
            super(group);
            this.slot = slot;
        }
        
        @Override
        protected int getStackCapacity() {
            return TileEntityDrawersStandard.this.upgrades().getStorageMultiplier() * TileEntityDrawersStandard.this.getEffectiveDrawerCapacity();
        }
        
        @Override
        protected void onItemChanged() {
            final DrawerPopulatedEvent event = new DrawerPopulatedEvent(this);
            MinecraftForge.EVENT_BUS.post((Event)event);
            if (TileEntityDrawersStandard.this.func_145831_w() != null && !TileEntityDrawersStandard.this.func_145831_w().field_72995_K) {
                TileEntityDrawersStandard.this.func_70296_d();
                TileEntityDrawersStandard.this.markBlockForUpdate();
            }
        }
        
        @Override
        protected void onAmountChanged() {
            if (TileEntityDrawersStandard.this.func_145831_w() != null && !TileEntityDrawersStandard.this.func_145831_w().field_72995_K) {
                TileEntityDrawersStandard.this.syncClientCount(this.slot, this.getStoredItemCount());
                TileEntityDrawersStandard.this.func_70296_d();
            }
        }
    }
}
