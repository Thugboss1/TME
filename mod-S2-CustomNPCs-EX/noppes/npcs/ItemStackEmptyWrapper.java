// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import noppes.npcs.api.entity.data.IData;
import net.minecraft.item.ItemStack;
import noppes.npcs.api.wrapper.ItemStackWrapper;

public class ItemStackEmptyWrapper extends ItemStackWrapper
{
    public ItemStackEmptyWrapper() {
        super(ItemStack.field_190927_a);
    }
    
    @Override
    public IData getTempdata() {
        return null;
    }
    
    @Override
    public IData getStoreddata() {
        return null;
    }
}
