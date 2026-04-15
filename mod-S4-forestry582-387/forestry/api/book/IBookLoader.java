// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.book;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IBookLoader
{
    void registerContentType(final String p0, final Class<? extends BookContent> p1);
    
    void registerPageFactory(final String p0, final IBookPageFactory p1);
    
    IBookPageFactory getPageFactory(final String p0);
    
    IForesterBook loadBook();
    
    void invalidateBook();
}
