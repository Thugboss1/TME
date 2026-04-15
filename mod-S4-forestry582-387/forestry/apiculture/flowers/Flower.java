// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.flowers;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import net.minecraft.block.state.IBlockState;

public final class Flower
{
    private final IBlockState blockState;
    private Double weight;
    
    public Flower(final IBlockState blockState, final double weight) {
        this.blockState = blockState;
        this.weight = weight;
    }
    
    public boolean isPlantable() {
        return this.weight != 0.0;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof Flower)) {
            return false;
        }
        final Flower flower = (Flower)obj;
        return this.blockState == flower.getBlockState();
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { this.blockState });
    }
    
    public IBlockState getBlockState() {
        return this.blockState;
    }
    
    public double getWeight() {
        return this.weight;
    }
    
    public void setWeight(final double weight) {
        this.weight = weight;
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper((Object)this).add("blockState", (Object)this.blockState).add("weight", (Object)this.weight).toString();
    }
}
