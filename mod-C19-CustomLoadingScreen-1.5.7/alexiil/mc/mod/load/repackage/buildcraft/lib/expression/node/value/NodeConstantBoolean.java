// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IConstantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public enum NodeConstantBoolean implements IExpressionNode.INodeBoolean, IConstantNode
{
    TRUE(true), 
    FALSE(false);
    
    public final boolean value;
    
    private NodeConstantBoolean(final boolean b) {
        this.value = b;
    }
    
    @Deprecated
    public static NodeConstantBoolean get(final boolean value) {
        return of(value);
    }
    
    public static NodeConstantBoolean of(final boolean value) {
        if (value) {
            return NodeConstantBoolean.TRUE;
        }
        return NodeConstantBoolean.FALSE;
    }
    
    @Override
    public boolean evaluate() {
        return this.value;
    }
    
    @Override
    public IExpressionNode.INodeBoolean inline() {
        return this;
    }
    
    public NodeConstantBoolean invert() {
        return of(!this.value);
    }
}
