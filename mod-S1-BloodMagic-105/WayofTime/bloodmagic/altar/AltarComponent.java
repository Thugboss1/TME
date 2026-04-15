// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.altar;

import net.minecraft.util.math.BlockPos;

public class AltarComponent
{
    private final BlockPos offset;
    private final ComponentType component;
    private boolean upgradeSlot;
    
    public AltarComponent(final BlockPos offset, final ComponentType component) {
        this.offset = offset;
        this.component = component;
    }
    
    public AltarComponent(final BlockPos offset) {
        this(offset, ComponentType.NOTAIR);
    }
    
    public AltarComponent setUpgradeSlot() {
        this.upgradeSlot = true;
        return this;
    }
    
    public BlockPos getOffset() {
        return this.offset;
    }
    
    public boolean isUpgradeSlot() {
        return this.upgradeSlot;
    }
    
    public ComponentType getComponent() {
        return this.component;
    }
}
