// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.tile;

import io.github.phantamanta44.threng.tile.base.IBigAssemblerUnit;
import io.github.phantamanta44.libnine.component.multiblock.MultiBlockCore;
import io.github.phantamanta44.libnine.util.helper.InventoryUtils;
import net.minecraftforge.items.IItemHandler;
import io.github.phantamanta44.libnine.util.collection.Accrue;
import java.util.Iterator;
import appeng.api.networking.crafting.ICraftingProviderHelper;
import appeng.api.networking.crafting.ICraftingMedium;
import java.util.ArrayList;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;
import appeng.api.implementations.ICraftingPatternItem;
import javax.annotation.Nullable;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import java.util.List;
import io.github.phantamanta44.libnine.util.data.serialization.AutoSerialize;
import io.github.phantamanta44.libnine.capability.impl.L9AspectInventory;
import io.github.phantamanta44.libnine.tile.RegisterTile;
import io.github.phantamanta44.threng.tile.base.IDroppableInventory;

@RegisterTile("threng")
public class TileBigAssemblerPatternStore extends TileBigAssemblerPart implements IDroppableInventory
{
    @AutoSerialize(sync = false)
    private final L9AspectInventory patternInv;
    @Nullable
    private List<ICraftingPatternDetails> patternCache;
    
    public TileBigAssemblerPatternStore() {
        this.patternInv = (L9AspectInventory)new L9AspectInventory.Observable(36, (i, o, n) -> {
            if (this.field_145850_b != null) {
                this.patternCache = null;
                if (!this.field_145850_b.field_72995_K) {
                    final MultiBlockCore<IBigAssemblerUnit> core = (MultiBlockCore<IBigAssemblerUnit>)this.multiBlock.getCore();
                    if (core != null) {
                        ((TileBigAssemblerCore)core.getUnit()).notifyPatternUpdate();
                    }
                }
            }
            this.setDirty();
        });
        this.patternCache = null;
        final Predicate<ItemStack> patternPred = stack -> stack.func_77973_b() instanceof ICraftingPatternItem;
        for (int i = 0; i < this.patternInv.getSlots(); ++i) {
            this.patternInv.withPredicate(i, (Predicate)patternPred);
        }
    }
    
    public IItemHandlerModifiable getPatternInventory() {
        return (IItemHandlerModifiable)this.patternInv;
    }
    
    private List<ICraftingPatternDetails> getPatterns() {
        if (this.patternCache == null) {
            this.patternCache = new ArrayList<ICraftingPatternDetails>();
            for (int i = 0; i < this.patternInv.getSlots(); ++i) {
                final ItemStack stack = this.patternInv.getStackInSlot(i);
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof ICraftingPatternItem) {
                    final ICraftingPatternDetails pattern = ((ICraftingPatternItem)stack.func_77973_b()).getPatternForItem(stack, this.field_145850_b);
                    if (pattern != null && pattern.isCraftable()) {
                        this.patternCache.add(pattern);
                    }
                }
            }
        }
        return this.patternCache;
    }
    
    public void providePatterns(final ICraftingMedium core, final ICraftingProviderHelper helper) {
        for (final ICraftingPatternDetails pattern : this.getPatterns()) {
            helper.addCraftingOption(core, pattern);
        }
    }
    
    @Override
    public void collectDrops(final Accrue<ItemStack> drops) {
        InventoryUtils.accrue((Accrue)drops, new IItemHandler[] { (IItemHandler)this.patternInv });
    }
}
