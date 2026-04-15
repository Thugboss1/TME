// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui;

import codechicken.lib.data.MCDataOutput;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.enchantment.Enchantment;
import java.util.ArrayList;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDissEnchanter;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import net.minecraft.inventory.Container;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiSelectDialog;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButton;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiBackground;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.draconicevolution.inventory.ContainerDissEnchanter;
import com.brandon3055.brandonscore.client.gui.modulargui_old.ModularGuiContainer;

public class GuiDissEnchanter extends ModularGuiContainer<ContainerDissEnchanter> implements IMGuiListener
{
    private final EntityPlayer player;
    private MGuiBackground background;
    private MGuiButton extractButton;
    private MGuiSelectDialog selector;
    
    public GuiDissEnchanter(final EntityPlayer player, final ContainerDissEnchanter container) {
        super((Container)container);
        this.player = player;
        this.field_146999_f = 175;
        this.field_147000_g = 212;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.manager.clear();
        this.manager.add((MGuiElementBase)(this.background = new MGuiBackground((IModularGui)this, this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g, "draconicevolution:textures/gui/diss_enchanter.png")));
        this.manager.add((MGuiElementBase)(this.extractButton = new MGuiButton((IModularGui)this, 0, this.field_147003_i + this.field_146999_f / 2 - 30, this.field_147009_r + 42, 60, 15, I18n.func_135052_a("gui.de.button.extract", new Object[0]))));
        this.manager.add((MGuiElementBase)new MGuiLabel((IModularGui)this, this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 3, 0, 12, I18n.func_135052_a("gui.de.dissEnchanter.name", new Object[0])).setTextColour(65535));
    }
    
    public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
        final TileDissEnchanter tile = (TileDissEnchanter)((ContainerDissEnchanter)this.container).tile;
        final ItemStack slot0 = tile.func_70301_a(0);
        if (eventElement != this.extractButton) {
            if (eventString.equals("SELECTOR_PICK")) {
                if (!(eventElement.linkedObject instanceof Integer)) {
                    this.player.func_145747_a(new TextComponentString("[ERROR]").func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
                    return;
                }
                tile.sendPacketToServer(output -> output.writeInt((int)eventElement.linkedObject), 0);
            }
            return;
        }
        if (slot0 == null || !slot0.func_77948_v() || slot0.func_77986_q() == null) {
            return;
        }
        final NBTTagList list = slot0.func_77986_q();
        if (this.selector != null) {
            this.manager.remove((MGuiElementBase)this.selector);
            this.selector = null;
            return;
        }
        this.selector = new MGuiSelectDialog((IModularGui)this, eventElement.xPos, this.field_147009_r + 142);
        this.selector.ySize = 2;
        final List<MGuiElementBase> optionList = new ArrayList<MGuiElementBase>();
        int width = 0;
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound compound = list.func_150305_b(i);
            final int id = compound.func_74765_d("id");
            final int lvl = compound.func_74765_d("lvl");
            final Enchantment e = Enchantment.func_185262_c(id);
            if (e != null) {
                final String s = e.func_77316_c(lvl);
                final int w = this.field_146289_q.func_78256_a(s) + 4 + 20;
                if (width < w) {
                    width = w;
                }
            }
        }
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound compound = list.func_150305_b(i);
            final int id = compound.func_74765_d("id");
            final int lvl = compound.func_74765_d("lvl");
            final Enchantment e = Enchantment.func_185262_c(id);
            if (e != null) {
                final String s = e.func_77316_c(lvl);
                final int cost = (int)(lvl / (double)e.func_77325_b() * 20.0 * DEConfig.disenchnaterCostMultiplyer);
                final String xp = ((this.player.field_71068_ca >= cost) ? TextFormatting.GREEN : TextFormatting.RED) + "" + cost;
                final MGuiLabel label = new MGuiLabel((IModularGui)this, 0, 0, width, 12, xp).setAlignment(EnumAlignment.RIGHT);
                label.linkedObject = id;
                label.addChild((MGuiElementBase)new MGuiButtonSolid((IModularGui)this, "PICK", 0, 0, this.field_146289_q.func_78256_a(s) + 4 + 15, 12, s).setColours(-9408400, -9408400, -9408400).setAlignment(EnumAlignment.LEFT));
                final MGuiButtonSolid option = (MGuiButtonSolid)new MGuiButtonSolid((IModularGui)this, "PICK", 0, 0, this.field_146289_q.func_78256_a(s) + 4 + 15, 12, s).setColours(-9408400, -9408400, -9408400).setAlignment(EnumAlignment.LEFT);
                option.addChild((MGuiElementBase)new MGuiLabel((IModularGui)this, 0, 0, option.xSize, option.ySize, "Test").setAlignment(EnumAlignment.RIGHT));
                final MGuiSelectDialog selector = this.selector;
                selector.ySize += label.ySize;
                optionList.add((MGuiElementBase)label);
            }
        }
        if (this.selector.ySize > 70) {
            this.selector.ySize = 70;
        }
        this.selector.initElement();
        this.selector.setOptions((List)optionList);
        this.selector.setListener((IMGuiListener)this);
        this.selector.xPos = this.field_147003_i + this.field_146999_f / 2 - this.selector.xSize / 2;
        this.selector.initElement();
        this.manager.add((MGuiElementBase)this.selector, 0);
    }
    
    public void func_73876_c() {
        final TileDissEnchanter tile = (TileDissEnchanter)((ContainerDissEnchanter)this.container).tile;
        final ItemStack slot0 = tile.func_70301_a(0);
        final ItemStack slot2 = tile.func_70301_a(1);
        final ItemStack slot3 = tile.func_70301_a(2);
        this.extractButton.disabled = (slot0.func_190926_b() || !slot0.func_77948_v() || slot2.func_190926_b() || slot2.func_190916_E() <= 0 || slot2.func_77973_b() != Items.field_151122_aG || !slot3.func_190926_b());
        if (this.extractButton.disabled && this.selector != null) {
            this.manager.remove((MGuiElementBase)this.selector);
            this.selector = null;
        }
        super.func_73876_c();
    }
}
