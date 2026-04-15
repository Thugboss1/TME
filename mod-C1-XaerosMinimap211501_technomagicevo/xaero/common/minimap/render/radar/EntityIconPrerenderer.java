// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.render.radar;

import net.minecraft.client.renderer.entity.RenderLivingBase;
import xaero.common.minimap.render.radar.custom.EntityIconCustomRenderer;
import java.util.Iterator;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import xaero.common.core.IXaeroMinimapModelRenderer;
import net.minecraft.client.model.ModelQuadruped;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.EntityList;
import net.minecraft.client.Minecraft;
import xaero.common.minimap.render.radar.resource.EntityIconModelConfig;
import xaero.common.minimap.render.MinimapRendererHelper;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.Entity;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableList;
import xaero.common.misc.Misc;
import java.nio.IntBuffer;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import xaero.common.exception.OpenGLException;
import java.lang.reflect.Field;
import java.util.List;
import net.minecraft.client.renderer.entity.Render;
import xaero.common.graphics.ImprovedFramebuffer;
import java.util.ArrayList;
import net.minecraft.client.model.ModelRenderer;

public class EntityIconPrerenderer
{
    private static final ModelRenderer[] ONE_RENDERER_ARRAY;
    private static final Object[] ONE_OBJECT_ARRAY;
    private static final boolean TEST_ALL_FIELDS = false;
    private static ArrayList<String> failedFields;
    private ImprovedFramebuffer modelRenderFramebuffer;
    private ImprovedFramebuffer iconRenderFramebuffer;
    private ImprovedFramebuffer iconScaleFramebuffer;
    private EntityIconModelPartsRenderer entityModelPartsRenderer;
    private ResolvedFieldModelPartsRenderer modelPartsFieldResolverListener;
    private ResolvedFieldModelRootPathListener resolvedFieldModelRootPathListener;
    private LivingEntityRotationResetter livingEntityRotationResetter;
    public static boolean DETECTING_MODEL_RENDERS;
    private Render modelRenderDetectionEntityRenderer;
    private Class<?> modelRenderDetectionEntityModelClass;
    private List<ModelRenderDetectionElement> modelRenderDetectionList;
    private ModelRenderDetectionElement lastModelRenderDetected;
    private Field blendStateField;
    private Field colorMaskStateField;
    private Field depthStateField;
    private Field blendStateSrcFactorField;
    private Field blendStateDestFactorField;
    private Field blendStateAlphaSrcFactorField;
    private Field blendStateAlphaDestFactorField;
    private Field colorMaskStateRedField;
    private Field colorMaskStateGreenField;
    private Field colorMaskStateBlueField;
    private Field colorMaskStateAlphaField;
    private Field depthStateFuncField;
    private Field depthStateMaskField;
    private Field depthStateTestField;
    private Field booleanStateCurrentStateField;
    private Field cullStateField;
    private Field cullStateEnabledField;
    private Field cullStateModeField;
    private Field textureStatesField;
    private Field textureStateIdField;
    private Field activeTextureField;
    private Field colorStateField;
    private Field colorStateRedField;
    private Field colorStateGreenField;
    private Field colorStateBlueField;
    private Field colorStateAlphaField;
    
