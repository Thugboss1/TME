// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.container;

import appeng.fluids.util.IAEFluidTank;
import appeng.api.config.Settings;
import appeng.api.config.RedstoneMode;
import appeng.util.Platform;
import appeng.api.config.SecurityPermissions;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.implementations.IUpgradeableHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.container.guisync.GuiSync;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiTextField;
import appeng.fluids.parts.PartFluidLevelEmitter;

public class ContainerFluidLevelEmitter extends ContainerFluidConfigurable
{
    private final PartFluidLevelEmitter lvlEmitter;
    @SideOnly(Side.CLIENT)
    private GuiTextField textField;
    @GuiSync(3)
    public long EmitterValue;
    
    public ContainerFluidLevelEmitter(final InventoryPlayer ip, final PartFluidLevelEmitter te) {
        super(ip, te);
        this.EmitterValue = -1L;
        this.lvlEmitter = te;
    }
    
    @SideOnly(Side.CLIENT)
    public void setTextField(final GuiTextField level) {
        (this.textField = level).func_146180_a(String.valueOf(this.EmitterValue));
    }
    
    public void setLevel(final long l, final EntityPlayer player) {
        this.lvlEmitter.setReportingValue(l);
        this.EmitterValue = l;
    }
    
    @Override
    protected void setupConfig() {
    }
    
    @Override
    protected boolean supportCapacity() {
        return false;
    }
    
    @Override
    public int availableUpgrades() {
        return 0;
    }
    
    @Override
    public void func_75142_b() {
        this.verifyPermissions(SecurityPermissions.BUILD, false);
        if (Platform.isServer()) {
            this.EmitterValue = this.lvlEmitter.getReportingValue();
            this.setRedStoneMode((RedstoneMode)this.getUpgradeable().getConfigManager().getSetting(Settings.REDSTONE_EMITTER));
        }
        this.standardDetectAndSendChanges();
    }
    
    @Override
    public void onUpdate(final String field, final Object oldValue, final Object newValue) {
        if (field.equals("EmitterValue") && this.textField != null) {
            this.textField.func_146180_a(String.valueOf(this.EmitterValue));
        }
    }
    
    @Override
    public IAEFluidTank getFluidConfigInventory() {
        return this.lvlEmitter.getConfig();
    }
}
