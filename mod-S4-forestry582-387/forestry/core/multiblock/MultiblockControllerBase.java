// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.multiblock;

import net.minecraft.tileentity.TileEntity;
import java.util.List;
import net.minecraft.world.chunk.IChunkProvider;
import java.util.LinkedList;
import net.minecraft.block.Block;
import forestry.core.utils.Translator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.chunk.Chunk;
import java.util.Set;
import java.util.Iterator;
import forestry.api.multiblock.IMultiblockController;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.util.math.Vec3i;
import forestry.core.utils.Log;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Collections;
import java.util.Collection;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import forestry.api.multiblock.IMultiblockComponent;
import java.util.HashSet;
import java.util.Random;
import net.minecraft.world.World;

public abstract class MultiblockControllerBase implements IMultiblockControllerInternal
{
    protected final World world;
    private static final Random rand;
    private int tickCount;
    protected AssemblyState assemblyState;
    protected HashSet<IMultiblockComponent> connectedParts;
    @Nullable
    private BlockPos referenceCoord;
    @Nullable
    private BlockPos minimumCoord;
    @Nullable
    private BlockPos maximumCoord;
    private boolean shouldCheckForDisconnections;
    @Nullable
    private MultiblockValidationException lastValidationException;
    
    protected MultiblockControllerBase(final World world) {
        this.tickCount = MultiblockControllerBase.rand.nextInt(256);
        this.world = world;
        this.connectedParts = new HashSet<IMultiblockComponent>();
        this.referenceCoord = null;
        this.assemblyState = AssemblyState.Disassembled;
        this.minimumCoord = null;
        this.maximumCoord = null;
        this.shouldCheckForDisconnections = true;
        this.lastValidationException = null;
    }
    
    @Override
    public Collection<IMultiblockComponent> getComponents() {
        return Collections.unmodifiableCollection((Collection<? extends IMultiblockComponent>)this.connectedParts);
    }
    
    protected abstract void onAttachedPartWithMultiblockData(final IMultiblockComponent p0, final NBTTagCompound p1);
    
    @Override
    public void attachBlock(final IMultiblockComponent part) {
        final BlockPos coord = part.getCoordinates();
        if (!this.connectedParts.add(part)) {
            Log.warning("[%s] Controller %s is double-adding part %d @ %s. This is unusual. If you encounter odd behavior, please tear down the machine and rebuild it.", this.world.field_72995_K ? "CLIENT" : "SERVER", this.hashCode(), part.hashCode(), coord);
        }
        final MultiblockLogic logic = (MultiblockLogic)part.getMultiblockLogic();
        logic.setController(this);
        this.onBlockAdded(part);
        if (logic.hasMultiblockSaveData()) {
            final NBTTagCompound savedData = logic.getMultiblockSaveData();
            this.onAttachedPartWithMultiblockData(part, savedData);
            logic.onMultiblockDataAssimilated();
        }
        if (this.referenceCoord == null) {
            this.referenceCoord = coord;
            logic.becomeMultiblockSaveDelegate();
        }
        else if (coord.compareTo((Vec3i)this.referenceCoord) < 0) {
            TileUtil.actOnTile((IBlockAccess)this.world, this.referenceCoord, IMultiblockComponent.class, tile -> {
                final MultiblockLogic teLogic = (MultiblockLogic)tile.getMultiblockLogic();
                teLogic.forfeitMultiblockSaveDelegate();
                return;
            });
            this.referenceCoord = coord;
            logic.becomeMultiblockSaveDelegate();
        }
        else {
            logic.forfeitMultiblockSaveDelegate();
        }
        if (this.minimumCoord != null) {
            if (coord.func_177958_n() < this.minimumCoord.func_177958_n()) {
                this.minimumCoord = new BlockPos(coord.func_177958_n(), this.minimumCoord.func_177956_o(), this.minimumCoord.func_177952_p());
            }
            if (coord.func_177956_o() < this.minimumCoord.func_177956_o()) {
                this.minimumCoord = new BlockPos(this.minimumCoord.func_177958_n(), coord.func_177956_o(), this.minimumCoord.func_177952_p());
            }
            if (coord.func_177952_p() < this.minimumCoord.func_177952_p()) {
                this.minimumCoord = new BlockPos(this.minimumCoord.func_177958_n(), this.minimumCoord.func_177956_o(), coord.func_177952_p());
            }
        }
        if (this.maximumCoord != null) {
            if (coord.func_177958_n() > this.maximumCoord.func_177958_n()) {
                this.maximumCoord = new BlockPos(coord.func_177958_n(), this.maximumCoord.func_177956_o(), this.maximumCoord.func_177952_p());
            }
            if (coord.func_177956_o() > this.maximumCoord.func_177956_o()) {
                this.maximumCoord = new BlockPos(this.maximumCoord.func_177958_n(), coord.func_177956_o(), this.maximumCoord.func_177952_p());
            }
            if (coord.func_177952_p() > this.maximumCoord.func_177952_p()) {
                this.maximumCoord = new BlockPos(this.maximumCoord.func_177958_n(), this.maximumCoord.func_177956_o(), coord.func_177952_p());
            }
        }
        MultiblockRegistry.addDirtyController(this.world, this);
    }
    
