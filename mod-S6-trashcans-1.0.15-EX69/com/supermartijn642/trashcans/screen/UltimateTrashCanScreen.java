// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.screen;

import net.minecraft.util.text.TextComponentString;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.ITextComponent;
import com.supermartijn642.core.gui.ScreenUtils;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import com.supermartijn642.trashcans.packet.PacketChangeEnergyLimit;
import com.supermartijn642.trashcans.packet.PacketToggleEnergyLimit;
import com.supermartijn642.trashcans.packet.PacketToggleLiquidWhitelist;
import com.supermartijn642.core.gui.widget.Widget;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.supermartijn642.trashcans.packet.PacketToggleItemWhitelist;
import com.supermartijn642.trashcans.TrashCans;
import com.supermartijn642.trashcans.TrashCanTile;

public class UltimateTrashCanScreen extends TrashCanScreen<UltimateTrashCanContainer>
{
    private WhitelistButton itemWhitelistButton;
    private WhitelistButton liquidWhitelistButton;
    private CheckBox checkBox;
    private ArrowButton leftArrow;
    private ArrowButton rightArrow;
    private boolean shift;
    private boolean control;
    
    public UltimateTrashCanScreen(final UltimateTrashCanContainer container) {
        super(container, "trashcans.gui.ultimate_trash_can.title");
    }
    
    protected void addWidgets(final TrashCanTile tile) {
        (this.itemWhitelistButton = (WhitelistButton)this.addWidget((Widget)new WhitelistButton(175, this.sizeY() - 185, () -> TrashCans.channel.sendToServer((IMessage)new PacketToggleItemWhitelist(((UltimateTrashCanContainer)this.container).getTilePos()))))).update(tile.itemFilterWhitelist);
        (this.liquidWhitelistButton = (WhitelistButton)this.addWidget((Widget)new WhitelistButton(175, this.sizeY() - 155, () -> TrashCans.channel.sendToServer((IMessage)new PacketToggleLiquidWhitelist(((UltimateTrashCanContainer)this.container).getTilePos()))))).update(tile.liquidFilterWhitelist);
        (this.checkBox = (CheckBox)this.addWidget((Widget)new CheckBox(21, 127, () -> TrashCans.channel.sendToServer((IMessage)new PacketToggleEnergyLimit(((UltimateTrashCanContainer)this.container).getTilePos()))))).update(tile.useEnergyLimit);
        this.leftArrow = (ArrowButton)this.addWidget((Widget)new ArrowButton(49, 127, true, () -> {
            final SimpleNetworkWrapper channel = TrashCans.channel;
            new PacketChangeEnergyLimit(((UltimateTrashCanContainer)this.container).getTilePos(), this.shift ? (this.control ? -100000 : -100) : (this.control ? -10000 : -1000));
            final PacketChangeEnergyLimit packetChangeEnergyLimit;
            channel.sendToServer((IMessage)packetChangeEnergyLimit);
            return;
        }));
        this.leftArrow.active = tile.useEnergyLimit;
        this.rightArrow = (ArrowButton)this.addWidget((Widget)new ArrowButton(170, 127, false, () -> {
            final SimpleNetworkWrapper channel2 = TrashCans.channel;
            new PacketChangeEnergyLimit(((UltimateTrashCanContainer)this.container).getTilePos(), this.shift ? (this.control ? 100000 : 100) : (this.control ? 10000 : 1000));
            final PacketChangeEnergyLimit packetChangeEnergyLimit2;
            channel2.sendToServer((IMessage)packetChangeEnergyLimit2);
            return;
        }));
        this.rightArrow.active = tile.useEnergyLimit;
    }
    
    protected void renderTooltips(final int mouseX, final int mouseY, final TrashCanTile tile) {
        if (this.leftArrow.isHovered() && this.leftArrow.active) {
            this.renderToolTip(false, "" + (this.shift ? (this.control ? -100000 : -100) : (this.control ? -10000 : -1000)), mouseX, mouseY);
        }
        if (this.rightArrow.isHovered() && this.rightArrow.active) {
            this.renderToolTip(false, "+" + (this.shift ? (this.control ? 100000 : 100) : (this.control ? 10000 : 1000)), mouseX, mouseY);
        }
    }
    
    protected void tick(final TrashCanTile tile) {
        this.itemWhitelistButton.update(tile.itemFilterWhitelist);
        this.liquidWhitelistButton.update(tile.liquidFilterWhitelist);
        this.checkBox.update(tile.useEnergyLimit);
        this.leftArrow.active = tile.useEnergyLimit;
        this.rightArrow.active = tile.useEnergyLimit;
    }
    
    @Override
    protected String getBackground() {
        return "ultimate_screen.png";
    }
    
    @Override
    protected void drawText(final TrashCanTile tile) {
        ScreenUtils.drawString((ITextComponent)new TextComponentTranslation("trashcans.gui.ultimate_trash_can.item_filter", new Object[0]), 8.0f, 53.0f);
        ScreenUtils.drawString((ITextComponent)new TextComponentTranslation("trashcans.gui.ultimate_trash_can.liquid_filter", new Object[0]), 8.0f, 83.0f);
        ScreenUtils.drawString((ITextComponent)new TextComponentTranslation("trashcans.gui.ultimate_trash_can.energy_limit", new Object[0]), 8.0f, 113.0f);
        ScreenUtils.drawCenteredString((ITextComponent)new TextComponentString(I18n.func_135052_a("trashcans.gui.energy_trash_can.value", new Object[0]).replace("$number$", "" + tile.energyLimit)), 114.0f, 132.0f);
    }
    
    public boolean keyPressed(final int keyCode) {
        if (keyCode == 42) {
            this.shift = true;
        }
        else if (keyCode == 29) {
            this.control = true;
        }
        return super.keyPressed(keyCode);
    }
    
    public boolean keyReleased(final int keyCode) {
        if (keyCode == 42) {
            this.shift = false;
        }
        else if (keyCode == 29) {
            this.control = false;
        }
        return super.keyReleased(keyCode);
    }
}
