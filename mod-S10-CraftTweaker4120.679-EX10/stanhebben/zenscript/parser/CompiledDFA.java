// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser;

import java.util.Arrays;

public class CompiledDFA
{
    public static final int NOFINAL = Integer.MIN_VALUE;
    public HashMapII[] transitions;
    public int[] finals;
    
    public CompiledDFA(final HashMapII[] transitions, final int[] finals) {
        this.transitions = transitions;
        this.finals = finals;
    }
    
    public CompiledDFA(final int[] definition) {
        int ix = 0;
        final int numStates = definition[ix++];
        this.transitions = new HashMapII[numStates];
        this.finals = new int[numStates];
        for (int i = 0; i < numStates; ++i) {
            this.transitions[i] = new HashMapII();
            this.finals[i] = definition[ix++];
            for (int numRanges = definition[ix++], j = 0; j < numRanges; ++j) {
                final int from = definition[ix++];
                final int to = definition[ix++];
                final int state = definition[ix++];
                for (int k = from; k <= to; ++k) {
                    this.transitions[i].put(k, state);
                }
            }
            for (int numSingles = definition[ix++], l = 0; l < numSingles; ++l) {
                final int label = definition[ix++];
                final int state = definition[ix++];
                this.transitions[i].put(label, state);
            }
        }
    }
    
    public int[] toArray() {
        final ArrayListI result = new ArrayListI();
        result.add(this.finals.length);
        for (int i = 0; i < this.finals.length; ++i) {
            result.add(this.finals[i]);
            final ArrayListI singles = new ArrayListI();
            final ArrayListI rangeFrom = new ArrayListI();
            final ArrayListI rangeTo = new ArrayListI();
            final int[] keys = this.transitions[i].keysArray();
            Arrays.sort(keys);
            for (int j = 0; j < keys.length; ++j) {
                final int from = j;
                for (int state = this.transitions[i].get(j); j + 1 < keys.length && keys[j + 1] == keys[j] + 1 && this.transitions[i].get(j + 1) == state; ++j) {}
                if (j == from) {
                    singles.add(keys[j]);
                }
                else {
                    rangeFrom.add(keys[from]);
                    rangeTo.add(keys[j]);
                }
            }
            result.add(rangeFrom.size());
            for (int j = 0; j < rangeFrom.size(); ++j) {
                result.add(rangeFrom.get(j));
                result.add(rangeTo.get(j));
                result.add(this.transitions[i].get(rangeFrom.get(j)));
            }
            result.add(singles.size());
            for (int j = 0; j < singles.size(); ++j) {
                result.add(singles.get(j));
                result.add(this.transitions[i].get(singles.get(j)));
            }
        }
        return result.toArray();
    }
    
    @Override
    public String toString() {
        final StringBuilder result = new StringBuilder();
        for (int i = 0; i < this.transitions.length; ++i) {
            final HashMapII map = this.transitions[i];
            final IteratorI it = map.keys();
            while (it.hasNext()) {
                final int v = it.next();
                result.append("edge(");
                result.append(i);
                result.append(", ");
                result.append(v);
                result.append("): ");
                result.append(map.get(v));
                result.append("\r\n");
            }
        }
        for (int i = 0; i < this.finals.length; ++i) {
            if (this.finals[i] != Integer.MIN_VALUE) {
                result.append("final(");
                result.append(i);
                result.append("): ");
                result.append(this.finals[i]);
                result.append("\r\n");
            }
        }
        return result.toString();
    }
}
