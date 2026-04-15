// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui;

import net.minecraft.item.Item;
import com.google.common.base.CaseFormat;
import net.minecraftforge.oredict.OreDictionary;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.io.IOException;
import com.brandon3055.draconicevolution.integration.ModHelper;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import com.brandon3055.brandonscore.client.gui.ButtonColourRect;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiTextField;
import com.brandon3055.draconicevolution.inventory.ContainerRecipeBuilder;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiRecipeBuilder extends GuiContainer
{
    private ContainerRecipeBuilder container;
    private GuiTextField textField;
    private int recipeType;
    private GuiButton genShaped;
    private GuiButton genShapeless;
    private GuiButton genOre;
    private GuiButton genFusion;
    private boolean ore;
    
    public GuiRecipeBuilder(final EntityPlayer player) {
        super((Container)new ContainerRecipeBuilder(player));
        this.recipeType = 0;
        this.ore = true;
        (this.container = (ContainerRecipeBuilder)this.field_147002_h).arangeCraftingSlots(0);
        this.field_146999_f = 200;
        this.field_147000_g = 230;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        (this.textField = new GuiTextField(0, this.field_146289_q, 1, this.field_147009_r + 119, this.field_147003_i + this.field_146999_f, 12)).func_146185_a(false);
        this.textField.func_146193_g(65280);
        this.textField.func_146203_f(1000);
        this.field_146292_n.clear();
        this.field_146292_n.add(new ButtonColourRect(0, "Crafting", this.field_147003_i + 18, this.field_147009_r + 130, 50, 12, -12320768, -16777114, -16751104));
        this.field_146292_n.add(new ButtonColourRect(1, "Fusion", this.field_147003_i + 70, this.field_147009_r + 130, 50, 12, -12320768, -16777114, -16751104));
        this.field_146292_n.add(new ButtonColourRect(9, "Copy", this.field_147003_i + this.field_146999_f - 31, this.field_147009_r + 130, 29, 12, -12320768, -16777114, -16751104));
        this.field_146292_n.add(this.genShaped = (GuiButton)new ButtonColourRect(10, "Shaped", this.field_147003_i + 18, this.field_147009_r + 100, 42, 12, -12320768, -16777114, -16751104));
        this.field_146292_n.add(this.genShapeless = (GuiButton)new ButtonColourRect(11, "Shapeless", this.field_147003_i + 61, this.field_147009_r + 100, 56, 12, -12320768, -16777114, -16751104));
        this.field_146292_n.add(this.genOre = (GuiButton)new ButtonColourRect(12, "Ore: true", this.field_147003_i + 118, this.field_147009_r + 100, 56, 12, -12320768, -16777114, -16751104));
        this.field_146292_n.add(this.genFusion = (GuiButton)new ButtonColourRect(13, "Gen Fusion", this.field_147003_i + 18, this.field_147009_r + 100, 70, 12, -12320768, -16777114, -16751104));
        this.field_146292_n.add(new ButtonColourRect(100, "Reload Recipes", this.field_147003_i - 90, this.field_147009_r + this.field_147000_g - 12, 90, 12, -12320768, -16777114, -16751104));
        this.genFusion.field_146125_m = false;
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GuiHelper.drawBorderedRect(this.field_147003_i, this.field_147009_r, this.field_146999_f, this.field_147000_g, 1, -16777216, -65536);
        GuiHelper.drawBorderedRect(0, this.field_147009_r + 117, this.field_147003_i + this.field_146999_f, 12, 1, -15658735, -1);
        final int posX = 20;
        int posY = 145;
        GuiHelper.drawBorderedRect(this.field_147003_i + posX - 2, this.field_147009_r + posY - 2, 164, 78, 1, -16777216, -16711681);
        for (int x = 0; x < 9; ++x) {
            GuiHelper.drawBorderedRect(this.field_147003_i + posX + 18 * x - 1, this.field_147009_r + posY + 57, 18, 18, 1, -5592406, -12303292);
        }
        for (int y = 0; y < 3; ++y) {
            for (int x2 = 0; x2 < 9; ++x2) {
                GuiHelper.drawBorderedRect(this.field_147003_i + posX + 18 * x2 - 1, this.field_147009_r + posY + y * 18 - 1, 18, 18, 1, -5592406, -12303292);
            }
        }
        if (this.recipeType == 0) {
            posY = 30;
            for (int y = 0; y < 3; ++y) {
                for (int x2 = 0; x2 < 3; ++x2) {
                    GuiHelper.drawBorderedRect(this.field_147003_i + posX + 18 * x2 - 1, this.field_147009_r + posY + y * 18 - 1, 18, 18, 1, -5592406, -12303292);
                }
            }
            GuiHelper.drawBorderedRect(this.field_147003_i + 70 + 36, this.field_147009_r + posY + 18 - 1, 18, 18, 1, -5592406, -12303292);
        }
        else {
            GuiHelper.drawBorderedRect(this.field_147003_i + 89 - 18, this.field_147009_r + 19, 18, 18, 1, -5592406, -12303292);
            GuiHelper.drawBorderedRect(this.field_147003_i + 89 + 18, this.field_147009_r + 19, 18, 18, 1, -5592406, -12303292);
            for (int i = 1; i < 10; ++i) {
                GuiHelper.drawBorderedRect(this.field_147003_i + 19 + (i - 1) * 18, this.field_147009_r + 49, 18, 18, 1, -5592406, -12303292);
                GuiHelper.drawBorderedRect(this.field_147003_i + 19 + (i - 1) * 18, this.field_147009_r + 67, 18, 18, 1, -5592406, -12303292);
            }
        }
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        GlStateManager.func_179140_f();
        GlStateManager.func_179084_k();
        this.textField.func_146194_f();
        GlStateManager.func_179094_E();
        GlStateManager.func_179139_a(0.666, 0.666, 0.666);
        this.field_146289_q.func_78279_b(this.textField.func_146179_b(), 5, 5, (int)((this.field_147003_i + this.field_146999_f - 10) * 1.5), 16777215);
        GlStateManager.func_179121_F();
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button.field_146127_k <= 1) {
            this.container.arangeCraftingSlots(this.recipeType = button.field_146127_k);
            if (button.field_146127_k == 0) {
                final GuiButton genShaped = this.genShaped;
                final GuiButton genShapeless = this.genShapeless;
                final boolean b = true;
                genShapeless.field_146125_m = b;
                genShaped.field_146125_m = b;
                this.genFusion.field_146125_m = false;
            }
            else {
                final GuiButton genShaped2 = this.genShaped;
                final GuiButton genShapeless2 = this.genShapeless;
                final boolean b2 = false;
                genShapeless2.field_146125_m = b2;
                genShaped2.field_146125_m = b2;
                this.genFusion.field_146125_m = true;
            }
        }
        else if (button.field_146127_k == 2) {
            this.container.inventoryCache.func_174888_l();
        }
        else if (button == this.genOre) {
            this.ore = !this.ore;
            this.genOre.field_146126_j = "Ore: " + this.ore;
        }
        else if (button == this.genShaped) {
            this.buildShaped(this.ore);
        }
        else if (button == this.genShapeless) {
            this.buildShapeless(this.ore);
        }
        else if (button == this.genFusion) {
            this.buildFusion(this.ore);
        }
        else if (button.field_146127_k == 9) {
            try {
                final StringSelection stringselection = new StringSelection(this.textField.func_146179_b());
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringselection, null);
            }
            catch (final Exception ex) {}
        }
        else if (button.field_146127_k == 100) {
            ModHelper.reloadJEI();
        }
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        this.textField.func_146192_a(mouseX, mouseY, mouseButton);
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (!this.textField.func_146201_a(typedChar, keyCode)) {
            super.func_73869_a(typedChar, keyCode);
        }
    }
    
    private void buildShaped(final boolean ore) {
        final ItemStack output = this.container.inventoryCache.func_70301_a(0);
        if (output == null) {
            this.textField.func_146180_a("No Output Detected");
            return;
        }
        StringBuilder recipeString = new StringBuilder();
        if (output.func_190916_E() > 1 || output.func_77952_i() > 0) {
            if (output.func_77952_i() > 0) {
                recipeString.append(String.format("new ItemStack(%s, %s, %s)", findItemString(output, false), output.func_190916_E(), output.func_77952_i()));
            }
            else {
                recipeString.append(String.format("new ItemStack(%s, %s)", findItemString(output, false), output.func_190916_E()));
            }
        }
        else {
            recipeString.append(findItemString(output, false));
        }
        final Map<String, String> charMap = new LinkedHashMap<String, String>();
        final Map<String, ItemStack> stackMap = new HashMap<String, ItemStack>();
        char lastChar = 'A';
        recipeString.append(", \"");
        for (int i = 1; i < 10; ++i) {
            final ItemStack stack = this.container.inventoryCache.func_70301_a(i);
            if (stack.func_190926_b()) {
                recipeString.append(" ");
            }
            else {
                if (!charMap.containsKey(stack.toString())) {
                    charMap.put(stack.toString(), String.valueOf(lastChar));
                    stackMap.put(stack.toString(), stack);
                    ++lastChar;
                }
                recipeString.append(charMap.get(stack.toString()));
            }
            if (i % 3 == 0) {
                recipeString.append((i == 9) ? "\", " : "\", \"");
            }
        }
        for (final String stackString : charMap.keySet()) {
            final String charString = charMap.get(stackString);
            final ItemStack stack2 = stackMap.get(stackString);
            recipeString.append(String.format("'%s', ", charString));
            if (stack2.func_77952_i() > 0) {
                recipeString.append(String.format("new ItemStack(%s, 1, %s), ", findItemString(stack2, false), stack2.func_77952_i()));
            }
            else {
                recipeString.append(findItemString(stack2, ore)).append(", ");
            }
        }
        recipeString = new StringBuilder(recipeString.substring(0, recipeString.lastIndexOf(",")));
        this.textField.func_146180_a(recipeString.toString());
    }
    
    private void buildShapeless(final boolean ore) {
        final ItemStack output = this.container.inventoryCache.func_70301_a(0);
        if (output.func_190926_b()) {
            this.textField.func_146180_a("No Output Detected");
            return;
        }
        String recipeString = "";
        if (output.func_190916_E() > 1 || output.func_77952_i() > 0) {
            if (output.func_77952_i() > 0) {
                recipeString += String.format("new ItemStack(%s, %s, %s)", findItemString(output, false), output.func_190916_E(), output.func_77952_i());
            }
            else {
                recipeString += String.format("new ItemStack(%s, %s)", findItemString(output, false), output.func_190916_E());
            }
        }
        else {
            recipeString += findItemString(output, false);
        }
        recipeString += ", ";
        for (int i = 1; i < 10; ++i) {
            final ItemStack stack = this.container.inventoryCache.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77952_i() > 0) {
                    recipeString += String.format("new ItemStack(%s, 1, %s), ", findItemString(stack, false), stack.func_77952_i());
                }
                else {
                    recipeString = recipeString + findItemString(stack, ore) + ", ";
                }
            }
        }
        recipeString = recipeString.substring(0, recipeString.lastIndexOf(","));
        this.textField.func_146180_a(recipeString);
    }
    
    private void buildFusion(final boolean ore) {
        final ItemStack input = this.container.inventoryCache.func_70301_a(0);
        final ItemStack output = this.container.inventoryCache.func_70301_a(1);
        if (output.func_190926_b() || input.func_190926_b()) {
            this.textField.func_146180_a("No Output and or Input Detected");
            return;
        }
        StringBuilder recipeString = new StringBuilder();
        if (output.func_190916_E() > 1 || output.func_77952_i() > 0) {
            if (output.func_77952_i() > 0) {
                recipeString.append(String.format("new ItemStack(%s, %s, %s)", findItemString(output, false), output.func_190916_E(), output.func_77952_i()));
            }
            else {
                recipeString.append(String.format("new ItemStack(%s, %s)", findItemString(output, false), output.func_190916_E()));
            }
        }
        else {
            recipeString.append(String.format("new ItemStack(%s)", findItemString(output, false)));
        }
        recipeString.append(", ");
        if (input.func_190916_E() > 1 || input.func_77952_i() > 0) {
            if (input.func_77952_i() > 0) {
                recipeString.append(String.format("new ItemStack(%s, %s, %s)", findItemString(input, false), input.func_190916_E(), input.func_77952_i()));
            }
            else {
                recipeString.append(String.format("new ItemStack(%s, %s)", findItemString(input, false), input.func_190916_E()));
            }
        }
        else {
            recipeString.append(String.format("new ItemStack(%s)", findItemString(input, false)));
        }
        recipeString.append(", [RF Cost], [Tier], ");
        for (int i = 2; i < this.container.inventoryCache.func_70302_i_(); ++i) {
            final ItemStack stack = this.container.inventoryCache.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77952_i() > 0) {
                    recipeString.append(String.format("new ItemStack(%s, 1, %s), ", findItemString(stack, false), stack.func_77952_i()));
                }
                else {
                    recipeString.append(findItemString(stack, ore)).append(", ");
                }
            }
        }
        recipeString = new StringBuilder(recipeString.substring(0, recipeString.lastIndexOf(",")));
        this.textField.func_146180_a(recipeString.toString());
    }
    
    private static String findItemString(final ItemStack stack, final boolean findOre) {
        if (findOre && OreDictionary.getOreIDs(stack).length > 0) {
            return "\"" + OreDictionary.getOreName(OreDictionary.getOreIDs(stack)[0]) + "\"";
        }
        final Item item = stack.func_77973_b();
        if (item.getRegistryName().func_110624_b().equals("minecraft")) {
            return item.getRegistryName().func_110623_a().toUpperCase();
        }
        if (item.getRegistryName().func_110624_b().equals("draconicevolution")) {
            return CaseFormat.LOWER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, item.getRegistryName().func_110623_a());
        }
        return "Unknown";
    }
}
