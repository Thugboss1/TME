// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.Arrays;
import de.keksuccino.konkrete.json.jsonpath.internal.filter.FilterCompiler;
import java.util.Collection;

public abstract class Filter implements Predicate
{
    public static Filter filter(final Predicate predicate) {
        return new SingleFilter(predicate);
    }
    
    public static Filter filter(final Collection<Predicate> predicates) {
        return new AndFilter((Collection)predicates);
    }
    
    @Override
    public abstract boolean apply(final PredicateContext p0);
    
    public Filter or(final Predicate other) {
        return new OrFilter((Predicate)this, other);
    }
    
    public Filter and(final Predicate other) {
        return new AndFilter((Predicate)this, other);
    }
    
    public static Filter parse(final String filter) {
        return FilterCompiler.compile(filter);
    }
    
    private static final class SingleFilter extends Filter
    {
        private final Predicate predicate;
        
        private SingleFilter(final Predicate predicate) {
            this.predicate = predicate;
        }
        
        @Override
        public boolean apply(final PredicateContext ctx) {
            return this.predicate.apply(ctx);
        }
        
        @Override
        public String toString() {
            final String predicateString = this.predicate.toString();
            if (predicateString.startsWith("(")) {
                return "[?" + predicateString + "]";
            }
            return "[?(" + predicateString + ")]";
        }
    }
    
    private static final class AndFilter extends Filter
    {
        private final Collection<Predicate> predicates;
        
        private AndFilter(final Collection<Predicate> predicates) {
            this.predicates = predicates;
        }
        
        private AndFilter(final Predicate left, final Predicate right) {
            this(Arrays.asList(left, right));
        }
        
        @Override
        public Filter and(final Predicate other) {
            final Collection<Predicate> newPredicates = new ArrayList<Predicate>(this.predicates);
            newPredicates.add(other);
            return new AndFilter(newPredicates);
        }
        
        @Override
        public boolean apply(final PredicateContext ctx) {
            for (final Predicate predicate : this.predicates) {
                if (!predicate.apply(ctx)) {
                    return false;
                }
            }
            return true;
        }
        
        @Override
        public String toString() {
            final Iterator<Predicate> i = this.predicates.iterator();
            final StringBuilder sb = new StringBuilder();
            sb.append("[?(");
            while (i.hasNext()) {
                String p = i.next().toString();
                if (p.startsWith("[?(")) {
                    p = p.substring(3, p.length() - 2);
                }
                sb.append(p);
                if (i.hasNext()) {
                    sb.append(" && ");
                }
            }
            sb.append(")]");
            return sb.toString();
        }
    }
    
    private static final class OrFilter extends Filter
    {
        private final Predicate left;
        private final Predicate right;
        
        private OrFilter(final Predicate left, final Predicate right) {
            this.left = left;
            this.right = right;
        }
        
        @Override
        public Filter and(final Predicate other) {
            return new OrFilter(this.left, new AndFilter(this.right, other));
        }
        
        @Override
        public boolean apply(final PredicateContext ctx) {
            final boolean a = this.left.apply(ctx);
            return a || this.right.apply(ctx);
        }
        
        @Override
        public String toString() {
            final StringBuilder sb = new StringBuilder();
            sb.append("[?(");
            String l = this.left.toString();
            String r = this.right.toString();
            if (l.startsWith("[?(")) {
                l = l.substring(3, l.length() - 2);
            }
            if (r.startsWith("[?(")) {
                r = r.substring(3, r.length() - 2);
            }
            sb.append(l).append(" || ").append(r);
            sb.append(")]");
            return sb.toString();
        }
    }
}
