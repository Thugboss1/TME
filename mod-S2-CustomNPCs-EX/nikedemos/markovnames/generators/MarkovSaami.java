// 
// Decompiled by Procyon v0.6.0
// 

package nikedemos.markovnames.generators;

import java.util.Random;
import nikedemos.markovnames.MarkovDictionary;

public class MarkovSaami extends MarkovGenerator
{
    public MarkovDictionary markov2;
    
    public MarkovSaami(final int seqlen, final Random rng) {
        this.rng = rng;
        this.markov = new MarkovDictionary("saami_bothgenders.txt", seqlen, rng);
    }
    
    public MarkovSaami(final int seqlen) {
        this(seqlen, new Random());
    }
    
    public MarkovSaami() {
        this(3, new Random());
    }
    
    @Override
    public String fetch(final int gender) {
        return this.markov.generateWord();
    }
}
