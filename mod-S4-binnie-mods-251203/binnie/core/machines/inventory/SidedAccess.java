// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.inventory;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import javax.annotation.Nullable;
import java.util.HashMap;
import net.minecraft.util.EnumFacing;
import java.util.Map;

class SidedAccess
{
    private final Map<EnumFacing, AccessDirection> accesses;
    private AccessDirection base;
    private boolean insertLocked;
    private boolean extractLocked;
    
    public SidedAccess() {
        this.accesses = new HashMap<EnumFacing, AccessDirection>();
        this.base = AccessDirection.BOTH;
        this.insertLocked = false;
        this.extractLocked = false;
    }
    
    public AccessDirection getAccess(@Nullable final EnumFacing side) {
        return this.accesses.getOrDefault(side, this.base);
    }
    
    public boolean canInsert(@Nullable final EnumFacing side) {
        return this.getAccess(side).canInsert();
    }
    
    public boolean canExtract(@Nullable final EnumFacing side) {
        return this.getAccess(side).canExtract();
    }
    
    public boolean canAccess(final EnumFacing side) {
        return this.getAccess(side).canAccess();
    }
    
    public boolean canChangeInsert() {
        return !this.insertLocked;
    }
    
    public boolean canChangeExtract() {
        return !this.extractLocked;
    }
    
    public void forbidInsertChange() {
        this.insertLocked = true;
    }
    
    public void forbidExtractChange() {
        this.extractLocked = true;
    }
    
    public Collection<EnumFacing> getInsertionSides() {
        final List<EnumFacing> dirs = new ArrayList<EnumFacing>();
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            final AccessDirection direction = this.getAccess(side);
            if (direction.canInsert()) {
                dirs.add(side);
            }
        }
        return dirs;
    }
    
    public Collection<EnumFacing> getExtractionSides() {
        final List<EnumFacing> dirs = new ArrayList<EnumFacing>();
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            final AccessDirection direction = this.getAccess(side);
            if (direction.canExtract()) {
                dirs.add(side);
            }
        }
        return dirs;
    }
    
    public void setInsert(final EnumFacing side, final boolean value) {
        final AccessDirection direction = this.getAccess(side);
        if (direction.canInsert() != value) {
            this.accesses.put(side, direction.changeInsert(value));
        }
    }
    
    public void setExtract(final EnumFacing side, final boolean value) {
        final AccessDirection direction = this.getAccess(side);
        if (direction.canExtract() != value) {
            this.accesses.put(side, direction.changeExtract(value));
        }
    }
    
    public void setInsert(final boolean value) {
        if (this.base.canInsert() != value) {
            this.base = this.base.changeInsert(value);
        }
    }
    
    public void setExtract(final boolean value) {
        if (this.base.canExtract() != value) {
            this.base = this.base.changeExtract(value);
        }
    }
}
