// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import appeng.util.Platform;
import appeng.api.config.SecurityPermissions;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.parts.IPart;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.container.guisync.GuiSync;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiTextField;
import appeng.helpers.IPriorityHost;
import appeng.container.AEBaseContainer;

public class ContainerPriority extends AEBaseContainer
{
    private final IPriorityHost priHost;
    @SideOnly(Side.CLIENT)
    private GuiTextField textField;
    @GuiSync(2)
    public long PriorityValue;
    
    public ContainerPriority(final InventoryPlayer ip, final IPriorityHost te) {
        super(ip, (te instanceof TileEntity) ? te : null, (te instanceof IPart) ? te : null);
        this.PriorityValue = -1L;
        this.priHost = te;
    }
    
    @SideOnly(Side.CLIENT)
    public void setTextField(final GuiTextField level) {
        (this.textField = level).func_146180_a(String.valueOf(this.PriorityValue));
    }
    
    public void setPriority(final int newValue, final EntityPlayer player) {
        this.priHost.setPriority(newValue);
        this.PriorityValue = newValue;
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        this.verifyPermissions(SecurityPermissions.BUILD, false);
        if (Platform.isServer()) {
            this.PriorityValue = this.priHost.getPriority();
        }
    }
    
    @Override
    public void onUpdate(final String field, final Object oldValue, final Object newValue) {
        if (field.equals("PriorityValue") && this.textField != null) {
            this.textField.func_146180_a(String.valueOf(this.PriorityValue));
        }
        super.onUpdate(field, oldValue, newValue);
    }
    
    public IPriorityHost getPriorityHost() {
        return this.priHost;
    }
}
