// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import java.util.Iterator;
import appeng.api.definitions.IItemDefinition;
import appeng.api.features.IInscriberRecipe;
import appeng.api.AEApi;
import net.minecraft.item.ItemStack;
import appeng.util.Platform;
import net.minecraftforge.items.IItemHandler;
import appeng.container.slot.SlotOutput;
import appeng.container.slot.SlotRestrictedInput;
import appeng.api.implementations.IUpgradeableHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.container.guisync.GuiSync;
import net.minecraft.inventory.Slot;
import appeng.tile.misc.TileInscriber;
import appeng.container.interfaces.IProgressProvider;

public class ContainerInscriber extends ContainerUpgradeable implements IProgressProvider
{
    private final TileInscriber ti;
    private final Slot top;
    private final Slot middle;
    private final Slot bottom;
    @GuiSync(2)
    public int maxProcessingTime;
    @GuiSync(3)
    public int processingTime;
    
    public ContainerInscriber(final InventoryPlayer ip, final TileInscriber te) {
        super(ip, te);
        this.maxProcessingTime = -1;
        this.processingTime = -1;
        this.ti = te;
        final IItemHandler inv = te.getInternalInventory();
        this.func_75146_a(this.top = new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.INSCRIBER_PLATE, inv, 0, 45, 16, this.getInventoryPlayer()));
        this.func_75146_a(this.bottom = new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.INSCRIBER_PLATE, inv, 1, 45, 62, this.getInventoryPlayer()));
        this.func_75146_a(this.middle = new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.INSCRIBER_INPUT, inv, 2, 63, 39, this.getInventoryPlayer()));
        this.func_75146_a(new SlotOutput(inv, 3, 113, 40, -1));
    }
    
    @Override
    protected int getHeight() {
        return 176;
    }
    
    @Override
    protected void setupConfig() {
        this.setupUpgrades();
    }
    
    @Override
    protected boolean supportCapacity() {
        return false;
    }
    
    @Override
    public int availableUpgrades() {
        return 3;
    }
    
    @Override
    public void func_75142_b() {
        this.standardDetectAndSendChanges();
        if (Platform.isServer()) {
            this.maxProcessingTime = this.ti.getMaxProcessingTime();
            this.processingTime = this.ti.getProcessingTime();
        }
    }
    
    @Override
    public boolean isValidForSlot(final Slot s, final ItemStack is) {
        final ItemStack top = this.ti.getInternalInventory().getStackInSlot(0);
        final ItemStack bot = this.ti.getInternalInventory().getStackInSlot(1);
        if (s == this.middle) {
            final IItemDefinition press = AEApi.instance().definitions().materials().namePress();
            if (press.isSameAs(top) || press.isSameAs(bot)) {
                return !press.isSameAs(is);
            }
            boolean matches = false;
            for (final IInscriberRecipe recipe : AEApi.instance().registries().inscriber().getRecipes()) {
                final boolean matchA = !top.func_190926_b() && (Platform.itemComparisons().isSameItem(top, recipe.getTopOptional().orElse(ItemStack.field_190927_a)) || Platform.itemComparisons().isSameItem(top, recipe.getBottomOptional().orElse(ItemStack.field_190927_a)));
                final boolean matchB = !bot.func_190926_b() && (Platform.itemComparisons().isSameItem(bot, recipe.getTopOptional().orElse(ItemStack.field_190927_a)) || Platform.itemComparisons().isSameItem(bot, recipe.getBottomOptional().orElse(ItemStack.field_190927_a)));
                if (matchA || matchB) {
                    matches = true;
                    for (final ItemStack option : recipe.getInputs()) {
                        if (Platform.itemComparisons().isSameItem(is, option)) {
                            return true;
                        }
                    }
                }
            }
            if (matches) {
                return false;
            }
        }
        else if ((s == this.top && !bot.func_190926_b()) || (s == this.bottom && !top.func_190926_b())) {
            ItemStack otherSlot;
            if (s == this.top) {
                otherSlot = this.bottom.func_75211_c();
            }
            else {
                otherSlot = this.top.func_75211_c();
            }
            final IItemDefinition namePress = AEApi.instance().definitions().materials().namePress();
            if (namePress.isSameAs(otherSlot)) {
                return namePress.isSameAs(is);
            }
            for (final IInscriberRecipe recipe : AEApi.instance().registries().inscriber().getRecipes()) {
                boolean isValid = false;
                if (Platform.itemComparisons().isSameItem(otherSlot, recipe.getTopOptional().orElse(ItemStack.field_190927_a))) {
                    isValid = Platform.itemComparisons().isSameItem(is, recipe.getBottomOptional().orElse(ItemStack.field_190927_a));
                }
                else if (Platform.itemComparisons().isSameItem(otherSlot, recipe.getBottomOptional().orElse(ItemStack.field_190927_a))) {
                    isValid = Platform.itemComparisons().isSameItem(is, recipe.getTopOptional().orElse(ItemStack.field_190927_a));
                }
                if (isValid) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    @Override
    public int getCurrentProgress() {
        return this.processingTime;
    }
    
    @Override
    public int getMaxProgress() {
        return this.maxProcessingTime;
    }
}
