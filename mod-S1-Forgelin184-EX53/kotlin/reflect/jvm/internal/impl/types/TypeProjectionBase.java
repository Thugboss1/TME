// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

public abstract class TypeProjectionBase implements TypeProjection
{
    @Override
    public String toString() {
        if (this.isStarProjection()) {
            return "*";
        }
        if (this.getProjectionKind() == Variance.INVARIANT) {
            return this.getType().toString();
        }
        return this.getProjectionKind() + " " + this.getType();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TypeProjection)) {
            return false;
        }
        final TypeProjection that = (TypeProjection)o;
        return this.isStarProjection() == that.isStarProjection() && this.getProjectionKind() == that.getProjectionKind() && this.getType().equals(that.getType());
    }
    
    @Override
    public int hashCode() {
        int result = this.getProjectionKind().hashCode();
        result = 31 * result + (this.isStarProjection() ? 17 : this.getType().hashCode());
        return result;
    }
}
