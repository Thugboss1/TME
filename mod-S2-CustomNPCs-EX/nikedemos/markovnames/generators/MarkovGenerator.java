// 
// Decompiled by Procyon v0.6.0
// 

package nikedemos.markovnames.generators;

import java.util.Random;
import nikedemos.markovnames.MarkovDictionary;

public class MarkovGenerator
{
    public MarkovDictionary markov;
    public Random rng;
    public String name;
    public String symbol;
    
    public MarkovGenerator(final int seqlen, final Random rng) {
        this.rng = rng;
    }
    
    public MarkovGenerator(final int seqlen) {
        this(seqlen, new Random());
    }
    
    public MarkovGenerator() {
        this(3, new Random());
    }
    
    public String fetch(final int gender) {
        return this.stylize(this.markov.generateWord());
    }
    
    public String fetch() {
        return this.fetch(0);
    }
    
    public String stylize(final String str) {
        return str;
    }
    
    public String feminize(final String element, final boolean flag) {
        return element;
    }
}
