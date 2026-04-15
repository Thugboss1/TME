// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util.data;

import net.minecraft.util.NonNullList;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nullable;
import net.minecraft.advancements.critereon.NBTPredicate;
import net.minecraft.block.properties.IProperty;
import java.util.Map;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.block.Block;

public class BlockPredicate
{
    public static final BlockPredicate ANY;
    private final Block block;
    private final MinMaxBounds meta;
    private final Map<IProperty<?>, Object> properties;
    private final String oreDict;
    private final NBTPredicate tile;
    
    public BlockPredicate() {
        this.block = null;
        this.properties = null;
        this.oreDict = null;
        this.meta = MinMaxBounds.field_192516_a;
        this.tile = NBTPredicate.field_193479_a;
    }
    
    public BlockPredicate(@Nullable final Block block, final MinMaxBounds meta, @Nullable final Map<IProperty<?>, Object> properties, @Nullable final String oreDict, final NBTPredicate tile) {
        this.block = block;
        this.meta = meta;
        this.properties = properties;
        this.oreDict = oreDict;
        this.tile = tile;
    }
    
    public boolean test(final IBlockState state) {
        return this.test(state, null);
    }
    
    public boolean test(final IBlockState state, final TileEntity tile) {
        if (this.block != null && state.func_177230_c() != this.block) {
            return false;
        }
        if (this.properties != null) {
            for (final Map.Entry<IProperty<?>, Object> entry : this.properties.entrySet()) {
                if (state.func_177229_b((IProperty)entry.getKey()) != entry.getValue()) {
                    return false;
                }
            }
        }
        if (!this.meta.func_192514_a((float)state.func_177230_c().func_176201_c(state))) {
            return false;
        }
        if (this.oreDict != null) {
            boolean foundOreDict = false;
            final Block block = state.func_177230_c();
            final Item item = Item.func_150898_a(block);
            if (item != Items.field_190931_a) {
                final ItemStack itemStack = new ItemStack(item, 1, block.func_180651_a(state));
                final NonNullList<ItemStack> ores = (NonNullList<ItemStack>)OreDictionary.getOres(this.oreDict, false);
                if (!ores.isEmpty()) {
                    for (final ItemStack stack : ores) {
                        if (OreDictionary.itemMatches(stack, itemStack, false)) {
                            foundOreDict = true;
                            break;
                        }
                    }
                }
            }
            if (!foundOreDict) {
                return false;
            }
        }
        return this.tile == null || this.tile == NBTPredicate.field_193479_a || (tile != null && this.tile.func_193477_a((NBTBase)tile.serializeNBT()));
    }
    
    static {
        ANY = new BlockPredicate();
    }
}
