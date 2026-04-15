// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.matrix;

import io.netty.buffer.ByteBuf;
import mekanism.api.TileNetworkList;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import mekanism.common.tile.TileEntityInductionProvider;
import mekanism.common.tile.TileEntityInductionCell;
import java.util.HashSet;
import mekanism.api.Coord4D;
import java.util.Set;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import mekanism.common.multiblock.SynchronizedData;

public class SynchronizedMatrixData extends SynchronizedData<SynchronizedMatrixData>
{
    private NonNullList<ItemStack> inventory;
    private Set<Coord4D> providers;
    private Set<Coord4D> cells;
    private double queuedOutput;
    private double queuedInput;
    private double lastOutput;
    private double lastInput;
    private double cachedTotal;
    private double transferCap;
    private double storageCap;
    private int clientProviders;
    private int clientCells;
    
    public SynchronizedMatrixData() {
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
        this.providers = new HashSet<Coord4D>();
        this.cells = new HashSet<Coord4D>();
    }
    
    @Override
    public NonNullList<ItemStack> getInventory() {
        return this.inventory;
    }
    
    public void setInventory(final NonNullList<ItemStack> inventory) {
        this.inventory = inventory;
    }
    
    public void addCell(final Coord4D coord, final TileEntityInductionCell cell) {
        this.cells.add(coord);
        this.storageCap += cell.tier.getMaxEnergy();
        this.cachedTotal += cell.getEnergy();
    }
    
    public void addProvider(final Coord4D coord, final TileEntityInductionProvider provider) {
        this.providers.add(coord);
        this.transferCap += provider.tier.getOutput();
    }
    
    public double getEnergyPostQueue() {
        return this.cachedTotal + this.queuedInput - this.queuedOutput;
    }
    
    public void tick(final World world) {
        final double lastChange = this.queuedInput - this.queuedOutput;
        if (lastChange < 0.0) {
            this.removeEnergy(world, -lastChange);
        }
        else if (lastChange > 0.0) {
            this.addEnergy(world, lastChange);
        }
        this.cachedTotal += lastChange;
        this.lastInput = this.queuedInput;
        this.queuedInput = 0.0;
        this.lastOutput = this.queuedOutput;
        this.queuedOutput = 0.0;
    }
    
    public double queueEnergyAddition(double energy, final boolean simulate) {
        if (energy < 0.0) {
            return this.queueEnergyRemoval(-energy, simulate);
        }
        final double remainingInput = this.getRemainingInput();
        if (energy > remainingInput) {
            energy = remainingInput;
        }
        final double availableEnergy = this.storageCap - this.getEnergyPostQueue();
        if (energy > availableEnergy) {
            energy = availableEnergy;
        }
        if (!simulate) {
            this.queuedInput += energy;
        }
        return energy;
    }
    
    public double queueEnergyRemoval(double energy, final boolean simulate) {
        if (energy < 0.0) {
            return this.queueEnergyAddition(-energy, simulate);
        }
        final double remainingOutput = this.getRemainingOutput();
        if (energy > remainingOutput) {
            energy = remainingOutput;
        }
        final double availableEnergy = this.getEnergyPostQueue();
        if (energy > availableEnergy) {
            energy = availableEnergy;
        }
        if (!simulate) {
            this.queuedOutput += energy;
        }
        return energy;
    }
    
    public void queueSetEnergy(double energy) {
        if (energy > this.storageCap) {
            energy = this.storageCap;
        }
        final double difference = energy - this.getEnergyPostQueue();
        if (difference != 0.0) {
            this.queueEnergyAddition(difference, false);
        }
    }
    
    private void addEnergy(final World world, double energy) {
        for (final Coord4D coord : this.cells) {
            final TileEntity tile = coord.getTileEntity((IBlockAccess)world);
            if (tile instanceof TileEntityInductionCell) {
                final TileEntityInductionCell cell = (TileEntityInductionCell)tile;
                final double cellEnergy = cell.getEnergy();
                final double cellMax = cell.getMaxEnergy();
                if (cellEnergy >= cellMax) {
                    continue;
                }
                final double cellSpace = cellMax - cellEnergy;
                if (cellSpace >= energy) {
                    cell.setEnergy(cellEnergy + energy);
                    MekanismUtils.saveChunk(cell);
                    break;
                }
                cell.setEnergy(cellMax);
                energy -= cellSpace;
                MekanismUtils.saveChunk(cell);
            }
        }
    }
    
    private void removeEnergy(final World world, double energy) {
        for (final Coord4D coord : this.cells) {
            final TileEntity tile = coord.getTileEntity((IBlockAccess)world);
            if (tile instanceof TileEntityInductionCell) {
                final TileEntityInductionCell cell = (TileEntityInductionCell)tile;
                final double cellEnergy = cell.getEnergy();
                if (cellEnergy == 0.0) {
                    continue;
                }
                if (cellEnergy >= energy) {
                    cell.setEnergy(cellEnergy - energy);
                    MekanismUtils.saveChunk(cell);
                    break;
                }
                cell.setEnergy(0.0);
                energy -= cellEnergy;
                MekanismUtils.saveChunk(cell);
            }
        }
    }
    
    public TileNetworkList addStructureData(final TileNetworkList data) {
        data.add((Object)this.cachedTotal);
        data.add((Object)this.storageCap);
        data.add((Object)this.transferCap);
        data.add((Object)this.lastInput);
        data.add((Object)this.lastOutput);
        data.add((Object)this.volWidth);
        data.add((Object)this.volHeight);
        data.add((Object)this.volLength);
        data.add((Object)this.cells.size());
        data.add((Object)this.providers.size());
        return data;
    }
    
    public void readStructureData(final ByteBuf dataStream) {
        this.cachedTotal = dataStream.readDouble();
        this.storageCap = dataStream.readDouble();
        this.transferCap = dataStream.readDouble();
        this.lastInput = dataStream.readDouble();
        this.lastOutput = dataStream.readDouble();
        this.volWidth = dataStream.readInt();
        this.volHeight = dataStream.readInt();
        this.volLength = dataStream.readInt();
        this.clientCells = dataStream.readInt();
        this.clientProviders = dataStream.readInt();
    }
    
    public double getStorageCap() {
        return this.storageCap;
    }
    
    public double getTransferCap() {
        return this.transferCap;
    }
    
    public double getEnergy() {
        return this.cachedTotal;
    }
    
    public double getLastInput() {
        return this.lastInput;
    }
    
    public double getLastOutput() {
        return this.lastOutput;
    }
    
    public double getRemainingInput() {
        return this.transferCap - this.queuedInput;
    }
    
    public double getRemainingOutput() {
        return this.transferCap - this.queuedOutput;
    }
    
    public int getCellCount() {
        return this.cells.isEmpty() ? this.clientCells : this.cells.size();
    }
    
    public int getProviderCount() {
        return this.providers.isEmpty() ? this.clientProviders : this.providers.size();
    }
}
