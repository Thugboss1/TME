// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.trigger;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import net.minecraft.block.Block;
import javax.annotation.Nullable;
import com.bloodnbonesgaming.lib.util.data.BlockPredicate;
import net.minecraft.advancements.critereon.EnterBlockTrigger;

public class EnterBlockTriggerInstanceExtended extends EnterBlockTrigger.Instance
{
    private final BlockPredicate block;
    
    public EnterBlockTriggerInstanceExtended(@Nullable final BlockPredicate block) {
        super((Block)null, (Map)null);
        this.block = block;
    }
    
    public boolean func_192260_a(final IBlockState state) {
        return this.block == null || this.block.test(state, (TileEntity)null);
    }
}
