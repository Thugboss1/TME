// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.block;

import net.bdew.lib.tile.TileExtended;
import net.minecraft.nbt.NBTBase;
import scala.runtime.BoxedUnit;
import scala.Function1;
import net.bdew.lib.nbt.NBT$;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public abstract class TileKeepData$class
{
    public static NBTTagCompound afterTileBreakSave(final TileKeepData $this, final NBTTagCompound t) {
        return t;
    }
    
    public static NBTTagCompound beforeTileBreakLoad(final TileKeepData $this, final NBTTagCompound t) {
        return t;
    }
    
    public static final void saveToItem(final TileKeepData $this, final ItemStack is) {
        if (!is.func_77942_o()) {
            is.func_77982_d(new NBTTagCompound());
        }
        is.func_77978_p().func_74782_a("data", (NBTBase)$this.afterTileBreakSave(NBT$.MODULE$.from((Function1<NBTTagCompound, BoxedUnit>)new TileKeepData$$anonfun$saveToItem.TileKeepData$$anonfun$saveToItem$1($this))));
    }
    
    public static final void loadFromItem(final TileKeepData $this, final ItemStack is) {
        if (is.func_77942_o() && is.func_77978_p().func_74764_b("data")) {
            ((TileExtended)$this).persistLoad().trigger($this.beforeTileBreakLoad(is.func_77978_p().func_74775_l("data")));
        }
    }
    
    public static void $init$(final TileKeepData $this) {
    }
}
