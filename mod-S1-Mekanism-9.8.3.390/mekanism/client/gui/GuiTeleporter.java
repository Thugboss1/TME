// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import mekanism.client.MekanismClient;
import mekanism.common.security.IOwnerItem;
import java.util.UUID;
import mekanism.client.render.MekanismRenderer;
import mekanism.client.ClientTickHandler;
import mekanism.common.network.PacketTileEntity;
import mekanism.api.TileNetworkList;
import mekanism.common.frequency.FrequencyManager;
import java.io.IOException;
import java.util.Iterator;
import mekanism.api.EnumColor;
import mekanism.client.gui.button.GuiButtonDisableableImage;
import mekanism.common.util.LangUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketPortableTeleporter;
import mekanism.common.Mekanism;
import mekanism.common.item.ItemPortableTeleporter;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.inventory.container.ContainerNull;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiSlot;
import mekanism.common.util.MekanismUtils;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.tab.GuiUpgradeTab;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.GuiRedstoneControl;
import java.util.ArrayList;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerTeleporter;
import net.minecraft.entity.player.InventoryPlayer;
import java.util.List;
import mekanism.common.frequency.Frequency;
import net.minecraft.client.gui.GuiTextField;
import mekanism.client.gui.element.GuiScrollList;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityTeleporter;

@SideOnly(Side.CLIENT)
public class GuiTeleporter extends GuiMekanismTile<TileEntityTeleporter>
{
    private EnumHand currentHand;
    private ItemStack itemStack;
    private EntityPlayer entityPlayer;
    private GuiButton publicButton;
    private GuiButton privateButton;
    private GuiButton setButton;
    private GuiButton deleteButton;
    private GuiButton teleportButton;
    private GuiButton checkboxButton;
    private GuiScrollList scrollList;
    private GuiTextField frequencyField;
    private boolean privateMode;
    private Frequency clientFreq;
    private byte clientStatus;
    private List<Frequency> clientPublicCache;
    private List<Frequency> clientPrivateCache;
    private boolean isInit;
    private final boolean isPortable;
    
