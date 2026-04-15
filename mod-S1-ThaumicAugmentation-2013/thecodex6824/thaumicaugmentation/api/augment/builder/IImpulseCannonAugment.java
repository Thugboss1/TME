// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.augment.builder;

import net.minecraft.entity.EntityLivingBase;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;

public interface IImpulseCannonAugment extends IAugment
{
    LensModelType getLensModel();
    
    boolean isTickable(final EntityLivingBase p0);
    
    default void onCannonUsage(final EntityLivingBase user) {
    }
    
    default void onCannonTick(final EntityLivingBase user, final int tickCount) {
    }
    
    default void onStopCannonTick(final EntityLivingBase user, final int tickCount) {
    }
    
    default long getImpetusCostPerUsage(final EntityLivingBase user) {
        return 0L;
    }
    
    default long getImpetusCostPerTick(final EntityLivingBase user, final int tickCount) {
        return 0L;
    }
    
    int getMaxUsageDuration();
    
    public enum LensModelType
    {
        BEAM, 
        RAILGUN, 
        BURST;
    }
}
