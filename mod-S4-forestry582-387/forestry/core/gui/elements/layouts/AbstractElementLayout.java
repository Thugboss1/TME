// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements.layouts;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.gui.IElementLayout;

@SideOnly(Side.CLIENT)
public abstract class AbstractElementLayout extends ElementGroup implements IElementLayout
{
    public int distance;
    
    public AbstractElementLayout(final int xPos, final int yPos, final int width, final int height) {
        super(xPos, yPos, width, height);
    }
    
    @Override
    public AbstractElementLayout setDistance(final int distance) {
        this.distance = distance;
        return this;
    }
    
    @Override
    public int getDistance() {
        return this.distance;
    }
    
    @Override
    public int getSize() {
        return this.elements.size();
    }
}
