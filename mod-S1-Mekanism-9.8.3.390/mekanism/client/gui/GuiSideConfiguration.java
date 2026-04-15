// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import mekanism.api.EnumColor;
import mekanism.common.util.MekanismUtils;
import mekanism.client.sound.SoundHandler;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.gui.GuiScreen;
import mekanism.common.SideData;
import mekanism.common.tile.component.TileComponentConfig;
import mekanism.common.util.LangUtils;
import java.io.IOException;
import org.lwjgl.input.Keyboard;
import mekanism.common.network.PacketConfigurationUpdate;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketSimpleGui;
import mekanism.api.Coord4D;
import mekanism.common.Mekanism;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import mekanism.client.gui.button.GuiButtonDisableableImage;
import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiElement;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerNull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.GuiButton;
import mekanism.client.gui.button.GuiSideDataButton;
import mekanism.client.gui.element.tab.GuiConfigTypeTab;
import java.util.List;
import mekanism.api.transmitters.TransmissionType;
import mekanism.common.base.ISideConfiguration;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

@SideOnly(Side.CLIENT)
public class GuiSideConfiguration extends GuiMekanismTile<TileEntityContainerBlock>
{
    private Map<Integer, GuiPos> slotPosMap;
    private ISideConfiguration configurable;
    private TransmissionType currentType;
    private List<GuiConfigTypeTab> configTabs;
    private List<GuiSideDataButton> sideDataButtons;
    private GuiButton backButton;
    private GuiButton autoEjectButton;
    private int buttonID;
    
    public GuiSideConfiguration(final EntityPlayer player, final ISideConfiguration tile) {
        super((TileEntityContainerBlock)tile, new ContainerNull(player, (TileEntityContainerBlock)tile));
        this.slotPosMap = new HashMap<Integer, GuiPos>();
        this.configTabs = new ArrayList<GuiConfigTypeTab>();
        this.sideDataButtons = new ArrayList<GuiSideDataButton>();
        this.buttonID = 0;
        this.field_147000_g = 95;
        this.configurable = tile;
        final ResourceLocation resource = this.getGuiLocation();
        for (final TransmissionType type : this.configurable.getConfig().getTransmissions()) {
            final GuiConfigTypeTab tab = new GuiConfigTypeTab(this, type, resource);
            this.addGuiElement(tab);
            this.configTabs.add(tab);
        }
        this.currentType = this.getTopTransmission();
        this.updateTabs();
        this.slotPosMap.put(0, new GuiPos(81, 64));
        this.slotPosMap.put(1, new GuiPos(81, 34));
        this.slotPosMap.put(2, new GuiPos(81, 49));
        this.slotPosMap.put(3, new GuiPos(66, 64));
        this.slotPosMap.put(4, new GuiPos(66, 49));
        this.slotPosMap.put(5, new GuiPos(96, 49));
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        this.field_146292_n.add(this.backButton = new GuiButtonDisableableImage(this.buttonID++, this.field_147003_i + 6, this.field_147009_r + 6, 14, 14, 204, 14, -14, this.getGuiLocation()));
        this.field_146292_n.add(this.autoEjectButton = new GuiButtonDisableableImage(this.buttonID++, this.field_147003_i + 156, this.field_147009_r + 6, 14, 14, 190, 14, -14, this.getGuiLocation()));
        for (int i = 0; i < this.slotPosMap.size(); ++i) {
            final GuiPos guiPos = this.slotPosMap.get(i);
            final EnumFacing facing = EnumFacing.func_82600_a(i);
            final GuiSideDataButton button = new GuiSideDataButton(this.buttonID++, this.field_147003_i + guiPos.xPos, this.field_147009_r + guiPos.yPos, this.getGuiLocation(), i, () -> this.configurable.getConfig().getOutput(this.currentType, facing), () -> this.configurable.getConfig().getOutput(this.currentType, facing).color);
            this.field_146292_n.add(button);
            this.sideDataButtons.add(button);
        }
    }
    
