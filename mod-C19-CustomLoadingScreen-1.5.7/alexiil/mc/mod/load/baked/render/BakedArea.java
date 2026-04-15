// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.render;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.GenericExpressionCompiler;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public class BakedArea
{
    public final IExpressionNode.INodeDouble x;
    public final IExpressionNode.INodeDouble y;
    public final IExpressionNode.INodeDouble width;
    public final IExpressionNode.INodeDouble height;
    public double _x;
    public double _y;
    public double _w;
    public double _h;
    
    public BakedArea(final String x, final String y, final String width, final String height, final FunctionContext context) throws InvalidExpressionException {
        this.x = GenericExpressionCompiler.compileExpressionDouble(x, context);
        this.y = GenericExpressionCompiler.compileExpressionDouble(y, context);
        this.width = GenericExpressionCompiler.compileExpressionDouble(width, context);
        this.height = GenericExpressionCompiler.compileExpressionDouble(height, context);
    }
    
    public BakedArea(final IExpressionNode.INodeDouble x, final IExpressionNode.INodeDouble y, final IExpressionNode.INodeDouble width, final IExpressionNode.INodeDouble height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    public void evaluate() {
        this._x = this.x.evaluate();
        this._y = this.y.evaluate();
        this._w = this.width.evaluate();
        this._h = this.height.evaluate();
    }
}
