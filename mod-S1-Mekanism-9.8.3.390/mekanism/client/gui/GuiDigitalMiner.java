// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import java.util.List;
import mekanism.api.EnumColor;
import mekanism.common.content.miner.ThreadMinerSearch;
import java.io.IOException;
import mekanism.api.Coord4D;
import mekanism.common.network.PacketDigitalMinerGui;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketTileEntity;
import mekanism.api.TileNetworkList;
import mekanism.common.Mekanism;
import mekanism.client.gui.button.GuiButtonDisableableImage;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.GuiEnergyInfo;
import net.minecraft.util.text.TextFormatting;
import mekanism.common.util.LangUtils;
import java.util.ArrayList;
import mekanism.common.util.MekanismUtils;
import mekanism.client.gui.element.tab.GuiVisualsTab;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.client.gui.element.tab.GuiUpgradeTab;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.GuiRedstoneControl;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerDigitalMiner;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.gui.GuiButton;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityDigitalMiner;

@SideOnly(Side.CLIENT)
public class GuiDigitalMiner extends GuiMekanismTile<TileEntityDigitalMiner>
{
    public static final int START_BUTTON_ID = 0;
    public static final int STOP_BUTTON_ID = 1;
    public static final int CONFIG_BUTTON_ID = 2;
    public static final int RESET_BUTTON_ID = 3;
    public static final int SILK_TOUCH_BUTTON_ID = 4;
    public static final int AUTOEJECT_BUTTON_ID = 5;
    public static final int AUTO_PULL_BUTTON_ID = 6;
    private GuiButton startButton;
    private GuiButton stopButton;
    private GuiButton configButton;
    private GuiButton resetButton;
    private GuiButton silkTouchButton;
    private GuiButton autoEjectButton;
    private GuiButton autoPullButton;
    
