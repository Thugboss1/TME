// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.client.renderer;

import org.lwjgl.util.vector.ReadableVector3f;
import java.nio.IntBuffer;
import net.minecraft.client.renderer.texture.TextureUtil;
import java.nio.ByteBuffer;
import java.io.InputStream;
import net.minecraft.client.resources.IResource;
import org.apache.commons.io.IOUtils;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;
import li.cil.scannable.client.ScanManager;
import li.cil.scannable.common.config.Settings;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import li.cil.scannable.integration.optifine.ProxyOptiFine;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.util.math.Vec3d;
import li.cil.scannable.common.Scannable;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.Minecraft;
import org.lwjgl.BufferUtils;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;
import org.lwjgl.util.vector.Matrix4f;
import java.nio.FloatBuffer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public enum ScannerRenderer
{
    INSTANCE;
    
    private static final ResourceLocation SCANNER_VERTEX_SHADER_LOCATION;
    private static final ResourceLocation SCANNER_FRAGMENT_SHADER_LOCATION;
    private static final ResourceLocation COPY_VERTEX_SHADER_LOCATION;
    private static final ResourceLocation COPY_FRAGMENT_SHADER_LOCATION;
    private int vertexShader;
    private int fragmentShader;
    private int shaderProgram;
    private int camPosUniform;
    private int centerUniform;
    private int radiusUniform;
    private int zNearUniform;
    private int zFarUniform;
    private int aspectUniform;
    private int copyVertexShader;
    private int copyFragmentShader;
    private int copyShaderProgram;
    private Mode mode;
    private int framebufferObject;
    private int framebufferDepthTexture;
    private int copyFramebufferObject;
    private int copyFramebufferDepthTexture;
    private final FloatBuffer float1Buffer;
    private final FloatBuffer float3Buffer;
    private final FloatBuffer float16Buffer;
    private final Matrix4f projectionMatrix;
    private final Matrix4f modelViewMatrix;
    private final Matrix4f mvpMatrix;
    private final Vector4f tempCorner;
    private final Vector3f topLeft;
    private final Vector3f topRight;
    private final Vector3f bottomLeft;
    private final Vector3f bottomRight;
    public static final Vector4f CORNER_TOP_LEFT;
    public static final Vector4f CORNER_TOP_RIGHT;
    public static final Vector4f CORNER_BOTTOM_LEFT;
    public static final Vector4f CORNER_BOTTOM_RIGHT;
    private long currentStart;
    
    private ScannerRenderer() {
        this.float1Buffer = BufferUtils.createFloatBuffer(1);
        this.float3Buffer = BufferUtils.createFloatBuffer(3);
        this.float16Buffer = BufferUtils.createFloatBuffer(16);
        this.projectionMatrix = new Matrix4f();
        this.modelViewMatrix = new Matrix4f();
        this.mvpMatrix = new Matrix4f();
        this.tempCorner = new Vector4f();
        this.topLeft = new Vector3f();
        this.topRight = new Vector3f();
        this.bottomLeft = new Vector3f();
        this.bottomRight = new Vector3f();
        this.currentStart = -1L;
    }
    
    public void init() {
        final IResourceManager resourceManager = Minecraft.func_71410_x().func_110442_L();
        this.reloadShaders(resourceManager);
        if (resourceManager instanceof IReloadableResourceManager) {
            ((IReloadableResourceManager)resourceManager).func_110542_a(this::reloadShaders);
        }
    }
    
    private void reloadShaders(final IResourceManager resourceManager) {
        try {
            this.deleteShader();
            this.vertexShader = loadShader(resourceManager, 35633, ScannerRenderer.SCANNER_VERTEX_SHADER_LOCATION);
            this.fragmentShader = loadShader(resourceManager, 35632, ScannerRenderer.SCANNER_FRAGMENT_SHADER_LOCATION);
            this.shaderProgram = linkProgram(this.vertexShader, this.fragmentShader);
            this.camPosUniform = OpenGlHelper.func_153194_a(this.shaderProgram, (CharSequence)"camPos");
            this.centerUniform = OpenGlHelper.func_153194_a(this.shaderProgram, (CharSequence)"center");
            this.radiusUniform = OpenGlHelper.func_153194_a(this.shaderProgram, (CharSequence)"radius");
            this.zNearUniform = OpenGlHelper.func_153194_a(this.shaderProgram, (CharSequence)"zNear");
            this.zFarUniform = OpenGlHelper.func_153194_a(this.shaderProgram, (CharSequence)"zFar");
            this.aspectUniform = OpenGlHelper.func_153194_a(this.shaderProgram, (CharSequence)"aspect");
            this.copyVertexShader = loadShader(resourceManager, 35633, ScannerRenderer.COPY_VERTEX_SHADER_LOCATION);
            this.copyFragmentShader = loadShader(resourceManager, 35632, ScannerRenderer.COPY_FRAGMENT_SHADER_LOCATION);
            this.copyShaderProgram = linkProgram(this.copyVertexShader, this.copyFragmentShader);
        }
        catch (final Exception e) {
            this.deleteShader();
            Scannable.getLog().error("Failed loading shader.", (Throwable)e);
        }
    }
    
    public void ping(final Vec3d pos) {
        if (this.shaderProgram == 0) {
            return;
        }
        if (!OpenGlHelper.func_148822_b()) {
            return;
        }
        this.currentStart = System.currentTimeMillis();
        OpenGlHelper.func_153161_d(this.shaderProgram);
        final Minecraft mc = Minecraft.func_71410_x();
        final Framebuffer framebuffer = mc.func_147110_a();
        this.setUniform(this.aspectUniform, framebuffer.field_147622_a / (float)framebuffer.field_147620_b);
        this.setUniform(this.zNearUniform, 0.05f);
        this.setUniform(this.zFarUniform, (float)(mc.field_71474_y.field_151451_c * 16));
        this.setUniform(this.centerUniform, pos);
        OpenGlHelper.func_153161_d(0);
    }
    
    @SubscribeEvent
    public void onPreWorldRender(final TickEvent.RenderTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            this.preRender();
        }
    }
    
    @SubscribeEvent
    public void onWorldRender(final RenderWorldLastEvent event) {
        final boolean isRenderingEffect = this.framebufferDepthTexture != 0;
        if (isRenderingEffect) {
            final boolean isUsingShaders = ProxyOptiFine.INSTANCE.isShaderPackLoaded();
            if (isUsingShaders) {
                this.copyDepthTexture();
            }
            else {
                this.render(event.getPartialTicks());
            }
        }
    }
    
    @SubscribeEvent
    public void onPreRenderGameOverlay(final RenderGameOverlayEvent.Pre event) {
        final boolean isRenderingEffect = this.framebufferDepthTexture != 0;
        if (event.getType() == RenderGameOverlayEvent.ElementType.ALL && isRenderingEffect) {
            final boolean isUsingShaders = ProxyOptiFine.INSTANCE.isShaderPackLoaded();
            if (isUsingShaders) {
                GlStateManager.func_179128_n(5889);
                GlStateManager.func_179094_E();
                GlStateManager.func_179128_n(5888);
                GlStateManager.func_179094_E();
                Minecraft.func_71410_x().field_71460_t.func_78479_a(event.getPartialTicks(), 2);
                this.render(event.getPartialTicks());
                GlStateManager.func_179128_n(5889);
                GlStateManager.func_179121_F();
                GlStateManager.func_179128_n(5888);
                GlStateManager.func_179121_F();
            }
        }
    }
    
    private void preRender() {
        if (this.currentStart < 0L) {
            return;
        }
        if (this.shaderProgram == 0) {
            return;
        }
        if (!OpenGlHelper.func_148822_b()) {
            return;
        }
        final Minecraft mc = Minecraft.func_71410_x();
        final World world = (World)mc.field_71441_e;
        if (world == null) {
            return;
        }
        if (ProxyOptiFine.INSTANCE.isShaderPackLoaded()) {
            this.mode = Mode.OPTIFINE;
        }
        else if (this.mode == Mode.OPTIFINE || this.mode == null) {
            this.mode = (Settings.injectDepthTexture ? Mode.INJECT : Mode.RENDER);
        }
        final Framebuffer framebuffer = mc.func_147110_a();
        final int adjustedDuration = ScanManager.computeScanGrowthDuration();
        if (this.framebufferDepthTexture == 0) {
            if (adjustedDuration > (int)(System.currentTimeMillis() - this.currentStart)) {
                this.installDepthTexture(framebuffer);
            }
        }
        else if (adjustedDuration < (int)(System.currentTimeMillis() - this.currentStart)) {
            this.uninstallDepthTexture(framebuffer);
            this.currentStart = -1L;
        }
        else if (this.mode == Mode.INJECT && GL11.glGetError() != 0) {
            Scannable.getLog().info("Huh, looks like our injected depth texture broke something maybe? Falling back to re-rendering.");
            this.uninstallDepthTexture(framebuffer);
            this.mode = Mode.RENDER;
            this.installDepthTexture(framebuffer);
        }
    }
    
    private void copyDepthTexture() {
        final Minecraft mc = Minecraft.func_71410_x();
        final Framebuffer framebuffer = mc.func_147110_a();
        final int oldFramebuffer = GlStateManager.func_187397_v(36006);
        OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, this.copyFramebufferObject);
        final int width = framebuffer.field_147622_a;
        final int height = framebuffer.field_147620_b;
        GlStateManager.func_179144_i(this.framebufferDepthTexture);
        final int oldProgram = GlStateManager.func_187397_v(35725);
        OpenGlHelper.func_153161_d(this.copyShaderProgram);
        this.setupMatrices(width, height);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(0.0, (double)height, 0.0).func_187315_a(0.0, 0.0).func_181675_d();
        buffer.func_181662_b((double)width, (double)height, 0.0).func_187315_a(1.0, 0.0).func_181675_d();
        buffer.func_181662_b((double)width, 0.0, 0.0).func_187315_a(1.0, 1.0).func_181675_d();
        buffer.func_181662_b(0.0, 0.0, 0.0).func_187315_a(0.0, 1.0).func_181675_d();
        tessellator.func_78381_a();
        this.restoreMatrices();
        OpenGlHelper.func_153161_d(oldProgram);
        GlStateManager.func_179144_i(0);
        OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, oldFramebuffer);
    }
    
    private void render(final float partialTicks) {
        final Minecraft mc = Minecraft.func_71410_x();
        final World world = (World)mc.field_71441_e;
        if (world == null) {
            return;
        }
        final Entity viewer = mc.func_175606_aa();
        if (viewer == null) {
            return;
        }
        final Framebuffer framebuffer = mc.func_147110_a();
        final int adjustedDuration = ScanManager.computeScanGrowthDuration();
        if (this.mode == Mode.RENDER) {
            final int oldFramebuffer = GlStateManager.func_187397_v(36006);
            OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, this.framebufferObject);
            GlStateManager.func_179086_m(256);
            GlStateManager.func_179090_x();
            mc.field_71438_f.func_174977_a(BlockRenderLayer.SOLID, (double)partialTicks, 0, viewer);
            mc.field_71438_f.func_174977_a(BlockRenderLayer.CUTOUT_MIPPED, (double)partialTicks, 0, viewer);
            GlStateManager.func_179098_w();
            OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, oldFramebuffer);
        }
        this.setupCorners();
        GlStateManager.func_179094_E();
        GlStateManager.func_179123_a();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 1);
        final int width = framebuffer.field_147622_a;
        final int height = framebuffer.field_147620_b;
        final float radius = ScanManager.computeRadius(this.currentStart, (float)adjustedDuration);
        if (this.copyFramebufferDepthTexture != 0) {
            GlStateManager.func_179144_i(this.copyFramebufferDepthTexture);
        }
        else {
            if (this.mode == Mode.INJECT) {
                if (framebuffer.isStencilEnabled()) {
                    OpenGlHelper.func_153190_b(OpenGlHelper.field_153198_e, 36096, OpenGlHelper.field_153199_f, framebuffer.field_147624_h);
                    OpenGlHelper.func_153190_b(OpenGlHelper.field_153198_e, 36128, OpenGlHelper.field_153199_f, framebuffer.field_147624_h);
                }
                else {
                    OpenGlHelper.func_153190_b(OpenGlHelper.field_153198_e, OpenGlHelper.field_153201_h, OpenGlHelper.field_153199_f, framebuffer.field_147624_h);
                }
            }
            GlStateManager.func_179144_i(this.framebufferDepthTexture);
        }
        final int oldProgram = GlStateManager.func_187397_v(35725);
        OpenGlHelper.func_153161_d(this.shaderProgram);
        this.setUniform(this.camPosUniform, viewer.func_174824_e(partialTicks));
        this.setUniform(this.radiusUniform, radius);
        this.setupMatrices(width, height);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        buffer.func_181662_b(0.0, (double)height, 0.0).func_187315_a(0.0, 0.0).func_181663_c(this.bottomLeft.x, this.bottomLeft.y, this.bottomLeft.z).func_181675_d();
        buffer.func_181662_b((double)width, (double)height, 0.0).func_187315_a(1.0, 0.0).func_181663_c(this.bottomRight.x, this.bottomRight.y, this.bottomRight.z).func_181675_d();
        buffer.func_181662_b((double)width, 0.0, 0.0).func_187315_a(1.0, 1.0).func_181663_c(this.topRight.x, this.topRight.y, this.topRight.z).func_181675_d();
        buffer.func_181662_b(0.0, 0.0, 0.0).func_187315_a(0.0, 1.0).func_181663_c(this.topLeft.x, this.topLeft.y, this.topLeft.z).func_181675_d();
        tessellator.func_78381_a();
        this.restoreMatrices();
        OpenGlHelper.func_153161_d(oldProgram);
        GlStateManager.func_179144_i(0);
        if (this.mode == Mode.INJECT && this.copyFramebufferDepthTexture == 0) {
            if (framebuffer.isStencilEnabled()) {
                OpenGlHelper.func_153188_a(OpenGlHelper.field_153198_e, 33306, 3553, this.framebufferDepthTexture, 0);
            }
            else {
                OpenGlHelper.func_153188_a(OpenGlHelper.field_153198_e, OpenGlHelper.field_153201_h, 3553, this.framebufferDepthTexture, 0);
            }
        }
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179099_b();
        GlStateManager.func_179121_F();
    }
    
    private static int loadShader(final IResourceManager resourceManager, final int type, final ResourceLocation location) throws Exception {
        final int shader = OpenGlHelper.func_153195_b(type);
        compileShader(resourceManager, shader, location);
        return shader;
    }
    
    private static void compileShader(final IResourceManager resourceManager, final int shader, final ResourceLocation location) throws Exception {
        final IResource resource = resourceManager.func_110536_a(location);
        try (final InputStream stream = resource.func_110527_b()) {
            final byte[] bytes = IOUtils.toByteArray(stream);
            final ByteBuffer buffer = BufferUtils.createByteBuffer(bytes.length);
            buffer.put(bytes);
            buffer.rewind();
            OpenGlHelper.func_153169_a(shader, buffer);
        }
        OpenGlHelper.func_153170_c(shader);
        if (OpenGlHelper.func_153157_c(shader, 35713) == 0) {
            throw new Exception(OpenGlHelper.func_153158_d(shader, 4096));
        }
    }
    
    private static int linkProgram(final int vertexShader, final int fragmentShader) throws Exception {
        final int program = OpenGlHelper.func_153183_d();
        if (vertexShader > 0) {
            OpenGlHelper.func_153178_b(program, vertexShader);
        }
        OpenGlHelper.func_153178_b(program, fragmentShader);
        OpenGlHelper.func_153179_f(program);
        if (OpenGlHelper.func_153175_a(program, 35714) == 0) {
            throw new Exception(OpenGlHelper.func_153166_e(program, 4096));
        }
        return program;
    }
    
    private void deleteShader() {
        if (this.shaderProgram != 0) {
            OpenGlHelper.func_153187_e(this.shaderProgram);
            this.shaderProgram = 0;
        }
        if (this.vertexShader != 0) {
            OpenGlHelper.func_153180_a(this.vertexShader);
            this.vertexShader = 0;
        }
        if (this.fragmentShader != 0) {
            OpenGlHelper.func_153180_a(this.fragmentShader);
            this.fragmentShader = 0;
        }
        if (this.copyShaderProgram != 0) {
            OpenGlHelper.func_153187_e(this.copyShaderProgram);
            this.copyShaderProgram = 0;
        }
        if (this.copyVertexShader != 0) {
            OpenGlHelper.func_153180_a(this.copyVertexShader);
            this.copyVertexShader = 0;
        }
        if (this.copyFragmentShader != 0) {
            OpenGlHelper.func_153180_a(this.copyFragmentShader);
            this.copyFragmentShader = 0;
        }
    }
    
    private void installDepthTexture(final Framebuffer framebuffer) {
        final int oldFramebuffer = GlStateManager.func_187397_v(36006);
        switch (this.mode) {
            case INJECT: {
                this.framebufferObject = framebuffer.field_147616_f;
                if (framebuffer.isStencilEnabled()) {
                    this.framebufferDepthTexture = this.createTexture(framebuffer.field_147622_a, framebuffer.field_147620_b, 35056, 34041, 34042);
                    OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, this.framebufferObject);
                    OpenGlHelper.func_153188_a(OpenGlHelper.field_153198_e, 33306, 3553, this.framebufferDepthTexture, 0);
                    break;
                }
                this.framebufferDepthTexture = this.createTexture(framebuffer.field_147622_a, framebuffer.field_147620_b, 33190, 6402, 5125);
                OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, this.framebufferObject);
                OpenGlHelper.func_153188_a(OpenGlHelper.field_153198_e, OpenGlHelper.field_153201_h, 3553, this.framebufferDepthTexture, 0);
                break;
            }
            case RENDER: {
                this.framebufferObject = OpenGlHelper.func_153165_e();
                this.framebufferDepthTexture = this.createTexture(framebuffer.field_147622_a, framebuffer.field_147620_b, 33190, 6402, 5125);
                OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, this.framebufferObject);
                OpenGlHelper.func_153188_a(OpenGlHelper.field_153198_e, OpenGlHelper.field_153201_h, 3553, this.framebufferDepthTexture, 0);
                break;
            }
            case OPTIFINE: {
                this.framebufferDepthTexture = ProxyOptiFine.INSTANCE.getDepthTexture();
                this.copyFramebufferObject = OpenGlHelper.func_153165_e();
                this.copyFramebufferDepthTexture = this.createTexture(framebuffer.field_147622_a, framebuffer.field_147620_b, 33326, 6403, 5121);
                OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, this.copyFramebufferObject);
                OpenGlHelper.func_153188_a(OpenGlHelper.field_153198_e, OpenGlHelper.field_153200_g, 3553, this.copyFramebufferDepthTexture, 0);
                break;
            }
        }
        OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, oldFramebuffer);
    }
    
    private void uninstallDepthTexture(final Framebuffer framebuffer) {
        switch (this.mode) {
            case INJECT: {
                if (framebuffer.isStencilEnabled()) {
                    OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, this.framebufferObject);
                    OpenGlHelper.func_153190_b(OpenGlHelper.field_153198_e, 36096, OpenGlHelper.field_153199_f, framebuffer.field_147624_h);
                    OpenGlHelper.func_153190_b(OpenGlHelper.field_153198_e, 36128, OpenGlHelper.field_153199_f, framebuffer.field_147624_h);
                }
                else {
                    OpenGlHelper.func_153171_g(OpenGlHelper.field_153198_e, this.framebufferObject);
                    OpenGlHelper.func_153190_b(OpenGlHelper.field_153198_e, OpenGlHelper.field_153201_h, OpenGlHelper.field_153199_f, framebuffer.field_147624_h);
                }
                TextureUtil.func_147942_a(this.framebufferDepthTexture);
                break;
            }
            case RENDER: {
                OpenGlHelper.func_153174_h(this.framebufferObject);
                TextureUtil.func_147942_a(this.framebufferDepthTexture);
                break;
            }
            case OPTIFINE: {
                OpenGlHelper.func_153174_h(this.copyFramebufferObject);
                TextureUtil.func_147942_a(this.copyFramebufferDepthTexture);
                break;
            }
        }
        this.framebufferObject = 0;
        this.framebufferDepthTexture = 0;
        this.copyFramebufferObject = 0;
        this.copyFramebufferDepthTexture = 0;
    }
    
    private int createTexture(final int width, final int height, final int internalFormat, final int format, final int type) {
        final int texture = TextureUtil.func_110996_a();
        GlStateManager.func_179144_i(texture);
        GlStateManager.func_187421_b(3553, 10242, 10497);
        GlStateManager.func_187421_b(3553, 10243, 10497);
        GlStateManager.func_187421_b(3553, 10241, 9728);
        GlStateManager.func_187421_b(3553, 10240, 9728);
        GlStateManager.func_187421_b(3553, 34891, 6409);
        GlStateManager.func_187421_b(3553, 34893, 515);
        GlStateManager.func_187419_a(3553, 0, internalFormat, width, height, 0, format, type, (IntBuffer)null);
        GlStateManager.func_179144_i(0);
        return texture;
    }
    
    private void setupCorners() {
        this.getMatrix(2983, this.projectionMatrix);
        this.getMatrix(2982, this.modelViewMatrix);
        Matrix4f.mul(this.projectionMatrix, this.modelViewMatrix, this.mvpMatrix);
        this.mvpMatrix.invert();
        this.setupCorner(ScannerRenderer.CORNER_TOP_LEFT, this.topLeft);
        this.setupCorner(ScannerRenderer.CORNER_TOP_RIGHT, this.topRight);
        this.setupCorner(ScannerRenderer.CORNER_BOTTOM_LEFT, this.bottomLeft);
        this.setupCorner(ScannerRenderer.CORNER_BOTTOM_RIGHT, this.bottomRight);
    }
    
    private void setupCorner(final Vector4f corner, final Vector3f into) {
        Matrix4f.transform(this.mvpMatrix, corner, this.tempCorner);
        this.tempCorner.scale(1.0f / this.tempCorner.w);
        into.set((ReadableVector3f)this.tempCorner);
        into.normalise();
    }
    
    private void setupMatrices(final int width, final int height) {
        GlStateManager.func_179128_n(5889);
        GlStateManager.func_179094_E();
        GlStateManager.func_179096_D();
        GlStateManager.func_179130_a(0.0, (double)width, (double)height, 0.0, 1000.0, 3000.0);
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179094_E();
        GlStateManager.func_179096_D();
        GlStateManager.func_179109_b(0.0f, 0.0f, -2000.0f);
        GlStateManager.func_179083_b(0, 0, width, height);
    }
    
    private void restoreMatrices() {
        GlStateManager.func_179128_n(5889);
        GlStateManager.func_179121_F();
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179121_F();
    }
    
    private void getMatrix(final int matrix, final Matrix4f into) {
        this.float16Buffer.position(0);
        GlStateManager.func_179111_a(matrix, this.float16Buffer);
        this.float16Buffer.position(0);
        into.load(this.float16Buffer);
    }
    
    private void setUniform(final int uniform, final float value) {
        this.float1Buffer.clear();
        this.float1Buffer.put(value);
        this.float1Buffer.rewind();
        OpenGlHelper.func_153168_a(uniform, this.float1Buffer);
    }
    
    private void setUniform(final int uniform, final Vec3d value) {
        this.float3Buffer.clear();
        this.float3Buffer.put((float)value.field_72450_a);
        this.float3Buffer.put((float)value.field_72448_b);
        this.float3Buffer.put((float)value.field_72449_c);
        this.float3Buffer.rewind();
        OpenGlHelper.func_153191_c(uniform, this.float3Buffer);
    }
    
    static {
        SCANNER_VERTEX_SHADER_LOCATION = new ResourceLocation("scannable", "shaders/scanner.vsh");
        SCANNER_FRAGMENT_SHADER_LOCATION = new ResourceLocation("scannable", "shaders/scanner.fsh");
        COPY_VERTEX_SHADER_LOCATION = new ResourceLocation("scannable", "shaders/copy.vsh");
        COPY_FRAGMENT_SHADER_LOCATION = new ResourceLocation("scannable", "shaders/copy.fsh");
        CORNER_TOP_LEFT = new Vector4f(-1.0f, 1.0f, 1.0f, 1.0f);
        CORNER_TOP_RIGHT = new Vector4f(1.0f, 1.0f, 1.0f, 1.0f);
        CORNER_BOTTOM_LEFT = new Vector4f(-1.0f, -1.0f, 1.0f, 1.0f);
        CORNER_BOTTOM_RIGHT = new Vector4f(1.0f, -1.0f, 1.0f, 1.0f);
    }
    
    private enum Mode
    {
        INJECT, 
        RENDER, 
        OPTIFINE;
    }
}
