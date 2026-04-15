// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.gui;

import java.util.Iterator;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;
import com.latmod.mods.itemfilters.filters.LogicFilter;
import com.latmod.mods.itemfilters.api.IRegisteredItemFilter;
import java.util.function.Supplier;
import java.util.Map;
import com.latmod.mods.itemfilters.api.ItemFiltersAPI;
import com.latmod.mods.itemfilters.item.ItemFilter;
import net.minecraft.client.gui.GuiScreen;

public class GuiSelectFilter extends GuiScreen
{
    public final ItemFilter.ItemFilterData data;
    public final Runnable save;
    
    public GuiSelectFilter(final ItemFilter.ItemFilterData d, final Runnable s) {
        this.data = d;
        this.save = s;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        int s = 0;
        for (final Map.Entry<String, Supplier<IRegisteredItemFilter>> entry : ItemFiltersAPI.REGISTRY.entrySet()) {
            if (!(entry.getValue().get() instanceof LogicFilter)) {
                ++s;
            }
        }
        final int offY = (this.field_146295_m - s * 24) / 2;
        int i = 0;
        for (final Map.Entry<String, Supplier<IRegisteredItemFilter>> entry2 : ItemFiltersAPI.REGISTRY.entrySet()) {
            if (!(entry2.getValue().get() instanceof LogicFilter)) {
                final String n = I18n.func_135052_a("filter.itemfilters." + entry2.getKey() + ".name", new Object[0]);
                final int w = this.field_146289_q.func_78256_a(n) + 12;
                this.func_189646_b((GuiButton)new ButtonFilter(i, (this.field_146294_l - w) / 2, offY + i * 24 - 2, w, 20, n, entry2));
                ++i;
            }
        }
    }
    
    protected void func_146284_a(final GuiButton button) {
        if (button instanceof ButtonFilter) {
            this.field_146297_k.field_71439_g.func_71053_j();
            this.data.filter = ((ButtonFilter)button).entry.getValue().get();
            this.save.run();
        }
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
    
    private class ButtonFilter extends GuiButton
    {
        private final Map.Entry<String, Supplier<IRegisteredItemFilter>> entry;
        
        public ButtonFilter(final int i, final int x, final int y, final int w, final int h, final String s, final Map.Entry<String, Supplier<IRegisteredItemFilter>> e) {
            super(i, x, y, w, h, s);
            this.entry = e;
        }
    }
}