    protected abstract void onBlockAdded(final IMultiblockComponent p0);
    
    protected abstract void onBlockRemoved(final IMultiblockComponent p0);
    
    protected void onMachineAssembled() {
    }
    
    protected void onMachineRestored() {
    }
    
    protected void onMachinePaused() {
    }
    
    protected void onMachineDisassembled() {
    }
    
    private void onDetachBlock(final IMultiblockComponent part) {
        final MultiblockLogic logic = (MultiblockLogic)part.getMultiblockLogic();
        logic.setController(null);
        this.onBlockRemoved(part);
        logic.forfeitMultiblockSaveDelegate();
        final BlockPos blockPos = null;
        this.maximumCoord = blockPos;
        this.minimumCoord = blockPos;
        if (this.referenceCoord != null && this.referenceCoord.equals((Object)part.getCoordinates())) {
            this.referenceCoord = null;
        }
        this.shouldCheckForDisconnections = true;
    }
    
    @Override
    public void detachBlock(final IMultiblockComponent part, final boolean chunkUnloading) {
        if (chunkUnloading && this.assemblyState == AssemblyState.Assembled) {
            this.assemblyState = AssemblyState.Paused;
            this.onMachinePaused();
        }
        this.onDetachBlock(part);
        if (!this.connectedParts.remove(part)) {
            final BlockPos partCoords = part.getCoordinates();
            Log.warning("[%s] Double-removing part (%d) @ %d, %d, %d, this is unexpected and may cause problems. If you encounter anomalies, please tear down the reactor and rebuild it.", this.world.field_72995_K ? "CLIENT" : "SERVER", part.hashCode(), partCoords.func_177958_n(), partCoords.func_177956_o(), partCoords.func_177952_p());
        }
        if (this.connectedParts.isEmpty()) {
            MultiblockRegistry.addDeadController(this.world, this);
            return;
        }
        MultiblockRegistry.addDirtyController(this.world, this);
        if (this.referenceCoord == null) {
            this.selectNewReferenceCoord();
        }
    }
    
    @Override
    public String getLastValidationError() {
        if (this.lastValidationException == null) {
            return null;
        }
        return this.lastValidationException.getMessage();
    }
    
    @Override
    public BlockPos getLastValidationErrorPosition() {
        if (this.lastValidationException == null) {
            return null;
        }
        return this.lastValidationException.getPosition();
    }
    
    @Override
    public void reassemble() {
        MultiblockRegistry.addDirtyController(this.world, this);
    }
    
    protected abstract void isMachineWhole() throws MultiblockValidationException;
    
    @Override
    public void checkIfMachineIsWhole() {
        final AssemblyState oldState = this.assemblyState;
        this.lastValidationException = null;
        boolean isWhole;
        try {
            this.isMachineWhole();
            isWhole = true;
        }
        catch (final MultiblockValidationException e) {
            this.lastValidationException = e;
            isWhole = false;
        }
        if (isWhole) {
            this.assembleMachine(oldState);
        }
        else if (oldState == AssemblyState.Assembled) {
            this.disassembleMachine();
        }
    }
    
