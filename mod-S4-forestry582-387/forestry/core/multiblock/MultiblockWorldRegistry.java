// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.multiblock;

import net.minecraft.util.math.ChunkPos;
import forestry.api.multiblock.IMultiblockLogic;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraft.world.chunk.IChunkProvider;
import forestry.core.utils.Log;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import java.util.HashSet;
import java.util.HashMap;
import forestry.api.multiblock.IMultiblockComponent;
import java.util.Set;
import net.minecraft.world.World;

public class MultiblockWorldRegistry
{
    private final World world;
    private final Set<IMultiblockControllerInternal> controllers;
    private final Set<IMultiblockControllerInternal> dirtyControllers;
    private final Set<IMultiblockControllerInternal> deadControllers;
    private Set<IMultiblockComponent> orphanedParts;
    private final Set<IMultiblockComponent> detachedParts;
    private final HashMap<Long, Set<IMultiblockComponent>> partsAwaitingChunkLoad;
    private final Object partsAwaitingChunkLoadMutex;
    private final Object orphanedPartsMutex;
    
    public MultiblockWorldRegistry(final World world) {
        this.world = world;
        this.controllers = new HashSet<IMultiblockControllerInternal>();
        this.deadControllers = new HashSet<IMultiblockControllerInternal>();
        this.dirtyControllers = new HashSet<IMultiblockControllerInternal>();
        this.detachedParts = new HashSet<IMultiblockComponent>();
        this.orphanedParts = new HashSet<IMultiblockComponent>();
        this.partsAwaitingChunkLoad = new HashMap<Long, Set<IMultiblockComponent>>();
        this.partsAwaitingChunkLoadMutex = new Object();
        this.orphanedPartsMutex = new Object();
    }
    
    public void tickStart() {
        if (!this.controllers.isEmpty()) {
            for (final IMultiblockControllerInternal controller : this.controllers) {
                if (controller.getWorldObj() == this.world && controller.getWorldObj().field_72995_K == this.world.field_72995_K) {
                    if (controller.isEmpty()) {
                        this.deadControllers.add(controller);
                    }
                    else {
                        controller.updateMultiblockEntity();
                    }
                }
            }
        }
    }
    
