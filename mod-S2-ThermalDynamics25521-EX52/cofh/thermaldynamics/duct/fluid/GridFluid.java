// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.fluid;

import cofh.core.network.PacketBase;
import cofh.core.network.PacketHandler;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.world.WorldServer;
import javax.annotation.Nullable;
import cofh.core.util.helpers.FluidHelper;
import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import cofh.thermaldynamics.multiblock.IGridTile;
import java.util.Iterator;
import com.google.common.collect.Iterables;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import java.util.List;
import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidStack;
import cofh.core.util.TimeTracker;
import cofh.core.util.ChunkCoord;
import java.util.HashSet;
import cofh.thermaldynamics.multiblock.MultiBlockGridTracking;

public class GridFluid extends MultiBlockGridTracking<DuctUnitFluid>
{
    public final FluidTankGrid myTank;
    public int toDistribute;
    public boolean doesPassiveTicking;
    int numStorable;
    public HashSet<ChunkCoord> chunks;
    TimeTracker myTracker;
    boolean recentRenderUpdate;
    int renderFluidLevel;
    FluidStack myRenderFluid;
    
    public GridFluid(final World world) {
        super(world);
        this.myTank = new FluidTankGrid(1000, this);
        this.toDistribute = 0;
        this.doesPassiveTicking = false;
        this.numStorable = -1;
        this.myTracker = new TimeTracker();
        this.recentRenderUpdate = false;
        this.renderFluidLevel = 0;
        this.myRenderFluid = null;
    }
    
    @Override
    public void addBlock(final DuctUnitFluid aMultiBlock) {
        super.addBlock(aMultiBlock);
        if (aMultiBlock.getFluidForGrid() != null) {
            if (this.myTank.getFluid() == null) {
                this.myTank.setFluid(aMultiBlock.getFluidForGrid());
            }
            else {
                this.myTank.fill(aMultiBlock.getFluidForGrid(), true);
            }
            aMultiBlock.setFluidForGrid(null);
            this.recentRenderUpdate = true;
        }
        if (this.renderFluidLevel != 0) {
            aMultiBlock.updateFluid();
        }
    }
    
    @Override
    public void addInfo(final List<ITextComponent> info, final EntityPlayer player, final boolean debug) {
        super.addInfo(info, player, debug);
        final FluidStack fluid = this.getFluid();
        if (fluid != null) {
            if (this instanceof GridFluidSuper) {
                this.addInfo(info, "fluidThroughput", new TextComponentTranslation("info.thermaldynamics.filter.zeroRetainSize", new Object[0]));
            }
            else {
                this.addInfo(info, "fluidThroughput", this.myTank.fluidThroughput);
            }
        }
    }
    
    @Override
    public void balanceGrid() {
        this.reworkNumberStorableDucts();
        this.myTank.setCapacity(this.size() * this.myTank.fluidPerDuct);
    }
    
    @Override
    public void onMajorGridChange() {
        super.onMajorGridChange();
        this.numStorable = -1;
        this.chunks = null;
    }
    
    @Override
    public void onMinorGridChange() {
        super.onMinorGridChange();
        this.numStorable = -1;
    }
    
    @Override
    protected int getLevel() {
        return this.myTank.getFluidAmount();
    }
    
    @Override
    protected String getUnit() {
        return "mB";
    }
    
    protected int getStorableNumberDucts() {
        int numBalancable = this.numStorable;
        if (numBalancable == -1) {
            numBalancable = this.reworkNumberStorableDucts();
        }
        return numBalancable;
    }
    
    private int reworkNumberStorableDucts() {
        int numBalancable = 0;
        for (final DuctUnitFluid duct : Iterables.concat((Iterable)this.nodeSet, (Iterable)this.idleSet)) {
            if (duct.canStoreFluid()) {
                ++numBalancable;
            }
        }
        return this.numStorable = numBalancable;
    }
    
    public float getThroughPutModifier() {
        return 1.0f;
    }
    
    public int getMaxFluidPerDuct() {
        return 3000;
    }
    
    @Override
    public void destroyNode(final IGridTile node) {
        if (this.hasValidFluid()) {
            ((DuctUnitFluid)node).setFluidForGrid(this.getNodeShare((DuctUnitFluid)node));
        }
        super.destroyNode(node);
    }
    
