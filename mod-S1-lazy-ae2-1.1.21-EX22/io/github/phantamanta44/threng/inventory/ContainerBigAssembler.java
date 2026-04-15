// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.inventory;

import javax.annotation.Nonnull;
import appeng.items.misc.ItemEncodedPattern;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import appeng.util.Platform;
import appeng.api.implementations.ICraftingPatternItem;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import javax.annotation.Nullable;
import io.github.phantamanta44.threng.util.ISearchable;
import io.github.phantamanta44.threng.inventory.slot.IDisplayModeSlot;
import net.minecraftforge.items.SlotItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.inventory.Slot;
import java.util.List;
import io.github.phantamanta44.threng.tile.TileBigAssemblerPatternStore;
import net.minecraft.entity.player.InventoryPlayer;
import java.util.Objects;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import io.github.phantamanta44.threng.tile.TileBigAssemblerCore;
import io.github.phantamanta44.libnine.gui.L9Container;

public class ContainerBigAssembler extends L9Container
{
    private final TileBigAssemblerCore tile;
    private final Page[] pages;
    
    public ContainerBigAssembler(final EntityPlayer player, final World world, final int x, final int y, final int z) {
        this(player.field_71071_by, Objects.requireNonNull((TileBigAssemblerCore)world.func_175625_s(new BlockPos(x, y, z))));
    }
    
    public ContainerBigAssembler(final InventoryPlayer ipl, final TileBigAssemblerCore tile) {
        super(ipl, 217);
        this.tile = tile;
        final List<TileBigAssemblerPatternStore> patternStores = tile.getPatternStores();
        this.pages = new Page[patternStores.size()];
        for (int i = 0; i < this.pages.length; ++i) {
            this.pages[i] = new Page(patternStores.get(i).getPatternInventory());
        }
    }
    
    public TileBigAssemblerCore getAssemblerCore() {
        return this.tile;
    }
    
    public Page getPage(final int pageNum) {
        return this.pages[pageNum];
    }
    
    public int getPageCount() {
        return this.pages.length;
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return this.tile.isActive();
    }
    
    static /* synthetic */ Slot access$000(final ContainerBigAssembler x0, final Slot x1) {
        return x0.func_75146_a(x1);
    }
    
    public class Page
    {
        private boolean active;
        
        Page(final IItemHandlerModifiable patternInv) {
            this.active = true;
            for (int row = 0; row < 4; ++row) {
                for (int col = 0; col < 9; ++col) {
                    final int index = row * 9 + col;
                    ContainerBigAssembler.access$000(ContainerBigAssembler.this, (Slot)new SlotPage(patternInv, index, 8 + col * 18, 18 + row * 18));
                }
            }
        }
        
        public void setActive(final boolean active) {
            this.active = active;
        }
        
        private class SlotPage extends SlotItemHandler implements IDisplayModeSlot, ISearchable
        {
            private boolean displayMode;
            @Nullable
            private String searchQuery;
            private boolean matchesQuery;
            
            public SlotPage(final IItemHandlerModifiable patternInv, final int index, final int posX, final int posY) {
                super((IItemHandler)patternInv, index, posX, posY);
                this.displayMode = false;
                this.searchQuery = null;
                this.matchesQuery = true;
            }
            
            public boolean func_111238_b() {
                return Page.this.active;
            }
            
            public void prepareDisplayMode() {
                this.displayMode = true;
            }
            
            public void updateSearchQuery(@Nullable final String query) {
                this.searchQuery = query;
                this.updateSearchState(this.func_75211_c());
            }
            
            private void updateSearchState(final ItemStack stack) {
                if (this.searchQuery == null || this.searchQuery.isEmpty()) {
                    this.matchesQuery = true;
                }
                else if (stack.func_190926_b()) {
                    this.matchesQuery = false;
                }
                else {
                    if (stack.func_77973_b() instanceof ICraftingPatternItem) {
                        final ICraftingPatternDetails pattern = ((ICraftingPatternItem)stack.func_77973_b()).getPatternForItem(stack, ContainerBigAssembler.this.tile.func_145831_w());
                        if (pattern != null) {
                            for (final IAEItemStack output : pattern.getCondensedOutputs()) {
                                if (Platform.getItemDisplayName((Object)output).toLowerCase().contains(this.searchQuery)) {
                                    this.matchesQuery = true;
                                    return;
                                }
                            }
                        }
                    }
                    this.matchesQuery = stack.func_82833_r().toLowerCase().contains(this.searchQuery);
                }
            }
            
            public boolean matchesQuery() {
                return this.matchesQuery;
            }
            
            public ItemStack func_75211_c() {
                if (this.displayMode) {
                    this.displayMode = false;
                    if (Platform.isClient()) {
                        final ItemStack stack = super.func_75211_c();
                        if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemEncodedPattern) {
                            final ItemStack outputStack = ((ItemEncodedPattern)stack.func_77973_b()).getOutput(stack);
                            if (!outputStack.func_190926_b()) {
                                return outputStack;
                            }
                        }
                    }
                }
                return super.func_75211_c();
            }
            
            public void func_75215_d(@Nonnull final ItemStack stack) {
                super.func_75215_d(stack);
                this.updateSearchState(stack);
            }
            
            @Nonnull
            public ItemStack func_75209_a(final int amount) {
                final ItemStack extracted = super.func_75209_a(amount);
                this.updateSearchState(super.func_75211_c());
                return extracted;
            }
        }
    }
}
