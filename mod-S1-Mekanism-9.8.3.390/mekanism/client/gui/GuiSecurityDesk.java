// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import java.util.Arrays;
import mekanism.client.render.MekanismRenderer;
import mekanism.api.EnumColor;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import java.io.IOException;
import java.util.Iterator;
import mekanism.common.security.ISecurityTile;
import java.util.ArrayList;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.network.PacketTileEntity;
import mekanism.common.Mekanism;
import mekanism.api.TileNetworkList;
import mekanism.client.gui.button.GuiButtonDisableableImage;
import mekanism.common.util.LangUtils;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerSecurityDesk;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.gui.GuiTextField;
import mekanism.client.gui.element.GuiScrollList;
import net.minecraft.client.gui.GuiButton;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntitySecurityDesk;

@SideOnly(Side.CLIENT)
public class GuiSecurityDesk extends GuiMekanismTile<TileEntitySecurityDesk>
{
    private static final List<Character> SPECIAL_CHARS;
    private static final int MAX_LENGTH = 24;
    private GuiButton removeButton;
    private GuiButton publicButton;
    private GuiButton privateButton;
    private GuiButton trustedButton;
    private GuiButton checkboxButton;
    private GuiButton overrideButton;
    private GuiScrollList scrollList;
    private GuiTextField trustedField;
    
    public GuiSecurityDesk(final InventoryPlayer inventory, final TileEntitySecurityDesk tile) {
        super(tile, new ContainerSecurityDesk(inventory, tile));
        this.addGuiElement(this.scrollList = new GuiScrollList(this, this.getGuiLocation(), 14, 14, 120, 4));
        this.field_147000_g += 64;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        this.field_146292_n.add(this.removeButton = new GuiButton(0, this.field_147003_i + 13, this.field_147009_r + 81, 122, 20, LangUtils.localize("gui.remove")));
        (this.trustedField = new GuiTextField(1, this.field_146289_q, this.field_147003_i + 35, this.field_147009_r + 69, 86, 11)).func_146203_f(24);
        this.trustedField.func_146185_a(false);
        this.field_146292_n.add(this.publicButton = new GuiButtonDisableableImage(2, this.field_147003_i + 13, this.field_147009_r + 113, 40, 16, this.field_146999_f, 64, -16, 16, this.getGuiLocation()));
        this.field_146292_n.add(this.privateButton = new GuiButtonDisableableImage(3, this.field_147003_i + 54, this.field_147009_r + 113, 40, 16, this.field_146999_f + 40, 64, -16, 16, this.getGuiLocation()));
        this.field_146292_n.add(this.trustedButton = new GuiButtonDisableableImage(4, this.field_147003_i + 95, this.field_147009_r + 113, 40, 16, this.field_146999_f, 112, -16, 16, this.getGuiLocation()));
        this.field_146292_n.add(this.checkboxButton = new GuiButtonDisableableImage(5, this.field_147003_i + 123, this.field_147009_r + 68, 11, 11, this.field_146999_f, 11, -11, this.getGuiLocation()));
        this.field_146292_n.add(this.overrideButton = new GuiButtonDisableableImage(6, this.field_147003_i + 146, this.field_147009_r + 59, 16, 16, this.field_146999_f + 12, 16, -16, 16, this.getGuiLocation()));
        this.updateButtons();
    }
    
