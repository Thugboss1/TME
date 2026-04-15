// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.tiles;

import forestry.energy.gui.ContainerEngineElectric;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.energy.gui.GuiEngineElectric;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.circuits.CircuitSocketType;
import forestry.api.circuits.ICircuitSocketType;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import forestry.api.core.IErrorLogic;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import forestry.core.tiles.TemperatureState;
import javax.annotation.Nonnull;
import forestry.api.circuits.ICircuitBoard;
import net.minecraft.item.ItemStack;
import forestry.api.circuits.ChipsetManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import forestry.modules.ModuleHelper;
import forestry.core.inventory.IInventoryAdapter;
import forestry.energy.inventory.InventoryEngineElectric;
import javax.annotation.Nullable;
import ic2.api.energy.prefab.BasicSink;
import forestry.core.inventory.InventoryAdapter;
import forestry.core.network.IStreamableGui;
import net.minecraft.inventory.IInventory;
import forestry.core.circuits.ISocketable;
import forestry.core.tiles.TileEngine;

public class TileEngineElectric extends TileEngine implements ISocketable, IInventory, IStreamableGui
{
    private final InventoryAdapter sockets;
    private final EuConfig euConfig;
    @Nullable
    private BasicSink ic2EnergySink;
    
    public TileEngineElectric() {
        super("engine.tin", 3000, 100000);
        this.sockets = new InventoryAdapter(1, "sockets");
        this.euConfig = new EuConfig();
        this.setInternalInventory(new InventoryEngineElectric(this));
        if (ModuleHelper.isModuleEnabled("forestry_compat", "industrialcraft2")) {
            this.ic2EnergySink = new BasicSink((TileEntity)this, (double)this.euConfig.euStorage, 4);
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        if (this.ic2EnergySink != null) {
            this.ic2EnergySink.readFromNBT(nbttagcompound);
        }
        this.sockets.readFromNBT(nbttagcompound);
        final ItemStack chip = this.sockets.func_70301_a(0);
        if (chip != null) {
            final ICircuitBoard chipset = ChipsetManager.circuitRegistry.getCircuitBoard(chip);
            if (chipset != null) {
                chipset.onLoad(this);
            }
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        if (this.ic2EnergySink != null) {
            this.ic2EnergySink.writeToNBT(nbttagcompound);
        }
        this.sockets.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    public void onChunkUnload() {
        if (this.ic2EnergySink != null) {
            this.ic2EnergySink.onChunkUnload();
        }
        super.onChunkUnload();
    }
    
    public void func_145843_s() {
        if (this.ic2EnergySink != null) {
            this.ic2EnergySink.invalidate();
        }
        super.func_145843_s();
    }
    
    public int dissipateHeat() {
        if (this.heat <= 0) {
            return 0;
        }
        int loss = 0;
        if (!this.isBurning() || !this.isRedstoneActivated()) {
            ++loss;
        }
        final TemperatureState tempState = this.getTemperatureState();
        if (tempState == TemperatureState.OVERHEATING || tempState == TemperatureState.OPERATING_TEMPERATURE) {
            ++loss;
        }
        this.heat -= loss;
        return loss;
    }
    
    public int generateHeat() {
        int gain = 0;
        if (this.isRedstoneActivated() && this.isBurning()) {
            ++gain;
            if (this.energyManager.getEnergyStored() / (double)this.energyManager.getMaxEnergyStored() > 0.5) {
                ++gain;
            }
        }
        this.addHeat(gain);
        return gain;
    }
    
    public void updateServerSide() {
        final IErrorLogic errorLogic = this.getErrorLogic();
        if (errorLogic.setCondition(this.ic2EnergySink == null, EnumErrorCode.NO_ENERGY_NET)) {
            return;
        }
        this.ic2EnergySink.update();
        super.updateServerSide();
        if (this.forceCooldown) {
            return;
        }
        if (this.func_70301_a(0) != null) {
            this.replenishFromBattery(0);
        }
        if (!this.updateOnInterval(80)) {
            return;
        }
        final boolean canUseEnergy = this.ic2EnergySink.canUseEnergy((double)this.euConfig.euForCycle);
        errorLogic.setCondition(!canUseEnergy, EnumErrorCode.NO_FUEL);
    }
    
    public void burn() {
        this.currentOutput = 0;
        if (!this.isRedstoneActivated()) {
            return;
        }
        if (this.ic2EnergySink.useEnergy((double)this.euConfig.euForCycle)) {
            this.currentOutput = this.euConfig.rfPerCycle;
            this.energyManager.generateEnergy(this.euConfig.rfPerCycle);
            this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
        }
    }
    
    private void replenishFromBattery(final int slot) {
        if (!this.isRedstoneActivated()) {
            return;
        }
        this.ic2EnergySink.discharge(this.func_70301_a(slot), (double)(this.euConfig.euForCycle * 3));
    }
    
    @Override
    protected boolean isBurning() {
        return this.mayBurn() && this.ic2EnergySink != null && this.ic2EnergySink.canUseEnergy((double)this.euConfig.euForCycle);
    }
    
    public int getStorageScaled(final int i) {
        if (this.ic2EnergySink == null) {
            return 0;
        }
        return Math.min(i, (int)(this.ic2EnergySink.getEnergyStored() * i / this.ic2EnergySink.getCapacity()));
    }
    
    @Override
    public void writeGuiData(final PacketBufferForestry data) {
        super.writeGuiData(data);
        this.sockets.writeData(data);
        final boolean hasIc2EnergySink = this.ic2EnergySink != null;
        data.writeBoolean(hasIc2EnergySink);
        if (hasIc2EnergySink) {
            data.func_150787_b((int)this.ic2EnergySink.getEnergyStored());
        }
    }
    
    @Override
    public void readGuiData(final PacketBufferForestry data) throws IOException {
        super.readGuiData(data);
        this.sockets.readData(data);
        final boolean hasIc2EnergySink = data.readBoolean();
        if (hasIc2EnergySink) {
            final int energyStored = data.func_150792_a();
            this.ic2EnergySink.setEnergyStored((double)energyStored);
        }
    }
    
    public void changeEnergyConfig(final int euChange, final int rfChange, final int storageChange) {
        final EuConfig euConfig = this.euConfig;
        euConfig.euForCycle += euChange;
        final EuConfig euConfig2 = this.euConfig;
        euConfig2.rfPerCycle += rfChange;
        final EuConfig euConfig3 = this.euConfig;
        euConfig3.euStorage += storageChange;
        if (this.ic2EnergySink != null) {
            this.ic2EnergySink.setCapacity((double)this.euConfig.euStorage);
        }
    }
    
    @Override
    public int getSocketCount() {
        return this.sockets.func_70302_i_();
    }
    
    @Override
    public ItemStack getSocket(final int slot) {
        return this.sockets.func_70301_a(slot);
    }
    
    @Override
    public void setSocket(final int slot, final ItemStack stack) {
        if (!stack.func_190926_b() && !ChipsetManager.circuitRegistry.isChipset(stack)) {
            return;
        }
        if (!this.sockets.func_70301_a(slot).func_190926_b() && ChipsetManager.circuitRegistry.isChipset(this.sockets.func_70301_a(slot))) {
            final ICircuitBoard chipset = ChipsetManager.circuitRegistry.getCircuitBoard(this.sockets.func_70301_a(slot));
            if (chipset != null) {
                chipset.onRemoval(this);
            }
        }
        this.sockets.func_70299_a(slot, stack);
        if (stack.func_190926_b()) {
            return;
        }
        final ICircuitBoard chipset = ChipsetManager.circuitRegistry.getCircuitBoard(stack);
        if (chipset != null) {
            chipset.onInsertion(this);
        }
    }
    
    @Override
    public ICircuitSocketType getSocketType() {
        return CircuitSocketType.ELECTRIC_ENGINE;
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiEngineElectric(player.field_71071_by, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerEngineElectric(player.field_71071_by, this);
    }
    
    protected static class EuConfig
    {
        public int euForCycle;
        public int rfPerCycle;
        public int euStorage;
        
        public EuConfig() {
            this.euForCycle = 5;
            this.rfPerCycle = 20;
            this.euStorage = 10;
        }
    }
}
