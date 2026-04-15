// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.HashSet;
import java.util.HashMap;

public class NFA
{
    public static final int NOFINAL = Integer.MIN_VALUE;
    public static final int EPSILON = -2147483647;
    public static final int UNICODE_ESCAPE = 256;
    private final NFAState initial;
    private HashMap<NodeSet, DFA.DFAState> converted;
    
    public NFA(final NFAState initial) {
        this.initial = initial;
    }
    
    public NFA(final String regexp) {
        final Partial main = this.processRegExp(new CharStream(regexp));
        (this.initial = new NFAState()).addTransition(main.tailLabel, main.tail);
        main.head.setFinal(1);
    }
    
    public NFA(final String[] regexp, final int[] finals) {
        this.initial = new NFAState();
        final Partial[] partials = new Partial[regexp.length];
        for (int i = 0; i < regexp.length; ++i) {
            partials[i] = this.processRegExp(new CharStream(regexp[i]));
            partials[i].head.setFinal(finals[i]);
            this.initial.addTransition(partials[i].tailLabel, partials[i].tail);
        }
    }
    
    public DFA toDFA() {
        this.converted = new HashMap<NodeSet, DFA.DFAState>();
        final HashSet<NFAState> closure = new HashSet<NFAState>();
        this.initial.closure(closure);
        final DFA.DFAState init = this.convert(new NodeSet(closure));
        return new DFA(init);
    }
    
    private DFA.DFAState convert(final NodeSet nodes) {
        if (!this.converted.containsKey(nodes)) {
            final DFA.DFAState node = new DFA.DFAState();
            this.converted.put(nodes, node);
            final HashSet<Integer> edgeSet = new HashSet<Integer>();
            for (final NFAState n : nodes.nodes) {
                n.alphabet(edgeSet);
            }
            for (final int i : edgeSet) {
                final HashSet<NFAState> edge = new HashSet<NFAState>();
                for (final NFAState n2 : nodes.nodes) {
                    n2.edge(i, edge);
                }
                final NodeSet set = new NodeSet(edge);
                node.addTransition(i, this.convert(set));
            }
            int finalCode = Integer.MIN_VALUE;
            for (final NFAState n3 : nodes.nodes) {
                if (n3.finalCode != Integer.MIN_VALUE) {
                    if (finalCode != Integer.MIN_VALUE) {
                        finalCode = Math.min(n3.finalCode, finalCode);
                    }
                    else {
                        finalCode = n3.finalCode;
                    }
                }
            }
            node.setFinal(finalCode);
            return node;
        }
        return this.converted.get(nodes);
    }
    
    private Partial processRegExp(final CharStream stream) {
        final Partial partial = this.processRegExp0(stream);
        if (stream.optional('|')) {
            final ArrayList<Partial> partials = new ArrayList<Partial>();
            partials.add(partial);
            partials.add(this.processRegExp0(stream));
            while (stream.optional('|')) {
                partials.add(this.processRegExp0(stream));
            }
            final NFAState head = new NFAState();
            final NFAState tail = new NFAState();
            for (final Partial p : partials) {
                tail.addTransition(p.tailLabel, p.tail);
                p.head.addTransition(-2147483647, head);
            }
            return new Partial(-2147483647, tail, head);
        }
        return partial;
    }
    
    private Partial processRegExp0(final CharStream stream) {
        Partial partial = this.processRegExp1(stream);
        while (!stream.peek(')') && !stream.peek('|') && stream.hasMore()) {
            final Partial partial2 = this.processRegExp1(stream);
            partial.head.addTransition(partial2.tailLabel, partial2.tail);
            partial = new Partial(partial.tailLabel, partial.tail, partial2.head);
        }
        return partial;
    }
    
