// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import java.util.Comparator;
import java.util.Collections;
import noppes.npcs.util.NaturalOrderComparator;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import net.minecraft.client.gui.GuiSlot;

public class GuiNPCStringSlot extends GuiSlot
{
    private List<String> list;
    public String selected;
    public HashSet<String> selectedList;
    private boolean multiSelect;
    private GuiNPCInterface parent;
    public int size;
    
    public GuiNPCStringSlot(final Collection<String> list, final GuiNPCInterface parent, final boolean multiSelect, final int size) {
        super(Minecraft.func_71410_x(), parent.field_146294_l, parent.field_146295_m, 32, parent.field_146295_m - 64, size);
        this.selectedList = new HashSet<String>();
        this.parent = parent;
        Collections.sort(this.list = new ArrayList<String>(list), new NaturalOrderComparator());
        this.multiSelect = multiSelect;
        this.size = size;
    }
    
    public void setList(final List<String> list) {
        Collections.sort(list, new NaturalOrderComparator());
        this.list = list;
        this.selected = "";
    }
    
    protected int func_148127_b() {
        return this.list.size();
    }
    
    protected void func_148144_a(final int i, final boolean flag, final int j, final int k) {
        if (this.selected != null && this.selected.equals(this.list.get(i)) && flag) {
            this.parent.doubleClicked();
        }
        this.selected = this.list.get(i);
        if (this.selectedList.contains(this.selected)) {
            this.selectedList.remove(this.selected);
        }
        else {
            this.selectedList.add(this.selected);
        }
        this.parent.elementClicked();
    }
    
    protected boolean func_148131_a(final int i) {
        if (!this.multiSelect) {
            return this.selected != null && this.selected.equals(this.list.get(i));
        }
        return this.selectedList.contains(this.list.get(i));
    }
    
    protected int func_148138_e() {
        return this.list.size() * this.size;
    }
    
    protected void func_148123_a() {
        this.parent.func_146276_q_();
    }
    
    protected void func_192637_a(final int i, final int j, final int k, final int l, final int var6, final int var7, final float partialTick) {
        final String s = this.list.get(i);
        this.parent.func_73731_b(this.parent.getFontRenderer(), s, j + 50, k + 3, 16777215);
    }
    
    public void clear() {
        this.list.clear();
    }
}
