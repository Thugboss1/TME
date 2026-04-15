// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.paint;

import net.minecraftforge.common.property.IUnlistedProperty;

class PaintSplotchesProperty implements IUnlistedProperty<PaintSplotches>
{
    public String getName() {
        return "paint_splots";
    }
    
    public boolean isValid(final PaintSplotches value) {
        return value != null;
    }
    
    public Class<PaintSplotches> getType() {
        return PaintSplotches.class;
    }
    
    public String valueToString(final PaintSplotches value) {
        return null;
    }
}
