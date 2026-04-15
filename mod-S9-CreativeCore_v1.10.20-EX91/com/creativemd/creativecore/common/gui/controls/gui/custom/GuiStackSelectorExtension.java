// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui.custom;

import com.creativemd.creativecore.common.gui.controls.container.client.GuiSlotControl;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlClickEvent;
import com.n247s.api.eventapi.eventsystem.CustomEventSubscribe;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import java.util.Iterator;
import net.minecraft.inventory.Slot;
import com.creativemd.creativecore.common.gui.controls.container.SlotControlNoSync;
import net.minecraft.inventory.IInventory;
import com.creativemd.creativecore.common.slots.SlotPreview;
import net.minecraft.inventory.InventoryBasic;
import com.creativemd.creativecore.common.gui.controls.gui.GuiLabel;
import com.creativemd.creativecore.common.gui.CoreControl;
import com.creativemd.creativecore.common.gui.controls.gui.GuiTextfield;
import java.util.Map;
import net.minecraft.item.ItemStack;
import com.creativemd.creativecore.common.utils.type.HashMapList;
import java.util.List;
import com.creativemd.creativecore.common.gui.controls.gui.GuiComboBox;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import com.creativemd.creativecore.common.gui.controls.gui.GuiComboBoxExtension;

public class GuiStackSelectorExtension extends GuiComboBoxExtension
{
    public String search;
    
    public GuiStackSelectorExtension(final String name, final EntityPlayer player, final int x, final int y, final int width, final int height, final GuiStackSelector comboBox) {
        super(name, comboBox, x, y, width, height, new ArrayList<String>());
        this.search = "";
    }
    
    @Override
    public void onOpened() {
        super.onOpened();
        this.addListener(this);
    }
    
    @Override
    public void onClosed() {
        super.onClosed();
        this.removeListener(this);
    }
    
    @Override
    public void reloadControls() {
        if (this.comboBox == null) {
            return;
        }
        final HashMapList<String, ItemStack> stacks = (this.search == null || this.search.equals("")) ? ((GuiStackSelector)this.comboBox).getStacks() : new HashMapList<String, ItemStack>();
        if (this.search != null && !this.search.equals("")) {
            for (final Map.Entry<String, ArrayList<ItemStack>> entry : ((GuiStackSelector)this.comboBox).getStacks().entrySet()) {
                for (final ItemStack stack : entry.getValue()) {
                    if (GuiStackSelectorAll.contains(this.search, stack)) {
                        stacks.add(entry.getKey(), stack);
                    }
                }
            }
        }
        int height = 0;
        GuiTextfield textfield = null;
        if (((GuiStackSelector)this.comboBox).searchBar && this.controls.size() > 0) {
            textfield = this.controls.get(0);
        }
        this.controls.clear();
        if (((GuiStackSelector)this.comboBox).searchBar) {
            height += 4;
            if (textfield == null) {
                textfield = new GuiTextfield("searchBar", (this.search == null) ? "" : this.search, 3, height, this.width - 20, 10);
            }
            this.controls.add(textfield);
            height += textfield.height;
            textfield.focused = true;
        }
        for (final Map.Entry<String, ArrayList<ItemStack>> entry2 : stacks.entrySet()) {
            final GuiLabel label = new GuiLabel(CoreControl.translate(entry2.getKey()), 3, height);
            label.width = this.width - 20;
            label.height = 14;
            this.controls.add(label);
            height += label.height;
            final int SlotsPerRow = (this.width - 20) / 18;
            final InventoryBasic basic = new InventoryBasic((String)entry2.getKey(), false, entry2.getValue().size());
            int i = 0;
            for (final ItemStack stack2 : entry2.getValue()) {
                basic.func_70299_a(i, stack2);
                final int row = i / SlotsPerRow;
                this.addControl(new SlotControlNoSync(new SlotPreview((IInventory)basic, i, (i - row * SlotsPerRow) * 18, height + row * 18)).getGuiControl());
                ++i;
            }
            height += (int)(Math.ceil(i / (double)SlotsPerRow) * 18.0);
        }
    }
    
    @CustomEventSubscribe
    public void onChanged(final GuiControlChangedEvent event) {
        if (event.source.is("searchBar")) {
            this.search = ((GuiTextfield)event.source).text;
            this.reloadControls();
            this.refreshControls();
        }
    }
    
    @CustomEventSubscribe
    public void onLabelClicked(final GuiControlClickEvent event) {
        if (event.source instanceof GuiSlotControl && event.source.parent == this) {
            ((GuiStackSelector)this.comboBox).setSelected(((GuiSlotControl)event.source).slot.slot.func_75211_c());
            this.comboBox.closeBox();
        }
    }
    
    @Override
    public boolean mouseScrolled(final int posX, final int posY, final int scrolled) {
        return super.mouseScrolled(posX, posY, scrolled);
    }
}
