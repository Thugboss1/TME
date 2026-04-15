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
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import ic2.api.energy.tile.IEnergyAcceptor;
import net.minecraft.nbt.NBTTagCompound;
import ic2.api.energy.event.EnergyTileUnloadEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import ic2.api.energy.tile.IEnergyTile;
import ic2.api.energy.event.EnergyTileLoadEvent;
import net.minecraftforge.common.MinecraftForge;
import ic2.core.block.invslot.InvSlot;
import ic2.api.energy.EnergyNet;
import ic2.core.network.GuiSynced;
import com.chocohead.advsolar.slots.InvSlotMultiCharge;
import ic2.core.gui.dynamic.IGuiValueProvider;
import ic2.core.IHasGui;
import ic2.api.energy.tile.IEnergySource;
import ic2.core.block.TileEntityInventory;

public abstract class TileEntitySolarPanel extends TileEntityInventory implements IEnergySource, IHasGui, IGuiValueProvider
{
    public final int maxStorage;
    protected final int dayPower;
    protected final int nightPower;
    protected final int tier;
    protected final InvSlotMultiCharge chargeSlots;
    private final double tierPower;
    @GuiSynced
    public int storage;
    @GuiSynced
    protected GenerationState active;
    protected int ticker;
    protected boolean canRain;
    protected boolean hasSky;
    private boolean addedToEnet;
    
    public TileEntitySolarPanel(final SolarConfig config) {
        this(config.dayPower, config.nightPower, config.storage, config.tier);
    }
    
    public TileEntitySolarPanel(final int dayPower, final int nightPower, final int storage, final int tier) {
        this.active = GenerationState.NONE;
        this.dayPower = dayPower;
        this.nightPower = nightPower;
        this.maxStorage = storage;
        this.tier = tier;
        this.tierPower = EnergyNet.instance.getPowerFromTier(tier);
        this.chargeSlots = new InvSlotMultiCharge(this, tier, 4, InvSlot.Access.IO);
    }
    
    protected void onLoaded() {
        super.onLoaded();
        if (!this.field_145850_b.field_72995_K) {
            this.addedToEnet = !MinecraftForge.EVENT_BUS.post((Event)new EnergyTileLoadEvent((IEnergyTile)this));
            this.canRain = (this.field_145850_b.func_180494_b(this.field_174879_c).func_76738_d() || this.field_145850_b.func_180494_b(this.field_174879_c).func_76727_i() > 0.0f);
            this.hasSky = !this.field_145850_b.field_73011_w.func_177495_o();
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
        this.storage = nbt.func_74762_e("storage");
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("storage", this.storage);
        return nbt;
    }
    
    protected void updateEntityServer() {
        super.updateEntityServer();
        if (this.ticker++ % this.tickRate() == 0) {
            this.checkTheSky();
        }
        switch (this.active) {
            case DAY: {
                this.tryGenerateEnergy(this.dayPower);
                break;
            }
            case NIGHT: {
                this.tryGenerateEnergy(this.nightPower);
                break;
            }
        }
        if (this.storage > 0) {
            this.storage -= (int)this.chargeSlots.charge(this.storage);
        }
    }
    
    protected int tickRate() {
        return 128;
    }
    
    public void checkTheSky() {
        if (this.hasSky && this.field_145850_b.func_175710_j(this.field_174879_c.func_177984_a())) {
            if (this.field_145850_b.func_72935_r() && (!this.canRain || (!this.field_145850_b.func_72896_J() && !this.field_145850_b.func_72911_I()))) {
                this.active = GenerationState.DAY;
            }
            else {
                this.active = GenerationState.NIGHT;
            }
        }
        else {
            this.active = GenerationState.NONE;
        }
    }
    
    public void tryGenerateEnergy(final int amount) {
        if (this.storage + amount <= this.maxStorage) {
            this.storage += amount;
        }
        else {
            this.storage = this.maxStorage;
        }
    }
    
    public boolean emitsEnergyTo(final IEnergyAcceptor receiver, final EnumFacing side) {
        return true;
    }
    
    public int getSourceTier() {
        return this.tier;
    }
    
    public double getOfferedEnergy() {
        return (this.storage < this.tierPower) ? this.storage : this.tierPower;
    }
    
    public void drawEnergy(final double amount) {
        this.storage -= (int)amount;
    }
    
    @SideOnly(Side.CLIENT)
    public void addInformation(final ItemStack stack, final List<String> tooltip, final ITooltipFlag advanced) {
        super.addInformation(stack, (List)tooltip, advanced);
        tooltip.add(Localization.translate("ic2.item.tooltip.PowerTier", new Object[] { this.tier }));
    }
    
    public ContainerBase<? extends TileEntitySolarPanel> getGuiContainer(final EntityPlayer player) {
        return (ContainerBase<? extends TileEntitySolarPanel>)DynamicContainer.create((IInventory)this, player, GuiParser.parse(this.teBlock));
    }
    
    @SideOnly(Side.CLIENT)
    public GuiScreen getGui(final EntityPlayer player, final boolean isAdmin) {
        return (GuiScreen)BackgroundlessDynamicGUI.create(this, player, GuiParser.parse(this.teBlock));
    }
    
    public void onGuiClosed(final EntityPlayer player) {
    }
    
    public double getGuiValue(final String name) {
        if ("progress".equals(name)) {
            return this.storage / (double)this.maxStorage;
        }
        throw new IllegalArgumentException("Unexpected GUI value requested: " + name);
    }
    
    public boolean getGuiState(final String name) {
        if ("sunlight".equals(name)) {
            return this.active == GenerationState.DAY;
        }
        if ("moonlight".equals(name)) {
            return this.active == GenerationState.NIGHT;
        }
        return super.getGuiState(name);
    }
    
    public String getMaxOutput() {
        return String.format("%s %.0f %s", Localization.translate("advanced_solar_panels.gui.maxOutput"), EnergyNet.instance.getPowerFromTier(this.tier), Localization.translate("ic2.generic.text.EUt"));
    }
    
    public String getOutput() {
        switch (this.active) {
            case DAY: {
                return String.format("%s %d %s", Localization.translate("advanced_solar_panels.gui.generating"), this.dayPower, Localization.translate("ic2.generic.text.EUt"));
            }
            case NIGHT: {
                return String.format("%s %d %s", Localization.translate("advanced_solar_panels.gui.generating"), this.nightPower, Localization.translate("ic2.generic.text.EUt"));
            }
            default: {
                return String.format("%s 0 %s", Localization.translate("advanced_solar_panels.gui.generating"), Localization.translate("ic2.generic.text.EUt"));
            }
        }
    }
    
    public enum GenerationState
    {
        NONE, 
        NIGHT, 
        DAY;
    }
    
    public static final class SolarConfig
    {
        public final int dayPower;
        public final int nightPower;
        final int storage;
        final int tier;
        
        public SolarConfig(final int dayPower, final int nightPower, final int storage, final int tier) {
            this.dayPower = dayPower;
            this.nightPower = nightPower;
            this.storage = storage;
            this.tier = tier;
        }
    }
}
