// 
// Decompiled by Procyon v0.6.0
// 

package nikedemos.markovnames.generators;

import nikedemos.markovnames.MarkovDictionary;
import java.util.Random;

public class MarkovAztec extends MarkovGenerator
{
    public MarkovAztec(final int seqlen, final Random rng) {
        this.rng = rng;
        this.markov = new MarkovDictionary("aztec_given.txt", seqlen, rng);
    }
    
    public MarkovAztec(final int seqlen) {
        this(seqlen, new Random());
    }
    
    public MarkovAztec() {
        this(3, new Random());
    }
    
    @Override
    public String fetch(final int gender) {
        return this.markov.generateWord();
    }
}
