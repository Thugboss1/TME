// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.fpg.side.client.verify;

import java.util.stream.Stream;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.block.properties.IProperty;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.texture.TextureMap;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.texture.TextureUtil;
import org.lwjgl.BufferUtils;
import org.rhino.fpg.side.client.util.RenderUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import org.rhino.fpg.common.network.message.MessageAlert;
import org.rhino.fpg.FairPlayGuardMod;
import java.util.Locale;
import com.google.gson.JsonElement;
import java.util.function.Consumer;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.concurrent.TimeUnit;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.client.resources.IReloadableResourceManager;
import org.rhino.fpg.common.Proxy;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import java.util.Arrays;
import java.nio.IntBuffer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;

public final class BlockOpacityVerifier
{
    private static BlockOpacityVerifier instance;
    private static final int ELEMENT_SCALE = 2;
    private static final int ELEMENT_SIZE = 16;
    private static final int ELEMENT_WIDTH = 96;
    private static final int ELEMENT_HEIGHT = 16;
    private static final int OFFSET_HEIGHT = 8;
    private final Minecraft minecraft;
    private final IBlockState[] blockStates;
    private final int gridWidth;
    private final int gridHeight;
    private final int gridRows;
    private final int gridColumns;
    private long nextTick;
    private FrameBufferObject framebuffer;
    private IntBuffer pixelBuffer;
    private int[] pixelValues;
    private boolean detected;
    private boolean shouldDisplay;
    
    public static BlockOpacityVerifier getInstance() {
        return BlockOpacityVerifier.instance;
    }
    
    public static void initialize() {
        BlockOpacityVerifier.instance = new BlockOpacityVerifier(Arrays.stream(new String[] { "minecraft:stone", "minecraft:sand", "minecraft:sandstone", "minecraft:dirt", "minecraft:cobblestone", "minecraft:end_stone", "minecraft:netherrack", "minecraft:soul_sand", "minecraft:end_stone" }).map(name -> Block.field_149771_c.func_82594_a((Object)new ResourceLocation(name))).filter(block -> block != Blocks.field_150350_a).flatMap(block -> block.func_176194_O().func_177619_a().stream()).distinct().toArray(IBlockState[]::new));
        if (OpenGlHelper.field_148823_f) {
            Proxy.registerEvents(BlockOpacityVerifier.instance);
        }
    }
    
    private BlockOpacityVerifier(final IBlockState[] blockStates) {
        this.minecraft = Minecraft.func_71410_x();
        this.nextTick = 0L;
        this.detected = false;
        this.shouldDisplay = false;
        this.blockStates = blockStates;
        this.gridColumns = 1;
        this.gridRows = this.blockStates.length;
        this.gridWidth = 96 * this.gridColumns;
        this.gridHeight = 16 * this.gridRows + 8;
        if (this.minecraft.func_110442_L() instanceof IReloadableResourceManager) {
            final IReloadableResourceManager rrm = (IReloadableResourceManager)this.minecraft.func_110442_L();
            rrm.func_110542_a(manager -> this.nextTick = 0L);
        }
    }
    
    @SubscribeEvent
    public void onRenderTickEvent(final TickEvent.RenderTickEvent event) {
        if (event.phase == TickEvent.Phase.END && this.minecraft.field_71441_e != null) {
            final long time = System.currentTimeMillis();
            if (time >= this.nextTick) {
                this.nextTick = time + TimeUnit.SECONDS.toMillis(10L);
                try {
                    if (this.framebuffer == null) {
                        this.createFBO();
                    }
                    this.updateFBO();
                    final int[] result = this.testFBO(150);
                    if (result != null) {
                        final JsonObject doc = new JsonObject();
                        JsonArray array = new JsonArray();
                        this.minecraft.field_71474_y.field_151453_l.forEach(array::add);
                        doc.add("resources", (JsonElement)array);
                        array = new JsonArray();
                        for (int i = 0; i < result.length; ++i) {
                            final int count = result[i];
                            if (count > 0) {
                                final JsonObject section = new JsonObject();
                                final IBlockState state = this.blockStates[i];
                                final JsonObject b = new JsonObject();
                                b.addProperty("id", state.func_177230_c().delegate.name().toString());
                                final JsonObject m = new JsonObject();
                                state.func_177228_b().forEach((key, value) -> m.addProperty(key.func_177701_a(), value.toString()));
                                b.add("meta", (JsonElement)m);
                                section.add("block", (JsonElement)b);
                                final JsonObject o = new JsonObject();
                                o.addProperty("pixels", (Number)count);
                                o.addProperty("level", String.format(Locale.US, "%.4f", count / 1536.0f));
                                section.add("opacity", (JsonElement)o);
                                array.add((JsonElement)section);
                            }
                        }
                        doc.add("detects", (JsonElement)array);
                        this.detected = true;
                        FairPlayGuardMod.getNetworkManager().getChannel().sendToServer((IMessage)new MessageAlert("xray_resources", doc.toString()));
                    }
                    else {
                        this.detected = false;
                    }
                }
                catch (final Exception ex) {}
            }
        }
    }
    
