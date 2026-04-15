// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json.subtypes;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.baked.insn.BakedTranslateFunctional;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.GenericExpressionCompiler;
import alexiil.mc.mod.load.baked.insn.BakedInsn;
import java.util.List;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import alexiil.mc.mod.load.json.JsonConfigurable;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import alexiil.mc.mod.load.json.Area;
import alexiil.mc.mod.load.json.EPosition;
import alexiil.mc.mod.load.json.JsonRender;

public abstract class JsonRenderPositioned extends JsonRender
{
    public final EPosition positionType;
    public final EPosition offsetPos;
    public final Area position;
    
    public JsonRenderPositioned(final JsonRenderPositioned parent, final JsonObject json, final JsonDeserializationContext context) {
        super(parent, json, context);
        this.positionType = JsonConfigurable.overrideObject(json, "position_type", context, EPosition.class, (parent == null) ? null : parent.positionType, EPosition.CENTER);
        this.offsetPos = JsonConfigurable.overrideObject(json, "offset_pos", context, EPosition.class, (parent == null) ? null : parent.offsetPos, EPosition.CENTER);
        this.position = JsonConfigurable.consolidateArea(json, "position", context, (parent == null) ? null : parent.position);
    }
    
    @Override
    public List<BakedInsn> bakeInstructions(final FunctionContext context) throws InvalidExpressionException {
        final List<BakedInsn> list = super.bakeInstructions(context);
        final String x = this.positionType.getPositionFunctionX("screen_width", this.offsetPos.getOffsetFunctionX("elem_width"));
        final String y = this.positionType.getPositionFunctionY("screen_height", this.offsetPos.getOffsetFunctionY("elem_height"));
        final IExpressionNode.INodeDouble expX = GenericExpressionCompiler.compileExpressionDouble(x, context);
        final IExpressionNode.INodeDouble expY = GenericExpressionCompiler.compileExpressionDouble(y, context);
        final IExpressionNode.INodeDouble expZ = NodeConstantDouble.ZERO;
        list.add(new BakedTranslateFunctional(expX, expY, expZ));
        return list;
    }
}