    public EntityIconPrerenderer() {
        this.modelRenderFramebuffer = new ImprovedFramebuffer(512, 512, true);
        OpenGLException.checkGLError();
        this.iconRenderFramebuffer = new ImprovedFramebuffer(512, 512, false);
        OpenGLException.checkGLError();
        this.iconScaleFramebuffer = new ImprovedFramebuffer(64, 64, false);
        OpenGLException.checkGLError();
        GlStateManager.func_179150_h(this.iconScaleFramebuffer.getFramebufferTexture());
        OpenGLException.checkGLError();
        this.entityModelPartsRenderer = new EntityIconModelPartsRenderer();
        this.livingEntityRotationResetter = new LivingEntityRotationResetter();
        this.modelRenderFramebuffer.func_147612_c();
        OpenGLException.checkGLError();
        GL11.glTexParameteri(3553, 33085, 0);
        GL11.glTexParameterf(3553, 33082, 0.0f);
        GL11.glTexParameterf(3553, 33083, 0.0f);
        GL11.glTexParameterf(3553, 34049, 0.0f);
        GL11.glTexParameteri(3553, 10241, 9728);
        GL11.glTexParameteri(3553, 10240, 9728);
        GL11.glTexParameteri(3553, 10242, 33071);
        GL11.glTexParameteri(3553, 10243, 33071);
        GlStateManager.func_187419_a(3553, 0, 32856, this.modelRenderFramebuffer.field_147621_c, this.modelRenderFramebuffer.field_147618_d, 0, 32993, 32821, (IntBuffer)null);
        OpenGLException.checkGLError();
        GlStateManager.func_179144_i(0);
        this.iconRenderFramebuffer.func_147612_c();
        GL11.glTexParameteri(3553, 33085, 3);
        GL11.glTexParameterf(3553, 33082, 0.0f);
        GL11.glTexParameterf(3553, 33083, 3.0f);
        GL11.glTexParameterf(3553, 34049, 0.0f);
        GL11.glTexParameteri(3553, 10241, 9984);
        GL11.glTexParameteri(3553, 10240, 9728);
        GL11.glTexParameteri(3553, 10242, 33071);
        GL11.glTexParameteri(3553, 10243, 33071);
        GlStateManager.func_187419_a(3553, 0, 32856, this.iconRenderFramebuffer.field_147621_c, this.iconRenderFramebuffer.field_147618_d, 0, 32993, 32821, (IntBuffer)null);
        OpenGLException.checkGLError();
        GlStateManager.func_179144_i(0);
        this.modelRenderDetectionList = new ArrayList<ModelRenderDetectionElement>();
        this.blendStateField = Misc.getFieldReflection(GlStateManager.class, "field_179157_e", "blendState");
        this.colorMaskStateField = Misc.getFieldReflection(GlStateManager.class, "field_179171_s", "colorMaskState");
        this.depthStateField = Misc.getFieldReflection(GlStateManager.class, "field_179154_f", "depthState");
        this.textureStatesField = Misc.getFieldReflection(GlStateManager.class, "field_179174_p", "textureState");
        this.cullStateField = Misc.getFieldReflection(GlStateManager.class, "field_179167_h", "cullState");
        try {
            final Class<?> blendStateClass = Class.forName("net.minecraft.client.renderer.GlStateManager$BlendState");
            this.blendStateSrcFactorField = Misc.getFieldReflection(blendStateClass, "field_179211_b", "srcFactor");
            this.blendStateDestFactorField = Misc.getFieldReflection(blendStateClass, "field_179212_c", "dstFactor");
            this.blendStateAlphaSrcFactorField = Misc.getFieldReflection(blendStateClass, "field_179209_d", "srcFactorAlpha");
            this.blendStateAlphaDestFactorField = Misc.getFieldReflection(blendStateClass, "field_179210_e", "dstFactorAlpha");
        }
        catch (final ClassNotFoundException e2) {
            throw new RuntimeException(e2);
        }
        try {
            final Class<?> colorMaskStateClass = Class.forName("net.minecraft.client.renderer.GlStateManager$ColorMask");
            this.colorMaskStateRedField = Misc.getFieldReflection(colorMaskStateClass, "field_179188_a", "red");
            this.colorMaskStateGreenField = Misc.getFieldReflection(colorMaskStateClass, "field_179186_b", "green");
            this.colorMaskStateBlueField = Misc.getFieldReflection(colorMaskStateClass, "field_179187_c", "blue");
            this.colorMaskStateAlphaField = Misc.getFieldReflection(colorMaskStateClass, "field_179185_d", "alpha");
        }
        catch (final ClassNotFoundException e2) {
            throw new RuntimeException(e2);
        }
        try {
            final Class<?> depthStateClass = Class.forName("net.minecraft.client.renderer.GlStateManager$DepthState");
            this.depthStateTestField = Misc.getFieldReflection(depthStateClass, "field_179052_a", "depthTest");
            this.depthStateFuncField = Misc.getFieldReflection(depthStateClass, "field_179051_c", "depthFunc");
            this.depthStateMaskField = Misc.getFieldReflection(depthStateClass, "field_179050_b", "maskEnabled");
        }
        catch (final ClassNotFoundException e2) {
            throw new RuntimeException(e2);
        }
        try {
            final Class<?> cullStateClass = Class.forName("net.minecraft.client.renderer.GlStateManager$CullState");
            this.cullStateEnabledField = Misc.getFieldReflection(cullStateClass, "field_179054_a", "cullFace");
            this.cullStateModeField = Misc.getFieldReflection(cullStateClass, "field_179053_b", "mode");
        }
        catch (final ClassNotFoundException e2) {
            throw new RuntimeException(e2);
        }
        try {
            final Class<?> booleanStateClass = Class.forName("net.minecraft.client.renderer.GlStateManager$BooleanState");
            this.booleanStateCurrentStateField = Misc.getFieldReflection(booleanStateClass, "field_179201_b", "currentState");
        }
        catch (final ClassNotFoundException e2) {
            throw new RuntimeException(e2);
        }
        try {
            final Class<?> textureStateClass = Class.forName("net.minecraft.client.renderer.GlStateManager$TextureState");
            this.textureStateIdField = Misc.getFieldReflection(textureStateClass, "field_179059_b", "textureName");
        }
        catch (final ClassNotFoundException e2) {
            throw new RuntimeException(e2);
        }
        this.activeTextureField = Misc.getFieldReflection(GlStateManager.class, "field_179162_o", "activeTextureUnit");
        this.colorStateField = Misc.getFieldReflection(GlStateManager.class, "field_179170_t", "colorState");
        try {
            final Class<?> colorStateClass = Class.forName("net.minecraft.client.renderer.GlStateManager$Color");
            this.colorStateRedField = Misc.getFieldReflection(colorStateClass, "field_179195_a", "red");
            this.colorStateGreenField = Misc.getFieldReflection(colorStateClass, "field_179193_b", "green");
            this.colorStateBlueField = Misc.getFieldReflection(colorStateClass, "field_179194_c", "blue");
            this.colorStateAlphaField = Misc.getFieldReflection(colorStateClass, "field_179192_d", "alpha");
        }
        catch (final ClassNotFoundException e2) {
            throw new RuntimeException(e2);
        }
        this.modelPartsFieldResolverListener = new ResolvedFieldModelPartsRenderer();
        this.resolvedFieldModelRootPathListener = new ResolvedFieldModelRootPathListener();
    }
    