    @Override
    public void tickGrid() {
        super.tickGrid();
        if (this.worldGrid.worldObj.func_82737_E() % 4L == 0L) {
            this.updateAllRenders();
        }
        if (this.myTank.getFluid() != null && this.nodeSet.size() > 0) {
            this.toDistribute = Math.min(this.myTank.getFluidAmount() / this.size(), this.getFluidThroughput());
            if (this.toDistribute <= 0) {
                this.toDistribute = Math.min(this.myTank.getFluidAmount() % this.size(), this.getFluidThroughput());
            }
            if (this.toDistribute > 0) {
                for (final DuctUnitFluid m : this.nodeSet) {
                    if (!m.tickPass(0)) {
                        break;
                    }
                    if (m.getGrid() == null) {
                        break;
                    }
                }
            }
        }
        if (!this.nodeSet.isEmpty()) {
            for (final DuctUnitFluid m : this.nodeSet) {
                if (!m.tickPass(1)) {
                    break;
                }
                if (m.getGrid() == null) {
                    break;
                }
            }
        }
        if (this.doesPassiveTicking) {
            if (!this.nodeSet.isEmpty()) {
                for (final DuctUnitFluid m : this.nodeSet) {
                    if (!m.tickPass(2)) {
                        break;
                    }
                    if (m.getGrid() == null) {
                        break;
                    }
                }
            }
            if (!this.idleSet.isEmpty()) {
                for (final DuctUnitFluid m : this.idleSet) {
                    if (!m.tickPass(2)) {
                        break;
                    }
                    if (m.getGrid() == null) {
                        break;
                    }
                }
            }
        }
    }
    
    @Override
    public void mergeGrids(final MultiBlockGrid<DuctUnitFluid> theGrid) {
        super.mergeGrids(theGrid);
        final GridFluid gridFluid = (GridFluid)theGrid;
        this.doesPassiveTicking = (this.doesPassiveTicking || gridFluid.doesPassiveTicking);
        this.myTank.fill(gridFluid.getFluid(), true);
        this.recentRenderUpdate = true;
    }
    
    @Override
    public boolean canAddBlock(final IGridTile aBlock) {
        return aBlock instanceof DuctUnitFluid && FluidHelper.isFluidEqualOrNull(((DuctUnitFluid)aBlock).getConnectionFluid(), this.myTank.getFluid());
    }
    
    @Override
    public boolean canGridsMerge(final MultiBlockGrid grid) {
        return super.canGridsMerge(grid) && FluidHelper.isFluidEqualOrNull(((GridFluid)grid).getFluid(), this.getFluid());
    }
    
    public int getFluidThroughput() {
        if (this.myTank.getFluid() == null) {
            return 100;
        }
        final int capacity = this.myTank.getCapacity();
        if (this.myTank.getFluid().amount >= capacity * 3 / 4) {
            return this.myTank.fluidThroughput;
        }
        if (this.myTank.getFluid().amount <= capacity / 4) {
            return this.myTank.fluidThroughput >> 1;
        }
        return (this.myTank.fluidThroughput >> 1) + (this.myTank.fluidThroughput >> 1) * (this.myTank.getFluid().amount - (capacity >> 2)) / (capacity >> 1);
    }
    
    public void fluidChanged() {
        this.balanceGrid();
    }
    
    @Nullable
    public FluidStack getNodeShare(final DuctUnitFluid duct) {
        if (!duct.canStoreFluid()) {
            return null;
        }
        final FluidStack fluid = this.myTank.getFluid();
        if (fluid == null) {
            return null;
        }
        final FluidStack toReturn = fluid.copy();
        toReturn.amount = this.getNodeAmount(duct);
        return (toReturn.amount > 0) ? toReturn : null;
    }
    
    public int getNodeAmount(final DuctUnitFluid duct) {
        if (!duct.canStoreFluid()) {
            return 0;
        }
        final int size = this.getStorableNumberDucts();
        if (size == 0) {
            return 0;
        }
        return (size == 1) ? this.myTank.getFluidAmount() : (this.isFirstMultiblock(duct) ? (this.myTank.getFluidAmount() / size + this.myTank.getFluidAmount() % size) : (this.myTank.getFluidAmount() / size));
    }
    
    public FluidStack getFluid() {
        return this.myTank.getFluid();
    }
    
    public boolean hasValidFluid() {
        return this.myTank.getFluid() != null;
    }
    
    public void buildMap() {
        this.chunks = new HashSet<ChunkCoord>();
        for (final DuctUnitFluid iMultiBlock : Iterables.concat((Iterable)this.nodeSet, (Iterable)this.idleSet)) {
            this.buildMapEntry(iMultiBlock);
        }
    }
    
