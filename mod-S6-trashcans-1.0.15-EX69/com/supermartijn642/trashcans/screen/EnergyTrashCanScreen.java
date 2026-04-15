// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.screen;

import net.minecraft.client.resources.I18n;
import com.supermartijn642.core.gui.ScreenUtils;
import java.util.List;
import com.google.common.collect.Lists;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import com.supermartijn642.trashcans.packet.PacketChangeEnergyLimit;
import com.supermartijn642.core.gui.widget.Widget;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.supermartijn642.trashcans.packet.PacketToggleEnergyLimit;
import com.supermartijn642.trashcans.TrashCans;
import com.supermartijn642.trashcans.TrashCanTile;

public class EnergyTrashCanScreen extends TrashCanScreen<EnergyTrashCanContainer>
{
    private CheckBox checkBox;
    private ArrowButton leftArrow;
    private ArrowButton rightArrow;
    private boolean shift;
    private boolean control;
    
    public EnergyTrashCanScreen(final EnergyTrashCanContainer container) {
        super(container, "trashcans.gui.energy_trash_can.title");
    }
    
    protected void addWidgets(final TrashCanTile tile) {
        (this.checkBox = (CheckBox)this.addWidget((Widget)new CheckBox(21, 66, () -> TrashCans.channel.sendToServer((IMessage)new PacketToggleEnergyLimit(((EnergyTrashCanContainer)this.container).getTilePos()))))).update(tile.useEnergyLimit);
        this.leftArrow = (ArrowButton)this.addWidget((Widget)new ArrowButton(49, 66, true, () -> {
            final SimpleNetworkWrapper channel = TrashCans.channel;
            new PacketChangeEnergyLimit(((EnergyTrashCanContainer)this.container).getTilePos(), this.shift ? (this.control ? -1 : -100) : (this.control ? -10000 : -1000));
            final PacketChangeEnergyLimit packetChangeEnergyLimit;
            channel.sendToServer((IMessage)packetChangeEnergyLimit);
            return;
        }));
        this.leftArrow.active = tile.useEnergyLimit;
        this.rightArrow = (ArrowButton)this.addWidget((Widget)new ArrowButton(170, 66, false, () -> {
            final SimpleNetworkWrapper channel2 = TrashCans.channel;
            new PacketChangeEnergyLimit(((EnergyTrashCanContainer)this.container).getTilePos(), this.shift ? (this.control ? 1 : 100) : (this.control ? 10000 : 1000));
            final PacketChangeEnergyLimit packetChangeEnergyLimit2;
            channel2.sendToServer((IMessage)packetChangeEnergyLimit2);
            return;
        }));
        this.rightArrow.active = tile.useEnergyLimit;
    }
    
    protected void renderTooltips(final int mouseX, final int mouseY, final TrashCanTile tile) {
        if (this.leftArrow.isHovered() && this.leftArrow.active) {
            this.renderToolTip(Lists.newArrayList((Object[])new ITextComponent[] { (ITextComponent)new TextComponentString("-" + (this.shift ? (this.control ? 1 : 100) : (this.control ? 10000 : 1000))), new TextComponentTranslation("trashcans.gui.energy_trash_can.limit.change1", new Object[] { "-100" }).func_150255_a(new Style().func_150238_a(TextFormatting.AQUA)), new TextComponentTranslation("trashcans.gui.energy_trash_can.limit.change2", new Object[] { "-10000" }).func_150255_a(new Style().func_150238_a(TextFormatting.AQUA)), new TextComponentTranslation("trashcans.gui.energy_trash_can.limit.change3", new Object[] { "-1" }).func_150255_a(new Style().func_150238_a(TextFormatting.AQUA)) }), mouseX, mouseY);
        }
        if (this.rightArrow.isHovered() && this.rightArrow.active) {
            this.renderToolTip(Lists.newArrayList((Object[])new ITextComponent[] { (ITextComponent)new TextComponentString("+" + (this.shift ? (this.control ? 1 : 100) : (this.control ? 10000 : 1000))), new TextComponentTranslation("trashcans.gui.energy_trash_can.limit.change1", new Object[] { "+100" }).func_150255_a(new Style().func_150238_a(TextFormatting.AQUA)), new TextComponentTranslation("trashcans.gui.energy_trash_can.limit.change2", new Object[] { "+10000" }).func_150255_a(new Style().func_150238_a(TextFormatting.AQUA)), new TextComponentTranslation("trashcans.gui.energy_trash_can.limit.change3", new Object[] { "+1" }).func_150255_a(new Style().func_150238_a(TextFormatting.AQUA)) }), mouseX, mouseY);
        }
    }
    
    protected void tick(final TrashCanTile tile) {
        this.checkBox.update(tile.useEnergyLimit);
        this.leftArrow.active = tile.useEnergyLimit;
        this.rightArrow.active = tile.useEnergyLimit;
    }
    
    @Override
    protected String getBackground() {
        return "energy_screen.png";
    }
    
    @Override
    protected void drawText(final TrashCanTile tile) {
        ScreenUtils.drawString((ITextComponent)new TextComponentTranslation("trashcans.gui.energy_trash_can.limit", new Object[0]), 8.0f, 52.0f);
        ScreenUtils.drawCenteredString((ITextComponent)new TextComponentString(I18n.func_135052_a("trashcans.gui.energy_trash_can.value", new Object[0]).replace("$number$", "" + tile.energyLimit)), 114.0f, 71.0f);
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
