// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.filter;

import java.util.regex.Pattern;
import java.util.Iterator;
import de.keksuccino.konkrete.json.jsonpath.JsonPathException;
import de.keksuccino.konkrete.json.jsonpath.Predicate;
import java.util.HashMap;
import java.util.Map;

public class EvaluatorFactory
{
    private static final Map<RelationalOperator, Evaluator> evaluators;
    
    public static Evaluator createEvaluator(final RelationalOperator operator) {
        return EvaluatorFactory.evaluators.get(operator);
    }
    
    static {
        (evaluators = new HashMap<RelationalOperator, Evaluator>()).put(RelationalOperator.EXISTS, new ExistsEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.NE, new NotEqualsEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.TSNE, new TypeSafeNotEqualsEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.EQ, new EqualsEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.TSEQ, new TypeSafeEqualsEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.LT, new LessThanEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.LTE, new LessThanEqualsEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.GT, new GreaterThanEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.GTE, new GreaterThanEqualsEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.REGEX, new RegexpEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.SIZE, new SizeEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.EMPTY, new EmptyEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.IN, new InEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.NIN, new NotInEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.ALL, new AllEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.CONTAINS, new ContainsEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.MATCHES, new PredicateMatchEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.TYPE, new TypeEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.SUBSETOF, new SubsetOfEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.ANYOF, new AnyOfEvaluator());
        EvaluatorFactory.evaluators.put(RelationalOperator.NONEOF, new NoneOfEvaluator());
    }
    
