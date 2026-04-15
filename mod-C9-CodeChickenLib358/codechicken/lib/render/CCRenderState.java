// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render;

import java.util.function.Supplier;
import net.minecraft.client.renderer.Tessellator;
import codechicken.lib.colour.ColourRGBA;
import codechicken.lib.colour.Colour;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import codechicken.lib.render.buffer.BakingVertexBuffer;
import java.util.Iterator;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import codechicken.lib.render.pipeline.IVertexOperation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import codechicken.lib.render.pipeline.attribute.LightCoordAttribute;
import codechicken.lib.render.pipeline.attribute.SideAttribute;
import codechicken.lib.render.pipeline.attribute.LightingAttribute;
import codechicken.lib.render.pipeline.attribute.ColourAttribute;
import codechicken.lib.render.pipeline.attribute.NormalAttribute;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import codechicken.lib.vec.Vertex5;
import codechicken.lib.lighting.LightMatrix;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.BufferBuilder;
import codechicken.lib.render.pipeline.CCRenderPipeline;
import codechicken.lib.render.pipeline.IVertexSource;
import codechicken.lib.lighting.LC;
import codechicken.lib.vec.Vector3;
import codechicken.lib.render.pipeline.VertexAttribute;

public class CCRenderState
{
    private static int nextOperationIndex;
    public final VertexAttribute<Vector3[]> normalAttrib;
    public final VertexAttribute<int[]> colourAttrib;
    public final VertexAttribute<int[]> lightingAttrib;
    public final VertexAttribute<int[]> sideAttrib;
    public final VertexAttribute<LC[]> lightCoordAttrib;
    private static final ThreadLocal<CCRenderState> instances;
    @Deprecated
    private static final CCRenderState bakingRenderState;
    public IVertexSource model;
    public int firstVertexIndex;
    public int lastVertexIndex;
    public int vertexIndex;
    public CCRenderPipeline pipeline;
    @SideOnly(Side.CLIENT)
    public BufferBuilder r;
    @SideOnly(Side.CLIENT)
    public VertexFormat fmt;
    public int baseColour;
    public int alphaOverride;
    public boolean computeLighting;
    public LightMatrix lightMatrix;
    public final Vertex5 vert;
    public final Vector3 normal;
    public int colour;
    public int brightness;
    public int side;
    public LC lc;
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite sprite;
    
    public static int registerOperation() {
        return CCRenderState.nextOperationIndex++;
    }
    
    public static int operationCount() {
        return CCRenderState.nextOperationIndex;
    }
    
    private CCRenderState() {
        this.normalAttrib = new NormalAttribute();
        this.colourAttrib = new ColourAttribute();
        this.lightingAttrib = new LightingAttribute();
        this.sideAttrib = new SideAttribute();
        this.lightCoordAttrib = new LightCoordAttribute();
        this.lightMatrix = new LightMatrix();
        this.vert = new Vertex5();
        this.normal = new Vector3();
        this.lc = new LC();
        this.pipeline = new CCRenderPipeline(this);
    }
    
    public static CCRenderState instance() {
        return CCRenderState.instances.get();
    }
    
    @Deprecated
    public static CCRenderState getBakingRenderState() {
        return CCRenderState.bakingRenderState;
    }
    
    public void reset() {
        this.model = null;
        this.pipeline.reset();
        this.computeLighting = true;
        final int n = -1;
        this.alphaOverride = n;
        this.baseColour = n;
    }
    
    public void preRenderWorld(final IBlockAccess world, final BlockPos pos) {
        this.reset();
        this.colour = -1;
        this.setBrightness(world, pos);
    }
    
    public void setPipeline(final IVertexOperation... ops) {
        this.pipeline.setPipeline(ops);
    }
    
    public void setPipeline(final IVertexSource model, final int start, final int end, final IVertexOperation... ops) {
        this.pipeline.reset();
        this.pipeline.forceFormatAttributes = false;
        this.setModel(model, start, end);
        this.pipeline.forceFormatAttributes = true;
        this.pipeline.setPipeline(ops);
    }
    
    public void bindModel(final IVertexSource model) {
        if (this.model != model) {
            this.model = model;
            this.pipeline.rebuild();
        }
    }
    
    public void setModel(final IVertexSource source) {
        this.setModel(source, 0, source.getVertices().length);
    }
    
    public void setModel(final IVertexSource source, final int start, final int end) {
        this.bindModel(source);
        this.setVertexRange(start, end);
    }
    
    public void setVertexRange(final int start, final int end) {
        this.firstVertexIndex = start;
        this.lastVertexIndex = end;
    }
    
    public void renderQuads(final List<BakedQuad> quads) {
        final BufferBuilder buffer = this.startDrawing(7, quads.get(0).getFormat());
        for (final BakedQuad quad : quads) {
            buffer.func_178981_a(quad.func_178209_a());
        }
        this.draw();
    }
    
