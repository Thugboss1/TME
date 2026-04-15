// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.upgrade;

import ic2.core.init.Localization;
import ic2.core.gui.VanillaButton;
import ic2.core.IHasGui;
import ic2.core.IC2;
import ic2.core.network.NetworkManager;
import ic2.core.gui.MouseButton;
import ic2.core.gui.IClickHandler;
import ic2.core.gui.Button;
import ic2.core.GuiIC2;
import ic2.core.util.StackUtil;
import net.minecraft.nbt.NBTTagCompound;
import ic2.core.item.tool.HandHeldInventory;

public abstract class HandHeldUpgradeOption extends HandHeldInventory
{
    protected final String name;
    
    protected HandHeldUpgradeOption(final HandHeldAdvancedUpgrade upgradeGUI, final String name) {
        super(upgradeGUI.getPlayer(), upgradeGUI.getContainerStack(), 9);
        this.name = name;
    }
    
    protected NBTTagCompound getNBT() {
        return HandHeldAdvancedUpgrade.getTag(StackUtil.getOrCreateNbtData(this.containerStack), this.func_70005_c_());
    }
    
    Button<?> getBackButton(final GuiIC2<?> gui, final int x, final int y) {
        return ((Button<Button<?>>)new VanillaButton(gui, x, y, 50, 15, new IClickHandler() {
            @Override
            public void onClick(final MouseButton button) {
                IC2.network.get(false).requestGUI(HandHeldUpgradeOption.this);
            }
        })).withText(Localization.translate("ic2.upgrade.advancedGUI.back"));
    }
    
    public String func_70005_c_() {
        return this.name;
    }
    
    public boolean func_145818_k_() {
        return false;
    }
}
