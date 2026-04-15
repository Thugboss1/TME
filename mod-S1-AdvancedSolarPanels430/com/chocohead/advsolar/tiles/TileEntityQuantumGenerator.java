// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.advsolar.tiles;

import com.chocohead.advsolar.gui.BackgroundlessDynamicGUI;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.inventory.IInventory;
import ic2.core.gui.dynamic.DynamicContainer;
import ic2.core.gui.dynamic.GuiParser;
import ic2.core.ContainerBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import ic2.core.init.Localization;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import ic2.api.energy.EnergyNet;
import ic2.api.energy.tile.IEnergyAcceptor;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import ic2.api.energy.event.EnergyTileUnloadEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import ic2.api.energy.tile.IEnergyTile;
import ic2.api.energy.event.EnergyTileLoadEvent;
import net.minecraftforge.common.MinecraftForge;
import ic2.core.block.comp.TileEntityComponent;
import ic2.core.block.TileEntityBlock;
import ic2.core.block.comp.Redstone;
import ic2.core.network.GuiSynced;
import ic2.api.network.INetworkClientTileEntityEventListener;
import ic2.core.IHasGui;
import ic2.api.energy.tile.IMultiEnergySource;
import ic2.core.block.TileEntityInventory;

public class TileEntityQuantumGenerator extends TileEntityInventory implements IMultiEnergySource, IHasGui, INetworkClientTileEntityEventListener
{
    public static QuantumGeneratorConfig settings;
    @GuiSynced
    public int production;
    @GuiSynced
    public int tier;
    protected Redstone redstone;
    private boolean addedToEnet;
    
    public TileEntityQuantumGenerator() {
        this.production = TileEntityQuantumGenerator.settings.production;
        this.tier = TileEntityQuantumGenerator.settings.tier;
        (this.redstone = (Redstone)this.addComponent((TileEntityComponent)new Redstone((TileEntityBlock)this))).subscribe((Redstone.IRedstoneChangeHandler)new Redstone.IRedstoneChangeHandler() {
            public void onRedstoneChange(final int newLevel) {
                TileEntityQuantumGenerator.this.setActive(newLevel <= 0);
            }
        });
    }
    
    protected void onLoaded() {
        super.onLoaded();
        if (!this.field_145850_b.field_72995_K) {
            this.addedToEnet = !MinecraftForge.EVENT_BUS.post((Event)new EnergyTileLoadEvent((IEnergyTile)this));
        }
    }
    
    protected void onUnloaded() {
        super.onUnloaded();
        if (this.addedToEnet) {
            this.addedToEnet = MinecraftForge.EVENT_BUS.post((Event)new EnergyTileUnloadEvent((IEnergyTile)this));
        }
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.production = nbt.func_74762_e("production");
        this.tier = nbt.func_74762_e("tier");
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("production", this.production);
        nbt.func_74768_a("tier", this.tier);
        return nbt;
    }
    
    public void onPlaced(final ItemStack stack, final EntityLivingBase placer, final EnumFacing facing) {
        super.onPlaced(stack, placer, facing);
        if (!this.field_145850_b.field_72995_K) {
            this.setActive(true);
        }
    }
    
    public boolean emitsEnergyTo(final IEnergyAcceptor receiver, final EnumFacing side) {
        return true;
    }
    
    public int getSourceTier() {
        return this.tier;
    }
    
    public double getOfferedEnergy() {
        return this.getActive() ? (this.sendMultipleEnergyPackets() ? (this.production / (double)this.getMultipleEnergyPacketAmount()) : this.production) : 0.0;
    }
    
    public void drawEnergy(final double amount) {
    }
    
    public boolean sendMultipleEnergyPackets() {
        return this.production - EnergyNet.instance.getPowerFromTier(this.tier) > 0.0;
    }
    
    public int getMultipleEnergyPacketAmount() {
        return (int)Math.ceil(this.production / EnergyNet.instance.getPowerFromTier(this.tier));
    }
    
    @SideOnly(Side.CLIENT)
    public void addInformation(final ItemStack stack, final List<String> tooltip, final ITooltipFlag advanced) {
        super.addInformation(stack, (List)tooltip, advanced);
        tooltip.add(Localization.translate("ic2.item.tooltip.PowerTier", new Object[] { "Variable" }));
    }
    
    public ContainerBase<TileEntityQuantumGenerator> getGuiContainer(final EntityPlayer player) {
        return (ContainerBase<TileEntityQuantumGenerator>)DynamicContainer.create((IInventory)this, player, GuiParser.parse(this.teBlock));
    }
    
    @SideOnly(Side.CLIENT)
    public GuiScreen getGui(final EntityPlayer player, final boolean isAdmin) {
        return (GuiScreen)BackgroundlessDynamicGUI.create(this, player, GuiParser.parse(this.teBlock));
    }
    
    public void onGuiClosed(final EntityPlayer player) {
    }
    
    public void onNetworkEvent(final EntityPlayer player, final int event) {
        switch (event / 10) {
            case 0: {
                switch (event % 10) {
                    case 0: {
                        this.changeProduction(-100);
                        break;
                    }
                    case 1: {
                        this.changeProduction(-10);
                        break;
                    }
                    case 2: {
                        this.changeProduction(-1);
                        break;
                    }
                    case 3: {
                        this.changeProduction(1);
                        break;
                    }
                    case 4: {
                        this.changeProduction(10);
                        break;
                    }
                    case 5: {
                        this.changeProduction(100);
                        break;
                    }
                }
                break;
            }
            case 1: {
                switch (event % 10) {
                    case 0: {
                        this.changeProduction(-500);
                        break;
                    }
                    case 1: {
                        this.changeProduction(-50);
                        break;
                    }
                    case 2: {
                        this.changeProduction(-5);
                        break;
                    }
                    case 3: {
                        this.changeProduction(5);
                        break;
                    }
                    case 4: {
                        this.changeProduction(50);
                        break;
                    }
                    case 5: {
                        this.changeProduction(500);
                        break;
                    }
                }
                break;
            }
            case 2: {
                this.tier = event % 10 + 1;
                break;
            }
        }
    }
    
    protected void changeProduction(final int value) {
        this.production += value;
        if (this.production < 0) {
            this.production = 0;
        }
    }
    
    public String getTier() {
        return (this.tier > 5) ? Localization.translate("advanced_solar_panels.gui.max") : Integer.toString(this.tier);
    }
    
    public static final class QuantumGeneratorConfig
    {
        final int production;
        final int tier;
        
        public QuantumGeneratorConfig(final int production, final int tier) {
            this.production = production;
            this.tier = tier;
        }
    }
}
