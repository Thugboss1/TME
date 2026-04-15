// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.book;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IBookEntryBuilder
{
    IBookEntryBuilder setContent(final BookContent[][] p0);
    
    IBookEntryBuilder setTitle(final String p0);
    
    IBookEntryBuilder setStack(final ItemStack p0);
    
    IBookEntryBuilder setLoader(final IBookPageFactory p0);
    
    default IBookEntryBuilder createSubEntry(final String name) {
        return this.createSubEntry(name, ItemStack.field_190927_a);
    }
    
    IBookEntryBuilder createSubEntry(final String p0, final ItemStack p1);
    
    IBookEntry build(@Nullable final IBookEntry p0);
    
    IBookEntry build();
    
    IBookCategory addToCategory();
}
