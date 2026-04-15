// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load;

import java.security.SecureRandom;
import java.util.Random;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;

public final class ClsRandom
{
    public static final FunctionContext CTX_RANDOM;
    private static final Random RAND;
    
    private static double random(final long seed, final long index) {
        synchronized (ClsRandom.RAND) {
            ClsRandom.RAND.setSeed(seed ^ (index & -1L) << 16);
            return ClsRandom.RAND.nextDouble();
        }
    }
    
    private static long randomInt(final long seed, final long index, final long max) {
        if (max <= 1L) {
            return 0L;
        }
        return Math.min(max - 1L, (int)(random(seed, index) * max));
    }
    
    static {
        CTX_RANDOM = new FunctionContext("Random numbers");
        RAND = new Random();
        final FunctionContext c = ClsRandom.CTX_RANDOM;
        final SecureRandom srand = new SecureRandom();
        c.put_l("generate_seed", () -> {
            synchronized (srand) {
                return srand.nextLong();
            }
        });
        c.put_l_d("random", seed -> random(seed, 0L));
        c.put_ll_d("random", (seed, index) -> random(seed, index));
        c.put_ll_l("random_int", (seed, max) -> randomInt(seed, 0L, max));
        c.put_lll_l("random_int", (seed, index, max) -> randomInt(seed, index, max));
    }
}
