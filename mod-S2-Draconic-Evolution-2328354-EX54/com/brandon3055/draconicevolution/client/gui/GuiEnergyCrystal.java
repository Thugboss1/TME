// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui;

import codechicken.lib.data.MCDataOutput;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiListEntry;
import java.util.Iterator;
import com.brandon3055.brandonscore.utils.BlockHelper;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiListEntryWrapper;
import java.util.Map;
import java.util.List;
import com.brandon3055.brandonscore.client.particle.BCParticle;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import net.minecraft.world.World;
import com.brandon3055.draconicevolution.client.render.effect.CrystalFXLink;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.brandonscore.utils.Utils;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiPopUpDialog;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButton;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalWirelessIO;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiBorderedRect;
import net.minecraft.inventory.Container;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiList;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalBase;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.draconicevolution.inventory.ContainerEnergyCrystal;
import com.brandon3055.brandonscore.client.gui.modulargui_old.ModularGuiContainer;

public class GuiEnergyCrystal extends ModularGuiContainer<ContainerEnergyCrystal> implements IMGuiListener
{
    private final EntityPlayer player;
    public final TileCrystalBase tile;
    private MGuiList linkData;
    
    public GuiEnergyCrystal(final EntityPlayer player, final TileCrystalBase tile) {
        super((Container)new ContainerEnergyCrystal(player, tile));
        this.player = player;
        this.tile = tile;
        this.field_146999_f = 190;
        this.field_147000_g = 170;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.manager.clear();
        this.manager.add((MGuiElementBase)new MGuiBorderedRect((IModularGui)this, this.field_147003_i, this.field_147009_r, this.field_146999_f, this.field_147000_g).setBorderColour(-7303024).setFillColour(-16777216));
        this.manager.add((MGuiElementBase)new MGuiLabel((IModularGui)this, this.field_147003_i, this.field_147009_r + 2, this.field_146999_f, 12, I18n.func_135052_a(this.tile.getUnlocalizedName(), new Object[0])).setTextColour(65535));
        this.manager.add((MGuiElementBase)new MGuiBorderedRect((IModularGui)this, this.field_147003_i, this.field_147009_r + 13, this.field_146999_f, 1).setBorderColour(-7303024));
        this.manager.add((MGuiElementBase)new MGuiLabel((IModularGui)this, this.field_147003_i, this.field_147009_r + 15, this.field_146999_f, 12, I18n.func_135052_a("eNet.de.hudLinks.info", new Object[0]) + ":").setTextColour(48896).setAlignment(EnumAlignment.LEFT));
        this.manager.add((MGuiElementBase)new MGuiBorderedRect((IModularGui)this, this.field_147003_i, this.field_147009_r + 26, this.field_146999_f, 1).setBorderColour(814780560));
        this.manager.add((MGuiElementBase)(this.linkData = new MGuiList((IModularGui)this, this.field_147003_i, this.field_147009_r + 26, this.field_146999_f - 1, this.field_147000_g - 26)));
        this.linkData.lockScrollBar = true;
        this.manager.add((MGuiElementBase)new MGuiButtonSolid((IModularGui)this, "CLEAR_L", this.field_147003_i + this.field_146999_f - 60, this.field_147009_r + 14, 60, 12, I18n.func_135052_a("eNet.de.clearLinks.gui", new Object[0])).setColours(-16777216, -65536, -12582768), 1);
        if (this.tile instanceof TileCrystalWirelessIO) {
            this.manager.add((MGuiElementBase)new MGuiButtonSolid((IModularGui)this, "CLEAR_R", this.field_147003_i + this.field_146999_f - 150, this.field_147009_r + 14, 90, 12, I18n.func_135052_a("eNet.de.clearReceivers.gui", new Object[0])).setColours(-16777216, -65536, -12582768), 1);
        }
        this.manager.initElements();
    }
    
