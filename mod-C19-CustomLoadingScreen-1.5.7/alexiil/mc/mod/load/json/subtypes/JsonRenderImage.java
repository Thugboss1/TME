// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json.subtypes;

import alexiil.mc.mod.load.baked.BakedConfigurable;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableDouble;
import alexiil.mc.mod.load.baked.render.BakedImageRender;
import alexiil.mc.mod.load.baked.render.BakedAnimatedRender;
import alexiil.mc.mod.load.render.TextureAnimator;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.baked.render.BakedArea;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.GenericExpressionCompiler;
import alexiil.mc.mod.load.baked.BakedRender;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import alexiil.mc.mod.load.json.JsonConfigurable;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import alexiil.mc.mod.load.json.Area;

public class JsonRenderImage extends JsonRenderPositioned
{
    public final Area texture;
    public final String frame;
    public final boolean loop;
    
    public JsonRenderImage(final JsonRenderImage parent, final JsonObject json, final JsonDeserializationContext context) {
        super(parent, json, context);
        this.texture = JsonConfigurable.consolidateArea(json, "texture", context, (parent == null) ? null : parent.texture);
        this.frame = JsonConfigurable.overrideObject(json, "frame", context, String.class, (parent == null) ? null : parent.frame, "time");
        this.loop = JsonConfigurable.overrideObject(json, "loop", context, Boolean.class, (parent == null) ? null : Boolean.valueOf(parent.loop), true);
    }
    
    @Override
    protected BakedRender actuallyBake(final FunctionContext context) throws InvalidExpressionException {
        final NodeVariableDouble varWidth = context.putVariableDouble("elem_width");
        final NodeVariableDouble varHeight = context.putVariableDouble("elem_height");
        final IExpressionNode.INodeLong _colour = GenericExpressionCompiler.compileExpressionLong(this.colour, context);
        final BakedArea pos = ((this.position == null) ? new Area("0", "0", "screen_width", "screen_height") : this.position).bake(context);
        BakedArea tex;
        if (this.texture == null) {
            final NodeConstantDouble zero = NodeConstantDouble.ZERO;
            final NodeConstantDouble one = NodeConstantDouble.ONE;
            tex = new BakedArea(zero, zero, one, one);
        }
        else {
            tex = this.texture.bake(context);
        }
        if (TextureAnimator.isAnimated(this.image)) {
            final IExpressionNode.INodeDouble _frame = GenericExpressionCompiler.compileExpressionDouble(this.frame, context);
            return new BakedAnimatedRender(varWidth, varHeight, this.image, pos, tex, _frame, this.loop);
        }
        return new BakedImageRender(varWidth, varHeight, this.image, pos, tex);
    }
}
