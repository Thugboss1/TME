// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.api;

import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;

public class CheckButtonRecipe extends CheckButton
{
    private String propertyKey;
    
    public CheckButtonRecipe(final GuiBase parent, final int id, final int xPos, final int yPos, final String displayString, final boolean isChecked, final String propertyKey) {
        super(parent, id, xPos, yPos, displayString, isChecked);
        this.propertyKey = propertyKey;
    }
    
    @Override
    public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
        if (this.field_146124_l && this.field_146125_m && mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g) {
            this.setIsChecked(!this.isChecked());
            this.parent.selectedSlot.getPropertyMap().put(this.getPropertyKey(), this.isChecked());
            if (this.isChecked()) {
                this.updateSlider();
            }
            else {
                for (final Slider slider : this.parent.getMenu().getSliders(this)) {
                    this.parent.getButtonList().remove(slider);
                }
            }
            return true;
        }
        return false;
    }
    
    private void updateSlider() {
        for (final Slider slider : this.parent.getMenu().getSliders(this)) {
            if (GuiBase.isBlock(this.parent.selectedSlot.func_75211_c())) {
                final Block b = Block.func_149634_a(this.parent.selectedSlot.func_75211_c().func_77973_b());
                final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                b.func_149666_a(CreativeTabs.field_78027_g, (NonNullList)list);
                slider.setValue((double)this.parent.selectedSlot.getProperty(slider.getPropertyKey()));
                slider.maxValue = list.size() - 1;
                slider.updateSlider();
            }
            else if (this.parent.selectedSlot.func_75211_c().func_77973_b().func_77614_k()) {
                final NonNullList<ItemStack> list2 = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                this.parent.selectedSlot.func_75211_c().func_77973_b().func_150895_a(CreativeTabs.field_78027_g, (NonNullList)list2);
                slider.setValue((double)this.parent.selectedSlot.getProperty(slider.getPropertyKey()));
                slider.maxValue = list2.size() - 1;
                slider.updateSlider();
            }
            else {
                slider.setValue((double)this.parent.selectedSlot.getProperty(slider.getPropertyKey()));
                slider.maxValue = this.parent.selectedSlot.func_75211_c().func_77958_k();
                slider.updateSlider();
            }
            this.parent.getButtonList().add((GuiButton)slider);
        }
    }
    
    @Override
    public void setIsChecked(final boolean isChecked) {
        super.setIsChecked(isChecked);
        if (this.isChecked()) {
            this.updateSlider();
            for (final GuiButton but : this.incompatible) {
                but.field_146124_l = false;
            }
        }
        else {
            for (final Slider slider : this.parent.getMenu().getSliders(this)) {
                this.parent.getButtonList().remove(slider);
            }
            for (final GuiButton but : this.incompatible) {
                but.field_146124_l = true;
            }
        }
    }
    
    public String getPropertyKey() {
        return this.propertyKey;
    }
}
