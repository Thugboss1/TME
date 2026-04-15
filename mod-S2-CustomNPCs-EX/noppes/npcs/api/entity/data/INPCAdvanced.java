// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity.data;

public interface INPCAdvanced
{
    void setLine(final int p0, final int p1, final String p2, final String p3);
    
    String getLine(final int p0, final int p1);
    
    int getLineCount(final int p0);
    
    String getSound(final int p0);
    
    void setSound(final int p0, final String p1);
}
