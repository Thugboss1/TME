// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.corporea;

import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import java.util.List;

public interface ICorporeaSpark
{
    void registerConnections(final ICorporeaSpark p0, final ICorporeaSpark p1, final List<ICorporeaSpark> p2);
    
    InvWithLocation getSparkInventory();
    
    List<ICorporeaSpark> getConnections();
    
    List<ICorporeaSpark> getRelatives();
    
    ICorporeaSpark getMaster();
    
    void onItemExtracted(final ItemStack p0);
    
    void onItemsRequested(final List<ItemStack> p0);
    
    boolean isMaster();
    
    EnumDyeColor getNetwork();
}
