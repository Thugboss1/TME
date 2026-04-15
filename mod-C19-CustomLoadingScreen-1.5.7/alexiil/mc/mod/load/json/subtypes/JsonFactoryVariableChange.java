// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json.subtypes;

import alexiil.mc.mod.load.baked.BakedConfigurable;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.baked.BakedVariable;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableLong;
import alexiil.mc.mod.load.baked.factory.BakedFactoryVariableChange;
import alexiil.mc.mod.load.baked.BakedRenderingPart;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.GenericExpressionCompiler;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.InternalCompiler;
import alexiil.mc.mod.load.baked.BakedFactory;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import net.minecraft.util.ResourceLocation;
import alexiil.mc.mod.load.json.JsonConfigurable;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import alexiil.mc.mod.load.json.JsonRenderingPart;
import alexiil.mc.mod.load.json.JsonVariable;
import alexiil.mc.mod.load.json.JsonFactory;

public class JsonFactoryVariableChange extends JsonFactory
{
    public final String changeExpression;
    public final String shouldDestroy;
    public final JsonVariable[] variables;
    public final JsonVariable[] keptVariables;
    
    public JsonFactoryVariableChange(final JsonRenderingPart[] toCreate, final String changeExpression, final String shouldDestroy, final JsonVariable[] variables, final JsonVariable[] keptVariables) {
        super(toCreate);
        this.changeExpression = changeExpression;
        this.shouldDestroy = shouldDestroy;
        this.variables = variables;
        this.keptVariables = keptVariables;
    }
    
    public JsonFactoryVariableChange(final JsonFactoryVariableChange parent, final JsonObject obj, final JsonDeserializationContext context) {
        super(parent, obj, context);
        this.changeExpression = JsonConfigurable.overrideObject(obj, "change", context, String.class, (parent == null) ? null : parent.changeExpression, "false");
        this.shouldDestroy = JsonConfigurable.overrideObject(obj, "should_destroy", context, String.class, (parent == null) ? null : parent.shouldDestroy, "false");
        this.keptVariables = JsonConfigurable.overrideVariables(obj, "kept_variables", context, (JsonVariable[])((parent == null) ? null : parent.keptVariables));
        this.variables = JsonConfigurable.overrideVariables(obj, "variables", context, (JsonVariable[])((parent == null) ? null : parent.variables));
    }
    
    @Override
    public void setLocation(ResourceLocation location) {
        super.setLocation(location);
        location = this.resourceLocation;
        for (final JsonVariable v : this.keptVariables) {
            v.setLocation(location);
        }
        for (final JsonVariable v : this.variables) {
            v.setLocation(location);
        }
    }
    
    @Override
    protected BakedFactory actuallyBake(final FunctionContext context) throws InvalidExpressionException {
        final NodeVariableLong varFactoryCount = context.putVariableLong("factory_count");
        final IExpressionNode exp = InternalCompiler.compileExpression(this.changeExpression, context);
        final NodeVariableLong varFactoryIndex = context.putVariableLong("factory_index");
        final BakedVariable[] _keptVariables = bakeVariables(this.keptVariables, context);
        final BakedVariable[] _variables = bakeVariables(this.variables, context);
        final IExpressionNode.INodeBoolean _shouldDestroy = GenericExpressionCompiler.compileExpressionBoolean(this.shouldDestroy, context);
        final BakedRenderingPart[] baked = new BakedRenderingPart[this.toCreate.length];
        for (int i = 0; i < baked.length; ++i) {
            baked[i] = ((JsonConfigurable<C, BakedRenderingPart>)this.toCreate[i]).bake(context);
        }
        return new BakedFactoryVariableChange(varFactoryIndex, varFactoryCount, baked, _variables, _keptVariables, _shouldDestroy, exp, true);
    }
    
    private static BakedVariable[] bakeVariables(final JsonVariable[] vars, final FunctionContext context) throws InvalidExpressionException {
        final BakedVariable[] baked = new BakedVariable[vars.length];
        for (int i = 0; i < vars.length; ++i) {
            baked[i] = ((JsonConfigurable<C, BakedVariable>)vars[i]).bake(context);
        }
        return baked;
    }
}
