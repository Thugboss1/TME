// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.api.config.SortOrder;
import appeng.core.localization.GuiText;
import java.io.IOException;
import appeng.core.AELog;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketValueConfig;
import appeng.core.sync.network.NetworkHandler;
import appeng.api.config.SecurityPermissions;
import net.minecraft.client.gui.GuiButton;
import appeng.container.implementations.ContainerMEMonitorable;
import appeng.container.implementations.ContainerSecurityStation;
import appeng.api.storage.ITerminalHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiToggleButton;

public class GuiSecurityStation extends GuiMEMonitorable
{
    private GuiToggleButton inject;
    private GuiToggleButton extract;
    private GuiToggleButton craft;
    private GuiToggleButton build;
    private GuiToggleButton security;
    
    public GuiSecurityStation(final InventoryPlayer inventoryPlayer, final ITerminalHost te) {
        super(inventoryPlayer, te, new ContainerSecurityStation(inventoryPlayer, te));
        this.setCustomSortOrder(false);
        this.setReservedSpace(33);
        this.setStandardSize(this.field_146999_f += 56);
    }
    
    @Override
    protected void func_146284_a(final GuiButton btn) {
        super.func_146284_a(btn);
        SecurityPermissions toggleSetting = null;
        if (btn == this.inject) {
            toggleSetting = SecurityPermissions.INJECT;
        }
        if (btn == this.extract) {
            toggleSetting = SecurityPermissions.EXTRACT;
        }
        if (btn == this.craft) {
            toggleSetting = SecurityPermissions.CRAFT;
        }
        if (btn == this.build) {
            toggleSetting = SecurityPermissions.BUILD;
        }
        if (btn == this.security) {
            toggleSetting = SecurityPermissions.SECURITY;
        }
        if (toggleSetting != null) {
            try {
                NetworkHandler.instance().sendToServer(new PacketValueConfig("TileSecurityStation.ToggleOption", toggleSetting.name()));
            }
            catch (final IOException e) {
                AELog.debug(e);
            }
        }
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        final int top = this.field_147009_r + this.field_147000_g - 116;
        this.field_146292_n.add(this.inject = new GuiToggleButton(this.field_147003_i + 56, top, 176, 192, SecurityPermissions.INJECT.getUnlocalizedName(), SecurityPermissions.INJECT.getUnlocalizedTip()));
        this.field_146292_n.add(this.extract = new GuiToggleButton(this.field_147003_i + 56 + 18, top, 177, 193, SecurityPermissions.EXTRACT.getUnlocalizedName(), SecurityPermissions.EXTRACT.getUnlocalizedTip()));
        this.field_146292_n.add(this.craft = new GuiToggleButton(this.field_147003_i + 56 + 36, top, 178, 194, SecurityPermissions.CRAFT.getUnlocalizedName(), SecurityPermissions.CRAFT.getUnlocalizedTip()));
        this.field_146292_n.add(this.build = new GuiToggleButton(this.field_147003_i + 56 + 54, top, 179, 195, SecurityPermissions.BUILD.getUnlocalizedName(), SecurityPermissions.BUILD.getUnlocalizedTip()));
        this.field_146292_n.add(this.security = new GuiToggleButton(this.field_147003_i + 56 + 72, top, 180, 196, SecurityPermissions.SECURITY.getUnlocalizedName(), SecurityPermissions.SECURITY.getUnlocalizedTip()));
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        super.drawFG(offsetX, offsetY, mouseX, mouseY);
        this.field_146289_q.func_78276_b(GuiText.SecurityCardEditor.getLocal(), 8, this.field_147000_g - 96 + 1 - this.getReservedSpace(), 4210752);
    }
    
    @Override
    protected String getBackground() {
        final ContainerSecurityStation cs = (ContainerSecurityStation)this.field_147002_h;
        this.inject.setState((cs.getPermissionMode() & 1 << SecurityPermissions.INJECT.ordinal()) > 0);
        this.extract.setState((cs.getPermissionMode() & 1 << SecurityPermissions.EXTRACT.ordinal()) > 0);
        this.craft.setState((cs.getPermissionMode() & 1 << SecurityPermissions.CRAFT.ordinal()) > 0);
        this.build.setState((cs.getPermissionMode() & 1 << SecurityPermissions.BUILD.ordinal()) > 0);
        this.security.setState((cs.getPermissionMode() & 1 << SecurityPermissions.SECURITY.ordinal()) > 0);
        return "guis/security_station.png";
    }
    
    @Override
    public Enum getSortBy() {
        return SortOrder.NAME;
    }
}
