// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.tools.powered;

import org.apache.commons.lang3.text.WordUtils;
import java.util.HashMap;
import appeng.api.config.FuzzyMode;
import appeng.items.contents.CellConfig;
import appeng.items.contents.CellUpgrades;
import net.minecraftforge.items.IItemHandler;
import java.util.Set;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import appeng.api.storage.ICellInventoryHandler;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.block.state.IBlockState;
import appeng.block.networking.BlockCableBus;
import net.minecraft.block.BlockStainedGlassPane;
import net.minecraft.block.BlockStainedGlass;
import net.minecraft.init.Blocks;
import net.minecraft.block.properties.IProperty;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.BlockColored;
import net.minecraft.nbt.NBTBase;
import java.util.Iterator;
import appeng.api.storage.data.IItemList;
import java.util.List;
import java.util.Collections;
import java.util.LinkedList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.oredict.OreDictionary;
import appeng.items.misc.ItemPaintBall;
import appeng.core.localization.GuiText;
import net.minecraft.tileentity.TileEntity;
import appeng.api.storage.IMEInventory;
import net.minecraft.block.Block;
import appeng.tile.misc.TilePaint;
import appeng.block.paint.BlockPaint;
import appeng.api.implementations.tiles.IColorableTile;
import net.minecraft.item.ItemSnowball;
import appeng.util.Platform;
import appeng.api.util.DimensionalCoord;
import appeng.api.networking.security.IActionSource;
import appeng.me.helpers.BaseActionSource;
import appeng.api.config.Actionable;
import appeng.util.item.AEItemStack;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.ISaveProvider;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.AEConfig;
import appeng.api.util.AEColor;
import java.util.Map;
import appeng.helpers.IMouseWheelItem;
import appeng.hooks.IBlockTool;
import appeng.api.implementations.items.IItemGroup;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.implementations.items.IStorageCell;
import appeng.items.tools.powered.powersink.AEBasePoweredItem;

public class ToolColorApplicator extends AEBasePoweredItem implements IStorageCell<IAEItemStack>, IItemGroup, IBlockTool, IMouseWheelItem
{
    private static final Map<Integer, AEColor> ORE_TO_COLOR;
    
    public ToolColorApplicator() {
        super(AEConfig.instance().getColorApplicatorBattery());
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer p, final World w, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        return this.onItemUse(p.func_184586_b(hand), p, w, pos, hand, side, hitX, hitY, hitZ);
    }
    
