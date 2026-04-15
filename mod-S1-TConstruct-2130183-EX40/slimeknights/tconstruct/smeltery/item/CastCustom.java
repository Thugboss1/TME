// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.smeltery.item;

import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import gnu.trove.map.hash.TIntIntHashMap;
import slimeknights.tconstruct.library.smeltery.ICast;
import slimeknights.mantle.item.ItemMetaDynamic;

public class CastCustom extends ItemMetaDynamic implements ICast
{
    protected TIntIntHashMap values;
    
    public CastCustom() {
        this.values = new TIntIntHashMap();
        this.func_77637_a((CreativeTabs)TinkerRegistry.tabSmeltery);
    }
    
    public ItemStack addMeta(final int meta, final String name, final int amount) {
        this.values.put(meta, amount);
        final ItemStack ret = this.addMeta(meta, name);
        return ret;
    }
    
    public ItemStack addMeta(final int meta, final String name) {
        if (!this.values.containsKey(meta)) {
            throw new RuntimeException("Usage of wrong function. Use the addMeta function that has an amount paired with it with this implementation");
        }
        return super.addMeta(meta, name);
    }
}
