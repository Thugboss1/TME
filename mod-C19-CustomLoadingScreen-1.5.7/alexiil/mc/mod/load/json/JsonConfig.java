// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json;

import alexiil.mc.mod.load.baked.BakedConfigurable;
import alexiil.mc.mod.load.baked.BakedFactory;
import alexiil.mc.mod.load.baked.BakedAction;
import alexiil.mc.mod.load.baked.BakedRenderingPart;
import alexiil.mc.mod.load.baked.BakedVariable;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.InternalCompiler;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionSignature;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import net.minecraft.util.ResourceLocation;
import alexiil.mc.mod.load.baked.BakedConfig;

public class JsonConfig extends JsonConfigurable<JsonConfig, BakedConfig>
{
    public final JsonRenderingPart[] renders;
    public final String[][] functions;
    public final JsonFactory[] factories;
    public final JsonAction[] actions;
    public final JsonVariable[] constants;
    public final JsonVariable[] variables;
    
    public JsonConfig(final JsonRenderingPart[] renders, final String[][] functions, final JsonFactory[] factories, final JsonAction[] actions, final JsonVariable[] constants, final JsonVariable[] variables) {
        this.renders = renders;
        this.functions = functions;
        this.factories = factories;
        this.actions = actions;
        this.constants = constants;
        this.variables = variables;
    }
    
    public JsonConfig(final JsonConfig parent, final JsonRenderingPart[] renders, final String[][] functions, final JsonFactory[] factories, final JsonAction[] actions, final JsonVariable[] constants, final JsonVariable[] variables) {
        this.renders = JsonConfigurable.consolidateArray((JsonRenderingPart[])((parent == null) ? null : parent.renders), renders);
        this.functions = JsonConfigurable.consolidateArray((String[][])((parent == null) ? null : parent.functions), functions);
        this.factories = JsonConfigurable.consolidateArray((JsonFactory[])((parent == null) ? null : parent.factories), factories);
        this.actions = JsonConfigurable.consolidateArray((JsonAction[])((parent == null) ? null : parent.actions), actions);
        this.constants = JsonConfigurable.consolidateArray((JsonVariable[])((parent == null) ? null : parent.constants), constants);
        this.variables = JsonConfigurable.consolidateArray((JsonVariable[])((parent == null) ? null : parent.variables), variables);
    }
    
    @Override
    public void setLocation(ResourceLocation location) {
        super.setLocation(location);
        location = this.resourceLocation;
        for (final JsonVariable c : this.constants) {
            c.setLocation(location);
        }
        for (final JsonVariable v : this.variables) {
            v.setLocation(location);
        }
        for (final JsonRenderingPart p : this.renders) {
            p.setLocation(location);
        }
        for (final JsonFactory f : this.factories) {
            f.setLocation(location);
        }
        for (final JsonAction a : this.actions) {
            a.setLocation(location);
        }
    }
    
    @Override
    protected BakedConfig actuallyBake(FunctionContext context) throws InvalidExpressionException {
        for (final JsonVariable c : this.constants) {
            c.bake(context);
        }
        context = new FunctionContext("User Functions", context);
        for (final String[] fn : this.functions) {
            final FunctionSignature signature = FunctionSignature.parse(fn[0]);
            String function = null;
            if (signature.func != null) {
                if (fn.length == 2) {
                    throw new InvalidExpressionException("Cannot provide two function implementations!");
                }
                function = signature.func;
            }
            else {
                function = fn[1];
            }
            final String name = signature.name;
            context.putFunction(name, InternalCompiler.compileFunction(function, context, signature.args));
        }
        final BakedVariable[] vars = new BakedVariable[this.variables.length];
        for (int i = 0; i < this.variables.length; ++i) {
            vars[i] = ((JsonConfigurable<C, BakedVariable>)this.variables[i]).bake(context);
        }
        final BakedRenderingPart[] array = new BakedRenderingPart[this.renders.length];
        for (int j = 0; j < this.renders.length; ++j) {
            final JsonRenderingPart jrp = this.renders[j];
            array[j] = ((JsonConfigurable<C, BakedRenderingPart>)jrp).bake(context);
        }
        BakedAction[] actions;
        if (this.actions == null || this.actions.length == 0) {
            actions = new BakedAction[0];
        }
        else {
            actions = new BakedAction[this.actions.length];
            for (int k = 0; k < this.actions.length; ++k) {
                final JsonAction ja = this.actions[k];
                actions[k] = ((JsonConfigurable<C, BakedAction>)ja).bake(context);
            }
        }
        BakedFactory[] factories;
        if (this.factories == null || this.factories.length == 0) {
            factories = new BakedFactory[0];
        }
        else {
            factories = new BakedFactory[this.factories.length];
            for (int l = 0; l < this.factories.length; ++l) {
                final JsonFactory jf = this.factories[l];
                factories[l] = ((JsonConfigurable<C, BakedFactory>)jf).bake(context);
            }
        }
        return new BakedConfig(vars, array, actions, factories);
    }
}
