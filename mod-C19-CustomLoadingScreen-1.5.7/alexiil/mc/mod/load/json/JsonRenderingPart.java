// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json;

import alexiil.mc.mod.load.baked.BakedConfigurable;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import java.util.List;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.GenericExpressionCompiler;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantBoolean;
import java.util.Collection;
import alexiil.mc.mod.load.baked.BakedRender;
import alexiil.mc.mod.load.baked.insn.BakedInsn;
import java.util.ArrayList;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import net.minecraft.util.ResourceLocation;
import java.lang.reflect.Type;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import alexiil.mc.mod.load.baked.BakedRenderingPart;

public class JsonRenderingPart extends JsonConfigurable<JsonRenderingPart, BakedRenderingPart>
{
    public final JsonRender image;
    public final JsonInsn[] instructions;
    public final String shouldRender;
    
    public JsonRenderingPart(final JsonRender image, final JsonInsn[] instructions, final String shouldRender) {
        this.image = image;
        this.instructions = instructions;
        this.shouldRender = shouldRender;
    }
    
    public JsonRenderingPart(final JsonRenderingPart parent, final JsonObject json, final JsonDeserializationContext context) {
        if (json.has("image")) {
            this.image = (JsonRender)context.deserialize(json.get("image"), (Type)JsonRender.class);
        }
        else {
            this.image = ((parent == null) ? null : parent.image);
        }
        JsonInsn[] insns;
        if (json.has("instructions")) {
            insns = (JsonInsn[])context.deserialize(json.get("instructions"), (Type)JsonInsn[].class);
        }
        else {
            insns = new JsonInsn[0];
        }
        this.instructions = JsonConfigurable.consolidateArray((JsonInsn[])((parent == null) ? null : parent.instructions), insns);
        this.shouldRender = JsonConfigurable.consolidateFunction(json, "should_render", context, (parent == null) ? null : parent.shouldRender, "true");
    }
    
    @Override
    public void setLocation(ResourceLocation location) {
        super.setLocation(location);
        location = this.resourceLocation;
        this.image.setLocation(location);
        for (final JsonInsn insn : this.instructions) {
            insn.setLocation(location);
        }
    }
    
    @Override
    protected BakedRenderingPart actuallyBake(FunctionContext context) throws InvalidExpressionException {
        final List<BakedInsn> args = new ArrayList<BakedInsn>();
        final JsonRender element = this.image;
        context = new FunctionContext(context);
        final BakedRender actualRender = ((JsonConfigurable<C, BakedRender>)element).bake(context);
        args.addAll(element.bakeInstructions(context));
        if (this.instructions != null) {
            for (final JsonInsn insn : this.instructions) {
                args.add(((JsonConfigurable<C, BakedInsn>)insn).bake(context));
            }
        }
        final BakedInsn[] instructions = args.toArray(new BakedInsn[args.size()]);
        IExpressionNode.INodeBoolean shouldRenderFunc;
        if (this.shouldRender == null) {
            shouldRenderFunc = NodeConstantBoolean.TRUE;
        }
        else {
            shouldRenderFunc = GenericExpressionCompiler.compileExpressionBoolean(this.shouldRender, context);
        }
        return new BakedRenderingPart(instructions, actualRender, shouldRenderFunc);
    }
    
    public JsonRender getImageRender() {
        return this.image;
    }
}
