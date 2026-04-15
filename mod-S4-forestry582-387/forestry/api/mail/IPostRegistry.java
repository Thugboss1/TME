// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.mail;

import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;

public interface IPostRegistry
{
    IPostOffice getPostOffice(final World p0);
    
    IMailAddress getMailAddress(final GameProfile p0);
    
    IMailAddress getMailAddress(final String p0);
    
    boolean isLetter(final ItemStack p0);
    
    ILetter createLetter(final IMailAddress p0, final IMailAddress p1);
    
    @Nullable
    ILetter getLetter(final ItemStack p0);
    
    ItemStack createLetterStack(final ILetter p0);
    
    void registerCarrier(final IPostalCarrier p0);
    
    @Nullable
    IPostalCarrier getCarrier(final EnumAddressee p0);
    
    Map<EnumAddressee, IPostalCarrier> getRegisteredCarriers();
    
    void deleteTradeStation(final World p0, final IMailAddress p1);
    
    ITradeStation getOrCreateTradeStation(final World p0, final GameProfile p1, final IMailAddress p2);
    
    @Nullable
    ITradeStation getTradeStation(final World p0, final IMailAddress p1);
    
    boolean isAvailableTradeAddress(final World p0, final IMailAddress p1);
    
    boolean isValidTradeAddress(final World p0, final IMailAddress p1);
    
    boolean isValidPOBox(final World p0, final IMailAddress p1);
}
