// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import net.minecraft.world.DimensionType;
import noppes.npcs.api.IDimension;

public class DimensionWrapper implements IDimension
{
    private int id;
    private DimensionType type;
    
    public DimensionWrapper(final int id, final DimensionType type) {
        this.id = id;
        this.type = type;
    }
    
    @Override
    public int getId() {
        return this.id;
    }
    
    @Override
    public String getName() {
        return this.type.func_186065_b();
    }
    
    @Override
    public String getSuffix() {
        return this.type.func_186067_c();
    }
}
