// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.energy;

import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import java.util.Iterator;
import cofh.thermaldynamics.multiblock.IGridTile;
import net.minecraft.world.World;
import cofh.thermaldynamics.ThermalDynamics;
import cofh.redstoneflux.impl.EnergyStorage;
import cofh.thermaldynamics.multiblock.MultiBlockGridTracking;

public class GridEnergy extends MultiBlockGridTracking<DuctUnitEnergy>
{
    public static final int XFER_BASE = 1000;
    public static final int XFER_MIN = 100;
    public static final int XFER_MAX = 10000;
    public static int[] CAPACITY;
    public static int[] XFER;
    public final EnergyStorage myStorage;
    private final int transferLimit;
    private final int capacity;
    private int currentEnergy;
    private int extraEnergy;
    
    public static void initialize() {
        final String category = "Duct.Energy";
        int xfer = 1000;
        final String comment = "Adjust this value to change the amount of Energy (in RF/t) that can be received by a Leadstone Fluxduct. This base value will scale with duct level.";
        xfer = ThermalDynamics.CONFIG.getConfiguration().getInt("BaseTransfer", category, xfer, 100, 10000, comment);
        for (int i = 0; i < GridEnergy.CAPACITY.length; ++i) {
            final int[] capacity = GridEnergy.CAPACITY;
            final int n = i;
            capacity[n] *= xfer;
            final int[] xfer2 = GridEnergy.XFER;
            final int n2 = i;
            xfer2[n2] *= xfer;
        }
    }
    
    public GridEnergy(final World world, final int transferLimit, final int capacity) {
        super(world);
        this.currentEnergy = 0;
        this.extraEnergy = 0;
        this.transferLimit = transferLimit;
        this.capacity = capacity;
        this.myStorage = new EnergyStorage(this.capacity, this.transferLimit) {
            public int receiveEnergy(final int maxReceive, final boolean simulate) {
                return GridEnergy.this.trackIn(super.receiveEnergy(maxReceive, simulate), simulate);
            }
            
            public int extractEnergy(final int maxExtract, final boolean simulate) {
                return GridEnergy.this.trackOut(super.extractEnergy(maxExtract, simulate), simulate);
            }
        };
    }
    
    @Override
    public void addNode(final DuctUnitEnergy aMultiBlock) {
        super.addNode(aMultiBlock);
        if (aMultiBlock.getEnergyForGrid() > 0) {
            this.myStorage.modifyEnergyStored(aMultiBlock.getEnergyForGrid());
        }
    }
    
    @Override
    public void balanceGrid() {
        this.myStorage.setCapacity(this.nodeSet.size() * this.capacity);
    }
    
    @Override
    public void destroyNode(final IGridTile node) {
        if (node.isNode()) {
            ((DuctUnitEnergy)node).setEnergyForGrid(this.getNodeShare((DuctUnitEnergy)node));
        }
        super.destroyNode(node);
    }
    
    @Override
    public void removeBlock(final DuctUnitEnergy oldBlock) {
        if (oldBlock.isNode()) {
            oldBlock.setEnergyForGrid(this.getNodeShare(oldBlock));
        }
        super.removeBlock(oldBlock);
    }
    
    @Override
    public void tickGrid() {
        super.tickGrid();
        if (!this.nodeSet.isEmpty() && this.myStorage.getEnergyStored() > 0) {
            this.currentEnergy = this.myStorage.getEnergyStored() / this.nodeSet.size();
            this.extraEnergy = this.myStorage.getEnergyStored() % this.nodeSet.size();
            for (final IGridTile m : this.nodeSet) {
                if (!m.tickPass(0)) {
                    break;
                }
                if (m.getGrid() == null) {
                    break;
                }
            }
        }
    }
    
    @Override
    public boolean canAddBlock(final IGridTile aBlock) {
        return aBlock instanceof DuctUnitEnergy && ((DuctUnitEnergy)aBlock).getTransferLimit() == this.transferLimit;
    }
    
    @Override
    public boolean canGridsMerge(final MultiBlockGrid grid) {
        return super.canGridsMerge(grid) && ((GridEnergy)grid).transferLimit == this.transferLimit;
    }
    
    @Override
    protected int getLevel() {
        return this.myStorage.getEnergyStored();
    }
    
    @Override
    protected String getUnit() {
        return "RF";
    }
    
    public void useEnergy(final int energyUsed) {
        this.myStorage.extractEnergy(energyUsed, false);
        if (energyUsed > this.currentEnergy) {
            this.extraEnergy -= energyUsed - this.currentEnergy;
            this.extraEnergy = Math.max(0, this.extraEnergy);
        }
    }
    
    public boolean isPowered() {
        return this.myStorage.getEnergyStored() > 0;
    }
    
    public int getNodeShare(final DuctUnitEnergy ductEnergy) {
        return (this.nodeSet.size() == 1) ? this.myStorage.getEnergyStored() : (this.isFirstMultiblock(ductEnergy) ? (this.myStorage.getEnergyStored() / this.nodeSet.size() + this.myStorage.getEnergyStored() % this.nodeSet.size()) : (this.myStorage.getEnergyStored() / this.nodeSet.size()));
    }
    
    public int getSendableEnergy() {
        return Math.min(this.myStorage.getMaxExtract(), (this.currentEnergy == 0) ? this.extraEnergy : this.currentEnergy);
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        return this.myStorage.receiveEnergy(maxReceive, simulate);
    }
    
    static {
        GridEnergy.CAPACITY = new int[] { 5, 20, 45, 80, 125, 0 };
        GridEnergy.XFER = new int[] { 1, 4, 9, 16, 25, 0 };
    }
}
