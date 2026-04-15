// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.corporea;

import net.minecraft.item.ItemStack;
import java.util.List;

public interface ICorporeaInterceptor
{
    void interceptRequest(final Object p0, final int p1, final ICorporeaSpark p2, final ICorporeaSpark p3, final List<ItemStack> p4, final List<InvWithLocation> p5, final boolean p6);
    
    void interceptRequestLast(final Object p0, final int p1, final ICorporeaSpark p2, final ICorporeaSpark p3, final List<ItemStack> p4, final List<InvWithLocation> p5, final boolean p6);
}
