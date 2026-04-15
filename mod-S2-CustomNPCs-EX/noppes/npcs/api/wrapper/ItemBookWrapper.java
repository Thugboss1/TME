// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import noppes.npcs.api.item.IItemBook;

public class ItemBookWrapper extends ItemStackWrapper implements IItemBook
{
    protected ItemBookWrapper(final ItemStack item) {
        super(item);
    }
    
    @Override
    public String getTitle() {
        return this.getTag().func_74779_i("title");
    }
    
    @Override
    public void setTitle(final String title) {
        this.getTag().func_74778_a("title", title);
    }
    
    @Override
    public String getAuthor() {
        return this.getTag().func_74779_i("author");
    }
    
    @Override
    public void setAuthor(final String author) {
        this.getTag().func_74778_a("author", author);
    }
    
    @Override
    public String[] getText() {
        final List<String> list = new ArrayList<String>();
        final NBTTagList pages = this.getTag().func_150295_c("pages", 8);
        for (int i = 0; i < pages.func_74745_c(); ++i) {
            list.add(pages.func_150307_f(i));
        }
        return list.toArray(new String[list.size()]);
    }
    
    @Override
    public void setText(final String[] pages) {
        final NBTTagList list = new NBTTagList();
        if (pages != null && pages.length > 0) {
            for (final String page : pages) {
                list.func_74742_a((NBTBase)new NBTTagString(page));
            }
        }
        this.getTag().func_74782_a("pages", (NBTBase)list);
    }
    
    private NBTTagCompound getTag() {
        NBTTagCompound comp = this.item.func_77978_p();
        if (comp == null) {
            this.item.func_77982_d(comp = new NBTTagCompound());
        }
        return comp;
    }
    
    @Override
    public boolean isBook() {
        return true;
    }
    
    @Override
    public int getType() {
        return 1;
    }
}
