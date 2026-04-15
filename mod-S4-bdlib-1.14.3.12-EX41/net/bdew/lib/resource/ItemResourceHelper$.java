// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.resource;

import scala.Function1;
import net.minecraft.item.Item;
import scala.Option$;
import scala.Option;
import net.minecraft.nbt.NBTTagCompound;

public final class ItemResourceHelper$ extends ResourceHelper<ItemResource>
{
    public static final ItemResourceHelper$ MODULE$;
    
    static {
        new ItemResourceHelper$();
    }
    
    @Override
    public Option<ItemResource> loadFromNBT(final NBTTagCompound tag) {
        final Option item = Option$.MODULE$.apply((Object)Item.func_150899_d(tag.func_74762_e("id")));
        final int meta = tag.func_74762_e("meta");
        return (Option<ItemResource>)item.map((Function1)new ItemResourceHelper$$anonfun$loadFromNBT.ItemResourceHelper$$anonfun$loadFromNBT$1(meta));
    }
    
    @Override
    public void saveToNBT(final NBTTagCompound tag, final ItemResource r) {
        tag.func_74768_a("id", Item.func_150891_b(r.item()));
        tag.func_74768_a("meta", r.meta());
    }
    
    private ItemResourceHelper$() {
        super("item");
        MODULE$ = this;
    }
}
