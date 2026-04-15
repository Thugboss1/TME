// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json.subtypes;

import alexiil.mc.mod.load.baked.BakedConfigurable;
import java.util.Collections;
import alexiil.mc.mod.load.baked.insn.BakedInsn;
import java.util.List;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.GenericExpressionCompiler;
import alexiil.mc.mod.load.baked.render.BakedPanoramaRender;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import alexiil.mc.mod.load.json.JsonConfigurable;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import alexiil.mc.mod.load.json.JsonRender;

public class JsonRenderPanorama extends JsonRender
{
    public final String angle;
    
    public JsonRenderPanorama(final JsonRenderPanorama parent, final JsonObject json, final JsonDeserializationContext context) {
        super(parent, json, context);
        this.angle = JsonConfigurable.overrideObject(json, "angle", context, String.class, (parent == null) ? null : parent.angle, "time * 40");
    }
    
    @Override
    protected BakedPanoramaRender actuallyBake(final FunctionContext functions) throws InvalidExpressionException {
        final IExpressionNode.INodeDouble _angle = GenericExpressionCompiler.compileExpressionDouble(this.angle, functions);
        return new BakedPanoramaRender(_angle, this.image);
    }
    
    @Override
    public List<BakedInsn> bakeInstructions(final FunctionContext functions) {
        return Collections.emptyList();
    }
}
