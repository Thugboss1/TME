// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util;

import java.util.Random;

public class ResultChance
{
    public static ResultChance GUARANTEED;
    private final Random rand;
    
    public ResultChance(final long seed) {
        this.rand = new Random(seed);
    }
    
    public boolean canProduce(final float chance) {
        return chance <= this.rand.nextFloat();
    }
    
    static {
        ResultChance.GUARANTEED = new ResultChance(0L) {
            @Override
            public boolean canProduce(final float chance) {
                return true;
            }
        };
    }
}
