// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.render;

import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import alexiil.mc.mod.load.render.MinecraftDisplayerRenderer;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableDouble;
import alexiil.mc.mod.load.render.TextureLoader;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.Tessellator;

public class BakedImageRender extends BakedRenderPositioned
{
    private static final int TESS_INT_COUNT = 64;
    private final Tessellator tess;
    protected final ResourceLocation res;
    private final BakedArea pos;
    private final BakedArea tex;
    TextureLoader.PreScannedImageData preScanned;
    
    public BakedImageRender(final NodeVariableDouble varWidth, final NodeVariableDouble varHeight, final String res, final BakedArea pos, final BakedArea tex) {
        super(varWidth, varHeight);
        this.tess = new Tessellator(64);
        this.preScanned = null;
        this.res = new ResourceLocation(res);
        this.pos = pos;
        this.tex = tex;
    }
    
    @Override
    public void preLoad(final MinecraftDisplayerRenderer renderer) {
        super.preLoad(renderer);
        this.preScanned = TextureLoader.preScan(this.res);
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
        final BufferBuilder vb = this.tess.func_178180_c();
        vb.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        vb.func_181662_b(this.pos._x, this.pos._y + this.pos._h, 0.0).func_187315_a(this.tex._x, this.tex._y + this.tex._h).func_181675_d();
        vb.func_181662_b(this.pos._x + this.pos._w, this.pos._y + this.pos._h, 0.0).func_187315_a(this.tex._x + this.tex._w, this.tex._y + this.tex._h).func_181675_d();
        vb.func_181662_b(this.pos._x + this.pos._w, this.pos._y, 0.0).func_187315_a(this.tex._x + this.tex._w, this.tex._y).func_181675_d();
        vb.func_181662_b(this.pos._x, this.pos._y, 0.0).func_187315_a(this.tex._x, this.tex._y).func_181675_d();
        this.tess.func_78381_a();
    }
    
    public void bindTexture(final MinecraftDisplayerRenderer renderer) {
        if (this.preScanned != null) {
            this.preScanned.bind(renderer.textureManager);
        }
        else {
            TextureLoader.bindTexture(renderer.textureManager, this.res);
        }
    }
    
    @Override
    public String getLocation() {
        return this.res.toString();
    }
}
