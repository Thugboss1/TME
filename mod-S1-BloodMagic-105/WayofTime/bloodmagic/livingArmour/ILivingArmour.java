// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;

public interface ILivingArmour
{
    Multimap<String, AttributeModifier> getAttributeModifiers();
    
    boolean canApplyUpgrade(final EntityPlayer p0, final LivingArmourUpgrade p1);
    
    boolean upgradeArmour(final EntityPlayer p0, final LivingArmourUpgrade p1);
    
    boolean removeUpgrade(final EntityPlayer p0, final LivingArmourUpgrade p1);
    
    void notifyPlayerOfUpgrade(final EntityPlayer p0, final LivingArmourUpgrade p1);
    
    void onTick(final World p0, final EntityPlayer p1);
    
    void readFromNBT(final NBTTagCompound p0);
    
    void writeToNBT(final NBTTagCompound p0, final boolean p1);
    
    void writeDirtyToNBT(final NBTTagCompound p0);
    
    void writeToNBT(final NBTTagCompound p0);
}
