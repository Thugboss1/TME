// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.server;

import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.server.IServer;
import crafttweaker.api.world.IWorld;
import crafttweaker.mc1120.world.MCBlockPos;
import net.minecraft.util.math.BlockPos;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.player.IUser;

public class ServerPlayer implements IUser
{
    public static final ServerPlayer INSTANCE;
    
    private ServerPlayer() {
    }
    
    @Override
    public String getDisplayName() {
        return "SERVER";
    }
    
    @Override
    public IBlockPos getPosition() {
        return new MCBlockPos(BlockPos.field_177992_a);
    }
    
    @Override
    public IWorld getWorld() {
        return null;
    }
    
    @Override
    public IServer getServer() {
        return CraftTweakerAPI.server;
    }
    
    @Override
    public void sendMessage(final String text) {
    }
    
    @Override
    public Object getInternal() {
        return null;
    }
    
    static {
        INSTANCE = new ServerPlayer();
    }
}
