// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.widget;

import codechicken.lib.vec.Rectangle4i;

public abstract class ButtonCycled extends Button
{
    public int index;
    public Rectangle4i[] icons;
    
    @Override
    public Rectangle4i getRenderIcon() {
        return this.icons[this.index];
    }
}
