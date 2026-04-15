// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.key;

import net.minecraft.entity.player.EntityPlayer;

public interface IKeyBinding
{
    String getUUID();
    
    int getKey();
    
    boolean hasServerSide();
    
    boolean keyPressClient();
    
    boolean keyPressServer(final EntityPlayer p0);
}
