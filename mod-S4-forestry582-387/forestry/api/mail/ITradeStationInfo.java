// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.mail;

import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import com.mojang.authlib.GameProfile;

public interface ITradeStationInfo
{
    IMailAddress getAddress();
    
    GameProfile getOwner();
    
    ItemStack getTradegood();
    
    NonNullList<ItemStack> getRequired();
    
    EnumTradeStationState getState();
}
