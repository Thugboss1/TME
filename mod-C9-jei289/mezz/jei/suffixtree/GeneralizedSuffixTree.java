// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.suffixtree;

import java.util.Objects;
import javax.annotation.Nullable;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;

public class GeneralizedSuffixTree implements ISearchTree
{
    private int highestIndex;
    private final Node root;
    private Node activeLeaf;
    
    public GeneralizedSuffixTree() {
        this.highestIndex = -1;
        this.root = new Node();
        this.activeLeaf = this.root;
    }
    
    @Override
    public IntSet search(final String word) {
        final Node tmpNode = this.searchNode(word);
        if (tmpNode == null) {
            return (IntSet)new IntOpenHashSet();
        }
        final IntSet ret = (IntSet)new IntOpenHashSet(1000);
        tmpNode.getData(ret);
        return ret;
    }
    
    @Nullable
    private Node searchNode(final String word) {
        Node currentNode = this.root;
        int lenToMatch;
        for (int i = 0; i < word.length(); i += lenToMatch - 1, ++i) {
            final char ch = word.charAt(i);
            final Edge currentEdge = currentNode.getEdge(ch);
            if (null == currentEdge) {
                return null;
            }
            final String label = currentEdge.getLabel();
            lenToMatch = Math.min(word.length() - i, label.length());
            if (!word.regionMatches(i, label, 0, lenToMatch)) {
                return null;
            }
            if (label.length() >= word.length() - i) {
                return currentEdge.getDest();
            }
            currentNode = currentEdge.getDest();
        }
        return null;
    }
    
    public void put(final String key, final int index) throws IllegalStateException {
        if (index < this.highestIndex) {
            throw new IllegalStateException("The input index must not be less than any of the previously inserted ones. Got " + index + ", expected at least " + this.highestIndex);
        }
        this.highestIndex = index;
        this.activeLeaf = this.root;
        Node s = this.root;
        String text = "";
        for (int i = 0; i < key.length(); ++i) {
            final Pair<Node, String> active = this.update(s, text, key.charAt(i), key.substring(i), index);
            s = active.getFirst();
            text = active.getSecond();
        }
        if (null == this.activeLeaf.getSuffix() && this.activeLeaf != this.root && this.activeLeaf != s) {
            this.activeLeaf.setSuffix(s);
        }
    }
    
    private Pair<Boolean, Node> testAndSplit(final Node inputs, final String stringPart, final char t, final String remainder, final int value) {
        final Pair<Node, String> ret = this.canonize(inputs, stringPart);
        final Node s = ret.getFirst();
        final String str = ret.getSecond();
        if (!"".equals(str)) {
            final Edge g = s.getEdge(str.charAt(0));
            Objects.requireNonNull(g);
            final String label = g.getLabel();
            if (label.length() > str.length() && label.charAt(str.length()) == t) {
                return new Pair<Boolean, Node>(true, s);
            }
            final String newlabel = label.substring(str.length());
            assert label.startsWith(str);
            final Node r = new Node();
            final Edge newedge = new Edge(str, r);
            g.setLabel(newlabel);
            r.addEdge(newlabel.charAt(0), g);
            s.addEdge(str.charAt(0), newedge);
            return new Pair<Boolean, Node>(false, r);
        }
        else {
            final Edge e = s.getEdge(t);
            if (null == e) {
                return new Pair<Boolean, Node>(false, s);
            }
            if (remainder.equals(e.getLabel())) {
                e.getDest().addRef(value);
                return new Pair<Boolean, Node>(true, s);
            }
            if (remainder.startsWith(e.getLabel())) {
                return new Pair<Boolean, Node>(true, s);
            }
            if (e.getLabel().startsWith(remainder)) {
                final Node newNode = new Node();
                newNode.addRef(value);
                final Edge newEdge = new Edge(remainder, newNode);
                e.setLabel(e.getLabel().substring(remainder.length()));
                newNode.addEdge(e.getLabel().charAt(0), e);
                s.addEdge(t, newEdge);
                return new Pair<Boolean, Node>(false, s);
            }
            return new Pair<Boolean, Node>(true, s);
        }
    }
    
    private Pair<Node, String> canonize(final Node s, final String inputstr) {
        if ("".equals(inputstr)) {
            return new Pair<Node, String>(s, inputstr);
        }
        Node currentNode = s;
        String str = inputstr;
        for (Edge g = s.getEdge(str.charAt(0)); g != null && str.startsWith(g.getLabel()); g = currentNode.getEdge(str.charAt(0))) {
            str = str.substring(g.getLabel().length());
            currentNode = g.getDest();
            if (str.length() > 0) {}
        }
        return new Pair<Node, String>(currentNode, str);
    }
    
    private Pair<Node, String> update(final Node inputNode, final String stringPart, final char newChar, final String rest, final int value) {
        Node s = inputNode;
        String tempstr = stringPart + newChar;
        Node oldroot = this.root;
        Pair<Boolean, Node> ret = this.testAndSplit(s, stringPart, newChar, rest, value);
        Node r = ret.getSecond();
        for (boolean endpoint = ret.getFirst(); !endpoint; endpoint = ret.getFirst()) {
            final Edge tempEdge = r.getEdge(newChar);
            Node leaf;
            if (null != tempEdge) {
                leaf = tempEdge.getDest();
            }
            else {
                leaf = new Node();
                leaf.addRef(value);
                final Edge newedge = new Edge(rest, leaf);
                r.addEdge(newChar, newedge);
            }
            if (this.activeLeaf != this.root) {
                this.activeLeaf.setSuffix(leaf);
            }
            this.activeLeaf = leaf;
            if (oldroot != this.root) {
                oldroot.setSuffix(r);
            }
            oldroot = r;
            if (null == s.getSuffix()) {
                assert this.root == s;
                tempstr = tempstr.substring(1);
            }
            else {
                final Pair<Node, String> canret = this.canonize(s.getSuffix(), safeCutLastChar(tempstr));
                s = canret.getFirst();
                tempstr = canret.getSecond() + tempstr.charAt(tempstr.length() - 1);
            }
            ret = this.testAndSplit(s, safeCutLastChar(tempstr), newChar, rest, value);
            r = ret.getSecond();
        }
        if (oldroot != this.root) {
            oldroot.setSuffix(r);
        }
        return this.canonize(s, tempstr);
    }
    
    private static String safeCutLastChar(final String seq) {
        if (seq.length() == 0) {
            return "";
        }
        return seq.substring(0, seq.length() - 1);
    }
    
    public int getHighestIndex() {
        return this.highestIndex;
    }
    
    private static class Pair<A, B>
    {
        private final A first;
        private final B second;
        
        public Pair(final A first, final B second) {
            this.first = first;
            this.second = second;
        }
        
        public A getFirst() {
            return this.first;
        }
        
        public B getSecond() {
            return this.second;
        }
        
        @Override
        public String toString() {
            return "Pair (" + this.first + ", " + this.second + ")";
        }
    }
}