    private static void testField(final ImmutableList<String> fields) throws NoSuchFieldException, SecurityException {
        boolean odd = true;
        boolean pairFirstFailed = false;
        String prevS = null;
        for (final String s : fields) {
            try {
                odd = !odd;
                if (!odd) {
                    pairFirstFailed = false;
                }
                boolean failed = false;
                if (!s.isEmpty()) {
                    final String[] fieldArgs = s.split(";");
                    Class<?> c = null;
                    try {
                        c = Class.forName(fieldArgs[0]);
                    }
                    catch (final ClassNotFoundException cnfe) {
                        System.out.println("Skipping testing a class: " + fieldArgs[0]);
                        continue;
                    }
                    try {
                        c.getDeclaredField(fieldArgs[1]);
                    }
                    catch (final Exception e) {
                        failed = true;
                    }
                }
                else {
                    failed = true;
                }
                if (!failed) {
                    continue;
                }
                if (!odd) {
                    pairFirstFailed = true;
                }
                else {
                    if (!pairFirstFailed) {
                        continue;
                    }
                    EntityIconPrerenderer.failedFields.add(prevS);
                    EntityIconPrerenderer.failedFields.add(s);
                }
            }
            finally {
                prevS = s;
            }
        }
    }
    
    public int prerender(final Render entityRenderer, final Entity entity, final Framebuffer defaultFramebuffer, final MinimapRendererHelper helper, final float scale, final EntityIconModelConfig modelConfig, final boolean debug) {
        final ImprovedFramebuffer modelRenderFramebuffer = this.modelRenderFramebuffer;
        final ImprovedFramebuffer iconRenderFramebuffer = this.iconRenderFramebuffer;
        final ImprovedFramebuffer iconScaleFramebuffer = this.iconScaleFramebuffer;
        final int finalIconSize = iconScaleFramebuffer.field_147621_c;
        OpenGLException.checkGLError();
        modelRenderFramebuffer.func_147610_a(true);
        final int farPlane = 500;
        this.setupMatrices(finalIconSize, farPlane);
        OpenGLException.checkGLError();
        GlStateManager.func_179126_j();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179129_p();
        if (Minecraft.func_71410_x().func_175598_ae().field_78734_h != null) {
            EntityIconPrerenderer.DETECTING_MODEL_RENDERS = true;
            this.modelRenderDetectionEntityRenderer = entityRenderer;
            this.modelRenderDetectionEntityModelClass = null;
            this.modelRenderDetectionList.clear();
            this.lastModelRenderDetected = null;
            GlStateManager.func_179094_E();
            try {
                entityRenderer.func_76986_a(entity, 0.0, 0.0, 0.0, 0.0f, 1.0f);
                OpenGLException.checkGLError();
            }
            catch (final Exception e) {
                this.modelRenderDetectionList.clear();
                System.out.println("Exception when calling the full entity renderer before rendering the icon. " + EntityList.func_191301_a(entity));
                e.printStackTrace();
            }
            EntityIconPrerenderer.DETECTING_MODEL_RENDERS = false;
            GlStateManager.func_179121_F();
            while (GL11.glGetError() != 0) {}
        }
        else {
            System.out.println("Render info was null for entity " + EntityList.func_191301_a(entity));
        }
        GlStateManager.func_179097_i();
        GlStateManager.func_179138_g(33985);
        GlStateManager.func_179090_x();
        GlStateManager.func_179138_g(33984);
        RenderHelper.func_74518_a();
        final ModelBase entityModel = this.getEntityRendererModel(entityRenderer);
        if (entityModel == null) {
            this.endModelRendering(modelRenderFramebuffer);
            defaultFramebuffer.func_147610_a(true);
            this.restoreMatrices(helper);
            return -1;
        }
        GlStateManager.func_179118_c();
        GlStateManager.func_179084_k();
        GlStateManager.func_179082_a(0.0f, 0.0f, 0.0f, 0.0f);
        GlStateManager.func_179086_m(16640);
        GlStateManager.func_179147_l();
        GlStateManager.func_179126_j();
        GlStateManager.func_179129_p();
        GlStateManager.func_179143_c(515);
        GlStateManager.func_179141_d();
        GlStateManager.func_179092_a(516, 0.1f);
        if (debug) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, 10.0f, -10.0f);
            GlStateManager.func_179152_a(1.0f, -1.0f, 1.0f);
            Gui.func_73734_a(0, 0, 9, 9, -65536);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179121_F();
            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a(770, 771, 1, 771);
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(finalIconSize / 2), (float)(finalIconSize / 2), -450.0f);
        GlStateManager.func_179109_b(modelConfig.offsetX, -modelConfig.offsetY, 0.0f);
        final int mainScale = finalIconSize / 2;
        GlStateManager.func_179152_a((float)mainScale, (float)(-mainScale), (float)(-mainScale));
        if (scale < 1.0f) {
            GlStateManager.func_179152_a(scale, scale, scale);
        }
        GlStateManager.func_179152_a(modelConfig.baseScale, modelConfig.baseScale, modelConfig.baseScale);
        EntityIconDefinitions.customTransformation(entityModel, entity, this);
        GlStateManager.func_179114_b(modelConfig.rotationY, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(modelConfig.rotationX, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(modelConfig.rotationZ, 0.0f, 0.0f, 1.0f);
        final EntityLivingBase livingEntity = (entity instanceof EntityLivingBase) ? entity : null;
        if (livingEntity != null) {
            this.livingEntityRotationResetter.rememberAndResetValues(livingEntity);
        }
        final boolean renderedSomething = this.renderIcon((Render<?>)entityRenderer, entityModel, this.modelRenderDetectionList, entity, modelConfig);
        if (livingEntity != null) {
            this.livingEntityRotationResetter.restore(livingEntity);
        }
        EntityIconDefinitions.customPostRenderTransformation(entityModel, entity);
        GlStateManager.func_179089_o();
        GlStateManager.func_179121_F();
        if (debug) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(9.0f, 10.0f, -10.0f);
            GlStateManager.func_179152_a(1.0f, -1.0f, 1.0f);
            Gui.func_73734_a(0, 0, 9, 9, -16711936);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179121_F();
            GlStateManager.func_179120_a(770, 771, 1, 771);
        }
        this.endModelRendering(modelRenderFramebuffer);
        int entityScaledIconTextureId = -1;
        if (renderedSomething) {
            iconRenderFramebuffer.func_147610_a(true);
            GlStateManager.func_179082_a(0.0f, 0.0f, 0.0f, 0.0f);
            GlStateManager.func_179086_m(16384);
            GlStateManager.func_179084_k();
            if (debug) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(18.0f, 10.0f, -10.0f);
                GlStateManager.func_179152_a(1.0f, -1.0f, 1.0f);
                Gui.func_73734_a(0, 0, 9, 9, -16776961);
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.func_179121_F();
                GlStateManager.func_179120_a(770, 771, 1, 771);
            }
            modelRenderFramebuffer.func_147612_c();
            GlStateManager.func_179131_c(0.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179141_d();
            GlStateManager.func_179092_a(516, 0.05f);
            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a(770, 771, 1, 1);
            for (int shadowOffsetX = -1; shadowOffsetX < 2; ++shadowOffsetX) {
                for (int shadowOffsetY = -1; shadowOffsetY < 2; ++shadowOffsetY) {
                    if (shadowOffsetX != 0 || shadowOffsetY != 0) {
                        helper.drawMyTexturedModalRect((float)shadowOffsetX, (float)(finalIconSize + shadowOffsetY), 0, 0, (float)finalIconSize, (float)(-finalIconSize), (float)finalIconSize, (float)finalIconSize);
                    }
                }
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179084_k();
            helper.drawMyTexturedModalRect(0.0f, (float)finalIconSize, 0, 0, (float)finalIconSize, (float)(-finalIconSize), (float)finalIconSize, (float)finalIconSize);
            GlStateManager.func_179092_a(516, 0.1f);
            GlStateManager.func_179120_a(770, 771, 1, 771);
            if (debug) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(27.0f, 10.0f, -10.0f);
                GlStateManager.func_179152_a(1.0f, -1.0f, 1.0f);
                Gui.func_73734_a(0, 0, 9, 9, -16711681);
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.func_179121_F();
                GlStateManager.func_179120_a(770, 771, 1, 771);
            }
            GlStateManager.func_179147_l();
            iconRenderFramebuffer.func_147609_e();
            iconRenderFramebuffer.func_147612_c();
            iconRenderFramebuffer.generateMipmaps();
            GlStateManager.func_179144_i(0);
            entityScaledIconTextureId = GlStateManager.func_179146_y();
            OpenGLException.checkGLError();
            GlStateManager.func_179144_i(entityScaledIconTextureId);
            setupIconTextureParams();
            OpenGLException.checkGLError();
            GlStateManager.func_187419_a(3553, 0, 32856, iconScaleFramebuffer.field_147621_c, iconScaleFramebuffer.field_147618_d, 0, 32993, 32821, (IntBuffer)null);
            GlStateManager.func_179144_i(0);
            OpenGLException.checkGLError();
            iconScaleFramebuffer.func_147610_a(true);
            iconScaleFramebuffer.setFramebufferTexture(entityScaledIconTextureId);
            iconScaleFramebuffer.func_147611_b();
            iconRenderFramebuffer.func_147612_c();
            GlStateManager.func_179118_c();
            GlStateManager.func_179084_k();
            helper.drawMyTexturedModalRect(0.0f, (float)finalIconSize, 0, 0, (float)finalIconSize, (float)(-finalIconSize), (float)finalIconSize, (float)finalIconSize);
            if (debug) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(36.0f, 10.0f, -10.0f);
                GlStateManager.func_179152_a(1.0f, -1.0f, 1.0f);
                Gui.func_73734_a(0, 0, 9, 9, -256);
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.func_179121_F();
                GlStateManager.func_179120_a(770, 771, 1, 771);
            }
            GlStateManager.func_179141_d();
            GlStateManager.func_179147_l();
            GlStateManager.func_179144_i(0);
        }
        this.restoreMatrices(helper);
        iconScaleFramebuffer.func_147609_e();
        defaultFramebuffer.func_147610_a(true);
        return entityScaledIconTextureId;
    }
    
    private void setupMatrices(final int finalIconSize, final int farPlane) {
        GlStateManager.func_179128_n(5889);
        GlStateManager.func_179096_D();
        GlStateManager.func_179130_a(0.0, (double)finalIconSize, 0.0, (double)finalIconSize, -1.0, (double)farPlane);
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179094_E();
        GlStateManager.func_179096_D();
    }
    
    private void restoreMatrices(final MinimapRendererHelper helper) {
        GlStateManager.func_179121_F();
        GlStateManager.func_179128_n(5889);
        helper.defaultOrtho();
        GlStateManager.func_179128_n(5888);
    }
    
    private void endModelRendering(final ImprovedFramebuffer modelRenderFramebuffer) {
        modelRenderFramebuffer.func_147609_e();
        GlStateManager.func_179147_l();
        RenderHelper.func_74519_b();
        RenderHelper.func_74518_a();
        GlStateManager.func_179141_d();
        GlStateManager.func_179092_a(516, 0.0f);
    }
    
    public static void setupIconTextureParams() {
        GL11.glTexParameteri(3553, 33085, 0);
        GL11.glTexParameterf(3553, 33082, 0.0f);
        GL11.glTexParameterf(3553, 33083, 0.0f);
        GL11.glTexParameterf(3553, 34049, 0.0f);
        GL11.glTexParameteri(3553, 10241, 9729);
        GL11.glTexParameteri(3553, 10240, 9729);
        GL11.glTexParameteri(3553, 10242, 33071);
        GL11.glTexParameteri(3553, 10243, 33071);
    }
    
    private ModelRenderer renderModel(final Render<?> entityRenderer, final ModelBase entityModel, final Entity entity, final EntityIconModelConfig modelConfig, ModelRenderer mainPart, final ArrayList<ModelRenderer> renderedModels, final int entityTexture, final boolean forceFieldCheck, final boolean fullModelIcon, final ModelRenderDetectionElement mrde, final List<String> hardcodedMainPartAliases, final List<String> hardcodedModelPartsFields) {
        final boolean isChildBU = entityModel.field_78091_s;
        entityModel.field_78091_s = false;
        Object modelRoot = null;
        if (modelConfig.modelRootPath != null) {
            modelRoot = this.resolveModelRoot(entityModel, modelConfig.modelRootPath, entity);
        }
        if (modelRoot == null) {
            modelRoot = EntityIconDefinitions.getModelRoot(entityRenderer, entityModel);
        }
        if (entityTexture > 0) {
            this.setupModelRenderType(entityTexture, mrde);
            if (modelConfig.modelMainPartFieldAliases != null && !modelConfig.modelMainPartFieldAliases.isEmpty()) {
                mainPart = this.searchSuperclassFields(modelRoot, renderedModels, mainPart, modelConfig.modelMainPartFieldAliases, true, modelConfig.modelPartsRotationReset, mrde);
            }
            if (!fullModelIcon && !forceFieldCheck && modelRoot instanceof ModelBiped) {
                final ModelRenderer headRenderer = ((ModelBiped)modelRoot).field_78116_c;
                if (mainPart == null) {
                    mainPart = headRenderer;
                }
                final ModelRenderer headWearRenderer = ((ModelBiped)modelRoot).field_178720_f;
                this.entityModelPartsRenderer.renderPart(headRenderer, renderedModels, mainPart, modelConfig.modelPartsRotationReset, mrde);
                this.entityModelPartsRenderer.renderPart(headWearRenderer, renderedModels, mainPart, modelConfig.modelPartsRotationReset, mrde);
            }
            else if (!fullModelIcon && !forceFieldCheck && modelRoot instanceof ModelQuadruped) {
                final ModelRenderer headRenderer = ((ModelQuadruped)modelRoot).field_78150_a;
                if (headRenderer != null) {
                    if (mainPart == null) {
                        mainPart = headRenderer;
                    }
                    this.entityModelPartsRenderer.renderPart(headRenderer, renderedModels, mainPart, modelConfig.modelPartsRotationReset, mrde);
                }
            }
            else {
                if (modelConfig.modelPartsFields == null) {
                    mainPart = this.searchSuperclassFields(modelRoot, renderedModels, mainPart, hardcodedMainPartAliases, true, modelConfig.modelPartsRotationReset, mrde);
                }
                List<String> headPartsFields = hardcodedModelPartsFields;
                if (fullModelIcon) {
                    headPartsFields = null;
                }
                else if (modelConfig.modelPartsFields != null) {
                    headPartsFields = modelConfig.modelPartsFields;
                }
                mainPart = this.searchSuperclassFields(modelRoot, renderedModels, mainPart, headPartsFields, false, modelConfig.modelPartsRotationReset, mrde);
            }
            this.clearModelRenderType();
        }
        entityModel.field_78091_s = isChildBU;
        return mainPart;
    }
    
    private void setupModelRenderType(final int entityTexture, final ModelRenderDetectionElement mrde) {
        int blendAlphaSrcFactor = mrde.blendAlphaSrcFactor;
        int blendAlphaDestFactor = mrde.blendAlphaDestFactor;
        if (mrde.blendDestFactor == 1 && mrde.blendSrcFactor != 0) {
            blendAlphaSrcFactor = 0;
            blendAlphaDestFactor = 1;
        }
        GlStateManager.func_179120_a(mrde.blendSrcFactor, mrde.blendDestFactor, blendAlphaSrcFactor, blendAlphaDestFactor);
        GlStateManager.func_179135_a(mrde.colorMaskR, mrde.colorMaskG, mrde.colorMaskB, mrde.colorMaskA);
        GlStateManager.func_179126_j();
        GlStateManager.func_179132_a(mrde.depthMask);
        GlStateManager.func_179143_c(mrde.depthTest ? mrde.depthFunc : 519);
        if (mrde.cullFace) {
            GlStateManager.func_179089_o();
        }
        GlStateManager.func_187407_a((mrde.cullMode == 1029) ? GlStateManager.CullFace.BACK : ((mrde.cullMode == 1028) ? GlStateManager.CullFace.FRONT : GlStateManager.CullFace.FRONT_AND_BACK));
        GlStateManager.func_179144_i(entityTexture);
    }
    
    private void clearModelRenderType() {
        GlStateManager.func_179120_a(770, 771, 1, 771);
        GlStateManager.func_179135_a(true, true, true, true);
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179143_c(515);
        GlStateManager.func_179097_i();
        GlStateManager.func_187407_a(GlStateManager.CullFace.BACK);
        GlStateManager.func_179129_p();
        GlStateManager.func_179144_i(0);
    }
    
    public ModelRenderer searchSuperclassFields(final Object modelRoot, final ArrayList<ModelRenderer> renderedModels, final ModelRenderer mainPart, final List<String> filter, final boolean justOne, final boolean zeroRotation, final ModelRenderDetectionElement mrde) {
        this.modelPartsFieldResolverListener.prepare(justOne, renderedModels, mainPart, zeroRotation, mrde, this.entityModelPartsRenderer);
        EntityIconModelFieldResolver.searchSuperclassFields(modelRoot, filter, this.modelPartsFieldResolverListener, EntityIconPrerenderer.ONE_RENDERER_ARRAY);
        return this.modelPartsFieldResolverListener.getMainPart();
    }
    
    public ModelRenderer handleFields(final Object modelRoot, final Field[] declaredModelFields, final ArrayList<ModelRenderer> renderedModels, final ModelRenderer mainPart, final List<String> filter, final boolean justOne, final boolean zeroRotation, final ModelRenderDetectionElement mrde) {
        this.modelPartsFieldResolverListener.prepare(justOne, renderedModels, mainPart, zeroRotation, mrde, this.entityModelPartsRenderer);
        EntityIconModelFieldResolver.handleFields(modelRoot, declaredModelFields, filter, this.modelPartsFieldResolverListener, EntityIconPrerenderer.ONE_RENDERER_ARRAY);
        return this.modelPartsFieldResolverListener.getMainPart();
    }
    
    public void generateMipmaps() {
        this.modelRenderFramebuffer.generateMipmaps();
    }
    
    private void onModelRenderDetection(final ModelBase model, final float red, final float green, final float blue, final float alpha) {
        final Object[] TEXTURES = Misc.getReflectFieldValue((Object)null, this.textureStatesField);
        final int textureId = Misc.getReflectFieldValue(TEXTURES[Misc.getReflectFieldValue((Object)null, this.activeTextureField)], this.textureStateIdField);
        final Object BLEND = Misc.getReflectFieldValue((Object)null, this.blendStateField);
        final Object DEPTH = Misc.getReflectFieldValue((Object)null, this.depthStateField);
        final Object COLOR_MASK = Misc.getReflectFieldValue((Object)null, this.colorMaskStateField);
        final Object CULL = Misc.getReflectFieldValue((Object)null, this.cullStateField);
        final int blendSrcFactor = Misc.getReflectFieldValue(BLEND, this.blendStateSrcFactorField);
        final int blendDestFactor = Misc.getReflectFieldValue(BLEND, this.blendStateDestFactorField);
        final int blendAlphaSrcFactor = Misc.getReflectFieldValue(BLEND, this.blendStateAlphaSrcFactorField);
        final int blendAlphaDestFactor = Misc.getReflectFieldValue(BLEND, this.blendStateAlphaDestFactorField);
        final int depthFunc = Misc.getReflectFieldValue(DEPTH, this.depthStateFuncField);
        final boolean depthTest = Misc.getReflectFieldValue(Misc.getReflectFieldValue(DEPTH, this.depthStateTestField), this.booleanStateCurrentStateField);
        final boolean depthMask = Misc.getReflectFieldValue(DEPTH, this.depthStateMaskField);
        final boolean colorMaskR = Misc.getReflectFieldValue(COLOR_MASK, this.colorMaskStateRedField);
        final boolean colorMaskG = Misc.getReflectFieldValue(COLOR_MASK, this.colorMaskStateGreenField);
        final boolean colorMaskB = Misc.getReflectFieldValue(COLOR_MASK, this.colorMaskStateBlueField);
        final boolean colorMaskA = Misc.getReflectFieldValue(COLOR_MASK, this.colorMaskStateAlphaField);
        final boolean cullFace = Misc.getReflectFieldValue(Misc.getReflectFieldValue(CULL, this.cullStateEnabledField), this.booleanStateCurrentStateField);
        final int cullMode = Misc.getReflectFieldValue(CULL, this.cullStateModeField);
        if (this.lastModelRenderDetected == null || !this.lastModelRenderDetected.hasProperties(model, textureId, blendSrcFactor, blendDestFactor, blendAlphaSrcFactor, blendAlphaDestFactor, depthTest, depthFunc, depthMask, colorMaskR, colorMaskG, colorMaskB, colorMaskA, cullFace, cullMode)) {
            this.lastModelRenderDetected = new ModelRenderDetectionElement(model, textureId, blendSrcFactor, blendDestFactor, blendAlphaSrcFactor, blendAlphaDestFactor, depthTest, depthFunc, depthMask, colorMaskR, colorMaskG, colorMaskB, colorMaskA, red, green, blue, alpha, cullFace, cullMode);
            this.modelRenderDetectionList.add(this.lastModelRenderDetected);
        }
    }
    
    public void onModelPartRenderDetection(final ModelRenderer modelRenderer) {
        final ModelBase model = ((IXaeroMinimapModelRenderer)modelRenderer).getXaero_model();
        if (this.modelRenderDetectionEntityModelClass == null) {
            final ModelBase currentMainModel = this.getEntityRendererModel(this.modelRenderDetectionEntityRenderer);
            this.modelRenderDetectionEntityModelClass = ((currentMainModel == null) ? null : currentMainModel.getClass());
        }
        if (this.modelRenderDetectionEntityModelClass != model.getClass()) {
            return;
        }
        final Object COLOR = Misc.getReflectFieldValue((Object)null, this.colorStateField);
        final float red = Misc.getReflectFieldValue(COLOR, this.colorStateRedField);
        final float green = Misc.getReflectFieldValue(COLOR, this.colorStateGreenField);
        final float blue = Misc.getReflectFieldValue(COLOR, this.colorStateBlueField);
        final float alpha = Misc.getReflectFieldValue(COLOR, this.colorStateAlphaField);
        this.onModelRenderDetection(model, red, green, blue, alpha);
        if (this.lastModelRenderDetected != null) {
            this.lastModelRenderDetected.addVisibleModelPart(modelRenderer, red, green, blue, alpha);
        }
    }
    
    private boolean renderIcon(final Render<?> entityRenderer, final ModelBase mainEntityModel, final List<ModelRenderDetectionElement> detectedModels, final Entity entity, final EntityIconModelConfig modelConfig) {
        final boolean forceFieldCheck = (modelConfig.renderingFullModel == null || !modelConfig.renderingFullModel) && (modelConfig.modelPartsFields != null || EntityIconDefinitions.forceFieldCheck(mainEntityModel));
        final boolean fullModelIcon = (modelConfig.renderingFullModel == null) ? (!forceFieldCheck && EntityIconDefinitions.fullModelIcon(mainEntityModel)) : modelConfig.renderingFullModel;
        ModelRenderer mainPart = null;
        boolean renderedSomething = false;
        final ArrayList<ModelRenderer> mainRenderedModels = new ArrayList<ModelRenderer>();
        final ResourceLocation mainEntityTexture = EntityIconDefinitions.getEntityTexture(entityRenderer, entity);
        if (detectedModels.isEmpty() && mainEntityTexture != null) {
            final TextureManager textureManager = Minecraft.func_71410_x().field_71446_o;
            ITextureObject mainTextureObject = textureManager.func_110581_b(mainEntityTexture);
            if (mainTextureObject == null) {
                textureManager.func_110577_a(mainEntityTexture);
                mainTextureObject = textureManager.func_110581_b(mainEntityTexture);
            }
            detectedModels.add(new ModelRenderDetectionElement(mainEntityModel, (mainTextureObject == null) ? 0 : mainTextureObject.func_110552_b(), 770, 771, 1, 771, true, 515, true, true, true, true, true, 1.0f, 1.0f, 1.0f, 1.0f, false, 1029));
        }
        boolean allEmpty = true;
        for (final ModelRenderDetectionElement mrde : detectedModels) {
            if (!mrde.isEmpty()) {
                allEmpty = false;
                break;
            }
        }
        if (allEmpty) {
            for (final ModelRenderDetectionElement mrde : detectedModels) {
                mrde.allVisible = true;
            }
        }
        final List<String> hardcodedMainPartAliases = EntityIconDefinitions.getMainModelPartFields(entityRenderer, mainEntityModel, entity);
        final List<String> hardcodedModelPartsFields = EntityIconDefinitions.getSecondaryModelPartsFields(entityRenderer, mainEntityModel, entity);
        ModelRenderDetectionElement mainMrde = null;
        for (final ModelRenderDetectionElement mrde2 : detectedModels) {
            if (!mrde2.isEmpty()) {
                if (renderedSomething && !modelConfig.layersAllowed) {
                    continue;
                }
                final ModelBase detectedModel = mrde2.model;
                final int detectedTexture = mrde2.renderTexture;
                final boolean mainModel = detectedModel == mainEntityModel;
                final boolean mainPartsVisibility = mainModel && mainMrde != null && mrde2.sameVisibility(mainMrde);
                if (mainModel && !mainPartsVisibility) {
                    if (!this.resetModelRotations(entity, detectedModel)) {
                        break;
                    }
                    mainRenderedModels.clear();
                    mainPart = this.renderModel(entityRenderer, detectedModel, entity, modelConfig, mainPart, mainRenderedModels, detectedTexture, forceFieldCheck, fullModelIcon, mrde2, hardcodedMainPartAliases, hardcodedModelPartsFields);
                    mainMrde = mrde2;
                    renderedSomething = (renderedSomething || !mainRenderedModels.isEmpty());
                }
                else if (!mainModel) {
                    if (!this.resetModelRotations(entity, detectedModel)) {
                        break;
                    }
                    final ArrayList<ModelRenderer> renderedModels = new ArrayList<ModelRenderer>();
                    mainPart = this.renderModel(entityRenderer, detectedModel, entity, modelConfig, mainPart, renderedModels, detectedTexture, forceFieldCheck, fullModelIcon, mrde2, hardcodedMainPartAliases, hardcodedModelPartsFields);
                    renderedSomething = (renderedSomething || !renderedModels.isEmpty());
                }
                else {
                    if (mainRenderedModels.isEmpty()) {
                        continue;
                    }
                    this.setupModelRenderType(detectedTexture, mrde2);
                    this.entityModelPartsRenderer.renderPartsIterable(mainRenderedModels, new ArrayList<ModelRenderer>(), mainPart, modelConfig.modelPartsRotationReset, mrde2);
                    this.clearModelRenderType();
                }
            }
        }
        if (!mainRenderedModels.isEmpty() && modelConfig.layersAllowed) {
            final EntityIconCustomRenderer extraLayer = EntityIconDefinitions.getCustomLayer(entityRenderer, entity);
            if (extraLayer != null) {
                mainPart = extraLayer.render(this, entityRenderer, entity, mainEntityModel, this.entityModelPartsRenderer, mainRenderedModels, mainPart, modelConfig, mainMrde);
            }
        }
        return renderedSomething;
    }
    
    private boolean resetModelRotations(final Entity entity, final ModelBase model) {
        try {
            if (entity instanceof EntityLivingBase) {
                model.func_78086_a((EntityLivingBase)entity, 0.0f, 0.0f, 1.0f);
            }
            model.func_78087_a(0.0f, 0.0f, (float)entity.field_70173_aa, 0.0f, 0.0f, 0.0625f, entity);
            OpenGLException.checkGLError();
            return true;
        }
        catch (final Throwable t) {
            t.printStackTrace();
            return false;
        }
    }
    
    private ModelBase getEntityRendererModel(final Render entityRenderer) {
        if (entityRenderer instanceof RenderLivingBase) {
            return ((RenderLivingBase)entityRenderer).func_177087_b();
        }
        return null;
    }
    
    private Object resolveModelRoot(final ModelBase model, final ArrayList<ArrayList<String>> rootPath, final Entity entity) {
        final ResolvedFieldModelRootPathListener resolvedFieldModelRootPathListener = this.resolvedFieldModelRootPathListener;
        Object currentChainNode = model;
        for (final ArrayList<String> pathStep : rootPath) {
            resolvedFieldModelRootPathListener.prepare();
            EntityIconModelFieldResolver.searchSuperclassFields(currentChainNode, pathStep, resolvedFieldModelRootPathListener, EntityIconPrerenderer.ONE_OBJECT_ARRAY);
            currentChainNode = resolvedFieldModelRootPathListener.getCurrentNode();
            if (currentChainNode == null || resolvedFieldModelRootPathListener.failed()) {
                System.out.println(String.format("The following entity icon model root path step couldn't be resolved for %s:", EntityList.func_191301_a(entity)));
                for (final String s : pathStep) {
                    System.out.println(pathStep);
                }
                return null;
            }
        }
        return currentChainNode;
    }
    
    static {
        ONE_RENDERER_ARRAY = new ModelRenderer[1];
        ONE_OBJECT_ARRAY = new Object[1];
        EntityIconPrerenderer.failedFields = new ArrayList<String>();
    }
}
