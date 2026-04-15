// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.entangloporter;

import mekanism.common.tier.GasTankTier;
import mekanism.common.tier.FluidTankTier;
import mekanism.common.util.TileUtils;
import mekanism.api.TileNetworkList;
import mekanism.common.config.MekanismConfig;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import java.util.UUID;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import mekanism.api.gas.GasTank;
import net.minecraftforge.fluids.FluidTank;
import java.util.function.Supplier;
import mekanism.common.frequency.Frequency;

public class InventoryFrequency extends Frequency
{
    public static final String ENTANGLOPORTER = "Entangloporter";
    private static final Supplier<FluidTank> FLUID_TANK_SUPPLIER;
    private static final Supplier<GasTank> GAS_TANK_SUPPLIER;
    public double storedEnergy;
    public FluidTank storedFluid;
    public GasTank storedGas;
    public NonNullList<ItemStack> inventory;
    public double temperature;
    
    public InventoryFrequency(final String n, final UUID uuid) {
        super(n, uuid);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(1, (Object)ItemStack.field_190927_a);
        this.storedFluid = InventoryFrequency.FLUID_TANK_SUPPLIER.get();
        this.storedGas = InventoryFrequency.GAS_TANK_SUPPLIER.get();
    }
    
    public InventoryFrequency(final NBTTagCompound nbtTags) {
        super(nbtTags);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(1, (Object)ItemStack.field_190927_a);
    }
    
    public InventoryFrequency(final ByteBuf dataStream) {
        super(dataStream);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(1, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void write(final NBTTagCompound nbtTags) {
        super.write(nbtTags);
        nbtTags.func_74780_a("storedEnergy", this.storedEnergy);
        if (this.storedFluid.getFluid() != null) {
            nbtTags.func_74782_a("storedFluid", (NBTBase)this.storedFluid.writeToNBT(new NBTTagCompound()));
        }
        if (this.storedGas.getGas() != null) {
            nbtTags.func_74782_a("storedGas", (NBTBase)this.storedGas.write(new NBTTagCompound()));
        }
        final NBTTagList tagList = new NBTTagList();
        for (int slotCount = 0; slotCount < 1; ++slotCount) {
            if (!((ItemStack)this.inventory.get(slotCount)).func_190926_b()) {
                final NBTTagCompound tagCompound = new NBTTagCompound();
                tagCompound.func_74774_a("Slot", (byte)slotCount);
                ((ItemStack)this.inventory.get(slotCount)).func_77955_b(tagCompound);
                tagList.func_74742_a((NBTBase)tagCompound);
            }
        }
        nbtTags.func_74782_a("Items", (NBTBase)tagList);
        nbtTags.func_74780_a("temperature", this.temperature);
    }
    
    @Override
    protected void read(final NBTTagCompound nbtTags) {
        super.read(nbtTags);
        this.storedFluid = InventoryFrequency.FLUID_TANK_SUPPLIER.get();
        this.storedGas = InventoryFrequency.GAS_TANK_SUPPLIER.get();
        this.storedEnergy = nbtTags.func_74769_h("storedEnergy");
        if (nbtTags.func_74764_b("storedFluid")) {
            this.storedFluid.readFromNBT(nbtTags.func_74775_l("storedFluid"));
        }
        if (nbtTags.func_74764_b("storedGas")) {
            this.storedGas.read(nbtTags.func_74775_l("storedGas"));
            this.storedGas.setMaxGas(MekanismConfig.current().general.quantumEntangloporterGasBuffer.val());
        }
        final NBTTagList tagList = nbtTags.func_150295_c("Items", 10);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
        for (int tagCount = 0; tagCount < tagList.func_74745_c(); ++tagCount) {
            final NBTTagCompound tagCompound = tagList.func_150305_b(tagCount);
            final byte slotID = tagCompound.func_74771_c("Slot");
            if (slotID == 0) {
                this.inventory.set((int)slotID, (Object)new ItemStack(tagCompound));
            }
        }
        this.temperature = nbtTags.func_74769_h("temperature");
    }
    
    @Override
    public void write(final TileNetworkList data) {
        super.write(data);
        data.add((Object)this.storedEnergy);
        TileUtils.addTankData(data, this.storedFluid);
        TileUtils.addTankData(data, this.storedGas);
        data.add((Object)this.temperature);
    }
    
    @Override
    protected void read(final ByteBuf dataStream) {
        super.read(dataStream);
        this.storedFluid = new FluidTank(FluidTankTier.ULTIMATE.getOutput());
        this.storedGas = new GasTank(GasTankTier.ULTIMATE.getOutput());
        this.storedEnergy = dataStream.readDouble();
        TileUtils.readTankData(dataStream, this.storedFluid);
        TileUtils.readTankData(dataStream, this.storedGas);
        this.temperature = dataStream.readDouble();
    }
    
    static {
        FLUID_TANK_SUPPLIER = (() -> new FluidTank(MekanismConfig.current().general.quantumEntangloporterFluidBuffer.val()));
        GAS_TANK_SUPPLIER = (() -> new GasTank(MekanismConfig.current().general.quantumEntangloporterGasBuffer.val()));
    }
}
