// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import appeng.api.config.Upgrades;
import appeng.parts.automation.PartExportBus;
import appeng.api.config.Settings;
import java.util.Iterator;
import appeng.api.util.IConfigManager;
import appeng.container.slot.OptionalSlotFake;
import appeng.util.Platform;
import appeng.api.config.SecurityPermissions;
import net.minecraftforge.items.IItemHandler;
import appeng.container.slot.OptionalSlotFakeTypeOnly;
import net.minecraft.inventory.Slot;
import appeng.container.slot.SlotFakeTypeOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.world.World;
import appeng.container.slot.SlotRestrictedInput;
import net.minecraft.util.math.BlockPos;
import appeng.api.implementations.guiobjects.IGuiItem;
import appeng.items.tools.ToolNetworkTool;
import appeng.api.parts.IPart;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.items.contents.NetworkToolViewer;
import appeng.api.config.SchedulingMode;
import appeng.api.config.YesNo;
import appeng.api.config.FuzzyMode;
import appeng.container.guisync.GuiSync;
import appeng.api.config.RedstoneMode;
import appeng.api.implementations.IUpgradeableHost;
import appeng.container.slot.IOptionalSlotHost;
import appeng.container.AEBaseContainer;

public class ContainerUpgradeable extends AEBaseContainer implements IOptionalSlotHost
{
    private final IUpgradeableHost upgradeable;
    @GuiSync(0)
    public RedstoneMode rsMode;
    @GuiSync(1)
    public FuzzyMode fzMode;
    @GuiSync(5)
    public YesNo cMode;
    @GuiSync(6)
    public SchedulingMode schedulingMode;
    private int tbSlot;
    private NetworkToolViewer tbInventory;
    
