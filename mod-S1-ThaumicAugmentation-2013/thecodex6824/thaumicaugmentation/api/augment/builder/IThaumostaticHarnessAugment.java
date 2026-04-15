// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.augment.builder;

import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;

public interface IThaumostaticHarnessAugment extends IAugment
{
    float getFlySpeed(final EntityPlayer p0);
    
    int getVisCostPerThreeSeconds(final EntityPlayer p0);
    
    int getVisCapacity();
    
    void applyDrift(final EntityPlayer p0);
    
    boolean shouldAllowSprintFly(final EntityPlayer p0);
}