    public GuiDigitalMiner(final InventoryPlayer inventory, final TileEntityDigitalMiner tile) {
        super(tile, new ContainerDigitalMiner(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiUpgradeTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiPowerBar(this, (IStrictEnergyStorage)this.tileEntity, resource, 163, 23));
        this.addGuiElement(new GuiVisualsTab(this, (TileEntityDigitalMiner)this.tileEntity, resource));
        this.addGuiElement(new GuiEnergyInfo(() -> {
            final double perTick = ((TileEntityDigitalMiner)this.tileEntity).getPerTick();
            final String multiplier = MekanismUtils.getEnergyDisplay(perTick);
            final ArrayList<String> ret = new ArrayList<String>(4);
            ret.add(LangUtils.localize("mekanism.gui.digitalMiner.capacity") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityDigitalMiner)this.tileEntity).getMaxEnergy()));
            ret.add(LangUtils.localize("gui.needed") + ": " + multiplier + "/t");
            if (perTick > ((TileEntityDigitalMiner)this.tileEntity).getMaxEnergy()) {
                ret.add(TextFormatting.RED + LangUtils.localize("mekanism.gui.insufficientbuffer"));
            }
            ret.add(LangUtils.localize("mekanism.gui.bufferfree") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityDigitalMiner)this.tileEntity).getMaxEnergy() - ((TileEntityDigitalMiner)this.tileEntity).getEnergy()));
            return ret;
        }, this, resource));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 151, 5).with(GuiSlot.SlotOverlay.POWER));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 143, 26));
        this.field_147000_g += 64;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        this.field_146292_n.add(this.startButton = new GuiButton(0, this.field_147003_i + 69, this.field_147009_r + 17, 60, 20, LangUtils.localize("gui.start")));
        this.field_146292_n.add(this.stopButton = new GuiButton(1, this.field_147003_i + 69, this.field_147009_r + 37, 60, 20, LangUtils.localize("gui.stop")));
        this.field_146292_n.add(this.configButton = new GuiButton(2, this.field_147003_i + 69, this.field_147009_r + 57, 60, 20, LangUtils.localize("gui.config")));
        this.field_146292_n.add(this.resetButton = new GuiButtonDisableableImage(3, this.field_147003_i + 131, this.field_147009_r + 47, 14, 14, 208, 14, -14, this.getGuiLocation()));
        this.field_146292_n.add(this.silkTouchButton = new GuiButtonDisableableImage(4, this.field_147003_i + 131, this.field_147009_r + 63, 14, 14, 222, 14, -14, this.getGuiLocation()));
        this.field_146292_n.add(this.autoEjectButton = new GuiButtonDisableableImage(5, this.field_147003_i + 147, this.field_147009_r + 47, 14, 14, 180, 14, -14, this.getGuiLocation()));
        this.field_146292_n.add(this.autoPullButton = new GuiButtonDisableableImage(6, this.field_147003_i + 147, this.field_147009_r + 63, 14, 14, 194, 14, -14, this.getGuiLocation()));
        this.updateEnabledButtons();
    }
    
    protected void func_146284_a(final GuiButton guibutton) throws IOException {
        super.func_146284_a(guibutton);
        switch (guibutton.field_146127_k) {
            case 0: {
                Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, TileNetworkList.withContents(3)));
                break;
            }
            case 1: {
                Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, TileNetworkList.withContents(4)));
                break;
            }
            case 2: {
                Mekanism.packetHandler.sendToServer((IMessage)new PacketDigitalMinerGui.DigitalMinerGuiMessage(PacketDigitalMinerGui.MinerGuiPacket.SERVER, Coord4D.get(this.tileEntity), 0, 0, 0));
                break;
            }
            case 3: {
                Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, TileNetworkList.withContents(5)));
                break;
            }
            case 4: {
                Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, TileNetworkList.withContents(9)));
                break;
            }
            case 5: {
                Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, TileNetworkList.withContents(0)));
                break;
            }
            case 6: {
                Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, TileNetworkList.withContents(1)));
                break;
            }
        }
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.updateEnabledButtons();
    }
    
    private void updateEnabledButtons() {
        this.startButton.field_146124_l = (((TileEntityDigitalMiner)this.tileEntity).searcher.state == ThreadMinerSearch.State.IDLE || !((TileEntityDigitalMiner)this.tileEntity).running);
        this.stopButton.field_146124_l = (((TileEntityDigitalMiner)this.tileEntity).searcher.state != ThreadMinerSearch.State.IDLE && ((TileEntityDigitalMiner)this.tileEntity).running);
        this.configButton.field_146124_l = (((TileEntityDigitalMiner)this.tileEntity).searcher.state == ThreadMinerSearch.State.IDLE);
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), 69, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
        String runningType;
        if (((TileEntityDigitalMiner)this.tileEntity).getPerTick() > ((TileEntityDigitalMiner)this.tileEntity).getMaxEnergy()) {
            runningType = LangUtils.localize("mekanism.gui.digitalMiner.lowPower");
        }
        else if (((TileEntityDigitalMiner)this.tileEntity).running) {
            runningType = LangUtils.localize("gui.digitalMiner.running");
        }
        else {
            runningType = LangUtils.localize("gui.idle");
        }
        this.field_146289_q.func_78276_b(runningType, 9, 10, 52480);
        this.field_146289_q.func_78276_b(((TileEntityDigitalMiner)this.tileEntity).searcher.state.desc, 9, 19, 52480);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.eject") + ": " + LangUtils.localize("gui." + (((TileEntityDigitalMiner)this.tileEntity).doEject ? "on" : "off")), 9, 30, 52480);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.digitalMiner.pull") + ": " + LangUtils.localize("gui." + (((TileEntityDigitalMiner)this.tileEntity).doPull ? "on" : "off")), 9, 39, 52480);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.digitalMiner.silk") + ": " + LangUtils.localize("gui." + (((TileEntityDigitalMiner)this.tileEntity).silkTouch ? "on" : "off")), 9, 48, 52480);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.digitalMiner.toMine") + ":", 9, 59, 52480);
        this.field_146289_q.func_78276_b("" + ((TileEntityDigitalMiner)this.tileEntity).clientToMine, 9, 68, 52480);
        if (!((TileEntityDigitalMiner)this.tileEntity).missingStack.func_190926_b()) {
            this.drawColorIcon(144, 27, EnumColor.DARK_RED, 0.8f);
            this.renderItem(((TileEntityDigitalMiner)this.tileEntity).missingStack, 144, 27);
        }
        else {
            this.field_146297_k.func_110434_K().func_110577_a(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiSlot.png"));
            this.func_73729_b(143, 26, GuiSlot.SlotOverlay.CHECK.textureX, GuiSlot.SlotOverlay.CHECK.textureY, 18, 18);
        }
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        if (this.autoEjectButton.func_146115_a()) {
            this.displayTooltip(LangUtils.localize("gui.autoEject"), xAxis, yAxis);
        }
        else if (this.autoPullButton.func_146115_a()) {
            this.displayTooltip(LangUtils.localize("gui.digitalMiner.autoPull"), xAxis, yAxis);
        }
        else if (this.resetButton.func_146115_a()) {
            this.displayTooltip(LangUtils.localize("gui.digitalMiner.reset"), xAxis, yAxis);
        }
        else if (this.silkTouchButton.func_146115_a()) {
            this.displayTooltip(LangUtils.localize("gui.digitalMiner.silkTouch"), xAxis, yAxis);
        }
        else if (xAxis >= 164 && xAxis <= 168 && yAxis >= 25 && yAxis <= 77) {
            this.displayTooltip(MekanismUtils.getEnergyDisplay(((TileEntityDigitalMiner)this.tileEntity).getEnergy(), ((TileEntityDigitalMiner)this.tileEntity).getMaxEnergy()), xAxis, yAxis);
        }
        else if (xAxis >= 144 && xAxis <= 160 && yAxis >= 27 && yAxis <= 43) {
            if (!((TileEntityDigitalMiner)this.tileEntity).missingStack.func_190926_b()) {
                this.displayTooltip(LangUtils.localize("gui.digitalMiner.missingBlock"), xAxis, yAxis);
            }
            else {
                this.displayTooltip(LangUtils.localize("gui.well"), xAxis, yAxis);
            }
        }
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        final int displayInt = ((TileEntityDigitalMiner)this.tileEntity).getScaledEnergyLevel(52);
        this.func_73729_b(this.field_147003_i + 164, this.field_147009_r + 25 + 52 - displayInt, 176, 52 - displayInt, 4, displayInt);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiDigitalMiner.png");
    }
}
