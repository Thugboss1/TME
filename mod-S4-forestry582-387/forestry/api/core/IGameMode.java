// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

public interface IGameMode
{
    String getIdentifier();
    
    boolean getBooleanSetting(final String p0);
    
    int getIntegerSetting(final String p0);
    
    float getFloatSetting(final String p0);
}
