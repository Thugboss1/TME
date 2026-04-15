// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper.gui;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.api.gui.IScroll;

public class CustomGuiScrollWrapper extends CustomGuiComponentWrapper implements IScroll
{
    int width;
    int height;
    int defaultSelection;
    String[] list;
    boolean multiSelect;
    
    public CustomGuiScrollWrapper() {
        this.defaultSelection = -1;
        this.multiSelect = false;
    }
    
    public CustomGuiScrollWrapper(final int id, final int x, final int y, final int width, final int height, final String[] list) {
        this.defaultSelection = -1;
        this.multiSelect = false;
        this.setID(id);
        this.setPos(x, y);
        this.setSize(width, height);
        this.setList(list);
    }
    
    @Override
    public int getWidth() {
        return this.width;
    }
    
    @Override
    public int getHeight() {
        return this.height;
    }
    
    @Override
    public IScroll setSize(final int width, final int height) {
        this.width = width;
        this.height = height;
        return this;
    }
    
    @Override
    public String[] getList() {
        return this.list;
    }
    
    @Override
    public IScroll setList(final String[] list) {
        this.list = list;
        return this;
    }
    
    @Override
    public int getDefaultSelection() {
        return this.defaultSelection;
    }
    
    @Override
    public IScroll setDefaultSelection(final int defaultSelection) {
        this.defaultSelection = defaultSelection;
        return this;
    }
    
    @Override
    public boolean isMultiSelect() {
        return this.multiSelect;
    }
    
    @Override
    public IScroll setMultiSelect(final boolean multiSelect) {
        this.multiSelect = multiSelect;
        return this;
    }
    
    @Override
    public int getType() {
        return 4;
    }
    
    @Override
    public NBTTagCompound toNBT(final NBTTagCompound nbt) {
        super.toNBT(nbt);
        nbt.func_74783_a("size", new int[] { this.width, this.height });
        if (this.defaultSelection >= 0) {
            nbt.func_74768_a("default", this.defaultSelection);
        }
        final NBTTagList list = new NBTTagList();
        for (final String s : this.list) {
            list.func_74742_a((NBTBase)new NBTTagString(s));
        }
        nbt.func_74782_a("list", (NBTBase)list);
        nbt.func_74757_a("multiSelect", this.multiSelect);
        return nbt;
    }
    
    @Override
    public CustomGuiComponentWrapper fromNBT(final NBTTagCompound nbt) {
        super.fromNBT(nbt);
        this.setSize(nbt.func_74759_k("size")[0], nbt.func_74759_k("size")[1]);
        if (nbt.func_74764_b("default")) {
            this.setDefaultSelection(nbt.func_74762_e("default"));
        }
        final NBTTagList tagList = nbt.func_150295_c("list", 8);
        final String[] list = new String[tagList.func_74745_c()];
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            list[i] = ((NBTTagString)tagList.func_179238_g(i)).func_150285_a_();
        }
        this.setList(list);
        this.setMultiSelect(nbt.func_74767_n("multiSelect"));
        return this;
    }
}
