// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui.custom;

import com.creativemd.creativecore.common.gui.controls.gui.GuiComboBoxExtension;
import net.minecraft.client.renderer.GlStateManager;
import com.creativemd.creativecore.common.gui.client.style.Style;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import com.creativemd.creativecore.common.gui.event.ControlEvent;
import com.creativemd.creativecore.common.gui.GuiControl;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import com.creativemd.creativecore.common.utils.type.HashMapList;
import com.creativemd.creativecore.common.gui.controls.gui.GuiComboBox;

public abstract class GuiStackSelector extends GuiComboBox
{
    protected HashMapList<String, ItemStack> stacks;
    public EntityPlayer player;
    public boolean searchBar;
    protected ItemStack selected;
    
    public GuiStackSelector(final String name, final int x, final int y, final int width, final EntityPlayer player, final boolean searchBar) {
        super(name, x, y, width, new ArrayList<String>());
        this.selected = ItemStack.field_190927_a;
        this.searchBar = searchBar;
        this.player = player;
        this.updateCollectedStacks();
        this.selectFirst();
    }
    
    public boolean selectFirst() {
        if (this.stacks != null) {
            final ItemStack first = this.stacks.getFirst();
            if (first != null) {
                this.setSelected(first);
                return true;
            }
        }
        return false;
    }
    
    @Override
    public EntityPlayer getPlayer() {
        return this.player;
    }
    
    protected abstract HashMapList<String, ItemStack> collectItems();
    
    public void updateCollectedStacks() {
        this.stacks = this.collectItems();
    }
    
    public boolean setSelected(final ItemStack stack) {
        if (this.stacks.contains(stack)) {
            String display;
            try {
                display = stack.func_82833_r();
            }
            catch (final Exception e) {
                display = ((ResourceLocation)Item.field_150901_e.func_177774_c((Object)stack.func_77973_b())).toString();
            }
            this.caption = display;
            this.selected = stack;
            this.raiseEvent(new GuiControlChangedEvent(this));
            return true;
        }
        return false;
    }
    
    public HashMapList<String, ItemStack> getStacks() {
        return this.stacks;
    }
    
    public ItemStack getSelected() {
        return this.selected;
    }
    
    @Override
    protected int getAdditionalSize() {
        return 22;
    }
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height) {
        super.renderContent(helper, style, width, height);
        final ItemStack stack = this.getSelected();
        if (!stack.func_190926_b()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(width / 2 - (helper.getStringWidth(this.caption) + this.getAdditionalSize()) / 2), (float)(height / 2 - 8), 0.0f);
            helper.drawItemStack(stack, 0, 0, 16, 16);
            GlStateManager.func_179121_F();
        }
    }
    
    @Override
    protected GuiComboBoxExtension createBox() {
        return new GuiStackSelectorExtension(this.name + "extension", this.getPlayer(), this.posX, this.posY + this.height, this.width - this.getContentOffset() * 2, 80, this);
    }
    
    @Override
    public boolean select(final String line) {
        return false;
    }
}
