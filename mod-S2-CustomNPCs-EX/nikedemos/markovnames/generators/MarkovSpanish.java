// 
// Decompiled by Procyon v0.6.0
// 

package nikedemos.markovnames.generators;

import nikedemos.markovnames.MarkovDictionarySPA;
import java.util.Random;
import nikedemos.markovnames.MarkovDictionary;

public class MarkovSpanish extends MarkovGenerator
{
    public MarkovDictionary markov2;
    public MarkovDictionary markov3;
    
    public MarkovSpanish(final int seqlen, final Random rng) {
        this.rng = rng;
        this.markov = new MarkovDictionary("spanish_given_male.txt", seqlen, rng);
        this.markov2 = new MarkovDictionary("spanish_given_female.txt", seqlen, rng);
        this.markov3 = new MarkovDictionarySPA("spanish_surnames.txt", seqlen, rng);
    }
    
    public MarkovSpanish(final int seqlen) {
        this(seqlen, new Random());
    }
    
    public MarkovSpanish() {
        this(3, new Random());
    }
    
    @Override
    public String fetch(int gender) {
        String giv = "";
        final String sur = this.markov3.generateWord();
        if (gender == 0) {
            gender = (this.rng.nextBoolean() ? 1 : 2);
        }
        if (gender == 1) {
            giv = this.markov.generateWord();
        }
        else {
            giv = this.markov2.generateWord();
        }
        return giv + " " + sur;
    }
}