    public GuiTeleporter(final InventoryPlayer inventory, final TileEntityTeleporter tile) {
        super(tile, new ContainerTeleporter(inventory, tile));
        this.itemStack = ItemStack.field_190927_a;
        this.clientPublicCache = new ArrayList<Frequency>();
        this.clientPrivateCache = new ArrayList<Frequency>();
        this.isInit = true;
        this.isPortable = false;
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiUpgradeTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiPowerBar(this, new GuiPowerBar.IPowerInfoHandler() {
            @Override
            public String getTooltip() {
                return MekanismUtils.getEnergyDisplay(GuiTeleporter.this.getEnergy(), GuiTeleporter.this.getMaxEnergy());
            }
            
            @Override
            public double getLevel() {
                return GuiTeleporter.this.getEnergy() / GuiTeleporter.this.getMaxEnergy();
            }
        }, resource, 158, 26));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 152, 6).with(GuiSlot.SlotOverlay.POWER));
        this.addGuiElement(this.scrollList = new GuiScrollList(this, resource, 28, 37, 120, 4));
        if (((TileEntityTeleporter)this.tileEntity).frequency != null) {
            this.privateMode = !((TileEntityTeleporter)this.tileEntity).frequency.publicFreq;
        }
        this.field_147000_g += 64;
    }
    
    public GuiTeleporter(final EntityPlayer player, final EnumHand hand, final ItemStack stack) {
        super(null, new ContainerNull());
        this.itemStack = ItemStack.field_190927_a;
        this.clientPublicCache = new ArrayList<Frequency>();
        this.clientPrivateCache = new ArrayList<Frequency>();
        this.isInit = true;
        this.isPortable = true;
        this.currentHand = hand;
        this.itemStack = stack;
        this.entityPlayer = player;
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiPowerBar(this, new GuiPowerBar.IPowerInfoHandler() {
            @Override
            public String getTooltip() {
                return MekanismUtils.getEnergyDisplay(GuiTeleporter.this.getEnergy(), GuiTeleporter.this.getMaxEnergy());
            }
            
            @Override
            public double getLevel() {
                return GuiTeleporter.this.getEnergy() / GuiTeleporter.this.getMaxEnergy();
            }
        }, resource, 158, 26));
        this.addGuiElement(this.scrollList = new GuiScrollList(this, resource, 28, 37, 120, 4));
        final ItemPortableTeleporter item = (ItemPortableTeleporter)this.itemStack.func_77973_b();
        if (item.getFrequency(stack) != null) {
            this.privateMode = !item.getFrequency(stack).publicFreq;
            this.setFrequency(item.getFrequency(stack).name);
        }
        else {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketPortableTeleporter.PortableTeleporterMessage(PacketPortableTeleporter.PortableTeleporterPacketType.DATA_REQUEST, this.currentHand, this.clientFreq));
        }
        this.field_147000_g = 175;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        this.field_146292_n.add(this.publicButton = new GuiButton(0, this.field_147003_i + 27, this.field_147009_r + 14, 60, 20, LangUtils.localize("gui.public")));
        this.field_146292_n.add(this.privateButton = new GuiButton(1, this.field_147003_i + 89, this.field_147009_r + 14, 60, 20, LangUtils.localize("gui.private")));
        this.field_146292_n.add(this.setButton = new GuiButton(2, this.field_147003_i + 27, this.field_147009_r + 116, 60, 20, LangUtils.localize("gui.set")));
        this.field_146292_n.add(this.deleteButton = new GuiButton(3, this.field_147003_i + 89, this.field_147009_r + 116, 60, 20, LangUtils.localize("gui.delete")));
        if (!this.itemStack.func_190926_b()) {
            this.field_146292_n.add(this.teleportButton = new GuiButton(4, this.field_147003_i + 42, this.field_147009_r + 140, 92, 20, LangUtils.localize("gui.teleport")));
        }
        (this.frequencyField = new GuiTextField(5, this.field_146289_q, this.field_147003_i + 50, this.field_147009_r + 104, 86, 11)).func_146203_f(16);
        this.frequencyField.func_146185_a(false);
        this.field_146292_n.add(this.checkboxButton = new GuiButtonDisableableImage(6, this.field_147003_i + 137, this.field_147009_r + 103, 11, 11, this.field_146999_f, 11, -11, this.getGuiLocation()));
        this.updateButtons();
        if (!this.itemStack.func_190926_b()) {
            if (!this.isInit) {
                Mekanism.packetHandler.sendToServer((IMessage)new PacketPortableTeleporter.PortableTeleporterMessage(PacketPortableTeleporter.PortableTeleporterPacketType.DATA_REQUEST, this.currentHand, this.clientFreq));
            }
            else {
                this.isInit = false;
            }
        }
    }
    
    public void setFrequency(final Frequency newFrequency) {
        this.clientFreq = newFrequency;
    }
    
    public void setPublicCache(final List<Frequency> cache) {
        this.clientPublicCache = cache;
    }
    
    public void setPrivateCache(final List<Frequency> cache) {
        this.clientPrivateCache = cache;
    }
    
    public void setStatus(final byte status) {
        this.clientStatus = status;
    }
    
    public String getSecurity(final Frequency freq) {
        return freq.publicFreq ? LangUtils.localize("gui.public") : (EnumColor.DARK_RED + LangUtils.localize("gui.private"));
    }
    
    public void updateButtons() {
        if (this.getOwner() == null) {
            return;
        }
        final List<String> text = new ArrayList<String>();
        if (this.privateMode) {
            for (final Frequency freq : this.getPrivateCache()) {
                text.add(freq.name);
            }
        }
        else {
            for (final Frequency freq : this.getPublicCache()) {
                text.add(freq.name + " (" + freq.clientOwner + ")");
            }
        }
        this.scrollList.setText(text);
        if (this.privateMode) {
            this.publicButton.field_146124_l = true;
            this.privateButton.field_146124_l = false;
        }
        else {
            this.publicButton.field_146124_l = false;
            this.privateButton.field_146124_l = true;
        }
        if (this.scrollList.hasSelection()) {
            final Frequency freq2 = this.privateMode ? this.getPrivateCache().get(this.scrollList.getSelection()) : this.getPublicCache().get(this.scrollList.getSelection());
            this.setButton.field_146124_l = (this.getFrequency() == null || !this.getFrequency().equals(freq2));
            this.deleteButton.field_146124_l = this.getOwner().equals(freq2.ownerUUID);
        }
        else {
            this.setButton.field_146124_l = false;
            this.deleteButton.field_146124_l = false;
        }
        if (!this.itemStack.func_190926_b()) {
            this.teleportButton.field_146124_l = (this.clientFreq != null && this.clientStatus == 1);
        }
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.updateButtons();
        this.frequencyField.func_146178_a();
    }
    
    public void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
        super.func_73864_a(mouseX, mouseY, button);
        this.updateButtons();
        this.frequencyField.func_146192_a(mouseX, mouseY, button);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, this.isPortable ? "GuiPortableTeleporter.png" : "GuiTeleporter.png");
    }
    
    public void func_73869_a(final char c, final int i) throws IOException {
        if (!this.frequencyField.func_146206_l() || i == 1) {
            super.func_73869_a(c, i);
        }
        if (i == 28 && this.frequencyField.func_146206_l()) {
            this.setFrequency(this.frequencyField.func_146179_b());
            this.frequencyField.func_146180_a("");
        }
        if (Character.isDigit(c) || Character.isLetter(c) || GuiMekanism.isTextboxKey(c, i) || FrequencyManager.SPECIAL_CHARS.contains(c)) {
            this.frequencyField.func_146201_a(c, i);
        }
        this.updateButtons();
    }
    
    protected void func_146284_a(final GuiButton guibutton) throws IOException {
        super.func_146284_a(guibutton);
        if (guibutton.field_146127_k == this.publicButton.field_146127_k) {
            this.privateMode = false;
        }
        else if (guibutton.field_146127_k == this.privateButton.field_146127_k) {
            this.privateMode = true;
        }
        else if (guibutton.field_146127_k == this.setButton.field_146127_k) {
            final int selection = this.scrollList.getSelection();
            if (selection != -1) {
                final Frequency freq = this.privateMode ? this.getPrivateCache().get(selection) : this.getPublicCache().get(selection);
                this.setFrequency(freq.name);
            }
        }
        else if (guibutton.field_146127_k == this.deleteButton.field_146127_k) {
            final int selection = this.scrollList.getSelection();
            if (selection != -1) {
                final Frequency freq = this.privateMode ? this.getPrivateCache().get(selection) : this.getPublicCache().get(selection);
                if (this.tileEntity != null) {
                    final TileNetworkList data = TileNetworkList.withContents(1, freq.name, freq.publicFreq);
                    Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, data));
                }
                else {
                    Mekanism.packetHandler.sendToServer((IMessage)new PacketPortableTeleporter.PortableTeleporterMessage(PacketPortableTeleporter.PortableTeleporterPacketType.DEL_FREQ, this.currentHand, freq));
                    Mekanism.packetHandler.sendToServer((IMessage)new PacketPortableTeleporter.PortableTeleporterMessage(PacketPortableTeleporter.PortableTeleporterPacketType.DATA_REQUEST, this.currentHand, null));
                }
                this.scrollList.clearSelection();
            }
        }
        else if (guibutton.field_146127_k == 4) {
            if (this.clientFreq != null && this.clientStatus == 1) {
                this.field_146297_k.func_71381_h();
                ClientTickHandler.portableTeleport(this.entityPlayer, this.currentHand, this.clientFreq);
            }
        }
        else if (guibutton.field_146127_k == this.checkboxButton.field_146127_k) {
            this.setFrequency(this.frequencyField.func_146179_b());
            this.frequencyField.func_146180_a("");
        }
        this.updateButtons();
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.getName(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(this.getName()) / 2, 4, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.owner") + ": " + ((this.getOwnerUsername() != null) ? this.getOwnerUsername() : LangUtils.localize("gui.none")), 8, this.itemStack.func_190926_b() ? (this.field_147000_g - 96 + 4) : (this.field_147000_g - 12), 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.freq") + ":", 32, 81, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.security") + ":", 32, 91, 4210752);
        this.field_146289_q.func_78276_b(" " + ((this.getFrequency() != null) ? this.getFrequency().name : (EnumColor.DARK_RED + LangUtils.localize("gui.none"))), 32 + this.field_146289_q.func_78256_a(LangUtils.localize("gui.freq") + ":"), 81, 7960953);
        this.field_146289_q.func_78276_b(" " + ((this.getFrequency() != null) ? this.getSecurity(this.getFrequency()) : (EnumColor.DARK_RED + LangUtils.localize("gui.none"))), 32 + this.field_146289_q.func_78256_a(LangUtils.localize("gui.security") + ":"), 91, 7960953);
        final String str = LangUtils.localize("gui.set") + ":";
        this.renderScaledText(str, 27, 104, 4210752, 20);
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        if (xAxis >= 6 && xAxis <= 24 && yAxis >= 6 && yAxis <= 24) {
            if (this.getFrequency() == null) {
                this.displayTooltip(EnumColor.DARK_RED + LangUtils.localize("gui.teleporter.noFreq"), xAxis, yAxis);
            }
            else {
                this.displayTooltip(this.getStatusDisplay(), xAxis, yAxis);
            }
        }
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        final int y = (this.getFrequency() == null) ? 94 : ((this.getStatus() == 2) ? 22 : ((this.getStatus() == 3) ? 40 : ((this.getStatus() == 4) ? 58 : 76)));
        this.func_73729_b(this.field_147003_i + 6, this.field_147009_r + 6, 176, y, 18, 18);
        this.frequencyField.func_146194_f();
        MekanismRenderer.resetColor();
    }
    
    public String getStatusDisplay() {
        switch (this.getStatus()) {
            case 1: {
                return EnumColor.DARK_GREEN + LangUtils.localize("gui.teleporter.ready");
            }
            case 2: {
                return EnumColor.DARK_RED + LangUtils.localize("gui.teleporter.noFrame");
            }
            case 3: {
                return EnumColor.DARK_RED + LangUtils.localize("gui.teleporter.noLink");
            }
            case 4: {
                return EnumColor.DARK_RED + LangUtils.localize("gui.teleporter.needsEnergy");
            }
            default: {
                return EnumColor.DARK_RED + LangUtils.localize("gui.teleporter.noLink");
            }
        }
    }
    
    private UUID getOwner() {
        if (this.tileEntity != null) {
            return ((TileEntityTeleporter)this.tileEntity).getSecurity().getOwnerUUID();
        }
        return ((IOwnerItem)this.itemStack.func_77973_b()).getOwnerUUID(this.itemStack);
    }
    
    private String getOwnerUsername() {
        if (this.tileEntity != null) {
            return ((TileEntityTeleporter)this.tileEntity).getSecurity().getClientOwner();
        }
        return MekanismClient.clientUUIDMap.get(((IOwnerItem)this.itemStack.func_77973_b()).getOwnerUUID(this.itemStack));
    }
    
    private byte getStatus() {
        return (this.tileEntity != null) ? ((TileEntityTeleporter)this.tileEntity).status : this.clientStatus;
    }
    
    private List<Frequency> getPublicCache() {
        return (this.tileEntity != null) ? ((TileEntityTeleporter)this.tileEntity).publicCache : this.clientPublicCache;
    }
    
    private List<Frequency> getPrivateCache() {
        return (this.tileEntity != null) ? ((TileEntityTeleporter)this.tileEntity).privateCache : this.clientPrivateCache;
    }
    
    private Frequency getFrequency() {
        return (this.tileEntity != null) ? ((TileEntityTeleporter)this.tileEntity).frequency : this.clientFreq;
    }
    
    public void setFrequency(final String freq) {
        if (freq.isEmpty()) {
            return;
        }
        if (this.tileEntity != null) {
            final TileNetworkList data = TileNetworkList.withContents(0, freq, !this.privateMode);
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, data));
        }
        else {
            final Frequency newFreq = new Frequency(freq, null).setPublic(!this.privateMode);
            Mekanism.packetHandler.sendToServer((IMessage)new PacketPortableTeleporter.PortableTeleporterMessage(PacketPortableTeleporter.PortableTeleporterPacketType.SET_FREQ, this.currentHand, newFreq));
        }
    }
    
    private String getName() {
        return (this.tileEntity != null) ? this.tileEntity.func_70005_c_() : this.itemStack.func_82833_r();
    }
    
    private double getEnergy() {
        if (!this.itemStack.func_190926_b()) {
            return ((ItemPortableTeleporter)this.itemStack.func_77973_b()).getEnergy(this.itemStack);
        }
        return ((TileEntityTeleporter)this.tileEntity).getEnergy();
    }
    
    private double getMaxEnergy() {
        if (!this.itemStack.func_190926_b()) {
            return ((ItemPortableTeleporter)this.itemStack.func_77973_b()).getMaxEnergy(this.itemStack);
        }
        return ((TileEntityTeleporter)this.tileEntity).getMaxEnergy();
    }
    
    public boolean isStackEmpty() {
        return this.itemStack.func_190926_b();
    }
}
