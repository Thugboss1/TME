// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression;

public class VecLong
{
    public static final VecLong ZERO;
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    
    public VecLong(final long a) {
        this(a, 0L, 0L, 0L);
    }
    
    public VecLong(final long a, final long b) {
        this(a, b, 0L, 0L);
    }
    
    public VecLong(final long a, final long b, final long c) {
        this(a, b, c, 0L);
    }
    
    public VecLong(final long a, final long b, final long c, final long d) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
    }
    
    public VecLong add(final long a_, final long b_, final long c_, final long d_) {
        return new VecLong(this.a + a_, this.b + b_, this.c + c_, this.d + d_);
    }
    
    public VecLong sub(final long a_, final long b_, final long c_, final long d_) {
        return new VecLong(this.a - a_, this.b - b_, this.c - c_, this.d - d_);
    }
    
    public VecLong scale(final long a_, final long b_, final long c_, final long d_) {
        return new VecLong(this.a * a_, this.b * b_, this.c * c_, this.d * d_);
    }
    
    public VecLong div(final long a_, final long b_, final long c_, final long d_) {
        return new VecLong(this.a / a_, this.b / b_, this.c / c_, this.d / d_);
    }
    
    public VecLong add(final VecLong w) {
        return new VecLong(this.a + w.a, this.b + w.b, this.c + w.c, this.d + w.d);
    }
    
    public VecLong sub(final VecLong neg) {
        return new VecLong(this.a - neg.a, this.b - neg.b, this.c - neg.c, this.d - neg.d);
    }
    
    public VecLong scale(final VecLong s) {
        return new VecLong(this.a * s.a, this.b * s.b, this.c * s.c, this.d * s.d);
    }
    
    public VecLong div(final VecLong s) {
        return new VecLong(this.a / s.a, this.b / s.b, this.c / s.c, this.d / s.d);
    }
    
    public long dotProduct2(final VecLong w) {
        return this.a * w.a + this.b * w.b;
    }
    
    public long dotProduct3(final VecLong w) {
        return this.a * w.a + this.b * w.b + this.c * w.c;
    }
    
    public long dotProduct4(final VecLong w) {
        return this.a * w.a + this.b * w.b + this.c * w.c + this.d * w.d;
    }
    
    public double length() {
        return Math.sqrt((double)(this.a * this.a + this.b * this.b + this.c * this.c + this.d * this.d));
    }
    
    public VecLong crossProduct(final VecLong w) {
        final long x = this.b * w.c - this.c * w.b;
        final long y = this.c * w.b - this.a * w.c;
        final long z = this.a * w.b - this.b * w.a;
        return new VecLong(x, y, z, 1L);
    }
    
    public double distance(final VecLong to) {
        final long da = this.a - to.a;
        final long db = this.b - to.b;
        final long dc = this.c - to.c;
        final long dd = this.d - to.d;
        return Math.sqrt((double)(da * da + db * db + dc * dc + dd * dd));
    }
    
    public VecDouble castToDouble() {
        return new VecDouble((double)this.a, (double)this.b, (double)this.c, (double)this.d);
    }
    
    @Override
    public String toString() {
        return "{ " + this.a + ", " + this.b + ", " + this.c + ", " + this.d + " }";
    }
    
    static {
        ZERO = new VecLong(0L, 0L, 0L, 0L);
    }
}
