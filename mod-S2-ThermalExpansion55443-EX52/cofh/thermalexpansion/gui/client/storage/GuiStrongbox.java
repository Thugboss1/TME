// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.storage;

import net.minecraft.client.gui.GuiButton;
import cofh.core.gui.element.tab.TabInfo;
import cofh.api.core.ISecurable;
import cofh.core.gui.element.tab.TabSecurity;
import cofh.core.util.helpers.StringHelper;
import cofh.core.util.helpers.MathHelper;
import cofh.core.init.CoreProps;
import cofh.core.util.helpers.SecurityHelper;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.storage.ContainerStrongbox;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.tab.TabBase;
import java.util.UUID;
import cofh.thermalexpansion.block.storage.TileStrongbox;
import net.minecraftforge.fml.common.Optional;
import vazkii.quark.api.IChestButtonCallback;
import cofh.core.gui.GuiContainerCore;

@Optional.Interface(iface = "vazkii.quark.api.IChestButtonCallback", modid = "quark")
public class GuiStrongbox extends GuiContainerCore implements IChestButtonCallback
{
    protected TileStrongbox baseTile;
    protected UUID playerName;
    protected int storageIndex;
    protected TabBase securityTab;
    
    public GuiStrongbox(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerStrongbox(inventory, tile));
        this.baseTile = (TileStrongbox)tile;
        this.playerName = SecurityHelper.getID(inventory.field_70458_d);
        this.storageIndex = this.baseTile.getStorageIndex();
        this.texture = CoreProps.TEXTURE_STORAGE[this.storageIndex];
        this.name = this.baseTile.func_70005_c_();
        this.field_146999_f = 14 + 18 * MathHelper.clamp(this.storageIndex, 9, 14);
        this.field_147000_g = 112 + 18 * MathHelper.clamp(this.storageIndex, 2, 9);
        this.generateInfo("tab.thermalexpansion.storage.strongbox");
        if (!this.baseTile.isCreative && this.baseTile.enchantHolding <= 0) {
            this.myInfo = this.myInfo + "\n\n" + StringHelper.localize("tab.thermalexpansion.storage.enchant");
        }
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        (this.securityTab = this.addTab((TabBase)new TabSecurity((GuiContainerCore)this, (ISecurable)this.baseTile, this.playerName))).setVisible(this.baseTile.enableSecurity() && this.baseTile.isSecured());
        if (!this.myInfo.isEmpty()) {
            this.addTab((TabBase)new TabInfo((GuiContainerCore)this, this.myInfo));
        }
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        if (!this.baseTile.canAccess()) {
            this.field_146297_k.field_71439_g.func_71053_j();
        }
        this.securityTab.setVisible(this.baseTile.enableSecurity() && this.baseTile.isSecured());
    }
    
    public boolean onAddChestButton(final GuiButton button, final int buttonType) {
        button.field_146128_h += this.field_146999_f + 20;
        return true;
    }
}
