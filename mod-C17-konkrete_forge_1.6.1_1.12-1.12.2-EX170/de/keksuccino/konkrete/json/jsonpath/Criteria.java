// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath;

import de.keksuccino.konkrete.json.jsonpath.internal.filter.ValueNodes;
import java.util.Arrays;
import java.util.regex.Pattern;
import de.keksuccino.konkrete.json.jsonpath.internal.Path;
import java.util.ArrayList;
import java.util.Collection;
import de.keksuccino.konkrete.json.jsonpath.internal.Utils;
import java.util.Iterator;
import de.keksuccino.konkrete.json.jsonpath.internal.filter.RelationalExpressionNode;
import java.util.LinkedList;
import de.keksuccino.konkrete.json.jsonpath.internal.filter.RelationalOperator;
import de.keksuccino.konkrete.json.jsonpath.internal.filter.ValueNode;
import java.util.List;

public class Criteria implements Predicate
{
    private final List<Criteria> criteriaChain;
    private ValueNode left;
    private RelationalOperator criteriaType;
    private ValueNode right;
    
    private Criteria(final List<Criteria> criteriaChain, final ValueNode left) {
        this.left = left;
        (this.criteriaChain = criteriaChain).add(this);
    }
    
    private Criteria(final ValueNode left) {
        this(new LinkedList<Criteria>(), left);
    }
    
