// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser;

import java.util.Iterator;
import java.util.Queue;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.ArrayList;

public class DFA
{
    public static final int NOFINAL = Integer.MIN_VALUE;
    private DFAState initial;
    
    public DFA(final DFAState initial) {
        this.initial = initial;
    }
    
    public CompiledDFA compile() {
        final ArrayList<DFAState> nodeList = new ArrayList<DFAState>();
        final HashMap<DFAState, Integer> nodes = new HashMap<DFAState, Integer>();
        nodes.put(this.initial, 0);
        nodeList.add(this.initial);
        int counter = 1;
        final Queue<DFAState> todo = new LinkedList<DFAState>();
        todo.add(this.initial);
        while (!todo.isEmpty()) {
            final DFAState current = todo.poll();
            final IteratorI it = current.transitions.keys();
            while (it.hasNext()) {
                final int k = it.next();
                final DFAState next = current.transitions.get(k);
                if (!nodes.containsKey(next)) {
                    todo.add(next);
                    nodes.put(next, counter++);
                    nodeList.add(next);
                }
            }
        }
        final HashMapII[] transitions = new HashMapII[counter];
        final int[] finals2 = new int[counter];
        for (final DFAState node : nodeList) {
            final int index = nodes.get(node);
            finals2[index] = node.finalCode;
            transitions[index] = new HashMapII();
            final IteratorI it2 = node.transitions.keys();
            while (it2.hasNext()) {
                final int i = it2.next();
                final DFAState next2 = node.transitions.get(i);
                transitions[index].put(i, nodes.get(next2));
            }
        }
        return new CompiledDFA(transitions, finals2);
    }
    
    public DFA optimize() {
        final CompiledDFA compiled = this.compile();
        final HashMapII[] transitions = compiled.transitions;
        final int size = transitions.length;
        final HashSetI alphabet = new HashSetI();
        for (final HashMapII transition : transitions) {
            final IteratorI it = transition.keys();
            while (it.hasNext()) {
                final int k = it.next();
                alphabet.add(k);
            }
        }
        final boolean[][] distinguishable = new boolean[size + 1][size + 1];
        for (int i = 0; i < size; ++i) {
            for (int j = 0; j < size; ++j) {
                distinguishable[i][j] = (compiled.finals[i] != compiled.finals[j]);
            }
        }
        for (int i = 0; i < size; ++i) {
            distinguishable[i][size] = true;
            distinguishable[size][i] = true;
        }
        boolean changed;
        do {
            changed = false;
            for (final int x : alphabet) {
                for (int l = 0; l < size; ++l) {
                    final int ti = transitions[l].get(x, size);
                    for (int m = 0; m < size; ++m) {
                        if (!distinguishable[l][m]) {
                            final int tj = transitions[m].get(x, size);
                            if (distinguishable[ti][tj]) {
                                distinguishable[l][m] = true;
                                changed = true;
                            }
                        }
                    }
                }
            }
        } while (changed);
        final HashMapI<DFAState> nodeMap = new HashMapI<DFAState>();
        int i2 = 0;
    Label_0332:
        while (i2 < size) {
            int j2 = 0;
            while (true) {
                while (j2 < size) {
                    if (!distinguishable[i2][j2] && nodeMap.containsKey(j2)) {
                        nodeMap.put(i2, nodeMap.get(j2));
                        if (compiled.finals[i2] != Integer.MIN_VALUE && nodeMap.get(j2).getFinal() != Integer.MIN_VALUE && nodeMap.get(j2).getFinal() != compiled.finals[i2]) {
                            throw new RuntimeException("Eh?");
                        }
                        ++i2;
                        continue Label_0332;
                    }
                    else {
                        ++j2;
                    }
                }
                final DFAState node = new DFAState();
                node.setFinal(compiled.finals[i2]);
                nodeMap.put(i2, node);
                continue;
            }
        }
        for (i2 = 0; i2 < compiled.transitions.length; ++i2) {
            final IteratorI iter = transitions[i2].keys();
            while (iter.hasNext()) {
                final int k = iter.next();
                nodeMap.get(i2).addTransition(k, nodeMap.get(transitions[i2].get(k)));
            }
        }
        return new DFA(nodeMap.get(0));
    }
    
    @Override
    public String toString() {
        final StringBuilder result = new StringBuilder();
        final CompiledDFA dfs = this.compile();
        for (int i = 0; i < dfs.transitions.length; ++i) {
            final HashMapII map = dfs.transitions[i];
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
        for (int i = 0; i < dfs.finals.length; ++i) {
            if (dfs.finals[i] != Integer.MIN_VALUE) {
                result.append("final(");
                result.append(i);
                result.append("): ");
                result.append(dfs.finals[i]);
                result.append("\r\n");
            }
        }
        return result.toString();
    }
    
    public static class DFAState
    {
        private HashMapI<DFAState> transitions;
        private int finalCode;
        
        public DFAState() {
            this.finalCode = Integer.MIN_VALUE;
            this.transitions = new HashMapI<DFAState>();
        }
        
        public void addTransition(final int label, final DFAState next) {
            this.transitions.put(label, next);
        }
        
        public int getFinal() {
            return this.finalCode;
        }
        
        public void setFinal(final int finalCode) {
            this.finalCode = finalCode;
        }
    }
}
