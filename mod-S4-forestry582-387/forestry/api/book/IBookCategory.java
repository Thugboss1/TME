// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.book;

import javax.annotation.Nullable;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IBookCategory
{
    ItemStack getStack();
    
    IBookCategory setStack(final ItemStack p0);
    
    IBookCategory addEntry(final IBookEntry p0);
    
    IBookCategory addEntry(final String p0, final ItemStack p1);
    
    IBookEntryBuilder createEntry(final String p0);
    
    IBookEntryBuilder createEntry(final String p0, final ItemStack p1);
    
    Collection<IBookEntry> getEntries();
    
    @Nullable
    IBookEntry getEntry(final String p0);
    
    String getLocalizedName();
    
    String getTooltip();
    
    String getName();
}