    @Override
    public boolean apply(final PredicateContext ctx) {
        for (final RelationalExpressionNode expressionNode : this.toRelationalExpressionNodes()) {
            if (!expressionNode.apply(ctx)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public String toString() {
        return Utils.join(" && ", this.toRelationalExpressionNodes());
    }
    
    private Collection<RelationalExpressionNode> toRelationalExpressionNodes() {
        final List<RelationalExpressionNode> nodes = new ArrayList<RelationalExpressionNode>(this.criteriaChain.size());
        for (final Criteria criteria : this.criteriaChain) {
            nodes.add(new RelationalExpressionNode(criteria.left, criteria.criteriaType, criteria.right));
        }
        return nodes;
    }
    
    @Deprecated
    public static Criteria where(final Path key) {
        return new Criteria(ValueNode.createPathNode(key));
    }
    
    public static Criteria where(final String key) {
        return new Criteria(ValueNode.toValueNode(prefixPath(key)));
    }
    
    public Criteria and(final String key) {
        this.checkComplete();
        return new Criteria(this.criteriaChain, ValueNode.toValueNode(prefixPath(key)));
    }
    
    public Criteria is(final Object o) {
        this.criteriaType = RelationalOperator.EQ;
        this.right = ValueNode.toValueNode(o);
        return this;
    }
    
    public Criteria eq(final Object o) {
        return this.is(o);
    }
    
    public Criteria ne(final Object o) {
        this.criteriaType = RelationalOperator.NE;
        this.right = ValueNode.toValueNode(o);
        return this;
    }
    
    public Criteria lt(final Object o) {
        this.criteriaType = RelationalOperator.LT;
        this.right = ValueNode.toValueNode(o);
        return this;
    }
    
    public Criteria lte(final Object o) {
        this.criteriaType = RelationalOperator.LTE;
        this.right = ValueNode.toValueNode(o);
        return this;
    }
    
    public Criteria gt(final Object o) {
        this.criteriaType = RelationalOperator.GT;
        this.right = ValueNode.toValueNode(o);
        return this;
    }
    
    public Criteria gte(final Object o) {
        this.criteriaType = RelationalOperator.GTE;
        this.right = ValueNode.toValueNode(o);
        return this;
    }
    
    public Criteria regex(final Pattern pattern) {
        Utils.notNull(pattern, "pattern can not be null");
        this.criteriaType = RelationalOperator.REGEX;
        this.right = ValueNode.toValueNode(pattern);
        return this;
    }
    
    public Criteria in(final Object... o) {
        return this.in(Arrays.asList(o));
    }
    
    public Criteria in(final Collection<?> c) {
        Utils.notNull(c, "collection can not be null");
        this.criteriaType = RelationalOperator.IN;
        this.right = new ValueNodes.ValueListNode(c);
        return this;
    }
    
    public Criteria contains(final Object o) {
        this.criteriaType = RelationalOperator.CONTAINS;
        this.right = ValueNode.toValueNode(o);
        return this;
    }
    
    public Criteria nin(final Object... o) {
        return this.nin(Arrays.asList(o));
    }
    
    public Criteria nin(final Collection<?> c) {
        Utils.notNull(c, "collection can not be null");
        this.criteriaType = RelationalOperator.NIN;
        this.right = new ValueNodes.ValueListNode(c);
        return this;
    }
    
    public Criteria subsetof(final Object... o) {
        return this.subsetof(Arrays.asList(o));
    }
    
    public Criteria subsetof(final Collection<?> c) {
        Utils.notNull(c, "collection can not be null");
        this.criteriaType = RelationalOperator.SUBSETOF;
        this.right = new ValueNodes.ValueListNode(c);
        return this;
    }
    
    public Criteria anyof(final Object... o) {
        return this.subsetof(Arrays.asList(o));
    }
    
    public Criteria anyof(final Collection<?> c) {
        Utils.notNull(c, "collection can not be null");
        this.criteriaType = RelationalOperator.ANYOF;
        this.right = new ValueNodes.ValueListNode(c);
        return this;
    }
    
    public Criteria noneof(final Object... o) {
        return this.noneof(Arrays.asList(o));
    }
    
    public Criteria noneof(final Collection<?> c) {
        Utils.notNull(c, "collection can not be null");
        this.criteriaType = RelationalOperator.NONEOF;
        this.right = new ValueNodes.ValueListNode(c);
        return this;
    }
    
    public Criteria all(final Object... o) {
        return this.all(Arrays.asList(o));
    }
    
    public Criteria all(final Collection<?> c) {
        Utils.notNull(c, "collection can not be null");
        this.criteriaType = RelationalOperator.ALL;
        this.right = new ValueNodes.ValueListNode(c);
        return this;
    }
    
    public Criteria size(final int size) {
        this.criteriaType = RelationalOperator.SIZE;
        this.right = ValueNode.toValueNode(size);
        return this;
    }
    
    public Criteria type(final Class<?> clazz) {
        this.criteriaType = RelationalOperator.TYPE;
        this.right = ValueNode.createClassNode(clazz);
        return this;
    }
    
    public Criteria exists(final boolean shouldExist) {
        this.criteriaType = RelationalOperator.EXISTS;
        this.right = ValueNode.toValueNode(shouldExist);
        this.left = this.left.asPathNode().asExistsCheck(shouldExist);
        return this;
    }
    
    @Deprecated
    public Criteria notEmpty() {
        return this.empty(false);
    }
    
    public Criteria empty(final boolean empty) {
        this.criteriaType = RelationalOperator.EMPTY;
        this.right = (empty ? ValueNodes.TRUE : ValueNodes.FALSE);
        return this;
    }
    
    public Criteria matches(final Predicate p) {
        this.criteriaType = RelationalOperator.MATCHES;
        this.right = new ValueNodes.PredicateNode(p);
        return this;
    }
    
    @Deprecated
    public static Criteria parse(final String criteria) {
        if (criteria == null) {
            throw new InvalidPathException("Criteria can not be null");
        }
        final String[] split = criteria.trim().split(" ");
        if (split.length == 3) {
            return create(split[0], split[1], split[2]);
        }
        if (split.length == 1) {
            return create(split[0], "EXISTS", "true");
        }
        throw new InvalidPathException("Could not parse criteria");
    }
    
    @Deprecated
    public static Criteria create(final String left, final String operator, final String right) {
        final Criteria criteria = new Criteria(ValueNode.toValueNode(left));
        criteria.criteriaType = RelationalOperator.fromString(operator);
        criteria.right = ValueNode.toValueNode(right);
        return criteria;
    }
    
    private static String prefixPath(String key) {
        if (!key.startsWith("$") && !key.startsWith("@")) {
            key = "@." + key;
        }
        return key;
    }
    
    private void checkComplete() {
        final boolean complete = this.left != null && this.criteriaType != null && this.right != null;
        if (!complete) {
            throw new JsonPathException("Criteria build exception. Complete on criteria before defining next.");
        }
    }
}
