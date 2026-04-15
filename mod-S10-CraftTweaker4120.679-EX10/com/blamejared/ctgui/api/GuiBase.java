// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.api;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import java.util.List;
import crafttweaker.mc1120.CraftTweaker;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.LinkedList;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Arrays;
import java.awt.Rectangle;
import java.util.Iterator;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Container;
import com.blamejared.ctgui.client.gui.GuiMenu;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.inventory.GuiContainer;

public abstract class GuiBase extends GuiContainer
{
    public SlotRecipe selectedSlot;
    public GuiTextField editingField;
    public GuiButton add;
    public GuiButton remove;
    protected ContainerBase container;
    private GuiMenu menu;
    private boolean shouldOpenMenu;
    
    public GuiBase(final ContainerBase container, final int xSize, final int ySize, final boolean shouldOpenMenu) {
        super((Container)container);
        this.menu = new GuiMenu();
        this.container = container;
        this.field_146999_f = xSize;
        this.field_147000_g = ySize;
        this.shouldOpenMenu = shouldOpenMenu;
    }
    
    public static boolean isBlock(final ItemStack stack) {
        final ResourceLocation name = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)Block.func_149634_a(stack.func_77973_b()));
        return !name.toString().equals("minecraft:air") && Block.field_149771_c.func_148741_d((Object)name);
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        if (this.shouldOpenMenu) {
            this.menu.open(this, this.field_147003_i - 102, this.field_147009_r + 2);
        }
        (this.editingField = new GuiTextField(2906, this.field_146289_q, this.field_147003_i - 104, this.field_147009_r - 26, this.field_146999_f + 102, 20)).func_146203_f(Integer.MAX_VALUE);
        this.editingField.func_146184_c(true);
        this.add = new GuiButton(2906, this.getGuiLeft() + 86, this.getGuiTop() + 8, this.field_146289_q.func_78256_a("Add") + 4, 20, "Add");
        this.getButtonList().add(this.add);
        this.remove = new GuiButton(2907, this.getGuiLeft() + 86 + 2 + this.field_146289_q.func_78256_a("Add") + 4, this.getGuiTop() + 8, this.field_146289_q.func_78256_a("Remove") + 4, 20, "Remove");
        this.getButtonList().add(this.remove);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.editingField.func_146194_f();
        this.func_191948_b(mouseX, mouseY);
    }
    
    private void clearMenu() {
        if (this.shouldOpenMenu) {
            this.menu.setState(false);
            this.menu.toggle(false);
            for (final Pair<CheckButtonRecipe, Slider[]> but : this.menu.getButtons()) {
                for (final Slider slider : (Slider[])but.getValue()) {
                    slider.setValue(0.0);
                    slider.maxValue = 0.0;
                    slider.updateSlider();
                    this.field_146292_n.remove(slider);
                }
            }
        }
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        if (this.selectedSlot != null) {
            if (!this.selectedSlot.func_75216_d()) {
                this.selectedSlot = null;
                this.editingField.func_146180_a("");
                this.clearMenu();
            }
            else {
                this.editingField.func_146180_a(this.selectedSlot.getItemString());
            }
        }
        else {
            this.editingField.func_146180_a("");
            this.clearMenu();
        }
        this.editingField.func_146178_a();
        final boolean[] canCreate = { true };
        this.container.getRecipeSlots().stream().filter(slot -> slot instanceof SlotRecipeOutput).filter(slot -> !slot.func_75216_d()).forEach(slot -> canCreate[0] = false);
        if (!canCreate[0]) {
            this.add.field_146124_l = false;
            this.remove.field_146124_l = false;
        }
        else {
            this.add.field_146124_l = true;
            this.remove.field_146124_l = true;
        }
        if (this.shouldOpenMenu && this.selectedSlot != null && this.selectedSlot.func_75216_d() && !this.selectedSlot.func_75211_c().func_77942_o()) {
            ((CheckButtonRecipe)this.menu.nbt.getLeft()).field_146124_l = false;
        }
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        final boolean[] clickedSlot = { false };
        for (final SlotRecipe slot : this.container.getRecipeSlots()) {
            final Rectangle rectangle = new Rectangle(this.field_147003_i + slot.field_75223_e, this.field_147009_r + slot.field_75221_f, 18, 18);
            if (rectangle.contains(mouseX, mouseY)) {
                switch (mouseButton) {
                    case 0: {
                        continue;
                    }
                    case 1: {
                        if (!slot.func_75216_d() || this.editingField == null) {
                            continue;
                        }
                        clickedSlot[0] = true;
                        this.selectedSlot = slot;
                        this.editingField.func_146180_a(slot.getItemString());
                        if (this.shouldOpenMenu) {
                            this.menu.toggle(true);
                            for (final Pair<CheckButtonRecipe, Slider[]> but : this.menu.getButtons()) {
                                this.field_146292_n.removeAll(Arrays.asList((Object[])but.getValue()));
                            }
                            this.menu.getFromMap(slot.getPropertyMap(), slot.getProperties());
                            continue;
                        }
                        continue;
                    }
                    case 2: {
                        clickedSlot[0] = true;
                        this.selectedSlot = null;
                        if (this.shouldOpenMenu) {
                            this.menu.toggle(false);
                            for (final Pair<CheckButtonRecipe, Slider[]> but : this.menu.getButtons()) {
                                for (final Slider slider : (Slider[])but.getValue()) {
                                    slider.updateSlider();
                                    this.field_146292_n.remove(slider);
                                }
                            }
                        }
                        if (this.editingField != null) {
                            this.editingField.func_146180_a("");
                            continue;
                        }
                        continue;
                    }
                }
            }
        }
        if (!clickedSlot[0]) {
            super.func_73864_a(mouseX, mouseY, mouseButton);
        }
    }
    
    public abstract String getOutputAdd();
    
    public abstract String getOutputRemove();
    
    public String getFileName() {
        return "recipes";
    }
    
    protected void func_146284_a(final GuiButton btn) {
        if (btn.equals(this.add)) {
            final File scriptFile = new File(new File("scripts"), String.format("/%s.zs", this.getFileName()));
            if (!scriptFile.exists()) {
                this.generateFile(scriptFile);
            }
            try {
                final List<String> lines = new LinkedList<String>();
                final BufferedReader reader = new BufferedReader(new FileReader(scriptFile));
                String line;
                while ((line = reader.readLine()) != null) {
                    lines.add(line);
                }
                if (lines.isEmpty()) {
                    this.generateFile(scriptFile);
                    while ((line = reader.readLine()) != null) {
                        lines.add(line);
                    }
                }
                reader.close();
                final PrintWriter writer = new PrintWriter(new FileWriter(scriptFile));
                for (int i = 0; i < lines.size(); ++i) {
                    String beforeLine = "";
                    if (i > 0) {
                        beforeLine = lines.get(i - 1);
                    }
                    final String lined = lines.get(i);
                    if (beforeLine.trim().equals("//#Add")) {
                        writer.println(this.getOutputAdd());
                    }
                    if (!lined.isEmpty()) {
                        writer.println(lined);
                    }
                }
                writer.close();
            }
            catch (final IOException e) {
                CraftTweaker.LOG.catching((Throwable)e);
            }
        }
        if (btn.equals(this.remove)) {
            final File scriptFile = new File(new File("scripts"), String.format("/%s.zs", this.getFileName()));
            if (!scriptFile.exists()) {
                this.generateFile(scriptFile);
            }
            try (final BufferedReader reader2 = new BufferedReader(new FileReader(scriptFile))) {
                final List<String> lines2 = new LinkedList<String>();
                String line2;
                while ((line2 = reader2.readLine()) != null) {
                    lines2.add(line2);
                }
                if (lines2.isEmpty()) {
                    this.generateFile(scriptFile);
                    while ((line2 = reader2.readLine()) != null) {
                        lines2.add(line2);
                    }
                }
                final PrintWriter writer2 = new PrintWriter(new FileWriter(scriptFile));
                for (int j = 0; j < lines2.size(); ++j) {
                    String beforeLine2 = "";
                    if (j > 0) {
                        beforeLine2 = lines2.get(j - 1);
                    }
                    final String lined2 = lines2.get(j);
                    if (beforeLine2.trim().equals("//#Remove")) {
                        writer2.println(this.getOutputRemove());
                    }
                    if (!lined2.isEmpty()) {
                        writer2.println(lined2);
                    }
                }
                writer2.close();
            }
            catch (final IOException e) {
                CraftTweaker.LOG.catching((Throwable)e);
            }
        }
    }
    
    public abstract ResourceLocation getTexture();
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179123_a();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.getTexture());
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        GlStateManager.func_179099_b();
        if (this.selectedSlot != null) {
            GlStateManager.func_179135_a(true, true, true, false);
            this.func_73733_a(this.field_147003_i + this.selectedSlot.field_75223_e, this.field_147009_r + this.selectedSlot.field_75221_f, this.field_147003_i + this.selectedSlot.field_75223_e + 16, this.field_147009_r + this.selectedSlot.field_75221_f + 16, Color.cyan.darker().getRGB(), Color.cyan.darker().getRGB());
            GlStateManager.func_179135_a(true, true, true, true);
        }
    }
    
    public List<GuiButton> getButtonList() {
        return this.field_146292_n;
    }
    
    public int getGuiLeft() {
        return this.field_147003_i;
    }
    
    public int getGuiTop() {
        return this.field_147009_r;
    }
    
    public int getXSize() {
        return this.field_146999_f;
    }
    
    public int getYSize() {
        return this.field_147000_g;
    }
    
    public GuiMenu getMenu() {
        return this.menu;
    }
    
    public void generateFile(final File f) {
        try {
            f.createNewFile();
            final PrintWriter writer = new PrintWriter(new FileWriter(f));
            writer.println("//This file was created via CT-GUI! Editing it is not advised!");
            writer.println("//Don't touch me!");
            writer.println("//#Remove");
            writer.println();
            writer.println("//Don't touch me!");
            writer.println("//#Add");
            writer.println();
            writer.println("//File End");
            writer.close();
        }
        catch (final IOException e) {
            CraftTweaker.LOG.catching((Throwable)e);
        }
    }
}
