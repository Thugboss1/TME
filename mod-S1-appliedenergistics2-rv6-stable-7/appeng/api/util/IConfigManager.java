// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.util;

import net.minecraft.nbt.NBTTagCompound;
import appeng.api.config.Settings;
import java.util.Set;

public interface IConfigManager
{
    Set<Settings> getSettings();
    
    void registerSetting(final Settings p0, final Enum<?> p1);
    
    Enum<?> getSetting(final Settings p0);
    
    Enum<?> putSetting(final Settings p0, final Enum<?> p1);
    
    void writeToNBT(final NBTTagCompound p0);
    
    void readFromNBT(final NBTTagCompound p0);
}
