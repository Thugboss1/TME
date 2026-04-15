// 
// Decompiled by Procyon v0.6.0
// 

package nikedemos.markovnames.generators;

import nikedemos.markovnames.MarkovDictionary;
import java.util.Random;

public class MarkovCustomNPCsClassic extends MarkovGenerator
{
    public MarkovCustomNPCsClassic(final int seqlen, final Random rng) {
        this.rng = rng;
        this.markov = new MarkovDictionary("customnpcs_classic.txt", seqlen, rng);
    }
    
    public MarkovCustomNPCsClassic(final int seqlen) {
        this(seqlen, new Random());
    }
    
    public MarkovCustomNPCsClassic() {
        this(3, new Random());
    }
    
    @Override
    public String fetch(final int gender) {
        return this.markov.generateWord();
    }
}