    private void buildMapEntry(final DuctUnitFluid iMultiBlock) {
        this.chunks.add(new ChunkCoord(iMultiBlock.x() >> 4, iMultiBlock.z() >> 4));
    }
    
    public void updateAllRenders() {
        final int fl = this.renderFluidLevel;
        if (this.updateRender() && fl != this.renderFluidLevel) {
            if (this.myTank.getFluid() != null) {
                this.myRenderFluid = this.myTank.getFluid().copy();
                this.myRenderFluid.amount = this.renderFluidLevel;
            }
            else {
                this.myRenderFluid = null;
            }
            if (this.chunks == null) {
                this.buildMap();
            }
            if (this.worldGrid.worldObj instanceof WorldServer) {
                int ducts = 0;
                for (final DuctUnitFluid block : Iterables.concat((Iterable)this.nodeSet, (Iterable)this.idleSet)) {
                    if (!block.isOpaque()) {
                        ++ducts;
                        block.updateLighting();
                    }
                }
                if (ducts != 0) {
                    final PacketFluid packet = new PacketFluid(this, ducts);
                    final WorldServer dimension = (WorldServer)this.worldGrid.worldObj;
                    for (final EntityPlayer player : dimension.field_73010_i) {
                        for (final ChunkCoord chunk : this.chunks) {
                            final int dx = (chunk.chunkX - (MathHelper.floor(player.field_70165_t) >> 4)) * 16;
                            final int dz = (chunk.chunkZ - (MathHelper.floor(player.field_70161_v) >> 4)) * 16;
                            if (dx * dx + dz * dz <= 36864) {
                                PacketHandler.sendTo((PacketBase)packet, player);
                                break;
                            }
                        }
                    }
                }
            }
        }
    }
    
    public boolean updateRender() {
        if (this.recentRenderUpdate && this.myTracker.hasDelayPassed(this.worldGrid.worldObj, 96)) {
            this.recentRenderUpdate = false;
        }
        if (this.myTank.getFluid() != null && this.myTank.getCapacity() > 0) {
            final double fullPercent = 10000 * this.myTank.getFluid().amount / this.myTank.getCapacity();
            if (fullPercent >= 0.0 && fullPercent <= ((this.renderFluidLevel == 2) ? 500 : 700)) {
                this.renderFluidLevel = 1;
                return true;
            }
            if (fullPercent >= 500.0 && fullPercent <= ((this.renderFluidLevel == 3) ? 2000 : 2500)) {
                this.renderFluidLevel = 2;
                return true;
            }
            if (fullPercent >= 2000.0 && fullPercent <= ((this.renderFluidLevel == 4) ? 4000 : 4500)) {
                this.renderFluidLevel = 3;
                return true;
            }
            if (fullPercent >= 4000.0 && fullPercent <= ((this.renderFluidLevel == 5) ? 6000 : 6500)) {
                this.renderFluidLevel = 4;
                return true;
            }
            if (fullPercent >= 6000.0 && fullPercent <= ((this.renderFluidLevel == 6) ? 8000 : 8500)) {
                this.renderFluidLevel = 5;
                return true;
            }
            this.renderFluidLevel = 6;
            return true;
        }
        else {
            if (this.renderFluidLevel != 0 && !this.recentRenderUpdate) {
                this.renderFluidLevel = 0;
                this.recentRenderUpdate = true;
                this.myTracker.markTime(this.worldGrid.worldObj);
                return true;
            }
            return false;
        }
    }
    
    public FluidStack getRenderFluid() {
        return this.myRenderFluid;
    }
    
    public FluidStack getConnectionFluid() {
        final int fl = this.renderFluidLevel;
        if (this.updateRender() && fl != this.renderFluidLevel) {
            if (this.myTank.getFluid() != null) {
                this.myRenderFluid = this.myTank.getFluid().copy();
                this.myRenderFluid.amount = this.renderFluidLevel;
            }
            else {
                this.myRenderFluid = null;
            }
        }
        return this.myRenderFluid;
    }
    
    public int getRenderLevel() {
        return this.renderFluidLevel;
    }
    
    public static final class FluidRenderType
    {
        public static final byte EMPTY = 0;
        public static final byte LOW = 1;
        public static final byte LOW_MED = 2;
        public static final byte MEDIUM = 3;
        public static final byte MED_HIGH = 4;
        public static final byte HIGH = 5;
        public static final byte FULL = 6;
    }
}
