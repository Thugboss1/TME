// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.client.gui.craftingtable;

import net.minecraft.util.ResourceLocation;
import com.blamejared.ctgui.api.SlotRecipe;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Collections;
import net.minecraft.client.gui.GuiButton;
import com.blamejared.ctgui.api.ContainerBase;
import com.blamejared.ctgui.api.CheckButton;
import com.blamejared.ctgui.api.GuiBase;

public class GuiCraftingTable extends GuiBase
{
    private CheckButton shaped;
    private CheckButton shapeless;
    private CheckButton mirror;
    
    public GuiCraftingTable(final ContainerBase container) {
        super(container, 176, 166, true);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.shaped = new CheckButton(this, 2910, this.getGuiLeft(), this.getGuiTop() + this.getYSize() + 4, "Shaped", true);
        this.shapeless = new CheckButton(this, 2911, this.getGuiLeft() + 54, this.getGuiTop() + this.getYSize() + 4, "Shapeless", false);
        this.mirror = new CheckButton(this, 2912, this.getGuiLeft() + 54 + 74, this.getGuiTop() + this.getYSize() + 4, "Mirror", false);
        this.shaped.setBackgroundSize(50);
        this.shapeless.setBackgroundSize(70);
        this.mirror.setBackgroundSize(50);
        this.getButtonList().add((GuiButton)this.shapeless);
        this.getButtonList().add((GuiButton)this.shaped);
        this.getButtonList().add((GuiButton)this.mirror);
        this.shaped.setIncompatible((List<GuiButton>)Collections.singletonList(this.shapeless));
        this.shapeless.setIncompatible(Arrays.asList((GuiButton)this.shaped, (GuiButton)this.mirror));
        this.mirror.setIncompatible(Collections.singletonList(this.remove));
        this.shaped.setIsChecked(true);
    }
    
    @Override
    public String getOutputAdd() {
        String type = "add";
        boolean shapel = false;
        if (this.shapeless.isChecked()) {
            type += "Shapeless";
            shapel = true;
        }
        else if (this.shaped.isChecked()) {
            type += "Shaped";
        }
        if (this.mirror.isChecked()) {
            type += "Mirrored";
        }
        if (shapel) {
            final List<String> stacks = new ArrayList<String>();
            for (int i = 1; i < this.container.getRecipeSlots().size(); ++i) {
                final SlotRecipe slot = this.container.getRecipeSlots().get(i);
                if (slot.func_75216_d()) {
                    stacks.add(slot.getItemString());
                }
            }
            return String.format("recipes.%s(%s, [%s]);", type, this.container.getRecipeSlots().get(0).getItemString(), String.join(",", stacks));
        }
        return String.format("recipes.%s(%s, [[%s, %s, %s],[%s, %s, %s], [%s, %s, %s]]);", type, this.container.getRecipeSlots().get(0).getItemString(), this.container.getRecipeSlots().get(1).getItemString(), this.container.getRecipeSlots().get(2).getItemString(), this.container.getRecipeSlots().get(3).getItemString(), this.container.getRecipeSlots().get(4).getItemString(), this.container.getRecipeSlots().get(5).getItemString(), this.container.getRecipeSlots().get(6).getItemString(), this.container.getRecipeSlots().get(7).getItemString(), this.container.getRecipeSlots().get(8).getItemString(), this.container.getRecipeSlots().get(9).getItemString());
    }
    
    private String getShapelessItem(final SlotRecipe slot, final boolean first) {
        String ret = "";
        if (slot.func_75211_c().func_190926_b()) {
            return "";
        }
        if (slot.func_75216_d()) {
            if (!first) {
                ret += ", ";
            }
            ret += slot.getItemString();
        }
        return ret.isEmpty() ? ret : ret;
    }
    
    @Override
    public String getOutputRemove() {
        boolean hasrecipe = false;
        for (int i = 1; i < this.container.getRecipeSlots().size(); ++i) {
            final SlotRecipe slot = this.container.getRecipeSlots().get(i);
            if (slot.func_75216_d()) {
                hasrecipe = true;
            }
        }
        final boolean shapel = this.shapeless.isChecked();
        if (shapel) {
            return String.format("recipes.removeShapeless(%s, [%s%s%s%s%s%s%s%s%s]);", this.container.getRecipeSlots().get(0).getItemString(), this.getShapelessItem(this.container.getRecipeSlots().get(1), true), this.getShapelessItem(this.container.getRecipeSlots().get(2), false), this.getShapelessItem(this.container.getRecipeSlots().get(3), false), this.getShapelessItem(this.container.getRecipeSlots().get(4), false), this.getShapelessItem(this.container.getRecipeSlots().get(5), false), this.getShapelessItem(this.container.getRecipeSlots().get(6), false), this.getShapelessItem(this.container.getRecipeSlots().get(7), false), this.getShapelessItem(this.container.getRecipeSlots().get(8), false), this.getShapelessItem(this.container.getRecipeSlots().get(9), false)).replace("[,", "[");
        }
        return hasrecipe ? String.format("recipes.removeShaped(%s, [[%s, %s, %s],[%s, %s, %s], [%s, %s, %s]]);", this.container.getRecipeSlots().get(0).getItemString(), this.container.getRecipeSlots().get(1).getItemString(), this.container.getRecipeSlots().get(2).getItemString(), this.container.getRecipeSlots().get(3).getItemString(), this.container.getRecipeSlots().get(4).getItemString(), this.container.getRecipeSlots().get(5).getItemString(), this.container.getRecipeSlots().get(6).getItemString(), this.container.getRecipeSlots().get(7).getItemString(), this.container.getRecipeSlots().get(8).getItemString(), this.container.getRecipeSlots().get(9).getItemString()) : String.format("recipes.remove(%s);", this.container.getRecipeSlots().get(0).getItemString());
    }
    
    @Override
    public ResourceLocation getTexture() {
        return new ResourceLocation("textures/gui/container/crafting_table.png");
    }
}
