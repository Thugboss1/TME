// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.component.multiblock;

import net.minecraft.nbt.NBTTagCompound;
import io.github.phantamanta44.libnine.util.data.ByteUtils;
import java.util.Iterator;
import java.util.Deque;
import java.util.Objects;
import net.minecraft.util.EnumFacing;
import java.util.ArrayDeque;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class MultiBlockCore<T extends IMultiBlockUnit<T>> extends MultiBlockConnectable<T>
{
    private boolean formed;
    private final List<Runnable> formationStatusCallbacks;
    
    public MultiBlockCore(final T component, final MultiBlockType<T> type) {
        super(component, type);
        this.formed = false;
        this.formationStatusCallbacks = new ArrayList<Runnable>();
    }
    
    @Nullable
    @Override
    public MultiBlockCore<T> getCore() {
        return this;
    }
    
    @Override
    public void setCore(@Nullable final MultiBlockCore<T> core) {
        throw new UnsupportedOperationException();
    }
    
    public boolean isFormed() {
        return this.formed;
    }
    
    public void onFormationStatusChange(final Runnable callback) {
        this.formationStatusCallbacks.add(callback);
    }
    
    private void postFormationStatusChange() {
        this.formationStatusCallbacks.forEach(Runnable::run);
    }
    
    public boolean tryForm() {
        if (!this.formed) {
            final Deque<SearchNode<T>> searchQueue = new ArrayDeque<SearchNode<T>>();
            searchQueue.offer(new SearchNode<T>(this, null, 0));
            while (!searchQueue.isEmpty()) {
                final SearchNode<T> searchNode = searchQueue.pop();
                for (final EnumFacing dir : EnumFacing.field_82609_l) {
                    if (searchNode.canTraverse(dir)) {
                        switch (searchNode.connectable.tryEmit(dir)) {
                            case SUCCESS: {
                                if (searchNode.distance < this.getType().getMaxSearchDist()) {
                                    searchQueue.offer(new SearchNode<T>(Objects.requireNonNull(searchNode.connectable.getAdjacent(dir)), dir.func_176734_d(), searchNode.distance + 1));
                                    break;
                                }
                                break;
                            }
                            case CONFLICT: {
                                this.destroyTree();
                                return false;
                            }
                        }
                    }
                }
            }
            if (!this.getType().checkStructure(this)) {
                this.destroyTree();
                return false;
            }
            this.formed = true;
            this.postFormationStatusChange();
        }
        return true;
    }
    
    private void destroyTree() {
        final Deque<MultiBlockConnectable<T>> searchQueue = new ArrayDeque<MultiBlockConnectable<T>>();
        searchQueue.offer(this);
        while (!searchQueue.isEmpty()) {
            final MultiBlockConnectable<T> connectable = searchQueue.pop();
            for (final EnumFacing dir : connectable.getEmittingDirs()) {
                final MultiBlockConnectable<T> adjacent = connectable.getAdjacent(dir);
                if (adjacent != null) {
                    searchQueue.offer(adjacent);
                }
            }
            connectable.clearEmission();
        }
    }
    
    @Override
    public void disconnect() {
        if (this.formed) {
            this.destroyTree();
            this.formed = false;
            this.postFormationStatusChange();
        }
    }
    
    @Override
    public void serBytes(final ByteUtils.Writer data) {
        super.serBytes(data);
        data.writeBool(this.formed);
    }
    
    @Override
    public void deserBytes(final ByteUtils.Reader data) {
        super.deserBytes(data);
        this.formed = data.readBool();
    }
    
    @Override
    public void serNBT(final NBTTagCompound tag) {
        super.serNBT(tag);
        tag.func_74757_a("Formed", this.formed);
    }
    
    @Override
    public void deserNBT(final NBTTagCompound tag) {
        super.deserNBT(tag);
        this.formed = tag.func_74767_n("Formed");
    }
    
    private static class SearchNode<T extends IMultiBlockUnit<T>>
    {
        final MultiBlockConnectable<T> connectable;
        @Nullable
        final EnumFacing fromDir;
        final int distance;
        
        SearchNode(final MultiBlockConnectable<T> connectable, @Nullable final EnumFacing fromDir, final int distance) {
            this.connectable = connectable;
            this.fromDir = fromDir;
            this.distance = distance;
        }
        
        boolean canTraverse(final EnumFacing dir) {
            return dir != this.fromDir;
        }
    }
}
