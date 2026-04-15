// 
// Decompiled by Procyon v0.6.0
// 

package appeng.recipes.game;

import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import java.util.Iterator;
import javax.annotation.Nullable;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEInventory;
import java.util.Optional;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.ISaveProvider;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import net.minecraft.inventory.IInventory;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import appeng.api.definitions.IMaterials;
import appeng.api.definitions.IItems;
import appeng.api.definitions.IBlocks;
import appeng.api.definitions.IDefinitions;
import java.util.HashMap;
import appeng.api.AEApi;
import appeng.api.definitions.IItemDefinition;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public final class DisassembleRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    private static final ItemStack MISMATCHED_STACK;
    private final Map<IItemDefinition, IItemDefinition> cellMappings;
    private final Map<IItemDefinition, IItemDefinition> nonCellMappings;
    
    public DisassembleRecipe() {
        final IDefinitions definitions = AEApi.instance().definitions();
        final IBlocks blocks = definitions.blocks();
        final IItems items = definitions.items();
        final IMaterials mats = definitions.materials();
        this.cellMappings = new HashMap<IItemDefinition, IItemDefinition>(4);
        this.nonCellMappings = new HashMap<IItemDefinition, IItemDefinition>(5);
        this.cellMappings.put(items.cell1k(), mats.cell1kPart());
        this.cellMappings.put(items.cell4k(), mats.cell4kPart());
        this.cellMappings.put(items.cell16k(), mats.cell16kPart());
        this.cellMappings.put(items.cell64k(), mats.cell64kPart());
        this.nonCellMappings.put(items.encodedPattern(), mats.blankPattern());
        this.nonCellMappings.put(blocks.craftingStorage1k(), mats.cell1kPart());
        this.nonCellMappings.put(blocks.craftingStorage4k(), mats.cell4kPart());
        this.nonCellMappings.put(blocks.craftingStorage16k(), mats.cell16kPart());
        this.nonCellMappings.put(blocks.craftingStorage64k(), mats.cell64kPart());
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World w) {
        return !this.getOutput((IInventory)inv).func_190926_b();
    }
    
    @Nullable
    private ItemStack getOutput(final IInventory inventory) {
        int itemCount = 0;
        ItemStack output = DisassembleRecipe.MISMATCHED_STACK;
        for (int slotIndex = 0; slotIndex < inventory.func_70302_i_(); ++slotIndex) {
            final ItemStack stackInSlot = inventory.func_70301_a(slotIndex);
            if (!stackInSlot.func_190926_b()) {
                if (++itemCount > 1) {
                    return DisassembleRecipe.MISMATCHED_STACK;
                }
                final Optional<ItemStack> maybeCellOutput = this.getCellOutput(stackInSlot);
                if (maybeCellOutput.isPresent()) {
                    final ItemStack storageCellStack = maybeCellOutput.get();
                    final IMEInventory<IAEItemStack> cellInv = (IMEInventory<IAEItemStack>)AEApi.instance().registries().cell().getCellInventory(stackInSlot, null, (IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
                    if (cellInv != null) {
                        final IItemList<IAEItemStack> list = cellInv.getAvailableItems(AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList());
                        if (!list.isEmpty()) {
                            return ItemStack.field_190927_a;
                        }
                    }
                    output = storageCellStack;
                }
                output = this.getNonCellOutput(stackInSlot).orElse(output);
            }
        }
        return output;
    }
    
    @Nonnull
    private Optional<ItemStack> getCellOutput(final ItemStack compared) {
        for (final Map.Entry<IItemDefinition, IItemDefinition> entry : this.cellMappings.entrySet()) {
            if (entry.getKey().isSameAs(compared)) {
                return entry.getValue().maybeStack(1);
            }
        }
        return Optional.empty();
    }
    
    @Nonnull
    private Optional<ItemStack> getNonCellOutput(final ItemStack compared) {
        for (final Map.Entry<IItemDefinition, IItemDefinition> entry : this.nonCellMappings.entrySet()) {
            if (entry.getKey().isSameAs(compared)) {
                return entry.getValue().maybeStack(1);
            }
        }
        return Optional.empty();
    }
    
    @Nullable
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        return this.getOutput((IInventory)inv);
    }
    
    public boolean func_194133_a(final int i, final int i1) {
        return false;
    }
    
    @Nullable
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        return (NonNullList<ItemStack>)ForgeHooks.defaultRecipeGetRemainingItems(inv);
    }
    
    static {
        MISMATCHED_STACK = ItemStack.field_190927_a;
    }
}
