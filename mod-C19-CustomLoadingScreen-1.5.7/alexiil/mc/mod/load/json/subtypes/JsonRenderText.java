// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json.subtypes;

import alexiil.mc.mod.load.baked.BakedConfigurable;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.GenericExpressionCompiler;
import alexiil.mc.mod.load.baked.render.BakedTextRenderStatic;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import alexiil.mc.mod.load.json.JsonConfigurable;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;

public class JsonRenderText extends JsonRenderPositioned
{
    public final String text;
    public final String scale;
    
    public JsonRenderText(final JsonRenderText parent, final JsonObject json, final JsonDeserializationContext context) {
        super(parent, json, context);
        this.text = JsonConfigurable.overrideObject(json, "text", context, String.class, (parent == null) ? null : parent.text, null);
        this.scale = JsonConfigurable.overrideObject(json, "scale", context, String.class, (parent == null) ? null : parent.scale, null);
    }
    
    @Override
    protected BakedTextRenderStatic actuallyBake(final FunctionContext context) throws InvalidExpressionException {
        final NodeVariableObject<String> varText = context.putVariableString("text");
        final NodeVariableDouble varWidth = context.putVariableDouble("elem_width");
        final NodeVariableDouble varHeight = context.putVariableDouble("elem_height");
        JsonConfigurable.ensureExists(this.text, "text");
        JsonConfigurable.ensureExists(this.position, "position");
        JsonConfigurable.ensureExists(this.position.x, "position.x");
        JsonConfigurable.ensureExists(this.position.y, "position.y");
        JsonConfigurable.ensureExists(this.colour, "colour");
        final IExpressionNode.INodeObject<String> textFunc = GenericExpressionCompiler.compileExpressionObject(String.class, this.text, context);
        final IExpressionNode.INodeDouble scaleFunc = (this.scale == null) ? NodeConstantDouble.ONE : GenericExpressionCompiler.compileExpressionDouble(this.scale, context);
        final IExpressionNode.INodeDouble xFunc = GenericExpressionCompiler.compileExpressionDouble(this.position.x, context);
        final IExpressionNode.INodeDouble yFunc = GenericExpressionCompiler.compileExpressionDouble(this.position.y, context);
        final IExpressionNode.INodeLong colourFunc = GenericExpressionCompiler.compileExpressionLong(this.colour, context);
        return new BakedTextRenderStatic(varText, varWidth, varHeight, scaleFunc, xFunc, yFunc, colourFunc, this.image, textFunc);
    }
}
