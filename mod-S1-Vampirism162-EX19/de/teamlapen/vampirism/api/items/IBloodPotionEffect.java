// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.items;

import net.minecraft.entity.EntityLivingBase;
import java.util.Random;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;

public interface IBloodPotionEffect
{
    boolean canCoexist(@Nonnull final IBloodPotionEffect p0);
    
    String getId();
    
    String getLocName(final NBTTagCompound p0);
    
    NBTTagCompound getRandomProperties(final Random p0);
    
    boolean isBad();
    
    void onActivated(final EntityLivingBase p0, final NBTTagCompound p1, final float p2);
}