    public ContainerUpgradeable(final InventoryPlayer ip, final IUpgradeableHost te) {
        super(ip, (te instanceof TileEntity) ? te : null, (te instanceof IPart) ? te : null);
        this.rsMode = RedstoneMode.IGNORE;
        this.fzMode = FuzzyMode.IGNORE_ALL;
        this.cMode = YesNo.NO;
        this.schedulingMode = SchedulingMode.DEFAULT;
        this.upgradeable = te;
        World w = null;
        int xCoord = 0;
        int yCoord = 0;
        int zCoord = 0;
        if (te instanceof TileEntity) {
            final TileEntity myTile = (TileEntity)te;
            w = myTile.func_145831_w();
            xCoord = myTile.func_174877_v().func_177958_n();
            yCoord = myTile.func_174877_v().func_177956_o();
            zCoord = myTile.func_174877_v().func_177952_p();
        }
        if (te instanceof IPart) {
            final TileEntity mk = te.getTile();
            w = mk.func_145831_w();
            xCoord = mk.func_174877_v().func_177958_n();
            yCoord = mk.func_174877_v().func_177956_o();
            zCoord = mk.func_174877_v().func_177952_p();
        }
        final IInventory pi = (IInventory)this.getPlayerInv();
        for (int x = 0; x < pi.func_70302_i_(); ++x) {
            final ItemStack pii = pi.func_70301_a(x);
            if (!pii.func_190926_b() && pii.func_77973_b() instanceof ToolNetworkTool) {
                this.lockPlayerInventorySlot(x);
                this.tbSlot = x;
                this.tbInventory = (NetworkToolViewer)((IGuiItem)pii.func_77973_b()).getGuiObject(pii, w, new BlockPos(xCoord, yCoord, zCoord));
                break;
            }
        }
        if (this.hasToolbox()) {
            for (int v = 0; v < 3; ++v) {
                for (int u = 0; u < 3; ++u) {
                    this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, this.tbInventory.getInternalInventory(), u + v * 3, 186 + u * 18, this.getHeight() - 82 + v * 18, this.getInventoryPlayer()).setPlayerSide());
                }
            }
        }
        this.setupConfig();
        this.bindPlayerInventory(ip, 0, this.getHeight() - 82);
    }
    
    public boolean hasToolbox() {
        return this.tbInventory != null;
    }
    
    protected int getHeight() {
        return 184;
    }
    
    protected void setupConfig() {
        this.setupUpgrades();
        final IItemHandler inv = this.getUpgradeable().getInventoryByName("config");
        final int y = 40;
        final int x = 80;
        this.func_75146_a(new SlotFakeTypeOnly(inv, 0, 80, 40));
        if (this.supportCapacity()) {
            this.func_75146_a(new OptionalSlotFakeTypeOnly(inv, this, 1, 80, 40, -1, 0, 1));
            this.func_75146_a(new OptionalSlotFakeTypeOnly(inv, this, 2, 80, 40, 1, 0, 1));
            this.func_75146_a(new OptionalSlotFakeTypeOnly(inv, this, 3, 80, 40, 0, -1, 1));
            this.func_75146_a(new OptionalSlotFakeTypeOnly(inv, this, 4, 80, 40, 0, 1, 1));
            this.func_75146_a(new OptionalSlotFakeTypeOnly(inv, this, 5, 80, 40, -1, -1, 2));
            this.func_75146_a(new OptionalSlotFakeTypeOnly(inv, this, 6, 80, 40, 1, -1, 2));
            this.func_75146_a(new OptionalSlotFakeTypeOnly(inv, this, 7, 80, 40, -1, 1, 2));
            this.func_75146_a(new OptionalSlotFakeTypeOnly(inv, this, 8, 80, 40, 1, 1, 2));
        }
    }
    
    protected void setupUpgrades() {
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
    }
    
    protected boolean supportCapacity() {
        return true;
    }
    
    public int availableUpgrades() {
        return 4;
    }
    
    @Override
    public void func_75142_b() {
        this.verifyPermissions(SecurityPermissions.BUILD, false);
        if (Platform.isServer()) {
            final IConfigManager cm = this.getUpgradeable().getConfigManager();
            this.loadSettingsFromHost(cm);
        }
        this.checkToolbox();
        for (final Object o : this.field_75151_b) {
            if (o instanceof OptionalSlotFake) {
                final OptionalSlotFake fs = (OptionalSlotFake)o;
                if (fs.isSlotEnabled() || fs.getDisplayStack().func_190926_b()) {
                    continue;
                }
                fs.clearStack();
            }
        }
        this.standardDetectAndSendChanges();
    }
    
    protected void loadSettingsFromHost(final IConfigManager cm) {
        this.setFuzzyMode((FuzzyMode)cm.getSetting(Settings.FUZZY_MODE));
        this.setRedStoneMode((RedstoneMode)cm.getSetting(Settings.REDSTONE_CONTROLLED));
        if (this.getUpgradeable() instanceof PartExportBus) {
            this.setCraftingMode((YesNo)cm.getSetting(Settings.CRAFT_ONLY));
            this.setSchedulingMode((SchedulingMode)cm.getSetting(Settings.SCHEDULING_MODE));
        }
    }
    
    protected void checkToolbox() {
        if (this.hasToolbox()) {
            final ItemStack currentItem = this.getPlayerInv().func_70301_a(this.tbSlot);
            if (currentItem != this.tbInventory.getItemStack()) {
                if (!currentItem.func_190926_b()) {
                    if (ItemStack.func_179545_c(this.tbInventory.getItemStack(), currentItem)) {
                        this.getPlayerInv().func_70299_a(this.tbSlot, this.tbInventory.getItemStack());
                    }
                    else {
                        this.setValidContainer(false);
                    }
                }
                else {
                    this.setValidContainer(false);
                }
            }
        }
    }
    
    protected void standardDetectAndSendChanges() {
        super.func_75142_b();
    }
    
    @Override
    public boolean isSlotEnabled(final int idx) {
        final int upgrades = this.getUpgradeable().getInstalledUpgrades(Upgrades.CAPACITY);
        return (idx == 1 && upgrades > 0) || (idx == 2 && upgrades > 1);
    }
    
    public FuzzyMode getFuzzyMode() {
        return this.fzMode;
    }
    
    public void setFuzzyMode(final FuzzyMode fzMode) {
        this.fzMode = fzMode;
    }
    
    public YesNo getCraftingMode() {
        return this.cMode;
    }
    
    public void setCraftingMode(final YesNo cMode) {
        this.cMode = cMode;
    }
    
    public RedstoneMode getRedStoneMode() {
        return this.rsMode;
    }
    
    public void setRedStoneMode(final RedstoneMode rsMode) {
        this.rsMode = rsMode;
    }
    
    public SchedulingMode getSchedulingMode() {
        return this.schedulingMode;
    }
    
    private void setSchedulingMode(final SchedulingMode schedulingMode) {
        this.schedulingMode = schedulingMode;
    }
    
    protected IUpgradeableHost getUpgradeable() {
        return this.upgradeable;
    }
}
