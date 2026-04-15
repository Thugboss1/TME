// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.worlddata;

import com.mojang.authlib.GameProfile;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;

public interface IWorldPlayerData
{
    @Nullable
    EntityPlayer getPlayerFromID(final int p0);
    
    int getPlayerID(final GameProfile p0);
}
