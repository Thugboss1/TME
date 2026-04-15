// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import java.util.ArrayList;
import alexiil.mc.mod.load.baked.insn.BakedInsn;
import java.util.List;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import alexiil.mc.mod.load.baked.BakedRender;

public abstract class JsonRender extends JsonConfigurable<JsonRender, BakedRender>
{
    public final String image;
    public final String colour;
    
    public JsonRender(final String image, final String colour) {
        this.image = image;
        this.colour = colour;
    }
    
    public JsonRender(final JsonRender parent, final JsonObject json, final JsonDeserializationContext context) {
        this.image = JsonConfigurable.overrideObject(json, "image", context, String.class, (parent == null) ? null : parent.image, "missingno");
        this.colour = JsonConfigurable.overrideObject(json, "colour", context, String.class, (parent == null) ? null : parent.colour, "0xFFFFFFFF");
    }
    
    public List<BakedInsn> bakeInstructions(final FunctionContext context) throws InvalidExpressionException {
        final List<BakedInsn> list = new ArrayList<BakedInsn>();
        final JsonInsn.JsonInsnColourTogether insn = new JsonInsn.JsonInsnColourTogether(this.colour);
        insn.setLocation(this.resourceLocation);
        list.add(((JsonConfigurable<C, BakedInsn>)insn).bake(context));
        return list;
    }
}
