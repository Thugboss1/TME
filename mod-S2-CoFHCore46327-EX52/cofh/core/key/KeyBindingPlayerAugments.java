// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.key;

import net.minecraft.entity.player.EntityPlayer;
import cofh.CoFHCore;

public class KeyBindingPlayerAugments implements IKeyBinding
{
    public static final KeyBindingPlayerAugments INSTANCE;
    
    @Override
    public String getUUID() {
        return "cofh.augments";
    }
    
    @Override
    public int getKey() {
        return CoFHCore.proxy.getKeyBind(this.getUUID());
    }
    
    @Override
    public boolean hasServerSide() {
        return true;
    }
    
    @Override
    public boolean keyPressClient() {
        return true;
    }
    
    @Override
    public boolean keyPressServer(final EntityPlayer player) {
        player.openGui((Object)CoFHCore.instance, 3, player.field_70170_p, (int)player.field_70165_t, (int)player.field_70163_u, (int)player.field_70161_v);
        return true;
    }
    
    static {
        INSTANCE = new KeyBindingPlayerAugments();
    }
}
