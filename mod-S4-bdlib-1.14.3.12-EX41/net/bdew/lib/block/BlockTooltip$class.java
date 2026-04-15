// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.block;

import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;

public abstract class BlockTooltip$class
{
    public static void $init$(final BlockTooltip $this) {
        $this.net$bdew$lib$block$BlockTooltip$_setter_$itemBlockInstance_$eq(new ItemBlockTooltip((Block)$this));
    }
}