    public void processMultiblockChanges() {
        final IChunkProvider chunkProvider = this.world.func_72863_F();
        List<Set<IMultiblockControllerInternal>> mergePools = null;
        if (!this.orphanedParts.isEmpty()) {
            Set<IMultiblockComponent> orphansToProcess = null;
            synchronized (this.orphanedPartsMutex) {
                if (!this.orphanedParts.isEmpty()) {
                    orphansToProcess = this.orphanedParts;
                    this.orphanedParts = new HashSet<IMultiblockComponent>();
                }
            }
            if (orphansToProcess != null && !orphansToProcess.isEmpty()) {
                for (final IMultiblockComponent orphan : orphansToProcess) {
                    final BlockPos coord = orphan.getCoordinates();
                    if (chunkProvider.func_186026_b(coord.func_177958_n() >> 4, coord.func_177952_p() >> 4) == null) {
                        continue;
                    }
                    if (orphan instanceof TileEntity && ((TileEntity)orphan).func_145837_r()) {
                        continue;
                    }
                    if (TileUtil.getTile((IBlockAccess)this.world, coord) != orphan) {
                        continue;
                    }
                    final Set<IMultiblockControllerInternal> compatibleControllers = this.attachToNeighbors(orphan);
                    if (compatibleControllers.isEmpty()) {
                        final MultiblockLogic logic = (MultiblockLogic)orphan.getMultiblockLogic();
                        final IMultiblockControllerInternal newController = logic.createNewController(this.world);
                        newController.attachBlock(orphan);
                        this.controllers.add(newController);
                    }
                    else {
                        if (compatibleControllers.size() <= 1) {
                            continue;
                        }
                        if (mergePools == null) {
                            mergePools = new ArrayList<Set<IMultiblockControllerInternal>>();
                        }
                        final List<Set<IMultiblockControllerInternal>> candidatePools = new ArrayList<Set<IMultiblockControllerInternal>>();
                        for (final Set<IMultiblockControllerInternal> candidatePool : mergePools) {
                            if (!Collections.disjoint(candidatePool, compatibleControllers)) {
                                candidatePools.add(candidatePool);
                            }
                        }
                        if (candidatePools.size() <= 0) {
                            mergePools.add(compatibleControllers);
                        }
                        else if (candidatePools.size() == 1) {
                            candidatePools.get(0).addAll(compatibleControllers);
                        }
                        else {
                            final Set<IMultiblockControllerInternal> masterPool = candidatePools.get(0);
                            for (int i = 1; i < candidatePools.size(); ++i) {
                                final Set<IMultiblockControllerInternal> consumedPool = candidatePools.get(i);
                                masterPool.addAll(consumedPool);
                                mergePools.remove(consumedPool);
                            }
                            masterPool.addAll(compatibleControllers);
                        }
                    }
                }
            }
        }
        if (mergePools != null && !mergePools.isEmpty()) {
            for (final Set<IMultiblockControllerInternal> mergePool : mergePools) {
                IMultiblockControllerInternal newMaster = null;
                for (final IMultiblockControllerInternal controller : mergePool) {
                    if (newMaster == null || controller.shouldConsume(newMaster)) {
                        newMaster = controller;
                    }
                }
                if (newMaster == null) {
                    Log.error("Multiblock system checked a merge pool of size %d, found no master candidates. This should never happen.", mergePool.size());
                }
                else {
                    this.addDirtyController(newMaster);
                    for (final IMultiblockControllerInternal controller : mergePool) {
                        if (controller != newMaster) {
                            newMaster.assimilate(controller);
                            this.addDeadController(controller);
                            this.addDirtyController(newMaster);
                        }
                    }
                }
            }
        }
        if (!this.dirtyControllers.isEmpty()) {
            for (final IMultiblockControllerInternal controller2 : this.dirtyControllers) {
                if (controller2 == null) {
                    continue;
                }
                final Set<IMultiblockComponent> newlyDetachedParts = controller2.checkForDisconnections();
                if (!controller2.isEmpty()) {
                    controller2.recalculateMinMaxCoords();
                    controller2.checkIfMachineIsWhole();
                }
                else {
                    this.addDeadController(controller2);
                }
                if (newlyDetachedParts.isEmpty()) {
                    continue;
                }
                this.detachedParts.addAll(newlyDetachedParts);
            }
            this.dirtyControllers.clear();
        }
        if (!this.deadControllers.isEmpty()) {
            for (final IMultiblockControllerInternal controller2 : this.deadControllers) {
                if (!controller2.isEmpty()) {
                    Log.error("Found a non-empty controller. Forcing it to shed its blocks and die. This should never happen!", new Object[0]);
                    this.detachedParts.addAll(controller2.detachAllBlocks());
                }
                this.controllers.remove(controller2);
            }
            this.deadControllers.clear();
        }
        for (final IMultiblockComponent part : this.detachedParts) {
            final MultiblockLogic logic2 = (MultiblockLogic)part.getMultiblockLogic();
            logic2.assertDetached(part);
        }
        this.addAllOrphanedPartsThreadsafe(this.detachedParts);
        this.detachedParts.clear();
    }
    
    private Set<IMultiblockControllerInternal> attachToNeighbors(final IMultiblockComponent part) {
        final Set<IMultiblockControllerInternal> controllers = new HashSet<IMultiblockControllerInternal>();
        IMultiblockControllerInternal bestController = null;
        final MultiblockLogic logic = (MultiblockLogic)part.getMultiblockLogic();
        final Class<?> controllerClass = logic.getControllerClass();
        final List<IMultiblockComponent> partsToCheck = MultiblockUtil.getNeighboringParts(this.world, part);
        for (final IMultiblockComponent neighborPart : partsToCheck) {
            final IMultiblockLogic neighborLogic = neighborPart.getMultiblockLogic();
            if (neighborLogic.isConnected()) {
                final IMultiblockControllerInternal candidate = (IMultiblockControllerInternal)neighborLogic.getController();
                if (!controllerClass.isAssignableFrom(candidate.getClass())) {
                    continue;
                }
                if (!controllers.contains(candidate) && (bestController == null || candidate.shouldConsume(bestController))) {
                    bestController = candidate;
                }
                controllers.add(candidate);
            }
        }
        if (bestController != null) {
            bestController.attachBlock(part);
        }
        return controllers;
    }
    
