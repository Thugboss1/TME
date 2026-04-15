// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.tools.powered;

import appeng.api.storage.data.IAEStack;
import appeng.items.contents.PortableCellViewer;
import appeng.api.implementations.guiobjects.IGuiItemObject;
import net.minecraft.util.math.BlockPos;
import appeng.api.config.FuzzyMode;
import appeng.items.contents.CellConfig;
import appeng.items.contents.CellUpgrades;
import net.minecraftforge.items.IItemHandler;
import appeng.core.localization.GuiText;
import java.util.Set;
import appeng.api.storage.ICellInventoryHandler;
import appeng.api.storage.ISaveProvider;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumActionResult;
import net.minecraft.tileentity.TileEntity;
import appeng.util.Platform;
import appeng.core.sync.GuiBridge;
import appeng.api.util.AEPartLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import appeng.core.AEConfig;
import appeng.api.implementations.items.IItemGroup;
import appeng.api.implementations.guiobjects.IGuiItem;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.implementations.items.IStorageCell;
import appeng.items.tools.powered.powersink.AEBasePoweredItem;

public class ToolPortableCell extends AEBasePoweredItem implements IStorageCell<IAEItemStack>, IGuiItem, IItemGroup
{
    public ToolPortableCell() {
        super(AEConfig.instance().getPortableCellBattery());
    }
    
    public ActionResult<ItemStack> func_77659_a(final World w, final EntityPlayer player, final EnumHand hand) {
        Platform.openGUI(player, null, AEPartLocation.INTERNAL, GuiBridge.GUI_PORTABLE_CELL);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77662_d() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addCheckedInformation(final ItemStack stack, final World world, final List<String> lines, final ITooltipFlag advancedTooltips) {
        super.addCheckedInformation(stack, world, lines, advancedTooltips);
        final ICellInventoryHandler<IAEItemStack> cdi = AEApi.instance().registries().cell().getCellInventory(stack, null, (IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
        AEApi.instance().client().addCellInformation(cdi, lines);
    }
    
    @Override
    public int getBytes(final ItemStack cellItem) {
        return 512;
    }
    
    @Override
    public int getBytesPerType(final ItemStack cellItem) {
        return 8;
    }
    
    @Override
    public int getTotalTypes(final ItemStack cellItem) {
        return 27;
    }
    
    @Override
    public boolean isBlackListed(final ItemStack cellItem, final IAEItemStack requestedAddition) {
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
    public double getIdleDrain() {
        return 0.5;
    }
    
    @Override
    public IStorageChannel<IAEItemStack> getChannel() {
        return AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class);
    }
    
    @Override
    public String getUnlocalizedGroupName(final Set<ItemStack> others, final ItemStack is) {
        return GuiText.StorageCells.getUnlocalized();
    }
    
    @Override
    public boolean isEditable(final ItemStack is) {
        return true;
    }
    
    @Override
    public IItemHandler getUpgradesInventory(final ItemStack is) {
        return (IItemHandler)new CellUpgrades(is, 2);
    }
    
    @Override
    public IItemHandler getConfigInventory(final ItemStack is) {
        return (IItemHandler)new CellConfig(is);
    }
    
    @Override
    public FuzzyMode getFuzzyMode(final ItemStack is) {
        final String fz = Platform.openNbtData(is).func_74779_i("FuzzyMode");
        try {
            return FuzzyMode.valueOf(fz);
        }
        catch (final Throwable t) {
            return FuzzyMode.IGNORE_ALL;
        }
    }
    
    @Override
    public void setFuzzyMode(final ItemStack is, final FuzzyMode fzMode) {
        Platform.openNbtData(is).func_74778_a("FuzzyMode", fzMode.name());
    }
    
    @Override
    public IGuiItemObject getGuiObject(final ItemStack is, final World w, final BlockPos pos) {
        return new PortableCellViewer(is, pos.func_177958_n());
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return slotChanged;
    }
}