    public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
        if (eventElement instanceof MGuiButton && (((MGuiButton)eventElement).buttonName.startsWith("LINK_") || ((MGuiButton)eventElement).buttonName.startsWith("RECEIVER_"))) {
            final int popupXSize = 70;
            final int popupYSize = 24;
            final MGuiPopUpDialog popup = new MGuiPopUpDialog((IModularGui)this, (this.getMouseX() + popupXSize > this.field_147003_i + this.field_146999_f) ? (this.field_147003_i + this.field_146999_f - popupXSize) : this.getMouseX(), (this.getMouseY() + popupYSize > this.field_147009_r + this.field_147000_g) ? (this.getMouseY() - popupYSize) : this.getMouseY(), popupXSize, popupYSize, eventElement);
            popup.id = ((MGuiButton)eventElement).buttonName;
            popup.addChild((MGuiElementBase)new MGuiBorderedRect((IModularGui)this, popup.xPos + popupXSize - 5, popup.yPos - 5, 5, 5).setFillColour(-65536).setBorderColour(-16777216));
            popup.addChild((MGuiElementBase)new MGuiBorderedRect((IModularGui)this, popup.xPos, popup.yPos - 5, popupXSize - 5, 5).setFillColour(-16777216).setBorderColour(-16777216));
            popup.addChild((MGuiElementBase)new MGuiButtonSolid((IModularGui)this, "IDENTIFY_", popup.xPos, popup.yPos, popup.xSize, 12, I18n.func_135052_a("eNet.de.identify.gui", new Object[0])).setColours(-16777216, -16711936, -16776961));
            popup.addChild((MGuiElementBase)new MGuiButtonSolid((IModularGui)this, "UNLINK_", popup.xPos, popup.yPos + 12, popup.xSize, 12, I18n.func_135052_a("eNet.de.unlink.gui", new Object[0])).setColours(-16777216, -16711936, -16776961));
            this.manager.add((MGuiElementBase)popup, 1);
        }
        else if (eventElement instanceof MGuiButton && eventElement.parent instanceof MGuiPopUpDialog) {
            final String target = eventElement.parent.id;
            boolean receiver = true;
            int index;
            if (target.startsWith("LINK_")) {
                receiver = false;
                index = Utils.parseInt(target.replace("LINK_", ""));
            }
            else {
                index = Utils.parseInt(target.replace("RECEIVER_", ""));
            }
            List<BlockPos> list = null;
            if (receiver && this.tile instanceof TileCrystalWirelessIO) {
                list = ((TileCrystalWirelessIO)this.tile).getReceivers();
            }
            else if (!receiver) {
                list = this.tile.getLinks();
            }
            if (list == null || index >= list.size()) {
                return;
            }
            if (((MGuiButton)eventElement).buttonName.startsWith("IDENTIFY_")) {
                final CrystalFXLink linkFX = new CrystalFXLink((World)this.field_146297_k.field_71441_e, this.tile, Vec3D.getCenter((BlockPos)list.get(index)));
                linkFX.timeout = 100;
                linkFX.setScale(2.0f);
                BCEffectHandler.spawnGLParticle(linkFX.getFXHandler(), (BCParticle)linkFX);
            }
            else if (((MGuiButton)eventElement).buttonName.startsWith("UNLINK_")) {
                if (receiver) {
                    this.tile.sendPacketToServer(output -> output.writeInt(index), 11);
                }
                else {
                    this.tile.sendPacketToServer(output -> output.writeInt(index), 10);
                }
                ((MGuiPopUpDialog)eventElement.parent).close();
            }
        }
        else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("CLEAR_L")) {
            this.tile.sendPacketToServer(output -> {}, 20);
        }
        else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("CLEAR_R")) {
            this.tile.sendPacketToServer(output -> {}, 21);
        }
    }
    
    public void func_73876_c() {
        this.linkData.clear();
        List<BlockPos> positions = this.tile.getLinks();
        final Iterator<Map.Entry<Integer, Integer>> i = this.tile.containerEnergyFlow.entrySet().iterator();
        while (i.hasNext()) {
            final Map.Entry<Integer, Integer> next = i.next();
            if (next.getKey() >= this.tile.getLinks().size()) {
                i.remove();
            }
        }
        for (final int index : this.tile.containerEnergyFlow.keySet()) {
            final MGuiListEntry entry = (MGuiListEntry)new MGuiListEntryWrapper((IModularGui)this, (MGuiElementBase)new MGuiButtonSolid((IModularGui)this, "LINK_" + index, 0, 0, this.linkData.xSize - 11, 25, "").setColours(1358954495, 0, -1862270977));
            entry.xSize = this.linkData.xSize - 11;
            String tileName = "Unknown Tile...";
            if (index < positions.size()) {
                tileName = BlockHelper.getBlockName((BlockPos)positions.get(index), (World)this.field_146297_k.field_71441_e);
            }
            entry.addChild((MGuiElementBase)new MGuiLabel((IModularGui)this, -2, 1, entry.xSize, 12, index + ": " + tileName).setAlignment(EnumAlignment.LEFT).setTextColour(15762176).setTrim(true));
            final String flow = I18n.func_135052_a("eNet.de.output.info", new Object[0]) + ": " + Utils.formatNumber((long)this.tile.containerEnergyFlow.get(index)) + " RF/t";
            entry.addChild((MGuiElementBase)new MGuiLabel((IModularGui)this, -2, 12, entry.xSize, 12, flow).setAlignment(EnumAlignment.LEFT).setTextColour(52428));
            this.linkData.addEntry(entry);
        }
        if (this.tile instanceof TileCrystalWirelessIO) {
            final TileCrystalWirelessIO te = (TileCrystalWirelessIO)this.tile;
            positions = te.getReceivers();
            final Iterator<Map.Entry<Integer, Integer>> i2 = te.containerReceiverFlow.entrySet().iterator();
            while (i2.hasNext()) {
                final Map.Entry<Integer, Integer> next2 = i2.next();
                if (next2.getKey() >= positions.size()) {
                    i2.remove();
                }
            }
            for (final int index2 : te.containerReceiverFlow.keySet()) {
                final MGuiListEntry entry2 = (MGuiListEntry)new MGuiListEntryWrapper((IModularGui)this, (MGuiElementBase)new MGuiButtonSolid((IModularGui)this, "RECEIVER_" + index2, 0, 0, this.linkData.xSize - 11, 25, "").setColours(1358954495, 0, -1862270977));
                entry2.xSize = this.linkData.xSize - 11;
                String tileName2 = "Unknown Tile...";
                if (index2 < positions.size()) {
                    tileName2 = BlockHelper.getBlockName((BlockPos)positions.get(index2), (World)this.field_146297_k.field_71441_e);
                }
                entry2.addChild((MGuiElementBase)new MGuiLabel((IModularGui)this, -2, 1, entry2.xSize, 12, index2 + ": " + tileName2).setAlignment(EnumAlignment.LEFT).setTextColour(16728064).setTrim(true));
                final String flow2 = I18n.func_135052_a("eNet.de." + (te.inputMode.value ? "input" : "output") + ".info", new Object[0]) + ": " + Utils.formatNumber((long)te.containerReceiverFlow.get(index2)) + " RF/t";
                entry2.addChild((MGuiElementBase)new MGuiLabel((IModularGui)this, -2, 12, entry2.xSize, 12, flow2).setAlignment(EnumAlignment.LEFT).setTextColour(52428));
                this.linkData.addEntry(entry2);
            }
        }
        super.func_73876_c();
    }
}