    @Override
    public EnumActionResult onItemUse(final ItemStack is, final EntityPlayer p, final World w, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final Block blk = w.func_180495_p(pos).func_177230_c();
        ItemStack paintBall = this.getColor(is);
        final IMEInventory<IAEItemStack> inv = (IMEInventory<IAEItemStack>)AEApi.instance().registries().cell().getCellInventory(is, null, (IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
        if (inv != null) {
            final IAEItemStack option = inv.extractItems(AEItemStack.fromItemStack(paintBall), Actionable.SIMULATE, new BaseActionSource());
            if (option != null) {
                paintBall = option.createItemStack();
                paintBall.func_190920_e(1);
            }
            else {
                paintBall = ItemStack.field_190927_a;
            }
            if (!Platform.hasPermissions(new DimensionalCoord(w, pos), p)) {
                return EnumActionResult.FAIL;
            }
            final double powerPerUse = 100.0;
            if (!paintBall.func_190926_b() && paintBall.func_77973_b() instanceof ItemSnowball) {
                final TileEntity te = w.func_175625_s(pos);
                if (te instanceof IColorableTile && this.getAECurrentPower(is) > 100.0 && ((IColorableTile)te).getColor() != AEColor.TRANSPARENT && ((IColorableTile)te).recolourBlock(side, AEColor.TRANSPARENT, p)) {
                    inv.extractItems(AEItemStack.fromItemStack(paintBall), Actionable.MODULATE, new BaseActionSource());
                    this.extractAEPower(is, 100.0, Actionable.MODULATE);
                    return EnumActionResult.SUCCESS;
                }
                final Block testBlk = w.func_180495_p(pos.func_177972_a(side)).func_177230_c();
                final TileEntity painted = w.func_175625_s(pos.func_177972_a(side));
                if (this.getAECurrentPower(is) > 100.0 && testBlk instanceof BlockPaint && painted instanceof TilePaint) {
                    inv.extractItems(AEItemStack.fromItemStack(paintBall), Actionable.MODULATE, new BaseActionSource());
                    this.extractAEPower(is, 100.0, Actionable.MODULATE);
                    ((TilePaint)painted).cleanSide(side.func_176734_d());
                    return EnumActionResult.SUCCESS;
                }
            }
            else if (!paintBall.func_190926_b()) {
                final AEColor color = this.getColorFromItem(paintBall);
                if (color != null && this.getAECurrentPower(is) > 100.0 && color != AEColor.TRANSPARENT && this.recolourBlock(blk, side, w, pos, side, color, p)) {
                    inv.extractItems(AEItemStack.fromItemStack(paintBall), Actionable.MODULATE, new BaseActionSource());
                    this.extractAEPower(is, 100.0, Actionable.MODULATE);
                    return EnumActionResult.SUCCESS;
                }
            }
        }
        if (p.func_70093_af()) {
            this.cycleColors(is, paintBall, 1);
        }
        return EnumActionResult.FAIL;
    }
    
    public String func_77653_i(final ItemStack par1ItemStack) {
        String extra = GuiText.Empty.getLocal();
        final AEColor selected = this.getActiveColor(par1ItemStack);
        if (selected != null && Platform.isClient()) {
            extra = Platform.gui_localize(selected.unlocalizedName);
        }
        return super.func_77653_i(par1ItemStack) + " - " + extra;
    }
    
    public AEColor getActiveColor(final ItemStack tol) {
        return this.getColorFromItem(this.getColor(tol));
    }
    
    private AEColor getColorFromItem(final ItemStack paintBall) {
        if (paintBall.func_190926_b()) {
            return null;
        }
        if (paintBall.func_77973_b() instanceof ItemSnowball) {
            return AEColor.TRANSPARENT;
        }
        if (paintBall.func_77973_b() instanceof ItemPaintBall) {
            final ItemPaintBall ipb = (ItemPaintBall)paintBall.func_77973_b();
            return ipb.getColor(paintBall);
        }
        final int[] oreIDs;
        final int[] id = oreIDs = OreDictionary.getOreIDs(paintBall);
        for (final int oreID : oreIDs) {
            if (ToolColorApplicator.ORE_TO_COLOR.containsKey(oreID)) {
                return ToolColorApplicator.ORE_TO_COLOR.get(oreID);
            }
        }
        return null;
    }
    
    public ItemStack getColor(final ItemStack is) {
        final NBTTagCompound c = is.func_77978_p();
        if (c != null && c.func_74764_b("color")) {
            final NBTTagCompound color = c.func_74775_l("color");
            final ItemStack oldColor = new ItemStack(color);
            if (!oldColor.func_190926_b()) {
                return oldColor;
            }
        }
        return this.findNextColor(is, ItemStack.field_190927_a, 0);
    }
    
    private ItemStack findNextColor(final ItemStack is, final ItemStack anchor, final int scrollOffset) {
        ItemStack newColor = ItemStack.field_190927_a;
        final IMEInventory<IAEItemStack> inv = (IMEInventory<IAEItemStack>)AEApi.instance().registries().cell().getCellInventory(is, null, (IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
        if (inv != null) {
            final IItemList<IAEItemStack> itemList = inv.getAvailableItems(AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList());
            if (anchor.func_190926_b()) {
                final IAEItemStack firstItem = itemList.getFirstItem();
                if (firstItem != null) {
                    newColor = firstItem.asItemStackRepresentation();
                }
            }
            else {
                final LinkedList<IAEItemStack> list = new LinkedList<IAEItemStack>();
                for (final IAEItemStack i : itemList) {
                    list.add(i);
                }
                Collections.sort(list, (a, b) -> Integer.compare(a.getItemDamage(), b.getItemDamage()));
                if (list.size() <= 0) {
                    return ItemStack.field_190927_a;
                }
                IAEItemStack where = list.getFirst();
                for (int cycles = 1 + list.size(); cycles > 0 && !where.equals(anchor); --cycles, where = list.getFirst()) {
                    list.addLast(list.removeFirst());
                }
                if (scrollOffset > 0) {
                    list.addLast(list.removeFirst());
                }
                if (scrollOffset < 0) {
                    list.addFirst(list.removeLast());
                }
                return list.get(0).asItemStackRepresentation();
            }
        }
        if (!newColor.func_190926_b()) {
            this.setColor(is, newColor);
        }
        return newColor;
    }
    
    private void setColor(final ItemStack is, final ItemStack newColor) {
        final NBTTagCompound data = Platform.openNbtData(is);
        if (newColor.func_190926_b()) {
            data.func_82580_o("color");
        }
        else {
            final NBTTagCompound color = new NBTTagCompound();
            newColor.func_77955_b(color);
            data.func_74782_a("color", (NBTBase)color);
        }
    }
    
    private boolean recolourBlock(final Block blk, final EnumFacing side, final World w, final BlockPos pos, final EnumFacing orientation, final AEColor newColor, final EntityPlayer p) {
        final IBlockState state = w.func_180495_p(pos);
        if (blk instanceof BlockColored) {
            final EnumDyeColor color = (EnumDyeColor)state.func_177229_b((IProperty)BlockColored.field_176581_a);
            return newColor.dye != color && w.func_175656_a(pos, state.func_177226_a((IProperty)BlockColored.field_176581_a, (Comparable)newColor.dye));
        }
        if (blk == Blocks.field_150359_w) {
            return w.func_175656_a(pos, Blocks.field_150399_cn.func_176223_P().func_177226_a((IProperty)BlockStainedGlass.field_176547_a, (Comparable)newColor.dye));
        }
        if (blk == Blocks.field_150399_cn) {
            final EnumDyeColor color = (EnumDyeColor)state.func_177229_b((IProperty)BlockStainedGlass.field_176547_a);
            return newColor.dye != color && w.func_175656_a(pos, state.func_177226_a((IProperty)BlockStainedGlass.field_176547_a, (Comparable)newColor.dye));
        }
        if (blk == Blocks.field_150410_aZ) {
            return w.func_175656_a(pos, Blocks.field_150397_co.func_176223_P().func_177226_a((IProperty)BlockStainedGlassPane.field_176245_a, (Comparable)newColor.dye));
        }
        if (blk == Blocks.field_150397_co) {
            final EnumDyeColor color = (EnumDyeColor)state.func_177229_b((IProperty)BlockStainedGlassPane.field_176245_a);
            return newColor.dye != color && w.func_175656_a(pos, state.func_177226_a((IProperty)BlockStainedGlassPane.field_176245_a, (Comparable)newColor.dye));
        }
        if (blk == Blocks.field_150405_ch) {
            return w.func_175656_a(pos, Blocks.field_150406_ce.func_176223_P().func_177226_a((IProperty)BlockColored.field_176581_a, (Comparable)newColor.dye));
        }
        if (blk instanceof BlockCableBus) {
            return ((BlockCableBus)blk).recolorBlock(w, pos, side, newColor.dye, p);
        }
        return blk.recolorBlock(w, pos, side, newColor.dye);
    }
    
    public void cycleColors(final ItemStack is, final ItemStack paintBall, final int i) {
        if (paintBall.func_190926_b()) {
            this.setColor(is, this.getColor(is));
        }
        else {
            this.setColor(is, this.findNextColor(is, paintBall, i));
        }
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
        if (requestedAddition != null) {
            final int[] oreIDs;
            final int[] id = oreIDs = OreDictionary.getOreIDs(requestedAddition.getDefinition());
            for (final int x : oreIDs) {
                if (ToolColorApplicator.ORE_TO_COLOR.containsKey(x)) {
                    return false;
                }
            }
            return !(requestedAddition.getItem() instanceof ItemSnowball) && (!(requestedAddition.getItem() instanceof ItemPaintBall) || requestedAddition.getItemDamage() >= 20);
        }
        return true;
    }
    
    @Override
    public boolean storableInStorageCell() {
        return true;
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
    public void onWheel(final ItemStack is, final boolean up) {
        this.cycleColors(is, this.getColor(is), up ? 1 : -1);
    }
    
    static {
        ORE_TO_COLOR = new HashMap<Integer, AEColor>();
        for (final AEColor color : AEColor.VALID_COLORS) {
            final String dyeName = color.dye.func_176762_d();
            final String oreDictName = "dye" + WordUtils.capitalize(dyeName);
            final int oreDictId = OreDictionary.getOreID(oreDictName);
            ToolColorApplicator.ORE_TO_COLOR.put(oreDictId, color);
        }
    }
}
