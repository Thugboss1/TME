// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.storage;

import appeng.core.features.AEFeature;
import appeng.core.AEConfig;
import appeng.api.exceptions.MissingDefinitionException;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEInventoryHandler;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.api.implementations.items.IUpgradeModule;
import appeng.api.storage.data.IItemList;
import appeng.util.InventoryAdaptor;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.util.Platform;
import appeng.api.config.FuzzyMode;
import appeng.items.contents.CellConfig;
import appeng.items.contents.CellUpgrades;
import net.minecraftforge.items.IItemHandler;
import appeng.core.localization.GuiText;
import java.util.Set;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import appeng.api.storage.ICellInventoryHandler;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.ISaveProvider;
import appeng.api.AEApi;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import appeng.items.materials.MaterialType;
import appeng.api.implementations.items.IItemGroup;
import appeng.api.implementations.items.IStorageCell;
import appeng.items.AEBaseItem;
import appeng.api.storage.data.IAEStack;

public abstract class AbstractStorageCell<T extends IAEStack<T>> extends AEBaseItem implements IStorageCell<T>, IItemGroup
{
    protected final MaterialType component;
    protected final int totalBytes;
    
    public AbstractStorageCell(final MaterialType whichCell, final int kilobytes) {
        this.func_77625_d(1);
        this.totalBytes = kilobytes * 1024;
        this.component = whichCell;
    }
    
    @SideOnly(Side.CLIENT)
    public void addCheckedInformation(final ItemStack stack, final World world, final List<String> lines, final ITooltipFlag advancedTooltips) {
        AEApi.instance().client().addCellInformation((ICellInventoryHandler<IAEStack>)AEApi.instance().registries().cell().getCellInventory(stack, null, (IStorageChannel<T>)this.getChannel()), lines);
    }
    
    @Override
    public int getBytes(final ItemStack cellItem) {
        return this.totalBytes;
    }
    
    @Override
    public int getTotalTypes(final ItemStack cellItem) {
        return 63;
    }
    
    @Override
    public boolean isBlackListed(final ItemStack cellItem, final T requestedAddition) {
        return false;
    }
    
    @Override
    public boolean storableInStorageCell() {
        return false;
    }
    
    @Override
    public boolean isStorageCell(final ItemStack i) {
        return true;
    }
    
    @Override
    public String getUnlocalizedGroupName(final Set<ItemStack> others, final ItemStack is) {
        return GuiText.StorageCells.getUnlocalized();
    }
    
    public boolean isEditable(final ItemStack is) {
        return true;
    }
    
    public IItemHandler getUpgradesInventory(final ItemStack is) {
        return (IItemHandler)new CellUpgrades(is, 2);
    }
    
    public IItemHandler getConfigInventory(final ItemStack is) {
        return (IItemHandler)new CellConfig(is);
    }
    
    public FuzzyMode getFuzzyMode(final ItemStack is) {
        final String fz = Platform.openNbtData(is).func_74779_i("FuzzyMode");
        try {
            return FuzzyMode.valueOf(fz);
        }
        catch (final Throwable t) {
            return FuzzyMode.IGNORE_ALL;
        }
    }
    
    public void setFuzzyMode(final ItemStack is, final FuzzyMode fzMode) {
        Platform.openNbtData(is).func_74778_a("FuzzyMode", fzMode.name());
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        this.disassembleDrive(player.func_184586_b(hand), world, player);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
    
    private boolean disassembleDrive(final ItemStack stack, final World world, final EntityPlayer player) {
        if (player.func_70093_af()) {
            if (Platform.isClient()) {
                return false;
            }
            final InventoryPlayer playerInventory = player.field_71071_by;
            final IMEInventoryHandler inv = AEApi.instance().registries().cell().getCellInventory(stack, null, this.getChannel());
            if (inv != null && playerInventory.func_70448_g() == stack) {
                final InventoryAdaptor ia = InventoryAdaptor.getAdaptor(player);
                final IItemList<IAEItemStack> list = inv.getAvailableItems(this.getChannel().createList());
                if (list.isEmpty() && ia != null) {
                    playerInventory.func_70299_a(playerInventory.field_70461_c, ItemStack.field_190927_a);
                    final ItemStack extraB = ia.addItems(this.component.stack(1));
                    if (!extraB.func_190926_b()) {
                        player.func_71019_a(extraB, false);
                    }
                    final IItemHandler upgradesInventory = this.getUpgradesInventory(stack);
                    for (int upgradeIndex = 0; upgradeIndex < upgradesInventory.getSlots(); ++upgradeIndex) {
                        final ItemStack upgradeStack = upgradesInventory.getStackInSlot(upgradeIndex);
                        final ItemStack leftStack = ia.addItems(upgradeStack);
                        if (!leftStack.func_190926_b() && upgradeStack.func_77973_b() instanceof IUpgradeModule) {
                            player.func_71019_a(upgradeStack, false);
                        }
                    }
                    this.dropEmptyStorageCellCase(ia, player);
                    if (player.field_71069_bz != null) {
                        player.field_71069_bz.func_75142_b();
                    }
                    return true;
                }
            }
        }
        return false;
    }
    
    protected abstract void dropEmptyStorageCellCase(final InventoryAdaptor p0, final EntityPlayer p1);
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        return this.disassembleDrive(player.func_184586_b(hand), world, player) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
    }
    
    public ItemStack getContainerItem(final ItemStack itemStack) {
        return AEApi.instance().definitions().materials().emptyStorageCell().maybeStack(1).orElseThrow(() -> new MissingDefinitionException("Tried to use empty storage cells while basic storage cells are defined."));
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return AEConfig.instance().isFeatureEnabled(AEFeature.ENABLE_DISASSEMBLY_CRAFTING);
    }
}
