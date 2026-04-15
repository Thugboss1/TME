// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour;

import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;

public abstract class StatTracker
{
    private boolean isDirty;
    
    public StatTracker() {
        this.isDirty = false;
    }
    
    public abstract String getUniqueIdentifier();
    
    public abstract void resetTracker();
    
    public abstract void readFromNBT(final NBTTagCompound p0);
    
    public abstract void writeToNBT(final NBTTagCompound p0);
    
    public abstract boolean onTick(final World p0, final EntityPlayer p1, final LivingArmour p2);
    
    public abstract void onDeactivatedTick(final World p0, final EntityPlayer p1, final LivingArmour p2);
    
    public abstract List<LivingArmourUpgrade> getUpgrades();
    
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return 1.0;
    }
    
    public final boolean isDirty() {
        return this.isDirty;
    }
    
    public final void markDirty() {
        this.isDirty = true;
    }
    
    public final void resetDirty() {
        this.isDirty = false;
    }
    
    public abstract boolean providesUpgrade(final String p0);
    
    public abstract void onArmourUpgradeAdded(final LivingArmourUpgrade p0);
}
