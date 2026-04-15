// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client;

import cofh.core.gui.element.tab.TabInfo;
import cofh.api.tileentity.IEnergyInfo;
import cofh.core.gui.element.tab.TabEnergy;
import net.minecraft.util.EnumFacing;
import cofh.api.core.ISecurable;
import cofh.core.gui.element.tab.TabSecurity;
import cofh.api.tileentity.IReconfigurableSides;
import cofh.core.gui.element.tab.TabConfigurationTransfer;
import cofh.api.tileentity.IRedstoneControl;
import cofh.core.gui.element.tab.TabRedstoneControl;
import cofh.core.gui.element.tab.TabAugment;
import cofh.core.gui.container.IAugmentableContainer;
import cofh.core.util.helpers.SecurityHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.inventory.Container;
import cofh.core.gui.element.tab.TabBase;
import java.util.UUID;
import cofh.core.block.TilePowered;
import cofh.core.gui.GuiContainerCore;

public abstract class GuiPoweredBase extends GuiContainerCore
{
    protected TilePowered baseTile;
    protected UUID playerName;
    protected TabBase augmentTab;
    protected TabBase redstoneTab;
    protected TabBase configTab;
    protected TabBase securityTab;
    
    public GuiPoweredBase(final Container container, final TileEntity tile, final EntityPlayer player, final ResourceLocation texture) {
        super(container, texture);
        this.baseTile = (TilePowered)tile;
        this.name = this.baseTile.func_70005_c_();
        this.playerName = SecurityHelper.getID(player);
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.augmentTab = this.addTab((TabBase)new TabAugment((GuiContainerCore)this, (IAugmentableContainer)this.field_147002_h));
        (this.redstoneTab = this.addTab((TabBase)new TabRedstoneControl((GuiContainerCore)this, (IRedstoneControl)this.baseTile))).setVisible(this.baseTile.hasRedstoneControl());
        this.configTab = this.addTab((TabBase)new TabConfigurationTransfer((GuiContainerCore)this, (IReconfigurableSides)this.baseTile));
        (this.securityTab = this.addTab((TabBase)new TabSecurity((GuiContainerCore)this, (ISecurable)this.baseTile, this.playerName))).setVisible(this.baseTile.enableSecurity() && this.baseTile.isSecured());
        if (this.baseTile.getMaxEnergyStored((EnumFacing)null) > 0) {
            this.addTab((TabBase)new TabEnergy((GuiContainerCore)this, (IEnergyInfo)this.baseTile, false).displayStored(!this.baseTile.smallStorage()));
        }
        if (!this.myInfo.isEmpty()) {
            this.addTab((TabBase)new TabInfo((GuiContainerCore)this, this.myInfo));
        }
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        if (!this.baseTile.canAccess()) {
            this.field_146297_k.field_71439_g.func_71053_j();
        }
        this.redstoneTab.setVisible(this.baseTile.hasRedstoneControl());
        this.securityTab.setVisible(this.baseTile.enableSecurity() && this.baseTile.isSecured());
    }
}
