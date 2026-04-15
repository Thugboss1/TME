// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries;

import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.worlddata.WorldData;
import com.mojang.authlib.GameProfile;
import appeng.api.features.IPlayerRegistry;

public class PlayerRegistry implements IPlayerRegistry
{
    @Override
    public int getID(final GameProfile username) {
        if (username == null || !username.isComplete()) {
            return -1;
        }
        return WorldData.instance().playerData().getPlayerID(username);
    }
    
    @Override
    public int getID(final EntityPlayer player) {
        return this.getID(player.func_146103_bH());
    }
    
    @Nullable
    @Override
    public EntityPlayer findPlayer(final int playerID) {
        return WorldData.instance().playerData().getPlayerFromID(playerID);
    }
}
