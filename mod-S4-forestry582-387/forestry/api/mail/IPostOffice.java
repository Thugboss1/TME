// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.mail;

import java.util.Map;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public interface IPostOffice
{
    void collectPostage(final NonNullList<ItemStack> p0);
    
    IPostalState lodgeLetter(final World p0, final ItemStack p1, final boolean p2);
    
    ItemStack getAnyStamp(final int p0);
    
    ItemStack getAnyStamp(final EnumPostage p0, final int p1);
    
    ItemStack getAnyStamp(final EnumPostage[] p0, final int p1);
    
    void registerTradeStation(final ITradeStation p0);
    
    void deregisterTradeStation(final ITradeStation p0);
    
    Map<IMailAddress, ITradeStation> getActiveTradeStations(final World p0);
}
