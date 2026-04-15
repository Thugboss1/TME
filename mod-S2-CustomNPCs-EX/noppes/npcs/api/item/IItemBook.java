// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.item;

public interface IItemBook extends IItemStack
{
    String[] getText();
    
    void setText(final String[] p0);
    
    String getAuthor();
    
    void setAuthor(final String p0);
    
    String getTitle();
    
    void setTitle(final String p0);
}
