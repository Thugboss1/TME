// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data;

import net.minecraft.item.ItemStack;
import forestry.api.book.BookContent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class EntryData
{
    public String title;
    public BookContent[][] content;
    public String[] subEntries;
    public String loader;
    public ItemStack icon;
    
    public EntryData() {
        this.title = "";
        this.content = new BookContent[0][0];
        this.subEntries = new String[0];
        this.loader = "json";
        this.icon = ItemStack.field_190927_a;
    }
}