    private void assembleMachine(final AssemblyState oldState) {
        this.assemblyState = AssemblyState.Assembled;
        for (final IMultiblockComponent part : this.connectedParts) {
            part.onMachineAssembled(this, this.getMinimumCoord(), this.getMaximumCoord());
        }
        if (oldState == AssemblyState.Paused) {
            this.onMachineRestored();
        }
        else {
            this.onMachineAssembled();
        }
    }
    
    private void disassembleMachine() {
        this.assemblyState = AssemblyState.Disassembled;
        for (final IMultiblockComponent part : this.connectedParts) {
            part.onMachineBroken();
        }
        this.onMachineDisassembled();
    }
    
    @Override
    public void assimilate(final IMultiblockControllerInternal other) {
        final BlockPos otherReferenceCoord = other.getReferenceCoord();
        final BlockPos referenceCoord = this.getReferenceCoord();
        if (otherReferenceCoord != null && referenceCoord != null && referenceCoord.compareTo((Vec3i)otherReferenceCoord) >= 0) {
            throw new IllegalArgumentException("The controller with the lowest minimum-coord value must consume the one with the higher coords");
        }
        final Set<IMultiblockComponent> partsToAcquire = new HashSet<IMultiblockComponent>(other.getComponents());
        other._onAssimilated(this);
        for (final IMultiblockComponent acquiredPart : partsToAcquire) {
            if (isInvalid(acquiredPart)) {
                continue;
            }
            this.connectedParts.add(acquiredPart);
            final MultiblockLogic logic = (MultiblockLogic)acquiredPart.getMultiblockLogic();
            logic.setController(this);
            this.onBlockAdded(acquiredPart);
        }
        this.onAssimilate(other);
        other.onAssimilated(this);
    }
    
    @Override
    public void _onAssimilated(final IMultiblockControllerInternal otherController) {
        if (this.referenceCoord != null) {
            if (this.world.func_72863_F().func_186026_b(this.referenceCoord.func_177958_n() >> 4, this.referenceCoord.func_177952_p() >> 4) != null) {
                TileUtil.actOnTile((IBlockAccess)this.world, this.referenceCoord, IMultiblockComponent.class, part -> {
                    final MultiblockLogic logic = (MultiblockLogic)part.getMultiblockLogic();
                    logic.forfeitMultiblockSaveDelegate();
                    return;
                });
            }
            this.referenceCoord = null;
        }
        this.connectedParts.clear();
    }
    
    protected abstract void onAssimilate(final IMultiblockControllerInternal p0);
    
    @Override
    public abstract void onAssimilated(final IMultiblockControllerInternal p0);
    
    @Override
    public final void updateMultiblockEntity() {
        ++this.tickCount;
        if (this.connectedParts.isEmpty()) {
            MultiblockRegistry.addDeadController(this.world, this);
            return;
        }
        if (this.assemblyState != AssemblyState.Assembled) {
            return;
        }
        if (this.world.field_72995_K) {
            this.updateClient(this.tickCount);
        }
        else if (this.updateServer(this.tickCount) && this.minimumCoord != null && this.maximumCoord != null && this.world.func_175707_a(this.minimumCoord, this.maximumCoord)) {
            final int minChunkX = this.minimumCoord.func_177958_n() >> 4;
            final int minChunkZ = this.minimumCoord.func_177952_p() >> 4;
            final int maxChunkX = this.maximumCoord.func_177958_n() >> 4;
            final int maxChunkZ = this.maximumCoord.func_177952_p() >> 4;
            for (int x = minChunkX; x <= maxChunkX; ++x) {
                for (int z = minChunkZ; z <= maxChunkZ; ++z) {
                    final Chunk chunkToSave = this.world.func_72964_e(x, z);
                    chunkToSave.func_76630_e();
                }
            }
        }
    }
    
    protected abstract boolean updateServer(final int p0);
    
    protected int getTickCount() {
        return this.tickCount;
    }
    
    @SideOnly(Side.CLIENT)
    protected abstract void updateClient(final int p0);
    
    protected final boolean updateOnInterval(final int tickInterval) {
        return this.tickCount % tickInterval == 0;
    }
    
    protected void isBlockGoodForExteriorLevel(final int level, final World world, final BlockPos pos) throws MultiblockValidationException {
        final Block block = world.func_180495_p(pos).func_177230_c();
        throw new MultiblockValidationException(Translator.translateToLocalFormatted("for.multiblock.error.invalid.interior", block.func_149732_F()), pos);
    }
    
