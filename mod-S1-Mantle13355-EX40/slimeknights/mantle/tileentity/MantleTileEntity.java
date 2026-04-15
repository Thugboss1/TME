// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.tileentity;

import net.minecraft.tileentity.TileEntity;

public class MantleTileEntity extends TileEntity
{
    public boolean isClient() {
        return this.func_145831_w() != null && this.func_145831_w().field_72995_K;
    }
    
    public void markDirtyFast() {
        if (this.field_145850_b != null) {
            this.field_145850_b.func_175646_b(this.field_174879_c, (TileEntity)this);
        }
    }
}
