// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.book;

import java.util.Collection;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IForesterBook
{
    IBookCategory addCategory(final String p0);
    
    @Nullable
    IBookCategory getCategory(final String p0);
    
    Collection<IBookCategory> getCategories();
    
    Collection<String> getCategoryNames();
    
    Collection<IBookEntry> getEntries(final String p0);
    
    @Nullable
    IBookEntry getEntry(final String p0);
}
