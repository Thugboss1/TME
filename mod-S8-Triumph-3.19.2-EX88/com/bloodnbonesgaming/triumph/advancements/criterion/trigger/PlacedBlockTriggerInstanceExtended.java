// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.trigger;

import net.minecraft.item.ItemStack;
import net.minecraft.world.WorldServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import net.minecraft.block.Block;
import javax.annotation.Nullable;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.advancements.critereon.LocationPredicate;
import com.bloodnbonesgaming.lib.util.data.BlockPredicate;
import net.minecraft.advancements.critereon.PlacedBlockTrigger;

public class PlacedBlockTriggerInstanceExtended extends PlacedBlockTrigger.Instance
{
    private final BlockPredicate block;
    private final LocationPredicate location;
    private final ItemPredicate item;
    
    public PlacedBlockTriggerInstanceExtended(@Nullable final BlockPredicate block, @Nullable final LocationPredicate location, @Nullable final ItemPredicate item) {
        super((Block)null, (Map)null, LocationPredicate.field_193455_a, ItemPredicate.field_192495_a);
        this.block = block;
        this.location = location;
        this.item = item;
    }
    
    public boolean func_193210_a(final IBlockState state, final BlockPos pos, final WorldServer world, final ItemStack item) {
        return (this.block == null || this.block.test(state, world.func_175625_s(pos))) && (this.location == null || this.location.func_193453_a(world, (float)pos.func_177958_n(), (float)pos.func_177956_o(), (float)pos.func_177952_p())) && (this.item == null || this.item.func_192493_a(item));
    }
}
