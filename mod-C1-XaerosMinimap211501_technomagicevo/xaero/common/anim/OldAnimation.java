// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.anim;

public class OldAnimation
{
    public static long lastTick;
    public static final double animationThing = 16.666666666666668;
    
    public static void tick() {
        OldAnimation.lastTick = System.currentTimeMillis();
    }
    
    public static double animate(double a, final double factor) {
        final double times = (System.currentTimeMillis() - OldAnimation.lastTick) / 16.666666666666668;
        a *= Math.pow(factor, times);
        return a;
    }
    
    static {
        OldAnimation.lastTick = System.currentTimeMillis();
    }
}