    @SubscribeEvent
    public void onConnectedToServer(final FMLNetworkEvent.ClientConnectedToServerEvent event) {
        this.detected = false;
        this.nextTick = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(1L);
    }
    
    @SubscribeEvent
    public void onOverlayRender(final RenderGameOverlayEvent.Post event) {
        if (this.shouldDisplay && event.getType() == RenderGameOverlayEvent.ElementType.ALL) {
            if (this.detected) {
                this.minecraft.field_71466_p.func_175063_a("x-ray detected!", (float)(event.getResolution().func_78326_a() / 2 + 5), (float)(event.getResolution().func_78328_b() / 2 + 5), -43691);
            }
            if (this.framebuffer != null) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.func_179144_i(this.framebuffer.framebufferTexture);
                RenderUtils.drawTexturedRect(0.0f, 0.0f, (float)(this.framebuffer.framebufferTextureWidth / 2), (float)(this.framebuffer.framebufferTextureHeight / 2), 0.0f, 0.0f, 1.0f, 1.0f);
            }
        }
    }
    
    private int[] testFBO(final int opacityLimit) {
        int[] result = null;
        final int width = this.framebuffer.framebufferWidth;
        final int height = this.framebuffer.framebufferHeight;
        final int size = width * height;
        if (this.pixelBuffer == null || this.pixelBuffer.capacity() != size) {
            this.pixelBuffer = BufferUtils.createIntBuffer(size);
            this.pixelValues = new int[size];
        }
        GlStateManager.func_187425_g(3333, 1);
        GlStateManager.func_187425_g(3317, 1);
        this.pixelBuffer.clear();
        GlStateManager.func_179144_i(this.framebuffer.framebufferTexture);
        GlStateManager.func_187433_a(3553, 0, 32993, 33639, this.pixelBuffer);
        this.pixelBuffer.get(this.pixelValues);
        TextureUtil.func_147953_a(this.pixelValues, width, height);
        final int elementLength = 1536;
        final int offsetLength = 768;
        if (countOpacityPixels(this.pixelValues, 0, offsetLength) > 0) {
            this.nextTick = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(3L);
            return null;
        }
        for (int i = 0; i < this.blockStates.length; ++i) {
            final int value = countOpacityPixels(this.pixelValues, 768 + elementLength * i, elementLength);
            if (value >= opacityLimit) {
                if (result == null) {
                    result = new int[this.blockStates.length];
                }
                result[i] = value;
            }
        }
        return result;
    }
    
    private static int countOpacityPixels(final int[] array, final int offset, final int len) {
        int counter = 0;
        for (int i = 0; i < len; ++i) {
            if ((array[offset + i] >> 24 & 0xFF) < 255) {
                ++counter;
            }
        }
        return counter;
    }
    
    private void createFBO() {
        final int lastFBO = GL11.glGetInteger(36006);
        GL11.glPushAttrib(2048);
        this.framebuffer = new FrameBufferObject(this.gridWidth, this.gridHeight, false);
        OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, lastFBO);
        GL11.glPopAttrib();
    }
    
    private void updateFBO() {
        final int lastFBO = GL11.glGetInteger(36006);
        GL11.glPushAttrib(2048);
        this.framebuffer.bindFramebuffer(false);
        this.framebuffer.framebufferClear(false);
        GL11.glMatrixMode(5889);
        GL11.glPushMatrix();
        GL11.glLoadIdentity();
        GL11.glViewport(0, 0, this.gridWidth, this.gridHeight);
        GL11.glOrtho(0.0, (double)this.gridWidth, (double)this.gridHeight, 0.0, 1000.0, 3000.0);
        GL11.glMatrixMode(5888);
        GL11.glPushMatrix();
        GL11.glLoadIdentity();
        GlStateManager.func_179137_b(0.0, 0.0, -2000.0);
        GlStateManager.func_179089_o();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179141_d();
        GlStateManager.func_179092_a(514, 1.0f);
        GlStateManager.func_179131_c(0.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179090_x();
        RenderUtils.drawRect(0.0f, 0.0f, 96.0f, 8.0f);
        GlStateManager.func_179098_w();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179109_b(0.0f, 8.0f, 0.0f);
        this.renderBlocks();
        GlStateManager.func_179092_a(516, 0.1f);
        GL11.glMatrixMode(5889);
        GL11.glPopMatrix();
        GL11.glMatrixMode(5888);
        GL11.glPopMatrix();
        OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, lastFBO);
        GL11.glPopAttrib();
    }
    
    private void renderBlocks() {
        final BlockRendererDispatcher blockRendererDispatcher = this.minecraft.func_175602_ab();
        final BlockModelShapes blockModelShapes = blockRendererDispatcher.func_175023_a();
        final RenderSide[] renderSides = RenderSide.values();
        for (int i = 0; i < this.blockStates.length; ++i) {
            final IBlockState state = this.blockStates[i];
            final IBakedModel model = blockModelShapes.func_178125_b(state);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(i % this.gridColumns * 96 + 8), (float)(i / this.gridColumns * 16 + 8), 0.0f);
            GlStateManager.func_179152_a(16.0f, 16.0f, 16.0f);
            GlStateManager.func_179098_w();
            this.minecraft.func_110434_K().func_110577_a(TextureMap.field_110575_b);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            for (int j = 0; j < renderSides.length; ++j) {
                final RenderSide renderSide = renderSides[j];
                final Vec3d direction = renderSide.getDirection();
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b((float)j, 0.0f, 0.0f);
                if (direction.field_72450_a != 0.0) {
                    GlStateManager.func_179114_b((float)direction.field_72450_a, 1.0f, 0.0f, 0.0f);
                }
                if (direction.field_72448_b != 0.0) {
                    GlStateManager.func_179114_b((float)direction.field_72448_b, 0.0f, 1.0f, 0.0f);
                }
                if (direction.field_72449_c != 0.0) {
                    GlStateManager.func_179114_b((float)direction.field_72449_c, 0.0f, 0.0f, 1.0f);
                }
                this.renderBlock(model, state);
                GlStateManager.func_179121_F();
            }
            GlStateManager.func_179121_F();
        }
    }
    
    private void renderBlock(final IBakedModel model, final IBlockState state) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        final long rand = MathHelper.func_180187_c(0, 0, 0);
        for (final EnumFacing facing : EnumFacing.values()) {
            final List<BakedQuad> quadList = model.func_188616_a(state, facing, rand);
            if (!quadList.isEmpty()) {
                this.renderQuadsFlat(buffer, quadList);
            }
        }
        final List<BakedQuad> quadList = model.func_188616_a(state, (EnumFacing)null, rand);
        if (!quadList.isEmpty()) {
            this.renderQuadsFlat(buffer, quadList);
        }
        tessellator.func_78381_a();
    }
    
    private void renderQuadsFlat(final BufferBuilder buffer, final List<BakedQuad> list) {
        for (int i = 0, j = list.size(); i < j; ++i) {
            final BakedQuad bakedquad = list.get(i);
            buffer.func_178981_a(bakedquad.func_178209_a());
            buffer.func_178978_a(1.0f, 1.0f, 1.0f, 4);
            buffer.func_178978_a(1.0f, 1.0f, 1.0f, 3);
            buffer.func_178978_a(1.0f, 1.0f, 1.0f, 2);
            buffer.func_178978_a(1.0f, 1.0f, 1.0f, 1);
            buffer.func_178962_a(0, 0, 0, 0);
            buffer.func_178987_a(-0.5, -0.5, -0.5);
        }
    }
    
    private enum RenderSide
    {
        FRONT(new Vec3d(0.0, 0.0, 0.0)), 
        LEFT(new Vec3d(0.0, 90.0, 0.0)), 
        BACK(new Vec3d(0.0, 180.0, 0.0)), 
        RIGHT(new Vec3d(0.0, -90.0, 0.0)), 
        UP(new Vec3d(-90.0, 0.0, 0.0)), 
        DOWN(new Vec3d(90.0, 0.0, 0.0));
        
        private final Vec3d direction;
        
        private RenderSide(final Vec3d direction) {
            this.direction = direction;
        }
        
        public Vec3d getDirection() {
            return this.direction;
        }
    }
    
    public class FrameBufferObject
    {
        public int framebufferTextureWidth;
        public int framebufferTextureHeight;
        public int framebufferWidth;
        public int framebufferHeight;
        public boolean useDepth;
        public int framebufferObject;
        public int framebufferTexture;
        public int depthBuffer;
        public float[] framebufferColor;
        public int framebufferFilter;
        
        public FrameBufferObject(final int width, final int height, final boolean useDepthIn) {
            this.useDepth = useDepthIn;
            this.framebufferObject = -1;
            this.framebufferTexture = -1;
            this.depthBuffer = -1;
            (this.framebufferColor = new float[4])[0] = 1.0f;
            this.framebufferColor[1] = 1.0f;
            this.framebufferColor[2] = 1.0f;
            this.framebufferColor[3] = 0.0f;
            this.createBindFramebuffer(width, height);
        }
        
        public void createBindFramebuffer(final int width, final int height) {
            GlStateManager.func_179126_j();
            if (this.framebufferObject >= 0) {
                this.deleteFramebuffer();
            }
            this.createFramebuffer(width, height);
            this.checkFramebufferComplete();
            OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, 0);
        }
        
        public void deleteFramebuffer() {
            this.unbindFramebufferTexture();
            this.unbindFramebuffer();
            if (this.depthBuffer > -1) {
                OpenGlHelper.func_153184_g(this.depthBuffer);
                this.depthBuffer = -1;
            }
            if (this.framebufferTexture > -1) {
                TextureUtil.func_147942_a(this.framebufferTexture);
                this.framebufferTexture = -1;
            }
            if (this.framebufferObject > -1) {
                OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, 0);
                OpenGlHelper.func_153174_h(this.framebufferObject);
                this.framebufferObject = -1;
            }
        }
        
        public void createFramebuffer(final int width, final int height) {
            this.framebufferWidth = width;
            this.framebufferHeight = height;
            this.framebufferTextureWidth = width;
            this.framebufferTextureHeight = height;
            this.framebufferObject = OpenGlHelper.func_153165_e();
            this.framebufferTexture = TextureUtil.func_110996_a();
            if (this.useDepth) {
                this.depthBuffer = OpenGlHelper.func_153185_f();
            }
            this.setFramebufferFilter(9728);
            GlStateManager.func_179144_i(this.framebufferTexture);
            GlStateManager.func_187419_a(3553, 0, 32856, this.framebufferTextureWidth, this.framebufferTextureHeight, 0, 6408, 5121, (IntBuffer)null);
            OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, this.framebufferObject);
            OpenGlHelper.func_153188_a(OpenGlHelper.field_153198_e, OpenGlHelper.field_153200_g, 3553, this.framebufferTexture, 0);
            if (this.useDepth) {
                OpenGlHelper.func_153176_h(OpenGlHelper.field_153199_f, this.depthBuffer);
                OpenGlHelper.func_153186_a(OpenGlHelper.field_153199_f, 33190, this.framebufferTextureWidth, this.framebufferTextureHeight);
                OpenGlHelper.func_153190_b(OpenGlHelper.field_153198_e, OpenGlHelper.field_153201_h, OpenGlHelper.field_153199_f, this.depthBuffer);
            }
            this.framebufferClear();
            this.unbindFramebufferTexture();
        }
        
        public void setFramebufferFilter(final int framebufferFilterIn) {
            this.framebufferFilter = framebufferFilterIn;
            GlStateManager.func_179144_i(this.framebufferTexture);
            GlStateManager.func_187421_b(3553, 10241, framebufferFilterIn);
            GlStateManager.func_187421_b(3553, 10240, framebufferFilterIn);
            GlStateManager.func_187421_b(3553, 10242, 10496);
            GlStateManager.func_187421_b(3553, 10243, 10496);
            GlStateManager.func_179144_i(0);
        }
        
        public void checkFramebufferComplete() {
            final int i = OpenGlHelper.func_153167_i(OpenGlHelper.field_153198_e);
            if (i == OpenGlHelper.field_153202_i) {
                return;
            }
            if (i == OpenGlHelper.field_153203_j) {
                throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT");
            }
            if (i == OpenGlHelper.field_153204_k) {
                throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT");
            }
            if (i == OpenGlHelper.field_153205_l) {
                throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUFFER");
            }
            if (i == OpenGlHelper.field_153206_m) {
                throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER");
            }
            throw new RuntimeException("glCheckFramebufferStatus returned unknown status:" + i);
        }
        
        public void bindFramebufferTexture() {
            GlStateManager.func_179144_i(this.framebufferTexture);
        }
        
        public void unbindFramebufferTexture() {
            GlStateManager.func_179144_i(0);
        }
        
        public void bindFramebuffer(final boolean p_147610_1_) {
            OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, this.framebufferObject);
            if (p_147610_1_) {
                GlStateManager.func_179083_b(0, 0, this.framebufferWidth, this.framebufferHeight);
            }
        }
        
        public void unbindFramebuffer() {
            OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, 0);
        }
        
        public void setFramebufferColor(final float red, final float green, final float blue, final float alpha) {
            this.framebufferColor[0] = red;
            this.framebufferColor[1] = green;
            this.framebufferColor[2] = blue;
            this.framebufferColor[3] = alpha;
        }
        
        public void framebufferRender(final int width, final int height) {
            this.framebufferRenderExt(width, height, true);
        }
        
        public void framebufferRenderExt(final int width, final int height, final boolean p_178038_3_) {
            GlStateManager.func_179135_a(true, true, true, false);
            GlStateManager.func_179097_i();
            GlStateManager.func_179132_a(false);
            GlStateManager.func_179128_n(5889);
            GlStateManager.func_179096_D();
            GlStateManager.func_179130_a(0.0, (double)width, (double)height, 0.0, 1000.0, 3000.0);
            GlStateManager.func_179128_n(5888);
            GlStateManager.func_179096_D();
            GlStateManager.func_179109_b(0.0f, 0.0f, -2000.0f);
            GlStateManager.func_179083_b(0, 0, width, height);
            GlStateManager.func_179098_w();
            GlStateManager.func_179140_f();
            GlStateManager.func_179118_c();
            if (p_178038_3_) {
                GlStateManager.func_179084_k();
                GlStateManager.func_179142_g();
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.bindFramebufferTexture();
            final float f = (float)width;
            final float f2 = (float)height;
            final float f3 = this.framebufferWidth / (float)this.framebufferTextureWidth;
            final float f4 = this.framebufferHeight / (float)this.framebufferTextureHeight;
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder bufferbuilder = tessellator.func_178180_c();
            bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
            bufferbuilder.func_181662_b(0.0, (double)f2, 0.0).func_187315_a(0.0, 0.0).func_181669_b(255, 255, 255, 255).func_181675_d();
            bufferbuilder.func_181662_b((double)f, (double)f2, 0.0).func_187315_a((double)f3, 0.0).func_181669_b(255, 255, 255, 255).func_181675_d();
            bufferbuilder.func_181662_b((double)f, 0.0, 0.0).func_187315_a((double)f3, (double)f4).func_181669_b(255, 255, 255, 255).func_181675_d();
            bufferbuilder.func_181662_b(0.0, 0.0, 0.0).func_187315_a(0.0, (double)f4).func_181669_b(255, 255, 255, 255).func_181675_d();
            tessellator.func_78381_a();
            this.unbindFramebufferTexture();
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179135_a(true, true, true, true);
        }
        
        public void framebufferClear() {
            this.framebufferClear(true);
        }
        
        public void framebufferClear(final boolean shouldBind) {
            if (shouldBind) {
                this.bindFramebuffer(true);
            }
            GlStateManager.func_179082_a(this.framebufferColor[0], this.framebufferColor[1], this.framebufferColor[2], this.framebufferColor[3]);
            int i = 16384;
            if (this.useDepth) {
                GlStateManager.func_179151_a(1.0);
                i |= 0x100;
            }
            GlStateManager.func_179086_m(i);
            if (shouldBind) {
                this.unbindFramebuffer();
            }
        }
    }
}
