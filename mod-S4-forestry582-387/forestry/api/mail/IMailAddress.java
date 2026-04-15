// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.mail;

import com.mojang.authlib.GameProfile;
import forestry.api.core.INbtWritable;

public interface IMailAddress extends INbtWritable
{
    EnumAddressee getType();
    
    String getName();
    
    boolean isValid();
    
    GameProfile getPlayerProfile();
}
