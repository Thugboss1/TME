// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import appeng.api.config.RedstoneMode;
import appeng.api.config.FuzzyMode;
import appeng.api.config.Settings;
import appeng.util.Platform;
import appeng.api.config.SecurityPermissions;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.Slot;
import appeng.container.slot.SlotFakeTypeOnly;
import appeng.container.slot.SlotRestrictedInput;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.implementations.IUpgradeableHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.api.config.YesNo;
import appeng.container.guisync.GuiSync;
import appeng.api.config.LevelType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiTextField;
import appeng.parts.automation.PartLevelEmitter;

public class ContainerLevelEmitter extends ContainerUpgradeable
{
    private final PartLevelEmitter lvlEmitter;
    @SideOnly(Side.CLIENT)
    private GuiTextField textField;
    @GuiSync(2)
    public LevelType lvType;
    @GuiSync(3)
    public long EmitterValue;
    @GuiSync(4)
    public YesNo cmType;
    
    public ContainerLevelEmitter(final InventoryPlayer ip, final PartLevelEmitter te) {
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
        final IItemHandler upgrades = this.getUpgradeable().getInventoryByName("upgrades");
        if (this.availableUpgrades() > 0) {
            this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 0, 187, 8, this.getInventoryPlayer()).setNotDraggable());
        }
        if (this.availableUpgrades() > 1) {
            this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 1, 187, 26, this.getInventoryPlayer()).setNotDraggable());
        }
        if (this.availableUpgrades() > 2) {
            this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 2, 187, 44, this.getInventoryPlayer()).setNotDraggable());
        }
        if (this.availableUpgrades() > 3) {
            this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 3, 187, 62, this.getInventoryPlayer()).setNotDraggable());
        }
        final IItemHandler inv = this.getUpgradeable().getInventoryByName("config");
        final int y = 40;
        final int x = 124;
        this.func_75146_a(new SlotFakeTypeOnly(inv, 0, 124, 40));
    }
    
    @Override
    protected boolean supportCapacity() {
        return false;
    }
    
    @Override
    public int availableUpgrades() {
        return 1;
    }
    
    @Override
    public void func_75142_b() {
        this.verifyPermissions(SecurityPermissions.BUILD, false);
        if (Platform.isServer()) {
            this.EmitterValue = this.lvlEmitter.getReportingValue();
            this.setCraftingMode((YesNo)this.getUpgradeable().getConfigManager().getSetting(Settings.CRAFT_VIA_REDSTONE));
            this.setLevelMode((LevelType)this.getUpgradeable().getConfigManager().getSetting(Settings.LEVEL_TYPE));
            this.setFuzzyMode((FuzzyMode)this.getUpgradeable().getConfigManager().getSetting(Settings.FUZZY_MODE));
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
    public YesNo getCraftingMode() {
        return this.cmType;
    }
    
    @Override
    public void setCraftingMode(final YesNo cmType) {
        this.cmType = cmType;
    }
    
    public LevelType getLevelMode() {
        return this.lvType;
    }
    
    private void setLevelMode(final LevelType lvType) {
        this.lvType = lvType;
    }
}