    private Partial processRegExp1(final CharStream stream) {
        final Partial partial = this.processPartial(stream);
        if (stream.optional('*')) {
            final NFAState node = new NFAState();
            partial.head.addTransition(-2147483647, node);
            node.addTransition(partial.tailLabel, partial.tail);
            return new Partial(-2147483647, node, node);
        }
        if (stream.optional('+')) {
            final NFAState node = new NFAState();
            partial.head.addTransition(-2147483647, node);
            node.addTransition(partial.tailLabel, partial.tail);
            return new Partial(partial.tailLabel, partial.tail, node);
        }
        if (stream.optional('?')) {
            final NFAState node = new NFAState();
            node.addTransition(-2147483647, partial.head);
            node.addTransition(partial.tailLabel, partial.tail);
            return new Partial(-2147483647, node, partial.head);
        }
        if (!stream.optional('{')) {
            return partial;
        }
        final int amount = this.processInt(stream);
        if (amount < 0) {
            throw new IllegalArgumentException("Repitition count expected");
        }
        if (!stream.optional(',')) {
            stream.required('}');
            final Partial[] duplicates = new Partial[amount];
            for (int i = 0; i < duplicates.length - 1; ++i) {
                duplicates[i] = partial.duplicate();
            }
            duplicates[amount - 1] = partial;
            for (int i = 0; i < duplicates.length - 1; ++i) {
                duplicates[i].head.addTransition(duplicates[i + 1].tailLabel, duplicates[i + 1].tail);
            }
            return new Partial(duplicates[0].tailLabel, duplicates[0].tail, duplicates[amount - 1].head);
        }
        final int amount2 = this.processInt(stream);
        stream.required('}');
        if (amount2 < 0) {
            final Partial[] duplicates2 = new Partial[amount];
            for (int j = 0; j < duplicates2.length - 1; ++j) {
                duplicates2[j] = partial.duplicate();
            }
            duplicates2[amount - 1] = partial;
            for (int j = 0; j < duplicates2.length - 1; ++j) {
                duplicates2[j].head.addTransition(duplicates2[j + 1].tailLabel, duplicates2[j + 1].tail);
            }
            duplicates2[amount - 1].head.addTransition(duplicates2[amount - 1].tailLabel, duplicates2[amount - 1].tail);
            return new Partial(duplicates2[0].tailLabel, duplicates2[0].tail, duplicates2[amount - 1].head);
        }
        final Partial[] duplicates2 = new Partial[amount2];
        for (int j = 0; j < duplicates2.length - 1; ++j) {
            duplicates2[j] = partial.duplicate();
        }
        duplicates2[amount2 - 1] = partial;
        for (int j = 0; j < duplicates2.length - 1; ++j) {
            duplicates2[j].head.addTransition(duplicates2[j + 1].tailLabel, duplicates2[j + 1].tail);
        }
        for (int j = amount; j < amount2; ++j) {
            if (j == 0) {
                final NFAState additional = new NFAState();
                additional.addTransition(duplicates2[0].tailLabel, duplicates2[0].tail);
                additional.addTransition(-2147483647, duplicates2[amount2 - 1].head);
                duplicates2[0].tailLabel = -2147483647;
                duplicates2[0].tail = additional;
            }
            else {
                duplicates2[j - 1].head.addTransition(-2147483647, duplicates2[amount2 - 1].head);
            }
        }
        return new Partial(duplicates2[0].tailLabel, duplicates2[0].tail, duplicates2[amount2 - 1].head);
    }
    
    private Partial processPartial(final CharStream stream) {
        if (stream.optional('(')) {
            final Partial result = this.processRegExp(stream);
            stream.required(')');
            return result;
        }
        if (stream.optional('[')) {
            final NFAState head = new NFAState();
            final NFAState tail = new NFAState();
            final IteratorI iter = this.processCharList(stream).iterator();
            while (iter.hasNext()) {
                tail.addTransition(iter.next(), head);
            }
            stream.required(']');
            return new Partial(-2147483647, tail, head);
        }
        if (stream.optional('.')) {
            final NFAState head = new NFAState();
            final NFAState tail = new NFAState();
            for (int i = 0; i <= 256; ++i) {
                tail.addTransition(i, head);
            }
            return new Partial(-2147483647, tail, head);
        }
        final NFAState node = new NFAState();
        return new Partial(this.processChar(stream), node, node);
    }
    
    private HashSetI processCharList(final CharStream stream) {
        final boolean invert = stream.optional('^');
        final HashSetI base = new HashSetI();
        do {
            this.processCharPartial(base, stream);
        } while (!stream.peek(']'));
        if (invert) {
            final HashSetI result = new HashSetI();
            for (int i = 0; i <= 256; ++i) {
                if (!base.contains(i)) {
                    result.add(i);
                }
            }
            return result;
        }
        return base;
    }
    
    private void processCharPartial(final HashSetI out, final CharStream stream) {
        if (stream.optional('.')) {
            for (int i = 0; i <= 256; ++i) {
                out.add(i);
            }
        }
        else {
            final int from = this.processChar(stream);
            if (stream.optional('-')) {
                for (int to = this.processChar(stream), j = from; j <= to; ++j) {
                    out.add(j);
                }
            }
            else {
                out.add(from);
            }
        }
    }
    
    private int processChar(final CharStream stream) {
        if (stream.optional('\\')) {
            if (stream.optional('u')) {
                return 256;
            }
            if (stream.optional('e')) {
                return -1;
            }
            if (stream.optional('r')) {
                return 13;
            }
            if (stream.optional('n')) {
                return 10;
            }
            if (stream.optional('t')) {
                return 9;
            }
            if (stream.optional('[')) {
                return 91;
            }
            if (stream.optional(']')) {
                return 93;
            }
            if (stream.optional('(')) {
                return 40;
            }
            if (stream.optional(')')) {
                return 41;
            }
            if (stream.optional('.')) {
                return 46;
            }
            if (stream.optional('+')) {
                return 43;
            }
            if (stream.optional('-')) {
                return 45;
            }
            if (stream.optional('\\')) {
                return 92;
            }
            if (stream.optional('{')) {
                return 123;
            }
            if (stream.optional('}')) {
                return 125;
            }
            if (stream.optional('?')) {
                return 63;
            }
            if (stream.optional('*')) {
                return 42;
            }
            if (stream.optional('~')) {
                return 126;
            }
            if (stream.optional('|')) {
                return 124;
            }
            if (stream.optional('^')) {
                return 94;
            }
            throw new IllegalArgumentException("Invalid character: " + stream.next());
        }
        else {
            if (stream.peek('[') || stream.peek(']') || stream.peek('(') || stream.peek(')') || stream.peek('{') || stream.peek('}') || stream.peek('.') || stream.peek('-') || stream.peek('+') || stream.peek('?') || stream.peek('*')) {
                throw new IllegalArgumentException("Invalid character: " + stream.next());
            }
            return stream.next();
        }
    }
    
