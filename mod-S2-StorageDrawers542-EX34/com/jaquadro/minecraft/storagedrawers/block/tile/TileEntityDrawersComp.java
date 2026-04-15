// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block.tile;

import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.jaquadro.minecraft.storagedrawers.network.CountUpdateMessage;
import net.minecraft.world.World;
import com.jaquadro.minecraft.storagedrawers.block.tile.tiledata.FractionalDrawerGroup;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import com.jaquadro.minecraft.storagedrawers.config.ConfigManager;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGroup;
import com.jaquadro.minecraft.chameleon.block.tiledata.TileDataShim;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.capabilities.CapabilityInject;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributes;
import net.minecraftforge.common.capabilities.Capability;

public class TileEntityDrawersComp extends TileEntityDrawers
{
    @CapabilityInject(IDrawerAttributes.class)
    static Capability<IDrawerAttributes> DRAWER_ATTRIBUTES_CAPABILITY;
    private GroupData groupData;
    private int capacity;
    
    public TileEntityDrawersComp() {
        this.capacity = 0;
        (this.groupData = new GroupData(3)).setCapabilityProvider((ICapabilityProvider)this);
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
    
    @Override
    public int getDrawerCapacity() {
        if (this.func_145831_w() == null || this.func_145831_w().field_72995_K) {
            return super.getDrawerCapacity();
        }
        if (this.capacity == 0) {
            final ConfigManager config = StorageDrawers.config;
            this.capacity = config.getBlockBaseStorage("compdrawers");
            if (this.capacity <= 0) {
                this.capacity = 1;
            }
        }
        return this.capacity;
    }
    
    @Override
    public boolean dataPacketRequiresRenderUpdate() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void clientUpdateCount(final int slot, final int count) {
        if (!this.func_145831_w().field_72995_K) {
            return;
        }
        Minecraft.func_71410_x().func_152344_a(() -> this.clientUpdateCountAsync(count));
    }
    
    @SideOnly(Side.CLIENT)
    private void clientUpdateCountAsync(final int count) {
        this.groupData.setPooledCount(count);
    }
    
    @Override
    public String func_70005_c_() {
        return this.func_145818_k_() ? super.func_70005_c_() : "storagedrawers.container.compDrawers";
    }
    
    static {
        TileEntityDrawersComp.DRAWER_ATTRIBUTES_CAPABILITY = null;
    }
    
    private class GroupData extends FractionalDrawerGroup
    {
        public GroupData(final int slotCount) {
            super(slotCount);
        }
        
        @Override
        protected World getWorld() {
            return TileEntityDrawersComp.this.func_145831_w();
        }
        
        @Override
        protected void log(final String message) {
            if (!this.getWorld().field_72995_K && StorageDrawers.config.cache.debugTrace) {
                StorageDrawers.log.info(message);
            }
        }
        
        @Override
        protected int getStackCapacity() {
            return TileEntityDrawersComp.this.upgrades().getStorageMultiplier() * TileEntityDrawersComp.this.getEffectiveDrawerCapacity();
        }
        
        @Override
        protected void onItemChanged() {
            if (this.getWorld() != null && !this.getWorld().field_72995_K) {
                TileEntityDrawersComp.this.func_70296_d();
                TileEntityDrawersComp.this.markBlockForUpdate();
            }
        }
        
        @Override
        protected void onAmountChanged() {
            if (this.getWorld() != null && !this.getWorld().field_72995_K) {
                final IMessage message = (IMessage)new CountUpdateMessage(TileEntityDrawersComp.this.func_174877_v(), 0, this.getPooledCount());
                final NetworkRegistry.TargetPoint targetPoint = new NetworkRegistry.TargetPoint(this.getWorld().field_73011_w.getDimension(), (double)TileEntityDrawersComp.this.func_174877_v().func_177958_n(), (double)TileEntityDrawersComp.this.func_174877_v().func_177956_o(), (double)TileEntityDrawersComp.this.func_174877_v().func_177952_p(), 500.0);
                StorageDrawers.network.sendToAllAround(message, targetPoint);
                TileEntityDrawersComp.this.func_70296_d();
            }
        }
        
        @Override
        public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == TileEntityDrawersComp.DRAWER_ATTRIBUTES_CAPABILITY || super.hasCapability(capability, facing);
        }
        
        @Nullable
        @Override
        public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
            if (capability == TileEntityDrawersComp.DRAWER_ATTRIBUTES_CAPABILITY) {
                return (T)TileEntityDrawersComp.this.getDrawerAttributes();
            }
            return super.getCapability(capability, facing);
        }
    }
}
