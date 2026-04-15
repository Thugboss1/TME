// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.input;

public interface IPaged
{
    boolean nextPage();
    
    boolean previousPage();
    
    boolean hasNext();
    
    boolean hasPrevious();
    
    int getPageCount();
    
    int getPageNumber();
}
