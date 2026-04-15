// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;

public class ContainerDummy extends Container
{
    public static final ContainerDummy instance;
    
    private ContainerDummy() {
    }
    
    public boolean func_75145_c(final EntityPlayer entityplayer) {
        return true;
    }
    
    static {
        instance = new ContainerDummy();
    }
}
