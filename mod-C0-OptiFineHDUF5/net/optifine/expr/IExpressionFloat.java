// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.expr;

public interface IExpressionFloat extends IExpression
{
    float eval();
    
    default ExpressionType getExpressionType() {
        return ExpressionType.FLOAT;
    }
}