    private static class ExistsEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            if (!left.isBooleanNode() && !right.isBooleanNode()) {
                throw new JsonPathException("Failed to evaluate exists expression");
            }
            return left.asBooleanNode().getBoolean() == right.asBooleanNode().getBoolean();
        }
    }
    
    private static class NotEqualsEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            return !EvaluatorFactory.evaluators.get(RelationalOperator.EQ).evaluate(left, right, ctx);
        }
    }
    
    private static class TypeSafeNotEqualsEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            return !EvaluatorFactory.evaluators.get(RelationalOperator.TSEQ).evaluate(left, right, ctx);
        }
    }
    
    private static class EqualsEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            if (left.isJsonNode() && right.isJsonNode()) {
                return left.asJsonNode().equals(right.asJsonNode(), ctx);
            }
            return left.equals(right);
        }
    }
    
    private static class TypeSafeEqualsEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            return left.getClass().equals(right.getClass()) && EvaluatorFactory.evaluators.get(RelationalOperator.EQ).evaluate(left, right, ctx);
        }
    }
    
    private static class TypeEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            return right.asClassNode().getClazz() == left.type(ctx);
        }
    }
    
    private static class LessThanEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            if (left.isNumberNode() && right.isNumberNode()) {
                return left.asNumberNode().getNumber().compareTo(right.asNumberNode().getNumber()) < 0;
            }
            if (left.isStringNode() && right.isStringNode()) {
                return left.asStringNode().getString().compareTo(right.asStringNode().getString()) < 0;
            }
            return left.isOffsetDateTimeNode() && right.isOffsetDateTimeNode() && left.asOffsetDateTimeNode().getDate().compareTo(right.asOffsetDateTimeNode().getDate()) < 0;
        }
    }
    
    private static class LessThanEqualsEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            if (left.isNumberNode() && right.isNumberNode()) {
                return left.asNumberNode().getNumber().compareTo(right.asNumberNode().getNumber()) <= 0;
            }
            if (left.isStringNode() && right.isStringNode()) {
                return left.asStringNode().getString().compareTo(right.asStringNode().getString()) <= 0;
            }
            return left.isOffsetDateTimeNode() && right.isOffsetDateTimeNode() && left.asOffsetDateTimeNode().getDate().compareTo(right.asOffsetDateTimeNode().getDate()) <= 0;
        }
    }
    
    private static class GreaterThanEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            if (left.isNumberNode() && right.isNumberNode()) {
                return left.asNumberNode().getNumber().compareTo(right.asNumberNode().getNumber()) > 0;
            }
            if (left.isStringNode() && right.isStringNode()) {
                return left.asStringNode().getString().compareTo(right.asStringNode().getString()) > 0;
            }
            return left.isOffsetDateTimeNode() && right.isOffsetDateTimeNode() && left.asOffsetDateTimeNode().getDate().compareTo(right.asOffsetDateTimeNode().getDate()) > 0;
        }
    }
    
    private static class GreaterThanEqualsEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            if (left.isNumberNode() && right.isNumberNode()) {
                return left.asNumberNode().getNumber().compareTo(right.asNumberNode().getNumber()) >= 0;
            }
            if (left.isStringNode() && right.isStringNode()) {
                return left.asStringNode().getString().compareTo(right.asStringNode().getString()) >= 0;
            }
            return left.isOffsetDateTimeNode() && right.isOffsetDateTimeNode() && left.asOffsetDateTimeNode().getDate().compareTo(right.asOffsetDateTimeNode().getDate()) >= 0;
        }
    }
    
    private static class SizeEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            if (!right.isNumberNode()) {
                return false;
            }
            final int expectedSize = right.asNumberNode().getNumber().intValue();
            if (left.isStringNode()) {
                return left.asStringNode().length() == expectedSize;
            }
            return left.isJsonNode() && left.asJsonNode().length(ctx) == expectedSize;
        }
    }
    
    private static class EmptyEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            if (left.isStringNode()) {
                return left.asStringNode().isEmpty() == right.asBooleanNode().getBoolean();
            }
            return left.isJsonNode() && left.asJsonNode().isEmpty(ctx) == right.asBooleanNode().getBoolean();
        }
    }
    
    private static class InEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            ValueNodes.ValueListNode valueListNode;
            if (right.isJsonNode()) {
                final ValueNode vn = right.asJsonNode().asValueListNode(ctx);
                if (vn.isUndefinedNode()) {
                    return false;
                }
                valueListNode = vn.asValueListNode();
            }
            else {
                valueListNode = right.asValueListNode();
            }
            return valueListNode.contains(left);
        }
    }
    
    private static class NotInEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            return !EvaluatorFactory.evaluators.get(RelationalOperator.IN).evaluate(left, right, ctx);
        }
    }
    
    private static class AllEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            final ValueNodes.ValueListNode requiredValues = right.asValueListNode();
            if (left.isJsonNode()) {
                final ValueNode valueNode = left.asJsonNode().asValueListNode(ctx);
                if (valueNode.isValueListNode()) {
                    final ValueNodes.ValueListNode shouldContainAll = valueNode.asValueListNode();
                    for (final ValueNode required : requiredValues) {
                        if (!shouldContainAll.contains(required)) {
                            return false;
                        }
                    }
                }
                return true;
            }
            return false;
        }
    }
    
    private static class ContainsEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            if (left.isStringNode() && right.isStringNode()) {
                return left.asStringNode().contains(right.asStringNode().getString());
            }
            if (!left.isJsonNode()) {
                return false;
            }
            final ValueNode valueNode = left.asJsonNode().asValueListNode(ctx);
            if (valueNode.isUndefinedNode()) {
                return false;
            }
            final boolean res = valueNode.asValueListNode().contains(right);
            return res;
        }
    }
    
    private static class PredicateMatchEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            return right.asPredicateNode().getPredicate().apply(ctx);
        }
    }
    
    private static class RegexpEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            if (!(left.isPatternNode() ^ right.isPatternNode())) {
                return false;
            }
            if (left.isPatternNode()) {
                if (right.isValueListNode() || (right.isJsonNode() && right.asJsonNode().isArray(ctx))) {
                    return this.matchesAny(left.asPatternNode(), right.asJsonNode().asValueListNode(ctx));
                }
                return this.matches(left.asPatternNode(), this.getInput(right));
            }
            else {
                if (left.isValueListNode() || (left.isJsonNode() && left.asJsonNode().isArray(ctx))) {
                    return this.matchesAny(right.asPatternNode(), left.asJsonNode().asValueListNode(ctx));
                }
                return this.matches(right.asPatternNode(), this.getInput(left));
            }
        }
        
        private boolean matches(final ValueNodes.PatternNode patternNode, final String inputToMatch) {
            return patternNode.getCompiledPattern().matcher(inputToMatch).matches();
        }
        
        private boolean matchesAny(final ValueNodes.PatternNode patternNode, final ValueNode valueNode) {
            if (!valueNode.isValueListNode()) {
                return false;
            }
            final ValueNodes.ValueListNode listNode = valueNode.asValueListNode();
            final Pattern pattern = patternNode.getCompiledPattern();
            final Iterator<ValueNode> it = listNode.iterator();
            while (it.hasNext()) {
                final String input = this.getInput(it.next());
                if (pattern.matcher(input).matches()) {
                    return true;
                }
            }
            return false;
        }
        
        private String getInput(final ValueNode valueNode) {
            String input = "";
            if (valueNode.isStringNode() || valueNode.isNumberNode()) {
                input = valueNode.asStringNode().getString();
            }
            else if (valueNode.isBooleanNode()) {
                input = valueNode.asBooleanNode().toString();
            }
            return input;
        }
    }
    
    private static class SubsetOfEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            ValueNodes.ValueListNode rightValueListNode;
            if (right.isJsonNode()) {
                final ValueNode vn = right.asJsonNode().asValueListNode(ctx);
                if (vn.isUndefinedNode()) {
                    return false;
                }
                rightValueListNode = vn.asValueListNode();
            }
            else {
                rightValueListNode = right.asValueListNode();
            }
            ValueNodes.ValueListNode leftValueListNode;
            if (left.isJsonNode()) {
                final ValueNode vn2 = left.asJsonNode().asValueListNode(ctx);
                if (vn2.isUndefinedNode()) {
                    return false;
                }
                leftValueListNode = vn2.asValueListNode();
            }
            else {
                leftValueListNode = left.asValueListNode();
            }
            return leftValueListNode.subsetof(rightValueListNode);
        }
    }
    
    private static class AnyOfEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            ValueNodes.ValueListNode rightValueListNode;
            if (right.isJsonNode()) {
                final ValueNode vn = right.asJsonNode().asValueListNode(ctx);
                if (vn.isUndefinedNode()) {
                    return false;
                }
                rightValueListNode = vn.asValueListNode();
            }
            else {
                rightValueListNode = right.asValueListNode();
            }
            ValueNodes.ValueListNode leftValueListNode;
            if (left.isJsonNode()) {
                final ValueNode vn2 = left.asJsonNode().asValueListNode(ctx);
                if (vn2.isUndefinedNode()) {
                    return false;
                }
                leftValueListNode = vn2.asValueListNode();
            }
            else {
                leftValueListNode = left.asValueListNode();
            }
            for (final ValueNode leftValueNode : leftValueListNode) {
                for (final ValueNode rightValueNode : rightValueListNode) {
                    if (leftValueNode.equals(rightValueNode)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }
    
    private static class NoneOfEvaluator implements Evaluator
    {
        @Override
        public boolean evaluate(final ValueNode left, final ValueNode right, final Predicate.PredicateContext ctx) {
            ValueNodes.ValueListNode rightValueListNode;
            if (right.isJsonNode()) {
                final ValueNode vn = right.asJsonNode().asValueListNode(ctx);
                if (vn.isUndefinedNode()) {
                    return false;
                }
                rightValueListNode = vn.asValueListNode();
            }
            else {
                rightValueListNode = right.asValueListNode();
            }
            ValueNodes.ValueListNode leftValueListNode;
            if (left.isJsonNode()) {
                final ValueNode vn2 = left.asJsonNode().asValueListNode(ctx);
                if (vn2.isUndefinedNode()) {
                    return false;
                }
                leftValueListNode = vn2.asValueListNode();
            }
            else {
                leftValueListNode = left.asValueListNode();
            }
            for (final ValueNode leftValueNode : leftValueListNode) {
                for (final ValueNode rightValueNode : rightValueListNode) {
                    if (leftValueNode.equals(rightValueNode)) {
                        return false;
                    }
                }
            }
            return true;
        }
    }
}
