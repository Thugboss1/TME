// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity.data.role;

public interface IRoleDialog
{
    String getDialog();
    
    void setDialog(final String p0);
    
    String getOption(final int p0);
    
    void setOption(final int p0, final String p1);
    
    String getOptionDialog(final int p0);
    
    void setOptionDialog(final int p0, final String p1);
}
