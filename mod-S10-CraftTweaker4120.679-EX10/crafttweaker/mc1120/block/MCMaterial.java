// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.block;

import java.util.Objects;
import crafttweaker.api.block.IMobilityFlag;
import net.minecraft.block.material.Material;
import crafttweaker.api.block.IMaterial;

public class MCMaterial implements IMaterial
{
    private final Material material;
    
    public MCMaterial(final Material material) {
        this.material = material;
    }
    
    @Override
    public boolean blocksLight() {
        return this.material.func_76228_b();
    }
    
    @Override
    public boolean blocksMovement() {
        return this.material.func_76230_c();
    }
    
    @Override
    public boolean getCanBurn() {
        return this.material.func_76217_h();
    }
    
    @Override
    public IMobilityFlag getMobilityFlag() {
        return new MCMobilityFlag(this.material.func_186274_m());
    }
    
    @Override
    public boolean isLiquid() {
        return this.material.func_76224_d();
    }
    
    @Override
    public boolean isOpaque() {
        return this.material.func_76218_k();
    }
    
    @Override
    public boolean isReplaceable() {
        return this.material.func_76222_j();
    }
    
    @Override
    public boolean isSolid() {
        return this.material.func_76220_a();
    }
    
    @Override
    public boolean isToolNotRequired() {
        return this.material.func_76229_l();
    }
    
    @Override
    public IMaterial setReplaceable() {
        return new MCMaterial(this.material.func_76231_i());
    }
    
    @Override
    public boolean matches(final IMaterial other) {
        return this.getInternal().equals(other.getInternal());
    }
    
    @Override
    public Object getInternal() {
        return this.material;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCMaterial that = (MCMaterial)o;
        return Objects.equals(this.material, that.material);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.material);
    }
}