    public void addTrusted(final String trusted) {
        if (trusted.isEmpty()) {
            return;
        }
        final TileNetworkList data = TileNetworkList.withContents(0, trusted);
        Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, data));
    }
    
    public void updateButtons() {
        if (((TileEntitySecurityDesk)this.tileEntity).ownerUUID != null) {
            final List<String> text = new ArrayList<String>();
            if (((TileEntitySecurityDesk)this.tileEntity).frequency != null) {
                for (final String s : ((TileEntitySecurityDesk)this.tileEntity).frequency.trusted) {
                    text.add(s);
                }
            }
            this.scrollList.setText(text);
            this.removeButton.field_146124_l = this.scrollList.hasSelection();
        }
        if (((TileEntitySecurityDesk)this.tileEntity).frequency != null && ((TileEntitySecurityDesk)this.tileEntity).ownerUUID != null && ((TileEntitySecurityDesk)this.tileEntity).ownerUUID.equals(this.field_146297_k.field_71439_g.func_110124_au())) {
            this.publicButton.field_146124_l = (((TileEntitySecurityDesk)this.tileEntity).frequency.securityMode != ISecurityTile.SecurityMode.PUBLIC);
            this.privateButton.field_146124_l = (((TileEntitySecurityDesk)this.tileEntity).frequency.securityMode != ISecurityTile.SecurityMode.PRIVATE);
            this.trustedButton.field_146124_l = (((TileEntitySecurityDesk)this.tileEntity).frequency.securityMode != ISecurityTile.SecurityMode.TRUSTED);
            this.checkboxButton.field_146124_l = true;
            this.overrideButton.field_146124_l = true;
        }
        else {
            this.publicButton.field_146124_l = false;
            this.privateButton.field_146124_l = false;
            this.trustedButton.field_146124_l = false;
            this.checkboxButton.field_146124_l = false;
            this.overrideButton.field_146124_l = false;
        }
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.updateButtons();
        this.trustedField.func_146178_a();
    }
    
    public void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
        super.func_73864_a(mouseX, mouseY, button);
        this.updateButtons();
        this.trustedField.func_146192_a(mouseX, mouseY, button);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiSecurityDesk.png");
    }
    
    public void func_73869_a(final char c, final int i) throws IOException {
        if (!this.trustedField.func_146206_l() || i == 1) {
            super.func_73869_a(c, i);
        }
        if (i == 28 && this.trustedField.func_146206_l()) {
            this.addTrusted(this.trustedField.func_146179_b());
            this.trustedField.func_146180_a("");
        }
        if (GuiSecurityDesk.SPECIAL_CHARS.contains(c) || Character.isDigit(c) || Character.isLetter(c) || GuiMekanism.isTextboxKey(c, i)) {
            this.trustedField.func_146201_a(c, i);
        }
        this.updateButtons();
    }
    
    protected void func_146284_a(final GuiButton guibutton) throws IOException {
        super.func_146284_a(guibutton);
        if (guibutton.field_146127_k == this.removeButton.field_146127_k) {
            final int selection = this.scrollList.getSelection();
            if (((TileEntitySecurityDesk)this.tileEntity).frequency != null && selection != -1) {
                final TileNetworkList data = TileNetworkList.withContents(1, ((TileEntitySecurityDesk)this.tileEntity).frequency.trusted.get(selection));
                Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, data));
                this.scrollList.clearSelection();
            }
        }
        else if (guibutton.field_146127_k == this.publicButton.field_146127_k) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, TileNetworkList.withContents(3, 0)));
        }
        else if (guibutton.field_146127_k == this.privateButton.field_146127_k) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, TileNetworkList.withContents(3, 1)));
        }
        else if (guibutton.field_146127_k == this.trustedButton.field_146127_k) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, TileNetworkList.withContents(3, 2)));
        }
        else if (guibutton.field_146127_k == this.checkboxButton.field_146127_k) {
            this.addTrusted(this.trustedField.func_146179_b());
            this.trustedField.func_146180_a("");
        }
        else if (guibutton.field_146127_k == this.overrideButton.field_146127_k) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, TileNetworkList.withContents(2)));
        }
        this.updateButtons();
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        final String ownerText = (((TileEntitySecurityDesk)this.tileEntity).clientOwner != null) ? (LangUtils.localize("gui.owner") + ": " + ((TileEntitySecurityDesk)this.tileEntity).clientOwner) : (EnumColor.RED + LangUtils.localize("gui.noOwner"));
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(this.tileEntity.func_70005_c_()) / 2, 4, 4210752);
        this.field_146289_q.func_78276_b(ownerText, this.field_146999_f - 7 - this.field_146289_q.func_78256_a(ownerText), this.field_147000_g - 96 + 2, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
        final String trusted = LangUtils.localize("gui.trustedPlayers");
        this.field_146289_q.func_78276_b(trusted, 74 - this.field_146289_q.func_78256_a(trusted) / 2, 57, 7895160);
        String security = EnumColor.RED + LangUtils.localize("gui.securityOffline");
        if (((TileEntitySecurityDesk)this.tileEntity).frequency != null) {
            security = LangUtils.localize("gui.security") + ": " + ((TileEntitySecurityDesk)this.tileEntity).frequency.securityMode.getDisplay();
        }
        this.field_146289_q.func_78276_b(security, 13, 103, 4210752);
        this.renderScaledText(LangUtils.localize("gui.add") + ":", 13, 70, 4210752, 20);
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        if (((TileEntitySecurityDesk)this.tileEntity).frequency != null && this.overrideButton.func_146115_a()) {
            this.displayTooltip(LangUtils.localize("gui.securityOverride") + ": " + LangUtils.transOnOff(((TileEntitySecurityDesk)this.tileEntity).frequency.override), xAxis, yAxis);
        }
        else if (this.publicButton.func_146115_a()) {
            this.displayTooltip(LangUtils.localize("gui.publicMode"), xAxis, yAxis);
        }
        else if (this.privateButton.func_146115_a()) {
            this.displayTooltip(LangUtils.localize("gui.privateMode"), xAxis, yAxis);
        }
        else if (this.trustedButton.func_146115_a()) {
            this.displayTooltip(LangUtils.localize("gui.trustedMode"), xAxis, yAxis);
        }
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        if (((TileEntitySecurityDesk)this.tileEntity).frequency != null && ((TileEntitySecurityDesk)this.tileEntity).ownerUUID != null && ((TileEntitySecurityDesk)this.tileEntity).ownerUUID.equals(this.field_146297_k.field_71439_g.func_110124_au())) {
            this.func_73729_b(this.field_147003_i + 145, this.field_147009_r + 78, this.field_146999_f + (((TileEntitySecurityDesk)this.tileEntity).frequency.override ? 0 : 6), 22, 6, 6);
        }
        else {
            this.func_73729_b(this.field_147003_i + 145, this.field_147009_r + 78, this.field_146999_f, 28, 6, 6);
        }
        this.trustedField.func_146194_f();
        MekanismRenderer.resetColor();
    }
    
    static {
        SPECIAL_CHARS = Arrays.asList('-', '|', '_');
    }
}
