// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items;

public interface ICardSettingsWrapper
{
    void setInt(final String p0, final Integer p1);
    
    void setDouble(final String p0, final double p1);
    
    void setString(final String p0, final String p1);
    
    void setBoolean(final String p0, final Boolean p1);
    
    void commit();
    
    void closeGui();
}
