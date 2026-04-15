// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.block;

import java.util.Objects;
import crafttweaker.api.world.IFacing;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntity;
import net.minecraft.util.math.RayTraceResult;
import crafttweaker.api.world.IRayTraceResult;

public class MCRayTraceResult implements IRayTraceResult
{
    private final RayTraceResult traceResult;
    
    public MCRayTraceResult(final RayTraceResult traceResult) {
        this.traceResult = traceResult;
    }
    
    @Override
    public boolean isMiss() {
        return this.traceResult.field_72313_a == RayTraceResult.Type.MISS;
    }
    
    @Override
    public boolean isEntity() {
        return this.traceResult.field_72313_a == RayTraceResult.Type.ENTITY;
    }
    
    @Override
    public boolean isBlock() {
        return this.traceResult.field_72313_a == RayTraceResult.Type.BLOCK;
    }
    
    @Override
    public IEntity getEntity() {
        return CraftTweakerMC.getIEntity(this.traceResult.field_72308_g);
    }
    
    @Override
    public IBlockPos getBlockPos() {
        return CraftTweakerMC.getIBlockPos(this.traceResult.func_178782_a());
    }
    
    @Override
    public IFacing getSideHit() {
        return CraftTweakerMC.getIFacing(this.traceResult.field_178784_b);
    }
    
    @Override
    public RayTraceResult getInternal() {
        return this.traceResult;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCRayTraceResult that = (MCRayTraceResult)o;
        return Objects.equals(this.traceResult, that.traceResult);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.traceResult);
    }
}