    protected void isBlockGoodForInterior(final World world, final BlockPos pos) throws MultiblockValidationException {
        final Block block = world.func_180495_p(pos).func_177230_c();
        throw new MultiblockValidationException(Translator.translateToLocalFormatted("for.multiblock.error.invalid.interior", block.func_149732_F()), pos);
    }
    
    @Nullable
    @Override
    public BlockPos getReferenceCoord() {
        if (this.referenceCoord == null) {
            return this.selectNewReferenceCoord();
        }
        return this.referenceCoord;
    }
    
    public int getNumConnectedBlocks() {
        return this.connectedParts.size();
    }
    
    @Override
    public void recalculateMinMaxCoords() {
        this.minimumCoord = new BlockPos(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.maximumCoord = new BlockPos(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        for (final IMultiblockComponent part : this.connectedParts) {
            final BlockPos partCoords = part.getCoordinates();
            int minX = this.minimumCoord.func_177958_n();
            int minY = this.minimumCoord.func_177956_o();
            int minZ = this.minimumCoord.func_177952_p();
            int maxX = this.maximumCoord.func_177958_n();
            int maxY = this.maximumCoord.func_177956_o();
            int maxZ = this.maximumCoord.func_177952_p();
            if (partCoords.func_177958_n() < this.minimumCoord.func_177958_n()) {
                minX = partCoords.func_177958_n();
            }
            if (partCoords.func_177958_n() > this.maximumCoord.func_177958_n()) {
                maxX = partCoords.func_177958_n();
            }
            if (partCoords.func_177956_o() < this.minimumCoord.func_177956_o()) {
                minY = partCoords.func_177956_o();
            }
            if (partCoords.func_177956_o() > this.maximumCoord.func_177956_o()) {
                maxY = partCoords.func_177956_o();
            }
            if (partCoords.func_177952_p() < this.minimumCoord.func_177952_p()) {
                minZ = partCoords.func_177952_p();
            }
            if (partCoords.func_177952_p() > this.maximumCoord.func_177952_p()) {
                maxZ = partCoords.func_177952_p();
            }
            this.minimumCoord = new BlockPos(minX, minY, minZ);
            this.maximumCoord = new BlockPos(maxX, maxY, maxZ);
        }
    }
    
    protected BlockPos getMinimumCoord() {
        if (this.minimumCoord == null) {
            this.recalculateMinMaxCoords();
        }
        return new BlockPos((Vec3i)this.minimumCoord);
    }
    
    protected BlockPos getMaximumCoord() {
        if (this.maximumCoord == null) {
            this.recalculateMinMaxCoords();
        }
        return new BlockPos((Vec3i)this.maximumCoord);
    }
    
    protected final BlockPos getCenterCoord() {
        final BlockPos minCoord = this.getMinimumCoord();
        final BlockPos maxCoord = this.getMaximumCoord();
        return new BlockPos((minCoord.func_177958_n() + maxCoord.func_177958_n()) / 2, (minCoord.func_177956_o() + maxCoord.func_177956_o()) / 2, (minCoord.func_177952_p() + maxCoord.func_177952_p()) / 2);
    }
    
    protected final BlockPos getTopCenterCoord() {
        final BlockPos minCoord = this.getMinimumCoord();
        final BlockPos maxCoord = this.getMaximumCoord();
        return new BlockPos((minCoord.func_177958_n() + maxCoord.func_177958_n()) / 2, maxCoord.func_177956_o(), (minCoord.func_177952_p() + maxCoord.func_177952_p()) / 2);
    }
    
    protected final boolean isCoordInMultiblock(final int x, final int y, final int z) {
        return this.minimumCoord != null && this.maximumCoord != null && x >= this.minimumCoord.func_177958_n() && x <= this.maximumCoord.func_177958_n() && y >= this.minimumCoord.func_177956_o() && y <= this.maximumCoord.func_177956_o() && z >= this.minimumCoord.func_177952_p() && z <= this.maximumCoord.func_177952_p();
    }
    
    @Override
    public boolean isEmpty() {
        return this.connectedParts.isEmpty();
    }
    
    @Override
    public boolean shouldConsume(final IMultiblockControllerInternal otherController) {
        if (!otherController.getClass().equals(this.getClass())) {
            throw new IllegalArgumentException("Attempting to merge two multiblocks with different master classes - this should never happen!");
        }
        if (otherController == this) {
            return false;
        }
        int res = this._shouldConsume(otherController);
        if (res < 0) {
            return true;
        }
        if (res > 0) {
            return false;
        }
        Log.warning("[%s] Encountered two controllers with the same reference coordinate. Auditing connected parts and retrying.", this.world.field_72995_K ? "CLIENT" : "SERVER");
        this.auditParts();
        otherController.auditParts();
        res = this._shouldConsume(otherController);
        if (res < 0) {
            return true;
        }
        if (res > 0) {
            return false;
        }
        Log.error("My Controller (%d): size (%d), parts: %s", this.hashCode(), this.connectedParts.size(), this.getPartsListString());
        Log.error("Other Controller (%d): size (%d), coords: %s", otherController.hashCode(), otherController.getComponents().size(), otherController.getPartsListString());
        throw new IllegalArgumentException("[" + (this.world.field_72995_K ? "CLIENT" : "SERVER") + "] Two controllers with the same reference coord that somehow both have valid parts - this should never happen!");
    }
    
    private int _shouldConsume(final IMultiblockControllerInternal otherController) {
        final BlockPos myCoord = this.getReferenceCoord();
        final BlockPos theirCoord = otherController.getReferenceCoord();
        if (theirCoord == null || myCoord == null) {
            return -1;
        }
        return myCoord.compareTo((Vec3i)theirCoord);
    }
    
    @Override
    public String getPartsListString() {
        final StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (final IMultiblockComponent part : this.connectedParts) {
            if (!first) {
                sb.append(", ");
            }
            final BlockPos partCoord = part.getCoordinates();
            sb.append(String.format("(%d: %d, %d, %d)", part.hashCode(), partCoord.func_177958_n(), partCoord.func_177956_o(), partCoord.func_177952_p()));
            first = false;
        }
        return sb.toString();
    }
    
    @Override
    public void auditParts() {
        final HashSet<IMultiblockComponent> deadParts = new HashSet<IMultiblockComponent>();
        for (final IMultiblockComponent part : this.connectedParts) {
            final BlockPos partCoord = part.getCoordinates();
            if (isInvalid(part) || TileUtil.getTile((IBlockAccess)this.world, partCoord) != part) {
                this.onDetachBlock(part);
                deadParts.add(part);
            }
        }
        this.connectedParts.removeAll(deadParts);
        Log.warning("[%s] Controller found %d dead parts during an audit, %d parts remain attached", this.world.field_72995_K ? "CLIENT" : "SERVER", deadParts.size(), this.connectedParts.size());
    }
    
    @Override
    public Set<IMultiblockComponent> checkForDisconnections() {
        if (!this.shouldCheckForDisconnections) {
            return Collections.emptySet();
        }
        if (this.isEmpty()) {
            MultiblockRegistry.addDeadController(this.world, this);
            return Collections.emptySet();
        }
        final IChunkProvider chunkProvider = this.world.func_72863_F();
        this.referenceCoord = null;
        final Set<IMultiblockComponent> deadParts = new HashSet<IMultiblockComponent>();
        IMultiblockComponent referencePart = null;
        final int originalSize = this.connectedParts.size();
        for (final IMultiblockComponent part : this.connectedParts) {
            final BlockPos partCoord = part.getCoordinates();
            if (chunkProvider.func_186026_b(partCoord.func_177958_n() >> 4, partCoord.func_177952_p() >> 4) == null || isInvalid(part)) {
                deadParts.add(part);
                this.onDetachBlock(part);
            }
            else if (TileUtil.getTile((IBlockAccess)this.world, partCoord) != part) {
                deadParts.add(part);
                this.onDetachBlock(part);
            }
            else {
                final MultiblockLogic logic = (MultiblockLogic)part.getMultiblockLogic();
                logic.setUnvisited();
                logic.forfeitMultiblockSaveDelegate();
                final BlockPos c = part.getCoordinates();
                if (this.referenceCoord == null) {
                    this.referenceCoord = c;
                    referencePart = part;
                }
                else {
                    if (c.compareTo((Vec3i)this.referenceCoord) >= 0) {
                        continue;
                    }
                    this.referenceCoord = c;
                    referencePart = part;
                }
            }
        }
        this.connectedParts.removeAll(deadParts);
        deadParts.clear();
        if (referencePart == null || this.isEmpty()) {
            this.shouldCheckForDisconnections = false;
            MultiblockRegistry.addDeadController(this.world, this);
            return Collections.emptySet();
        }
        final MultiblockLogic logic2 = (MultiblockLogic)referencePart.getMultiblockLogic();
        logic2.becomeMultiblockSaveDelegate();
        final LinkedList<IMultiblockComponent> partsToCheck = new LinkedList<IMultiblockComponent>();
        partsToCheck.add(referencePart);
        while (!partsToCheck.isEmpty()) {
            final IMultiblockComponent part2 = partsToCheck.removeFirst();
            final MultiblockLogic partLogic = (MultiblockLogic)part2.getMultiblockLogic();
            partLogic.setVisited();
            final List<IMultiblockComponent> nearbyParts = MultiblockUtil.getNeighboringParts(this.world, part2);
            for (final IMultiblockComponent nearbyPart : nearbyParts) {
                final MultiblockLogic nearbyPartLogic = (MultiblockLogic)nearbyPart.getMultiblockLogic();
                if (nearbyPartLogic.getController() != this) {
                    continue;
                }
                if (nearbyPartLogic.isVisited()) {
                    continue;
                }
                nearbyPartLogic.setVisited();
                partsToCheck.add(nearbyPart);
            }
        }
        final Set<IMultiblockComponent> removedParts = new HashSet<IMultiblockComponent>();
        for (final IMultiblockComponent orphanCandidate : this.connectedParts) {
            final MultiblockLogic logic3 = (MultiblockLogic)orphanCandidate.getMultiblockLogic();
            if (!logic3.isVisited()) {
                deadParts.add(orphanCandidate);
                this.onDetachBlock(orphanCandidate);
                removedParts.add(orphanCandidate);
            }
        }
        this.connectedParts.removeAll(deadParts);
        deadParts.clear();
        if (this.referenceCoord == null) {
            this.selectNewReferenceCoord();
        }
        this.shouldCheckForDisconnections = false;
        return removedParts;
    }
    
    @Override
    public Set<IMultiblockComponent> detachAllBlocks() {
        final IChunkProvider chunkProvider = this.world.func_72863_F();
        for (final IMultiblockComponent part : this.connectedParts) {
            final BlockPos partCoord = part.getCoordinates();
            if (chunkProvider.func_186026_b(partCoord.func_177958_n() >> 4, partCoord.func_177952_p() >> 4) != null) {
                this.onDetachBlock(part);
            }
        }
        final Set<IMultiblockComponent> detachedParts = this.connectedParts;
        this.connectedParts = new HashSet<IMultiblockComponent>();
        return detachedParts;
    }
    
    @Override
    public boolean isAssembled() {
        return this.assemblyState == AssemblyState.Assembled;
    }
    
    @Nullable
    private BlockPos selectNewReferenceCoord() {
        final IChunkProvider chunkProvider = this.world.func_72863_F();
        IMultiblockComponent theChosenOne = null;
        this.referenceCoord = null;
        for (final IMultiblockComponent part : this.connectedParts) {
            final BlockPos partCoord = part.getCoordinates();
            if (!isInvalid(part)) {
                if (chunkProvider.func_186026_b(partCoord.func_177958_n() >> 4, partCoord.func_177952_p() >> 4) == null) {
                    continue;
                }
                if (this.referenceCoord != null && this.referenceCoord.compareTo((Vec3i)partCoord) <= 0) {
                    continue;
                }
                this.referenceCoord = part.getCoordinates();
                theChosenOne = part;
            }
        }
        if (theChosenOne != null) {
            final MultiblockLogic logic = (MultiblockLogic)theChosenOne.getMultiblockLogic();
            logic.becomeMultiblockSaveDelegate();
        }
        return this.referenceCoord;
    }
    
    private static boolean isInvalid(final IMultiblockComponent part) {
        return part instanceof TileEntity && ((TileEntity)part).func_145837_r();
    }
    
    static {
        rand = new Random();
    }
    
    protected enum AssemblyState
    {
        Disassembled, 
        Assembled, 
        Paused;
    }
}
