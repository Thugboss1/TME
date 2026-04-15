// 
// Decompiled by Procyon v0.6.0
// 

package nikedemos.markovnames;

import java.util.Random;

public class MarkovDictionarySPA extends MarkovDictionary
{
    public MarkovDictionarySPA(final String dictionary, final int seqlen, final Random rng) {
        super(dictionary, seqlen, rng);
    }
    
    @Override
    public String getPost(final String str) {
        return this.getCapitalizedSPA(str);
    }
    
    public String getCapitalizedSPA(final String str) {
        final String[] parts = str.split("#");
        final StringBuilder build = new StringBuilder("");
        for (int p = 0; p < parts.length; ++p) {
            if (!parts[p].equals("de") && !parts[p].equals("del") && !parts[p].equals("la") && !parts[p].equals("los")) {
                parts[p] = this.getCapitalized(parts[p]);
            }
            if (p > 0) {
                build.append(" ");
            }
            build.append(parts[p]);
        }
        return build.toString();
    }
}
