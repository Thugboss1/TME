// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui;

import com.brandon3055.brandonscore.client.gui.modulargui.guielements.GuiSlotRender;
import com.brandon3055.brandonscore.client.gui.modulargui.guielements.GuiPopupDialogs;
import com.brandon3055.brandonscore.network.PacketDispatcher;
import com.brandon3055.brandonscore.client.gui.modulargui.baseelements.GuiButton;
import net.minecraft.util.text.TextFormatting;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.GuiAlign;
import com.brandon3055.brandonscore.client.gui.modulargui.guielements.GuiLabel;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui.guielements.GuiTexture;
import com.brandon3055.brandonscore.client.gui.modulargui.GuiElementManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.brandonscore.inventory.ContainerPlayerAccess;
import com.brandon3055.brandonscore.client.gui.modulargui.ModularGuiContainer;

public class GuiPlayerAccess extends ModularGuiContainer<ContainerPlayerAccess>
{
    public String name;
    public BlockPos pos;
    public int dimension;
    
    public GuiPlayerAccess(final EntityPlayer player) {
        super(new ContainerPlayerAccess(player));
        this.name = "";
        this.pos = new BlockPos(0, 0, 0);
        this.dimension = 0;
        this.field_146999_f = 220;
        this.field_147000_g = 250;
    }
    
    public void addElements(final GuiElementManager manager) {
        final GuiTexture bg = GuiTexture.newBCTexture(this.field_146999_f, this.field_147000_g);
        bg.setPos(this.guiLeft(), this.guiTop());
        manager.add(bg);
        final GuiLabel label = new GuiLabel().setDisplaySupplier(() -> this.name + "'s Inventory");
        label.setSize(bg.xSize(), 10);
        label.setRelPos(8, 8);
        label.setAlignment(GuiAlign.LEFT);
        bg.addChild(label);
        final MGuiElementBase accessSlots = this.buildSlotElement(bg);
        accessSlots.setPos(bg.xPos() + bg.xSize() / 2 - accessSlots.xSize() / 2, label.maxYPos() + 2);
        LogHelperBC.dev((Object)(accessSlots.xPos() - this.field_147003_i + " " + (accessSlots.yPos() - this.field_147009_r)));
        final GuiLabel posLabel = new GuiLabel().setDisplaySupplier(() -> String.format("Pos: " + TextFormatting.BLUE + "X: %s, Y: %s, Z: %s, Dim: %s", this.pos.func_177958_n(), this.pos.func_177956_o(), this.pos.func_177952_p(), this.dimension));
        posLabel.setShadow(false).setTextColour(0);
        posLabel.setAlignment(GuiAlign.LEFT);
        posLabel.setSize(accessSlots.xSize(), 12);
        posLabel.setPos(accessSlots.xPos(), accessSlots.maxYPos() + 2);
        bg.addChild(posLabel);
        final GuiButton tpToPlayer = new GuiButton("Teleport to player's position");
        tpToPlayer.setVanillaButtonRender(true);
        tpToPlayer.setSize(accessSlots.xSize(), 14);
        tpToPlayer.setPos(accessSlots.xPos(), posLabel.maxYPos() + 3);
        tpToPlayer.setListener(() -> PacketDispatcher.sendPlayerAccessButton(0));
        bg.addChild(tpToPlayer);
        final GuiButton tpPlayerToYou = new GuiButton("Teleport player to your position");
        tpPlayerToYou.setVanillaButtonRender(true);
        tpPlayerToYou.setSize(accessSlots.xSize(), 14);
        tpPlayerToYou.setPos(accessSlots.xPos(), tpToPlayer.maxYPos() + 3);
        tpPlayerToYou.setListener(() -> PacketDispatcher.sendPlayerAccessButton(1));
        bg.addChild(tpPlayerToYou);
        final GuiButton clearInventory = new GuiButton("C").setTrim(false);
        clearInventory.setHoverText("Clear Player's Inventory");
        clearInventory.setVanillaButtonRender(true);
        clearInventory.setSize(18, 18);
        clearInventory.setPos(accessSlots.maxXPos() - 18, accessSlots.yPos());
        clearInventory.setListener(() -> GuiPopupDialogs.createDialog(clearInventory, GuiPopupDialogs.DialogType.OK_CANCEL_OPTION, TextFormatting.RED + "Are you sure you want to clear " + this.name + "'s Inventory?\nThis cannot be undone!").setOkListener((guiButton, pressed) -> PacketDispatcher.sendPlayerAccessButton(2)).showCenter());
        bg.addChild(clearInventory);
        final GuiLabel label2 = new GuiLabel("Your Inventory");
        label2.setSize(bg.xSize(), 10);
        label2.setPos(label.xPos(), accessSlots.maxYPos() + 60);
        label2.setAlignment(GuiAlign.LEFT);
        bg.addChild(label2);
        final MGuiElementBase playerSlots = this.buildSlotElement(bg);
        playerSlots.setPos(bg.xPos() + bg.xSize() / 2 - playerSlots.xSize() / 2, label2.maxYPos() + 2);
        LogHelperBC.dev((Object)(playerSlots.xPos() - this.field_147003_i + " " + (playerSlots.yPos() - this.field_147009_r)));
    }
    
    private MGuiElementBase buildSlotElement(final MGuiElementBase bg) {
        final MGuiElementBase slotsElement = new MGuiElementBase();
        bg.addChild(slotsElement);
        for (int i = 0; i < 4; ++i) {
            slotsElement.addChild(((MGuiElementBase<MGuiElementBase>)new GuiSlotRender()).setRelPos(0, i * 19));
        }
        for (int x = 0; x < 9; ++x) {
            slotsElement.addChild(((MGuiElementBase<MGuiElementBase>)new GuiSlotRender()).setRelPos(21 + 18 * x, 57));
        }
        for (int y = 0; y < 3; ++y) {
            for (int x2 = 0; x2 < 9; ++x2) {
                slotsElement.addChild(((MGuiElementBase<MGuiElementBase>)new GuiSlotRender()).setRelPos(21 + 18 * x2, y * 18));
            }
        }
        slotsElement.addChild(((MGuiElementBase<MGuiElementBase>)new GuiSlotRender()).setRelPos(186, 57));
        slotsElement.setSize(slotsElement.getEnclosingRect());
        return slotsElement;
    }
}
