// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import appeng.api.config.Settings;
import appeng.api.config.RedstoneMode;
import appeng.util.Platform;
import appeng.api.config.SecurityPermissions;
import appeng.container.slot.SlotOutput;
import appeng.container.slot.SlotRestrictedInput;
import net.minecraft.inventory.Slot;
import appeng.container.slot.SlotMACPattern;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import net.minecraft.world.World;
import net.minecraftforge.items.IItemHandler;
import appeng.items.misc.ItemEncodedPattern;
import net.minecraft.item.ItemStack;
import appeng.api.implementations.IUpgradeableHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.container.guisync.GuiSync;
import appeng.tile.crafting.TileMolecularAssembler;
import appeng.container.interfaces.IProgressProvider;

public class ContainerMAC extends ContainerUpgradeable implements IProgressProvider
{
    private static final int MAX_CRAFT_PROGRESS = 100;
    private final TileMolecularAssembler tma;
    @GuiSync(4)
    public int craftProgress;
    
    public ContainerMAC(final InventoryPlayer ip, final TileMolecularAssembler te) {
        super(ip, te);
        this.craftProgress = 0;
        this.tma = te;
    }
    
    public boolean isValidItemForSlot(final int slotIndex, final ItemStack i) {
        final IItemHandler mac = this.getUpgradeable().getInventoryByName("mac");
        final ItemStack is = mac.getStackInSlot(10);
        if (is.func_190926_b()) {
            return false;
        }
        if (is.func_77973_b() instanceof ItemEncodedPattern) {
            final World w = this.getTileEntity().func_145831_w();
            final ItemEncodedPattern iep = (ItemEncodedPattern)is.func_77973_b();
            final ICraftingPatternDetails ph = iep.getPatternForItem(is, w);
            if (ph.isCraftable()) {
                return ph.isValidItemForSlot(slotIndex, i, w);
            }
        }
        return false;
    }
    
    @Override
    protected int getHeight() {
        return 197;
    }
    
    @Override
    protected void setupConfig() {
        int offX = 29;
        int offY = 30;
        final IItemHandler mac = this.getUpgradeable().getInventoryByName("mac");
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 3; ++x) {
                final SlotMACPattern s = new SlotMACPattern(this, mac, x + y * 3, offX + x * 18, offY + y * 18);
                this.func_75146_a(s);
            }
        }
        offX = 126;
        offY = 16;
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.ENCODED_CRAFTING_PATTERN, mac, 10, offX, offY, this.getInventoryPlayer()));
        this.func_75146_a(new SlotOutput(mac, 9, offX, offY + 32, -1));
        offX = 122;
        offY = 17;
        final IItemHandler upgrades = this.getUpgradeable().getInventoryByName("upgrades");
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 0, 187, 8, this.getInventoryPlayer()).setNotDraggable());
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 1, 187, 26, this.getInventoryPlayer()).setNotDraggable());
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 2, 187, 44, this.getInventoryPlayer()).setNotDraggable());
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 3, 187, 62, this.getInventoryPlayer()).setNotDraggable());
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 4, 187, 80, this.getInventoryPlayer()).setNotDraggable());
    }
    
    @Override
    protected boolean supportCapacity() {
        return false;
    }
    
    @Override
    public int availableUpgrades() {
        return 5;
    }
    
    @Override
    public void func_75142_b() {
        this.verifyPermissions(SecurityPermissions.BUILD, false);
        if (Platform.isServer()) {
            this.setRedStoneMode((RedstoneMode)this.getUpgradeable().getConfigManager().getSetting(Settings.REDSTONE_CONTROLLED));
        }
        this.craftProgress = this.tma.getCraftingProgress();
        this.standardDetectAndSendChanges();
    }
    
    @Override
    public int getCurrentProgress() {
        return this.craftProgress;
    }
    
    @Override
    public int getMaxProgress() {
        return 100;
    }
}
