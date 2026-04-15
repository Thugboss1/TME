// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.parts;

import java.util.Set;
import net.minecraft.util.EnumFacing;
import appeng.api.util.AEPartLocation;
import net.minecraft.tileentity.TileEntity;

public abstract class LayerBase extends TileEntity
{
    public IPart getPart(final AEPartLocation side) {
        return null;
    }
    
    public IPart getPart(final EnumFacing side) {
        return null;
    }
    
    public void notifyNeighbors() {
    }
    
    public void partChanged() {
    }
    
    public Set<LayerFlags> getLayerFlags() {
        return null;
    }
    
    public void markForSave() {
    }
}
