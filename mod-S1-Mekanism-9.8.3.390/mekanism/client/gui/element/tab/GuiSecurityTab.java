// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element.tab;

import mekanism.api.Coord4D;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketSecurityMode;
import mekanism.common.Mekanism;
import mekanism.client.sound.SoundHandler;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import java.util.UUID;
import mekanism.common.config.MekanismConfig;
import mekanism.common.security.ISecurityItem;
import mekanism.common.security.SecurityFrequency;
import java.util.Arrays;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import mekanism.common.util.SecurityUtils;
import mekanism.common.security.ISecurityTile;
import mekanism.client.MekanismClient;
import mekanism.common.security.SecurityData;
import mekanism.client.gui.element.GuiElement;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.GuiTileEntityElement;

@SideOnly(Side.CLIENT)
public class GuiSecurityTab extends GuiTileEntityElement<TileEntity>
{
    private final EnumHand currentHand;
    private boolean isItem;
    
    public GuiSecurityTab(final IGuiWrapper gui, final TileEntity tile, final ResourceLocation def) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiSecurityTab.png"), gui, def, tile);
        this.currentHand = EnumHand.MAIN_HAND;
    }
    
    public GuiSecurityTab(final IGuiWrapper gui, final ResourceLocation def, final EnumHand hand) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiSecurityTab.png"), gui, def, null);
        this.isItem = true;
        this.currentHand = hand;
    }
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth + 176, guiHeight + 32, 26, 26);
    }
    
    @Override
    protected boolean inBounds(final int xAxis, final int yAxis) {
        return xAxis >= 179 && xAxis <= 197 && yAxis >= 36 && yAxis <= 54;
    }
    
    @Override
    public void renderBackground(final int xAxis, final int yAxis, final int guiWidth, final int guiHeight) {
        GuiSecurityTab.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.guiObj.drawTexturedRect(guiWidth + 176, guiHeight + 32, 0, 0, 26, 26);
        ISecurityTile.SecurityMode mode = this.getSecurity();
        final SecurityData data = MekanismClient.clientSecurityMap.get(this.getOwner());
        if (data != null && data.override) {
            mode = data.mode;
        }
        final int renderX = 26 + 18 * mode.ordinal();
        if (this.getOwner() != null && this.getOwner().equals(GuiSecurityTab.mc.field_71439_g.func_110124_au()) && (data == null || !data.override)) {
            this.guiObj.drawTexturedRect(guiWidth + 179, guiHeight + 36, renderX, this.inBounds(xAxis, yAxis) ? 0 : 18, 18, 18);
        }
        else {
            this.guiObj.drawTexturedRect(guiWidth + 179, guiHeight + 36, renderX, 36, 18, 18);
        }
        GuiSecurityTab.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void renderForeground(final int xAxis, final int yAxis) {
        GuiSecurityTab.mc.field_71446_o.func_110577_a(this.RESOURCE);
        Label_0229: {
            if (this.inBounds(xAxis, yAxis)) {
                final String securityDisplay = this.isItem ? SecurityUtils.getSecurityDisplay(this.getItem(), Side.CLIENT) : SecurityUtils.getSecurityDisplay(this.tileEntity, Side.CLIENT);
                final String securityText = EnumColor.GREY + LangUtils.localize("gui.security") + ": " + securityDisplay;
                final String ownerText = SecurityUtils.getOwnerDisplay((EntityPlayer)GuiSecurityTab.mc.field_71439_g, this.getOwnerUsername());
                final String overrideText = EnumColor.RED + "(" + LangUtils.localize("gui.overridden") + ")";
                Label_0206: {
                    if (this.isItem) {
                        if (!SecurityUtils.isOverridden(this.getItem(), Side.CLIENT)) {
                            break Label_0206;
                        }
                    }
                    else if (!SecurityUtils.isOverridden(this.tileEntity, Side.CLIENT)) {
                        break Label_0206;
                    }
                    this.displayTooltips(Arrays.asList(securityText, ownerText, overrideText), xAxis, yAxis);
                    break Label_0229;
                }
                this.displayTooltips(Arrays.asList(securityText, ownerText), xAxis, yAxis);
            }
        }
        GuiSecurityTab.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    private SecurityFrequency getFrequency() {
        if (!this.isItem) {
            return ((ISecurityTile)this.tileEntity).getSecurity().getFrequency();
        }
        if (this.getItem().func_190926_b() || !(this.getItem().func_77973_b() instanceof ISecurityItem)) {
            GuiSecurityTab.mc.field_71439_g.func_71053_j();
            return null;
        }
        return SecurityUtils.getFrequency(this.getOwner());
    }
    
    private ISecurityTile.SecurityMode getSecurity() {
        if (!MekanismConfig.current().general.allowProtection.val()) {
            return ISecurityTile.SecurityMode.PUBLIC;
        }
        if (!this.isItem) {
            return ((ISecurityTile)this.tileEntity).getSecurity().getMode();
        }
        if (this.getItem().func_190926_b() || !(this.getItem().func_77973_b() instanceof ISecurityItem)) {
            GuiSecurityTab.mc.field_71439_g.func_71053_j();
            return ISecurityTile.SecurityMode.PUBLIC;
        }
        return ((ISecurityItem)this.getItem().func_77973_b()).getSecurity(this.getItem());
    }
    
    private UUID getOwner() {
        if (!this.isItem) {
            return ((ISecurityTile)this.tileEntity).getSecurity().getOwnerUUID();
        }
        if (this.getItem().func_190926_b() || !(this.getItem().func_77973_b() instanceof ISecurityItem)) {
            GuiSecurityTab.mc.field_71439_g.func_71053_j();
            return null;
        }
        return ((ISecurityItem)this.getItem().func_77973_b()).getOwnerUUID(this.getItem());
    }
    
    private String getOwnerUsername() {
        if (!this.isItem) {
            return ((ISecurityTile)this.tileEntity).getSecurity().getClientOwner();
        }
        if (this.getItem().func_190926_b() || !(this.getItem().func_77973_b() instanceof ISecurityItem)) {
            GuiSecurityTab.mc.field_71439_g.func_71053_j();
            return null;
        }
        return MekanismClient.clientUUIDMap.get(((ISecurityItem)this.getItem().func_77973_b()).getOwnerUUID(this.getItem()));
    }
    
    private ItemStack getItem() {
        return GuiSecurityTab.mc.field_71439_g.func_184586_b(this.currentHand);
    }
    
    @Override
    public void preMouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, final int button) {
        if (button == 0 && MekanismConfig.current().general.allowProtection.val() && this.getOwner() != null && GuiSecurityTab.mc.field_71439_g.func_110124_au().equals(this.getOwner()) && this.inBounds(xAxis, yAxis)) {
            final ISecurityTile.SecurityMode current = this.getSecurity();
            final int ordinalToSet = (current.ordinal() < ISecurityTile.SecurityMode.values().length - 1) ? (current.ordinal() + 1) : 0;
            SoundHandler.playSound(SoundEvents.field_187909_gi);
            if (this.isItem) {
                Mekanism.packetHandler.sendToServer((IMessage)new PacketSecurityMode.SecurityModeMessage(this.currentHand, ISecurityTile.SecurityMode.values()[ordinalToSet]));
            }
            else {
                Mekanism.packetHandler.sendToServer((IMessage)new PacketSecurityMode.SecurityModeMessage(Coord4D.get(this.tileEntity), ISecurityTile.SecurityMode.values()[ordinalToSet]));
            }
        }
    }
}
