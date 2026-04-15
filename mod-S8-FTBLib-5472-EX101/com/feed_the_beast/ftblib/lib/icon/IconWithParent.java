// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public abstract class IconWithParent extends Icon
{
    public final Icon parent;
    
    public IconWithParent(final Icon i) {
        this.parent = i;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void bindTexture() {
        this.parent.bindTexture();
    }
}
