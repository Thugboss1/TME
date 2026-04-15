// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.book;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IBookEntry
{
    ItemStack getStack();
    
    String getName();
    
    IBookPageFactory getPageFactory();
    
    IBookEntry[] getSubEntries();
    
    @Nullable
    IBookEntry getParent();
    
    String getTitle();
    
    BookContent[][] getContent();
}