    private int processInt(final CharStream stream) {
        int data = stream.optional('0', '9') - '0';
        if (data < 0) {
            return -1;
        }
        for (char ch = stream.optional('0', '9'); ch != '\0'; ch = stream.optional('0', '9')) {
            data = data * 10 + (ch - '0');
        }
        return data;
    }
    
    public static class NFAState
    {
        private static int counter;
        private ArrayList<Transition> transitions;
        private ArrayList<NFAState> closure;
        private int index;
        private int finalCode;
        
        public NFAState() {
            this.finalCode = Integer.MIN_VALUE;
            this.transitions = new ArrayList<Transition>();
            this.index = NFAState.counter++;
        }
        
        public void addTransition(final int label, final NFAState next) {
            this.transitions.add(new Transition(label, next));
        }
        
        public void setFinal(final int finalCode) {
            if (this.finalCode == finalCode) {
                return;
            }
            this.finalCode = finalCode;
            this.transitions.stream().filter(t -> t.label == -2147483647).forEach(t -> t.next.setFinal(finalCode));
        }
        
        private void closure(final HashSet<NFAState> output) {
            output.addAll((Collection<?>)this.closure());
        }
        
        private ArrayList<NFAState> closure() {
            if (this.closure == null) {
                final HashSet<NFAState> tmp = new HashSet<NFAState>();
                tmp.add(this);
                for (final Transition transition : this.transitions) {
                    if (transition.label == -2147483647 && !tmp.contains(transition.next)) {
                        tmp.add(transition.next);
                        transition.next.closure(tmp);
                    }
                }
                (this.closure = new ArrayList<NFAState>()).addAll(tmp);
            }
            return this.closure;
        }
        
        private void edge(final int label, final HashSet<NFAState> output) {
            this.transitions.stream().filter(transition -> transition.label == label).filter(transition -> !output.contains(transition.next)).forEach(transition -> {
                output.add(transition.next);
                transition.next.closure(output);
            });
        }
        
        private void alphabet(final HashSet<Integer> output) {
            for (final NFAState node : this.closure()) {
                for (final Transition t : node.transitions) {
                    if (t.label != -2147483647) {
                        output.add(t.label);
                    }
                }
            }
        }
        
        static {
            NFAState.counter = 1;
        }
        
        private class Transition
        {
            private int label;
            private NFAState next;
            
            public Transition(final int input, final NFAState next) {
                this.label = input;
                this.next = next;
            }
        }
    }
    
    private static class Partial
    {
        private int tailLabel;
        private NFAState tail;
        private NFAState head;
        
        public Partial(final int tailLabel, final NFAState tail, final NFAState head) {
            this.tailLabel = tailLabel;
            this.tail = tail;
            this.head = head;
        }
        
        public Partial duplicate() {
            final HashMap<NFAState, NFAState> nodes = new HashMap<NFAState, NFAState>();
            final Queue<NFAState> todo = new LinkedList<NFAState>();
            todo.add(this.tail);
            nodes.put(this.tail, new NFAState());
            while (!todo.isEmpty()) {
                final NFAState node = todo.poll();
                for (final NFAState.Transition t : node.transitions) {
                    if (!nodes.containsKey(t.next)) {
                        nodes.put(t.next, new NFAState());
                        todo.add(t.next);
                    }
                    nodes.get(node).addTransition(t.label, nodes.get(t.next));
                }
            }
            return new Partial(this.tailLabel, nodes.get(this.tail), nodes.get(this.head));
        }
    }
    
    private class NodeSet
    {
        private NFAState[] nodes;
        
        public NodeSet(final HashSet<NFAState> nodes) {
            this.nodes = new NFAState[nodes.size()];
            int i = 0;
            for (final NFAState node : nodes) {
                this.nodes[i++] = node;
            }
            Arrays.sort(this.nodes, Comparator.comparingInt(o -> o.index));
        }
        
        @Override
        public int hashCode() {
            return Arrays.hashCode(this.nodes);
        }
        
        @Override
        public boolean equals(final Object other) {
            return other.getClass() == NodeSet.class && Arrays.equals(this.nodes, ((NodeSet)other).nodes);
        }
    }
}
