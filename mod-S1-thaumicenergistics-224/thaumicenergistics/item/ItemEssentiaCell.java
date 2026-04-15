// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.item;

import appeng.api.storage.data.IAEStack;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import appeng.api.config.FuzzyMode;
import thaumicenergistics.util.inventory.EssentiaCellConfig;
import appeng.items.contents.CellUpgrades;
import net.minecraftforge.items.IItemHandler;
import thaumicenergistics.api.storage.IEssentiaStorageChannel;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import thaumicenergistics.api.ThEApi;
import com.google.common.base.Preconditions;
import net.minecraft.entity.player.InventoryPlayer;
import java.util.Optional;
import appeng.api.storage.ICellInventoryHandler;
import net.minecraft.util.EnumActionResult;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.ISaveProvider;
import appeng.api.AEApi;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import thaumicenergistics.init.ModGlobals;
import thaumicenergistics.client.render.IThEModel;
import thaumicenergistics.api.storage.IAEEssentiaStack;
import appeng.api.implementations.items.IStorageCell;

public class ItemEssentiaCell extends ItemBase implements IStorageCell<IAEEssentiaStack>, IThEModel
{
    private String size;
    private int bytes;
    private int types;
    
    public ItemEssentiaCell(final String size, final int bytes, final int types) {
        super("essentia_cell_" + size);
        this.size = size;
        this.bytes = bytes;
        this.types = types;
        this.func_77625_d(1);
        this.func_77656_e(0);
        this.func_77627_a(false);
        this.func_77637_a(ModGlobals.CREATIVE_TAB);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        if (!player.func_70093_af()) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        final ItemStack held = player.func_184586_b(hand);
        if (held.func_190926_b()) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        final ICellInventoryHandler<IAEEssentiaStack> handler = (ICellInventoryHandler<IAEEssentiaStack>)AEApi.instance().registries().cell().getCellInventory(held, (ISaveProvider)null, (IStorageChannel)this.getChannel());
        if (handler == null) {
            throw new NullPointerException("Couldn't get ICellInventoryHandler for Essentia Cell");
        }
        if (!handler.getAvailableItems(this.getChannel().createList()).isEmpty()) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        final Optional<ItemStack> cellComponent = this.getComponentOfCell(held);
        final Optional<ItemStack> emptyCasing = AEApi.instance().definitions().materials().emptyStorageCell().maybeStack(1);
        if (!cellComponent.isPresent() || !emptyCasing.isPresent()) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        final InventoryPlayer inv = player.field_71071_by;
        if (hand == EnumHand.MAIN_HAND) {
            inv.func_70299_a(inv.field_70461_c, ItemStack.field_190927_a);
        }
        if (!inv.func_70441_a((ItemStack)cellComponent.get())) {
            player.func_71019_a((ItemStack)cellComponent.get(), false);
        }
        if (!inv.func_70441_a((ItemStack)emptyCasing.get())) {
            player.func_71019_a((ItemStack)emptyCasing.get(), false);
        }
        if (player.field_71069_bz != null) {
            player.field_71069_bz.func_75142_b();
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)ItemStack.field_190927_a);
    }
    
    private Optional<ItemStack> getComponentOfCell(final ItemStack stack) {
        Preconditions.checkNotNull((Object)stack);
        Preconditions.checkNotNull((Object)stack.func_77973_b());
        Preconditions.checkNotNull((Object)stack.func_77973_b().getRegistryName());
        Preconditions.checkNotNull((Object)stack.func_77973_b().getRegistryName().func_110623_a());
        final String s = stack.func_77973_b().getRegistryName().func_110623_a().split("_")[2];
        switch (s) {
            case "1k": {
                return ThEApi.instance().items().essentiaComponent1k().maybeStack(1);
            }
            case "4k": {
                return ThEApi.instance().items().essentiaComponent4k().maybeStack(1);
            }
            case "16k": {
                return ThEApi.instance().items().essentiaComponent16k().maybeStack(1);
            }
            case "64k": {
                return ThEApi.instance().items().essentiaComponent64k().maybeStack(1);
            }
            default: {
                return Optional.empty();
            }
        }
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final ICellInventoryHandler<IAEEssentiaStack> cellInventory = (ICellInventoryHandler<IAEEssentiaStack>)AEApi.instance().registries().cell().getCellInventory(stack, (ISaveProvider)null, (IStorageChannel)this.getChannel());
        AEApi.instance().client().addCellInformation((ICellInventoryHandler)cellInventory, (List)tooltip);
    }
    
    public int getBytes(final ItemStack itemStack) {
        return this.bytes;
    }
    
    public int getBytesPerType(final ItemStack itemStack) {
        return 8;
    }
    
    public int getTotalTypes(final ItemStack itemStack) {
        return this.types;
    }
    
    public boolean isBlackListed(final ItemStack itemStack, final IAEEssentiaStack iaeEssentiaStack) {
        return false;
    }
    
    public boolean storableInStorageCell() {
        return false;
    }
    
    public boolean isStorageCell(final ItemStack itemStack) {
        return true;
    }
    
    public double getIdleDrain() {
        return 1.0;
    }
    
    public IEssentiaStorageChannel getChannel() {
        return (IEssentiaStorageChannel)AEApi.instance().storage().getStorageChannel((Class)IEssentiaStorageChannel.class);
    }
    
    public boolean isEditable(final ItemStack itemStack) {
        return true;
    }
    
    public IItemHandler getUpgradesInventory(final ItemStack itemStack) {
        return (IItemHandler)new CellUpgrades(itemStack, 0);
    }
    
    public IItemHandler getConfigInventory(final ItemStack itemStack) {
        return (IItemHandler)new EssentiaCellConfig(itemStack);
    }
    
    public FuzzyMode getFuzzyMode(final ItemStack itemStack) {
        return FuzzyMode.IGNORE_ALL;
    }
    
    public void setFuzzyMode(final ItemStack itemStack, final FuzzyMode fuzzyMode) {
    }
    
    public void initModel() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("thaumicenergistics:cell/essentia_cell_" + this.size, "inventory"));
    }
}
