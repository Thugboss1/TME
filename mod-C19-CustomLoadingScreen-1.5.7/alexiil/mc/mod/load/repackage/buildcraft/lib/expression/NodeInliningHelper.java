// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression;

import java.util.function.BiFunction;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IConstantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import java.util.function.Function;

public class NodeInliningHelper
{
    public static <F extends IExpressionNode, T extends IExpressionNode> T tryInline(final T node, final F subNode, final Function<F, T> changer, final Function<F, T> inlinedChanger) {
        final T inlined = (T)OptimizingInliningHelper.tryOptimizedInline(node);
        if (inlined != null) {
            return inlined;
        }
        ExpressionDebugManager.debugStart("Inlining " + node);
        final F subInlined = (F)subNode.inline();
        if (subInlined instanceof IConstantNode) {
            final T to = inlinedChanger.apply(subInlined);
            ExpressionDebugManager.debugEnd("Fully inlined to " + to);
            return to;
        }
        if (subInlined == subNode) {
            ExpressionDebugManager.debugEnd("Unable to inline at all!");
            return node;
        }
        final T to = changer.apply(subInlined);
        ExpressionDebugManager.debugEnd("Partially inlined to " + to);
        return to;
    }
    
    public static <L extends IExpressionNode, R extends IExpressionNode, T extends IExpressionNode> T tryInline(final T node, final L subNodeLeft, final R subNodeRight, final BiFunction<L, R, T> changer, final BiFunction<L, R, T> inlinedChanger) {
        final T inlined = (T)OptimizingInliningHelper.tryOptimizedInline(node);
        if (inlined != null) {
            return inlined;
        }
        ExpressionDebugManager.debugStart("Inlining " + node);
        final L leftInlined = (L)subNodeLeft.inline();
        final R rightInlined = (R)subNodeRight.inline();
        if (leftInlined instanceof IConstantNode && rightInlined instanceof IConstantNode) {
            final T to = inlinedChanger.apply(leftInlined, rightInlined);
            ExpressionDebugManager.debugEnd("Fully inlined to " + to);
            return to;
        }
        if (leftInlined == subNodeLeft && rightInlined == subNodeRight) {
            ExpressionDebugManager.debugEnd("Unable to inline at all!");
            return node;
        }
        final T to = changer.apply(leftInlined, rightInlined);
        ExpressionDebugManager.debugEnd("Partially inlined to " + to);
        return to;
    }
    
    public static <A extends IExpressionNode, B extends IExpressionNode, C extends IExpressionNode, R extends IExpressionNode> R tryInline(final R node, final A nodeA, final B nodeB, final C nodeC, final TriFunction<A, B, C, R> changer, final TriFunction<A, B, C, R> inlinedChanger) {
        final R inlined = (R)OptimizingInliningHelper.tryOptimizedInline(node);
        if (inlined != null) {
            return inlined;
        }
        ExpressionDebugManager.debugStart("Inlining " + node);
        final A inlinedA = (A)nodeA.inline();
        final B inlinedB = (B)nodeB.inline();
        final C inlinedC = (C)nodeC.inline();
        if (inlinedA instanceof IConstantNode && inlinedB instanceof IConstantNode && inlinedC instanceof IConstantNode) {
            final R to = inlinedChanger.apply(inlinedA, inlinedB, inlinedC);
            ExpressionDebugManager.debugEnd("Fully inlined to " + to);
            return to;
        }
        if (inlinedA == nodeA && inlinedB == nodeB && inlinedC == nodeC) {
            ExpressionDebugManager.debugEnd("Unable to inline at all!");
            return node;
        }
        final R to = changer.apply(inlinedA, inlinedB, inlinedC);
        ExpressionDebugManager.debugEnd("Partially inlined to " + to);
        return to;
    }
    
    public static <A extends IExpressionNode, B extends IExpressionNode, C extends IExpressionNode, D extends IExpressionNode, R extends IExpressionNode> R tryInline(final R node, final A nodeA, final B nodeB, final C nodeC, final D nodeD, final QuadFunction<A, B, C, D, R> changer, final QuadFunction<A, B, C, D, R> inlinedChanger) {
        final R inlined = (R)OptimizingInliningHelper.tryOptimizedInline(node);
        if (inlined != null) {
            return inlined;
        }
        ExpressionDebugManager.debugStart("Inlining " + node);
        final A inlinedA = (A)nodeA.inline();
        final B inlinedB = (B)nodeB.inline();
        final C inlinedC = (C)nodeC.inline();
        final D inlinedD = (D)nodeD.inline();
        if (inlinedA instanceof IConstantNode && inlinedB instanceof IConstantNode && inlinedC instanceof IConstantNode && inlinedD instanceof IConstantNode) {
            final R to = inlinedChanger.apply(inlinedA, inlinedB, inlinedC, inlinedD);
            ExpressionDebugManager.debugEnd("Fully inlined to " + to);
            return to;
        }
        if (inlinedA == nodeA && inlinedB == nodeB && inlinedC == nodeC && inlinedD == nodeD) {
            ExpressionDebugManager.debugEnd("Unable to inline at all!");
            return node;
        }
        final R to = changer.apply(inlinedA, inlinedB, inlinedC, inlinedD);
        ExpressionDebugManager.debugEnd("Partially inlined to " + to);
        return to;
    }
    
    public static <A extends IExpressionNode, B extends IExpressionNode, C extends IExpressionNode, D extends IExpressionNode, E extends IExpressionNode, R extends IExpressionNode> R tryInline(final R node, final A nodeA, final B nodeB, final C nodeC, final D nodeD, final E nodeE, final PentaFunction<A, B, C, D, E, R> changer, final PentaFunction<A, B, C, D, E, R> inlinedChanger) {
        final R inlined = (R)OptimizingInliningHelper.tryOptimizedInline(node);
        if (inlined != null) {
            return inlined;
        }
        ExpressionDebugManager.debugStart("Inlining " + node);
        final A inlinedA = (A)nodeA.inline();
        final B inlinedB = (B)nodeB.inline();
        final C inlinedC = (C)nodeC.inline();
        final D inlinedD = (D)nodeD.inline();
        final E inlinedE = (E)nodeE.inline();
        if (inlinedA instanceof IConstantNode && inlinedB instanceof IConstantNode && inlinedC instanceof IConstantNode && inlinedD instanceof IConstantNode && inlinedE instanceof IConstantNode) {
            final R to = inlinedChanger.apply(inlinedA, inlinedB, inlinedC, inlinedD, inlinedE);
            ExpressionDebugManager.debugEnd("Fully inlined to " + to);
            return to;
        }
        if (inlinedA == nodeA && inlinedB == nodeB && inlinedC == nodeC && inlinedD == nodeD && inlinedE == nodeE) {
            ExpressionDebugManager.debugEnd("Unable to inline at all!");
            return node;
        }
        final R to = changer.apply(inlinedA, inlinedB, inlinedC, inlinedD, inlinedE);
        ExpressionDebugManager.debugEnd("Partially inlined to " + to);
        return to;
    }
    
    public interface PentaFunction<A, B, C, D, E, R>
    {
        R apply(final A p0, final B p1, final C p2, final D p3, final E p4);
    }
    
    public interface QuadFunction<A, B, C, D, R>
    {
        R apply(final A p0, final B p1, final C p2, final D p3);
    }
    
    public interface TriFunction<A, B, C, R>
    {
        R apply(final A p0, final B p1, final C p2);
    }
}
