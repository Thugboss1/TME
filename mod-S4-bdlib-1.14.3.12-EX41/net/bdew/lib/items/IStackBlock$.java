// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.items;

import scala.None$;
import scala.Some;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import scala.Option;
import net.minecraft.item.ItemStack;

public final class IStackBlock$
{
    public static final IStackBlock$ MODULE$;
    
    static {
        new IStackBlock$();
    }
    
    public Option<Block> unapply(final ItemStack x) {
        return (Option<Block>)((!x.func_190926_b() && x.func_77973_b() instanceof ItemBlock) ? new Some((Object)((ItemBlock)x.func_77973_b()).func_179223_d()) : None$.MODULE$);
    }
    
    private IStackBlock$() {
        MODULE$ = this;
    }
}