    public void onPartAdded(final IMultiblockComponent part) {
        final BlockPos worldLocation = part.getCoordinates();
        if (this.world.func_72863_F().func_186026_b(worldLocation.func_177958_n() >> 4, worldLocation.func_177952_p() >> 4) == null) {
            final long chunkHash = ChunkPos.func_77272_a(worldLocation.func_177958_n() >> 4, worldLocation.func_177952_p() >> 4);
            synchronized (this.partsAwaitingChunkLoadMutex) {
                Set<IMultiblockComponent> partSet;
                if (!this.partsAwaitingChunkLoad.containsKey(chunkHash)) {
                    partSet = new HashSet<IMultiblockComponent>();
                    this.partsAwaitingChunkLoad.put(chunkHash, partSet);
                }
                else {
                    partSet = this.partsAwaitingChunkLoad.get(chunkHash);
                }
                partSet.add(part);
            }
        }
        else {
            this.addOrphanedPartThreadsafe(part);
        }
    }
    
    public void onPartRemovedFromWorld(final IMultiblockComponent part) {
        final BlockPos coord = part.getCoordinates();
        final long hash = ChunkPos.func_77272_a(coord.func_177958_n() >> 4, coord.func_177952_p() >> 4);
        if (this.partsAwaitingChunkLoad.containsKey(hash)) {
            synchronized (this.partsAwaitingChunkLoadMutex) {
                if (this.partsAwaitingChunkLoad.containsKey(hash)) {
                    this.partsAwaitingChunkLoad.get(hash).remove(part);
                    if (this.partsAwaitingChunkLoad.get(hash).size() <= 0) {
                        this.partsAwaitingChunkLoad.remove(hash);
                    }
                }
            }
        }
        this.detachedParts.remove(part);
        if (this.orphanedParts.contains(part)) {
            synchronized (this.orphanedPartsMutex) {
                this.orphanedParts.remove(part);
            }
        }
        final MultiblockLogic logic = (MultiblockLogic)part.getMultiblockLogic();
        logic.assertDetached(part);
    }
    
    public void onWorldUnloaded() {
        this.controllers.clear();
        this.deadControllers.clear();
        this.dirtyControllers.clear();
        this.detachedParts.clear();
        synchronized (this.partsAwaitingChunkLoadMutex) {
            this.partsAwaitingChunkLoad.clear();
        }
        synchronized (this.orphanedPartsMutex) {
            this.orphanedParts.clear();
        }
    }
    
    public void onChunkLoaded(final int chunkX, final int chunkZ) {
        final long chunkHash = ChunkPos.func_77272_a(chunkX, chunkZ);
        if (this.partsAwaitingChunkLoad.containsKey(chunkHash)) {
            synchronized (this.partsAwaitingChunkLoadMutex) {
                if (this.partsAwaitingChunkLoad.containsKey(chunkHash)) {
                    this.addAllOrphanedPartsThreadsafe(this.partsAwaitingChunkLoad.get(chunkHash));
                    this.partsAwaitingChunkLoad.remove(chunkHash);
                }
            }
        }
    }
    
    public void addDeadController(final IMultiblockControllerInternal deadController) {
        this.deadControllers.add(deadController);
    }
    
    public void addDirtyController(final IMultiblockControllerInternal dirtyController) {
        this.dirtyControllers.add(dirtyController);
    }
    
    public Set<IMultiblockControllerInternal> getControllers() {
        return Collections.unmodifiableSet((Set<? extends IMultiblockControllerInternal>)this.controllers);
    }
    
    private void addOrphanedPartThreadsafe(final IMultiblockComponent part) {
        synchronized (this.orphanedPartsMutex) {
            this.orphanedParts.add(part);
        }
    }
    
    private void addAllOrphanedPartsThreadsafe(final Collection<? extends IMultiblockComponent> parts) {
        synchronized (this.orphanedPartsMutex) {
            this.orphanedParts.addAll(parts);
        }
    }
}
