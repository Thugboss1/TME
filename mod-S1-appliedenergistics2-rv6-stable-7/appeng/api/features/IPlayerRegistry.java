// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.features;

import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import com.mojang.authlib.GameProfile;

public interface IPlayerRegistry
{
    int getID(final GameProfile p0);
    
    int getID(final EntityPlayer p0);
    
    @Nullable
    EntityPlayer findPlayer(final int p0);
}
