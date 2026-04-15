// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.render;

import net.minecraft.client.renderer.texture.TextureManager;
import alexiil.mc.mod.load.render.TextureLoader;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;
import alexiil.mc.mod.load.render.MinecraftDisplayerRenderer;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableDouble;
import net.minecraft.util.ResourceLocation;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import net.minecraft.client.renderer.Tessellator;

public class BakedSlideshowRender extends BakedRenderPositioned
{
    private static final int TESS_INT_COUNT = 64;
    private final Tessellator tess;
    private final IExpressionNode.INodeLong colour;
    private final IExpressionNode.INodeDouble frame;
    protected final ResourceLocation[] res;
    private final BakedArea pos;
    private final BakedArea tex;
    
    public BakedSlideshowRender(final NodeVariableDouble varWidth, final NodeVariableDouble varHeight, final IExpressionNode.INodeLong colour, final IExpressionNode.INodeDouble frame, final ResourceLocation[] res, final BakedArea pos, final BakedArea tex) {
        super(varWidth, varHeight);
        this.tess = new Tessellator(64);
        this.colour = colour;
        this.frame = frame;
        this.res = res;
        this.pos = pos;
        this.tex = tex;
    }
    
    @Override
    public void evaluateVariables(final MinecraftDisplayerRenderer renderer) {
        this.pos.evaluate();
        this.tex.evaluate();
        this.varWidth.value = this.pos._w;
        this.varHeight.value = this.pos._h;
    }
    
    @Override
    public void render(final MinecraftDisplayerRenderer renderer) {
        this.bindTexture(renderer);
        int c = (int)this.colour.evaluate();
        if ((c & 0xFF000000) == 0x0) {
            c |= 0xFF000000;
        }
        else if ((c & 0xFF000000) == 0x1000000) {
            c &= 0xFFFFFF;
        }
        if (c != -1) {
            GL11.glColor4f((c >>> 16 & 0xFF) / 255.0f, (c >>> 8 & 0xFF) / 255.0f, (c >>> 0 & 0xFF) / 255.0f, (c >>> 24 & 0xFF) / 255.0f);
        }
        final BufferBuilder vb = this.tess.func_178180_c();
        vb.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        vb.func_181662_b(this.pos._x, this.pos._y + this.pos._h, 0.0).func_187315_a(this.tex._x, this.tex._y + this.tex._h).func_181675_d();
        vb.func_181662_b(this.pos._x + this.pos._w, this.pos._y + this.pos._h, 0.0).func_187315_a(this.tex._x + this.tex._w, this.tex._y + this.tex._h).func_181675_d();
        vb.func_181662_b(this.pos._x + this.pos._w, this.pos._y, 0.0).func_187315_a(this.tex._x + this.tex._w, this.tex._y).func_181675_d();
        vb.func_181662_b(this.pos._x, this.pos._y, 0.0).func_187315_a(this.tex._x, this.tex._y).func_181675_d();
        this.tess.func_78381_a();
        if (c != -1) {
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }
    
    public void bindTexture(final MinecraftDisplayerRenderer renderer) {
        int index = (int)this.frame.evaluate();
        if (index < 0) {
            index = 0;
        }
        else {
            index %= this.res.length;
        }
        TextureLoader.bindTexture(renderer.textureManager, this.res[index]);
    }
    
    @Override
    public String getLocation() {
        return this.res.toString();
    }
}