    public void render(final IVertexOperation... ops) {
        this.setPipeline(ops);
        this.render();
    }
    
    public void render() {
        final Vertex5[] verts = this.model.getVertices();
        this.vertexIndex = this.firstVertexIndex;
        while (this.vertexIndex < this.lastVertexIndex) {
            this.model.prepareVertex(this);
            this.vert.set(verts[this.vertexIndex]);
            this.runPipeline();
            this.writeVert();
            ++this.vertexIndex;
        }
    }
    
    public void runPipeline() {
        this.pipeline.operate();
    }
    
    public void writeVert() {
        if (this.r instanceof BakingVertexBuffer) {
            ((BakingVertexBuffer)this.r).setSprite(this.sprite);
        }
        for (int e = 0; e < this.fmt.func_177345_h(); ++e) {
            final VertexFormatElement fmte = this.fmt.func_177348_c(e);
            switch (fmte.func_177375_c()) {
                case POSITION: {
                    this.r.func_181662_b(this.vert.vec.x, this.vert.vec.y, this.vert.vec.z);
                    break;
                }
                case UV: {
                    if (fmte.func_177369_e() == 0) {
                        this.r.func_187315_a(this.vert.uv.u, this.vert.uv.v);
                        break;
                    }
                    this.r.func_187314_a(this.brightness >> 16 & 0xFFFF, this.brightness & 0xFFFF);
                    break;
                }
                case COLOR: {
                    if (this.r.isColorDisabled()) {
                        this.r.func_181667_k();
                        break;
                    }
                    this.r.func_181669_b(this.colour >>> 24, this.colour >> 16 & 0xFF, this.colour >> 8 & 0xFF, (this.alphaOverride >= 0) ? this.alphaOverride : (this.colour & 0xFF));
                    break;
                }
                case NORMAL: {
                    this.r.func_181663_c((float)this.normal.x, (float)this.normal.y, (float)this.normal.z);
                    break;
                }
                case PADDING: {
                    break;
                }
                default: {
                    throw new UnsupportedOperationException("Generic vertex format element");
                }
            }
        }
        this.r.func_181675_d();
    }
    
    public void pushColour() {
        GlStateManager.func_179131_c((this.colour >>> 24) / 255.0f, (this.colour >> 16 & 0xFF) / 255.0f, (this.colour >> 8 & 0xFF) / 255.0f, ((this.alphaOverride >= 0) ? this.alphaOverride : (this.colour & 0xFF)) / 255.0f);
    }
    
    public void setBrightness(final IBlockAccess world, final BlockPos pos) {
        this.brightness = world.func_180495_p(pos).func_185889_a(world, pos);
    }
    
    public void pullLightmap() {
        this.brightness = ((int)OpenGlHelper.lastBrightnessY << 16 | (int)OpenGlHelper.lastBrightnessX);
    }
    
    public void pushLightmap() {
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)(this.brightness & 0xFFFF), (float)(this.brightness >>> 16));
    }
    
    public void setFluidColour(final FluidStack fluidStack) {
        this.setFluidColour(fluidStack, 255);
    }
    
    public void setFluidColour(final FluidStack fluidStack, final int alpha) {
        this.baseColour = (fluidStack.getFluid().getColor(fluidStack) << 8 | alpha);
    }
    
    public void setColour(final Colour colour) {
        this.colour = colour.rgba();
    }
    
    public ColourRGBA getColour() {
        return new ColourRGBA(this.colour);
    }
    
    @SideOnly(Side.CLIENT)
    public BufferBuilder startDrawing(final int mode, final VertexFormat format) {
        final BufferBuilder r = Tessellator.func_178181_a().func_178180_c();
        r.func_181668_a(mode, format);
        this.bind(r);
        return r;
    }
    
    @SideOnly(Side.CLIENT)
    public BufferBuilder startDrawing(final int mode, final VertexFormat format, final BufferBuilder buffer) {
        buffer.func_181668_a(mode, format);
        this.bind(buffer);
        return buffer;
    }
    
    @SideOnly(Side.CLIENT)
    public void bind(final BufferBuilder r) {
        this.r = r;
        this.fmt = r.func_178973_g();
    }
    
    @SideOnly(Side.CLIENT)
    public BufferBuilder getBuffer() {
        return this.r;
    }
    
    @SideOnly(Side.CLIENT)
    public VertexFormat getVertexFormat() {
        return this.fmt;
    }
    
    public void draw() {
        Tessellator.func_178181_a().func_78381_a();
    }
    
    public boolean isDrawing() {
        if (this.r != null) {
            return this.r.field_179010_r;
        }
        return Tessellator.func_178181_a().func_178180_c().field_179010_r;
    }
    
    static {
        instances = ThreadLocal.withInitial((Supplier<? extends CCRenderState>)CCRenderState::new);
        bakingRenderState = new CCRenderState();
    }
}
