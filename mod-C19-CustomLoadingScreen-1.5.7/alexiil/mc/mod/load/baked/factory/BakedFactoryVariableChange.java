// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.factory;

import alexiil.mc.mod.load.render.MinecraftDisplayerRenderer;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.GenericExpressionCompiler;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeTypes;
import alexiil.mc.mod.load.baked.BakedRenderingPart;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableLong;
import alexiil.mc.mod.load.baked.BakedVariable;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IVariableNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.baked.BakedFactory;

public class BakedFactoryVariableChange extends BakedFactory
{
    private final IExpressionNode.INodeBoolean shouldDestroy;
    private final IExpressionNode node;
    private final IVariableNode checkNode;
    private final BakedVariable[] variables;
    private final BakedVariable[] keptVariables;
    private final IExpressionNode.INodeBoolean hasChanged;
    private boolean hasAddedFirst;
    
    public BakedFactoryVariableChange(final NodeVariableLong factoryIndex, final NodeVariableLong factoryCount, final BakedRenderingPart[] component, final BakedVariable[] variables, final BakedVariable[] keptVariables, final IExpressionNode.INodeBoolean shouldDestroy, final IExpressionNode node, final boolean shouldSpawnFirst) throws InvalidExpressionException {
        super(factoryIndex, factoryCount, component);
        this.hasAddedFirst = !shouldSpawnFirst;
        this.variables = variables;
        this.keptVariables = keptVariables;
        this.shouldDestroy = shouldDestroy;
        this.node = node;
        this.checkNode = NodeTypes.makeVariableNode(NodeTypes.getType(node), "check");
        final FunctionContext ctx = new FunctionContext("not_equal");
        ctx.putVariable("a", node);
        ctx.putVariable("b", this.checkNode);
        this.hasChanged = GenericExpressionCompiler.compileExpressionBoolean("a != b", ctx);
    }
    
    @Override
    public void tick(final MinecraftDisplayerRenderer renderer) {
        if (!this.hasAddedFirst || this.hasChanged.evaluate()) {
            this.hasAddedFirst = true;
            this.checkNode.set(this.node);
            this.elements.add(new ElementVarChange(this.keptVariables));
        }
        super.tick(renderer);
    }
    
    public class ElementVarChange extends FactoryElement
    {
        private final BakedVariable[] _keptVariables;
        
        public ElementVarChange(final BakedVariable[] keptVariables) {
            this._keptVariables = new BakedVariable[keptVariables.length];
            for (int i = 0; i < keptVariables.length; ++i) {
                final BakedVariable v = keptVariables[i];
                this._keptVariables[i] = v.copyAsConstant();
            }
        }
        
        @Override
        protected void setVariables(final MinecraftDisplayerRenderer renderer) {
            super.setVariables(renderer);
            for (final BakedVariable v : this._keptVariables) {
                v.tick(renderer);
            }
            for (final BakedVariable v : BakedFactoryVariableChange.this.variables) {
                v.tick(renderer);
            }
        }
        
        @Override
        public boolean tick(final MinecraftDisplayerRenderer renderer) {
            super.tick(renderer);
            return !BakedFactoryVariableChange.this.shouldDestroy.evaluate();
        }
    }
}
