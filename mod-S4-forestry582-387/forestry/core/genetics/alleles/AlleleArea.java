// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.alleles;

import net.minecraft.util.math.Vec3i;
import forestry.api.genetics.IAlleleArea;

public class AlleleArea extends AlleleCategorized implements IAlleleArea
{
    private final Vec3i area;
    
    public AlleleArea(final String modId, final String category, final String name, final Vec3i value, final boolean isDominant) {
        super(modId, category, name, isDominant);
        this.area = value;
    }
    
    @Override
    public Vec3i getValue() {
        return this.area;
    }
    
    public Vec3i getArea() {
        return this.area;
    }
}