    protected void func_146284_a(final GuiButton guibutton) throws IOException {
        super.func_146284_a(guibutton);
        final TileEntity tile = (TileEntity)this.configurable;
        if (guibutton.field_146127_k == this.backButton.field_146127_k) {
            final int guiId = Mekanism.proxy.getGuiId(tile.func_145838_q(), tile.func_145832_p());
            Mekanism.packetHandler.sendToServer((IMessage)new PacketSimpleGui.SimpleGuiMessage(Coord4D.get(tile), 0, guiId));
        }
        else if (guibutton.field_146127_k == this.autoEjectButton.field_146127_k) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketConfigurationUpdate.ConfigurationUpdateMessage(PacketConfigurationUpdate.ConfigurationPacket.EJECT, Coord4D.get(tile), 0, 0, this.currentType));
        }
        else {
            for (final GuiSideDataButton button : this.sideDataButtons) {
                if (guibutton.field_146127_k == button.field_146127_k) {
                    Mekanism.packetHandler.sendToServer((IMessage)new PacketConfigurationUpdate.ConfigurationUpdateMessage(PacketConfigurationUpdate.ConfigurationPacket.SIDE_DATA, Coord4D.get(tile), Keyboard.isKeyDown(42) ? 2 : 0, button.getSlotPosMapIndex(), this.currentType));
                    break;
                }
            }
        }
    }
    
    public TransmissionType getTopTransmission() {
        return this.configurable.getConfig().getTransmissions().get(0);
    }
    
    public void setCurrentType(final TransmissionType type) {
        this.currentType = type;
    }
    
    public void updateTabs() {
        int rendered = 0;
        for (final GuiConfigTypeTab tab : this.configTabs) {
            tab.setVisible(this.currentType != tab.getTransmissionType());
            if (tab.isVisible()) {
                tab.setLeft(rendered >= 0 && rendered <= 2);
                tab.setY(2 + rendered % 3 * 28);
            }
            ++rendered;
        }
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        final String title = this.currentType.localize() + " " + LangUtils.localize("gui.config");
        this.field_146289_q.func_78276_b(title, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(title) / 2, 5, 4210752);
        if (this.configurable.getConfig().canEject(this.currentType)) {
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.eject") + ": " + (this.configurable.getConfig().isEjecting(this.currentType) ? "On" : "Off"), 53, 17, 52480);
        }
        else {
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.noEject"), 53, 17, 52480);
        }
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.slots"), 77, 81, 7895160);
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        for (final GuiSideDataButton button : this.sideDataButtons) {
            if (button.func_146115_a()) {
                final SideData data = button.getSideData();
                if (data != TileComponentConfig.EMPTY) {
                    this.displayTooltip(data.color + data.localize() + " (" + data.color.getColoredName() + ")", xAxis, yAxis);
                    break;
                }
                break;
            }
        }
        if (this.autoEjectButton.func_146115_a()) {
            this.displayTooltip(LangUtils.localize("gui.autoEject"), xAxis, yAxis);
        }
        super.func_146979_b(mouseX, mouseY);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        final TileEntity tile = (TileEntity)this.configurable;
        if (tile == null || this.field_146297_k.field_71441_e.func_175625_s(tile.func_174877_v()) == null) {
            this.field_146297_k.func_147108_a((GuiScreen)null);
        }
    }
    
    @Override
    protected void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
        super.func_73864_a(mouseX, mouseY, button);
        if (button == 1) {
            for (final GuiSideDataButton sideDataButton : this.sideDataButtons) {
                if (sideDataButton.func_146115_a()) {
                    SoundHandler.playSound(SoundEvents.field_187909_gi);
                    Mekanism.packetHandler.sendToServer((IMessage)new PacketConfigurationUpdate.ConfigurationUpdateMessage(PacketConfigurationUpdate.ConfigurationPacket.SIDE_DATA, Coord4D.get((TileEntity)this.configurable), 1, sideDataButton.getSlotPosMapIndex(), this.currentType));
                    break;
                }
            }
        }
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiConfiguration.png");
    }
    
    public static class GuiPos
    {
        public final int xPos;
        public final int yPos;
        
        public GuiPos(final int x, final int y) {
            this.xPos = x;
            this.yPos = y;
        }
    }
}
