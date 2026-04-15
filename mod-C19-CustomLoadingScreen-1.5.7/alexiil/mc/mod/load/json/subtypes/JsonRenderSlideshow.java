// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json.subtypes;

import alexiil.mc.mod.load.baked.BakedConfigurable;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import java.io.InputStream;
import java.util.List;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableDouble;
import alexiil.mc.mod.load.baked.render.BakedSlideshowRender;
import java.io.IOException;
import java.io.FileNotFoundException;
import alexiil.mc.mod.load.render.TextureLoader;
import net.minecraft.util.ResourceLocation;
import java.util.ArrayList;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.baked.render.BakedArea;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.GenericExpressionCompiler;
import alexiil.mc.mod.load.baked.BakedRender;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;

public class JsonRenderSlideshow extends JsonRenderImage
{
    public JsonRenderSlideshow(final JsonRenderSlideshow parent, final JsonObject json, final JsonDeserializationContext context) {
        super(parent, json, context);
    }
    
    @Override
    protected BakedRender actuallyBake(final FunctionContext context) throws InvalidExpressionException {
        final NodeVariableDouble varWidth = context.putVariableDouble("elem_width");
        final NodeVariableDouble varHeight = context.putVariableDouble("elem_height");
        final IExpressionNode.INodeLong _colour = GenericExpressionCompiler.compileExpressionLong(this.colour, context);
        final BakedArea pos = this.position.bake(context);
        BakedArea tex;
        if (this.texture == null) {
            final NodeConstantDouble zero = NodeConstantDouble.ZERO;
            final NodeConstantDouble one = NodeConstantDouble.ONE;
            tex = new BakedArea(zero, zero, one, one);
        }
        else {
            tex = this.texture.bake(context);
        }
        final List<ResourceLocation> images = new ArrayList<ResourceLocation>();
        for (int i = 0; i < 1000; ++i) {
            final String l = this.image.replace("#", Integer.toString(i));
            final ResourceLocation r = new ResourceLocation(l);
            try {
                final InputStream stream = TextureLoader.openResourceStream(r);
                if (stream == null) {
                    if (i == 0) {
                        continue;
                    }
                    break;
                }
                else {
                    stream.close();
                }
            }
            catch (final FileNotFoundException fnfe) {
                if (i == 0) {
                    continue;
                }
                break;
            }
            catch (final IOException e) {
                e.printStackTrace();
                break;
            }
            images.add(r);
        }
        if (images.isEmpty()) {
            images.add(new ResourceLocation("missingno"));
        }
        final FunctionContext ctx2 = new FunctionContext("frame", context);
        ctx2.putConstantLong("frame_count", images.size());
        final IExpressionNode.INodeDouble frameNode = GenericExpressionCompiler.compileExpressionDouble(this.frame, ctx2);
        return new BakedSlideshowRender(varWidth, varHeight, _colour, frameNode, images.toArray(new ResourceLocation[0]), pos, tex);
    }
}
