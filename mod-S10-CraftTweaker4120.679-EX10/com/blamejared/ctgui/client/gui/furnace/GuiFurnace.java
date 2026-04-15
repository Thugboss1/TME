// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.client.gui.furnace;

import net.minecraft.util.ResourceLocation;
import com.blamejared.ctgui.api.SlotRecipe;
import net.minecraft.client.gui.GuiButton;
import com.blamejared.ctgui.api.ContainerBase;
import com.blamejared.ctgui.api.Slider;
import com.blamejared.ctgui.api.GuiBase;

public class GuiFurnace extends GuiBase
{
    private Slider xpSlider;
    
    public GuiFurnace(final ContainerBase container) {
        super(container, 176, 166, false);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.xpSlider = new Slider("slider", 10, this.getGuiLeft() - 102 - 2, this.getGuiTop() + this.getYSize() + 20, this.getXSize() + 102, 20, "XP= ", "", 0.0, 50.0, 0.0, true, true);
        this.getButtonList().add((GuiButton)this.xpSlider);
    }
    
    @Override
    public void func_73876_c() {
        super.func_73876_c();
        if (!this.container.getRecipeSlots().get(0).func_75216_d()) {
            this.add.field_146124_l = false;
            this.remove.field_146124_l = false;
        }
    }
    
    @Override
    public String getOutputAdd() {
        return String.format("furnace.addRecipe(%s, %s, %s);", this.container.getRecipeSlots().get(0).getItemString(), this.container.getRecipeSlots().get(1).getItemString(), this.xpSlider.getValue() + 0.0);
    }
    
    @Override
    public String getOutputRemove() {
        return String.format("furnace.remove(%s%s);", this.container.getRecipeSlots().get(0).getItemString(), this.container.getRecipeSlots().get(1).func_75216_d() ? (", " + this.container.getRecipeSlots().get(1).getItemString()) : "");
    }
    
    @Override
    public ResourceLocation getTexture() {
        return new ResourceLocation("textures/gui/container/furnace.png");
    }
}
