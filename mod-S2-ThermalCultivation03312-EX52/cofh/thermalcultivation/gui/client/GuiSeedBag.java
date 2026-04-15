// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalcultivation.gui.client;

import cofh.core.gui.element.tab.TabBase;
import cofh.core.gui.element.tab.TabInfo;
import cofh.core.util.helpers.StringHelper;
import cofh.core.util.helpers.MathHelper;
import cofh.core.init.CoreProps;
import cofh.thermalcultivation.item.ItemSeedBag;
import net.minecraft.inventory.Container;
import cofh.thermalcultivation.gui.container.ContainerSeedBag;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.GuiContainerCore;

public class GuiSeedBag extends GuiContainerCore
{
    boolean isCreative;
    int storageIndex;
    
    public GuiSeedBag(final InventoryPlayer inventory, final ContainerSeedBag container) {
        super((Container)container);
        this.isCreative = ItemSeedBag.isCreative(container.getContainerStack());
        this.storageIndex = ItemSeedBag.getStorageIndex(container.getContainerStack());
        this.texture = CoreProps.TEXTURE_STORAGE[this.storageIndex];
        this.name = container.getInventoryName();
        this.field_146291_p = false;
        this.field_146999_f = 14 + 18 * MathHelper.clamp(this.storageIndex, 9, 14);
        this.field_147000_g = 112 + 18 * MathHelper.clamp(this.storageIndex, 2, 9);
        if (this.isCreative) {
            this.generateInfo("tab.thermalcultivation.storage.seed_bag_c");
        }
        else {
            this.generateInfo("tab.thermalcultivation.storage.seed_bag");
        }
        if (container.getContainerStack().func_77956_u() && !ItemSeedBag.hasHoldingEnchant(container.getContainerStack())) {
            this.myInfo = this.myInfo + "\n\n" + StringHelper.localize("tab.thermalcultivation.storage.enchant");
        }
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        if (!this.myInfo.isEmpty()) {
            this.addTab((TabBase)new TabInfo((GuiContainerCore)this, this.myInfo));
        }
    }
}
