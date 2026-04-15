// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.cover;

import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import net.minecraftforge.client.model.pipeline.VertexLighterSmoothAo;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.thermaldynamics.init.TDTextures;
import net.minecraft.client.renderer.RenderItem;
import codechicken.lib.vec.Vector3;
import java.util.ArrayList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import java.util.Collection;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.EnumFacing;
import codechicken.lib.vec.Cuboid6;
import codechicken.lib.colour.Colour;
import codechicken.lib.colour.ColourARGB;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.EntityRenderer;
import java.util.LinkedList;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import codechicken.lib.render.consumer.CCRSConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.util.ResourceUtils;
import codechicken.lib.render.CCQuad;
import java.util.List;
import com.google.common.cache.Cache;
import net.minecraftforge.client.model.pipeline.VertexLighterFlat;

public class CoverRenderer
{
    static final int[] sideOffsets;
    static final float[] sideSoftBounds;
    private static final float FACADE_RENDER_OFFSET = 0.00390625f;
    private static final float FACADE_RENDER_OFFSET2 = 0.99609375f;
    private static final ThreadLocal<VertexLighterFlat> lighterFlat;
    private static final ThreadLocal<VertexLighterFlat> lighterSmooth;
    public static final Cache<String, List<CCQuad>> itemQuadCache;
    private static final int[][] sides;
    
    public static void init() {
        ResourceUtils.registerReloadListener(resourceManager -> CoverRenderer.itemQuadCache.invalidateAll());
    }
    
    private static VertexLighterFlat setupLighter(final CCRenderState ccrs, final IBlockState state, final IBlockAccess access, final BlockPos pos, final IBakedModel model) {
        final boolean renderAO = Minecraft.func_71379_u() && state.getLightValue(access, pos) == 0 && model.func_177555_b();
        final VertexLighterFlat lighter = renderAO ? CoverRenderer.lighterSmooth.get() : CoverRenderer.lighterFlat.get();
        final CCRSConsumer consumer = new CCRSConsumer(ccrs);
        lighter.setParent((IVertexConsumer)consumer);
        consumer.setOffset(pos);
        return lighter;
    }
    
    public static boolean renderBlockQuads(final VertexLighterFlat lighter, final IBlockAccess access, final IBlockState state, final List<CCQuad> quads, final BlockPos pos) {
        if (!quads.isEmpty()) {
            lighter.setWorld(access);
            lighter.setState(state);
            lighter.setBlockPos(pos);
            lighter.updateBlockInfo();
            for (final CCQuad quad : quads) {
                quad.pipe((IVertexConsumer)lighter);
            }
            return true;
        }
        return false;
    }
    
    public static List<CCQuad> applyItemTint(final List<CCQuad> quads, final ItemStack stack) {
        final List<CCQuad> retQuads = new LinkedList<CCQuad>();
        for (final CCQuad quad : quads) {
            int colour = -1;
            if (quad.hasTint()) {
                colour = Minecraft.func_71410_x().getItemColors().func_186728_a(stack, quad.tintIndex);
                if (EntityRenderer.field_78517_a) {
                    colour = TextureUtil.func_177054_c(colour);
                }
                colour |= 0xFF000000;
            }
            final CCQuad copyQuad = quad.copy();
            final Colour c = (Colour)new ColourARGB(colour);
            for (final Colour qC : copyQuad.colours) {
                qC.multiply(c);
            }
            retQuads.add(copyQuad);
        }
        return retQuads;
    }
    
    public static boolean renderBlockCover(final CCRenderState ccrs, final IBlockAccess world, final BlockPos pos, final int side, IBlockState state, final Cuboid6 bounds, final CoverHoleRender.CoverTransformer coverTransformer) {
        final EnumFacing face = EnumFacing.field_82609_l[side];
        final IBlockAccess coverAccess = (IBlockAccess)new CoverBlockAccess(world, pos, face, state);
        final BlockRendererDispatcher dispatcher = Minecraft.func_71410_x().func_175602_ab();
        try {
            state = state.func_185899_b(coverAccess, pos);
        }
        catch (final Exception ex) {}
        final IBakedModel model = dispatcher.func_184389_a(state);
        try {
            state = state.func_177230_c().getExtendedState(state, coverAccess, pos);
        }
        catch (final Exception ex2) {}
        final List<BakedQuad> bakedQuads = new LinkedList<BakedQuad>();
        final long posRand = MathHelper.func_180186_a((Vec3i)pos);
        bakedQuads.addAll(model.func_188616_a(state, (EnumFacing)null, posRand));
        for (final EnumFacing face2 : EnumFacing.field_82609_l) {
            bakedQuads.addAll(model.func_188616_a(state, face2, posRand));
        }
        List<CCQuad> quads = CCQuad.fromArray((List)bakedQuads);
        if (coverTransformer != null) {
            quads = CoverHoleRender.holify(quads, side, coverTransformer);
        }
        quads = sliceQuads(quads, side, bounds);
        if (!quads.isEmpty()) {
            final VertexLighterFlat lighter = setupLighter(ccrs, state, coverAccess, pos, model);
            return renderBlockQuads(lighter, coverAccess, state, quads, pos);
        }
        return false;
    }
    
    public static void renderItemCover(final CCRenderState ccrs, final int side, final IBlockState state, final Cuboid6 bounds) {
        final Minecraft minecraft = Minecraft.func_71410_x();
        final RenderItem renderItem = minecraft.func_175599_af();
        ItemStack renderStack = CoverHelper.lookupItemForm(state);
        if (renderStack.func_190926_b()) {
            final Item item = Item.func_150898_a(state.func_177230_c());
            if (item == state.func_177230_c().func_180660_a(state, minecraft.field_71441_e.field_73012_v, 0)) {
                renderStack = new ItemStack(item, 1, state.func_177230_c().func_180651_a(state));
            }
            else {
                renderStack = new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state));
            }
        }
        final IBakedModel model = renderItem.func_184393_a(renderStack, (World)null, (EntityLivingBase)null);
        final String cacheKey = state.func_177230_c().getRegistryName() + "|" + state.func_177230_c().func_176201_c(state);
        List<CCQuad> renderQuads = (List<CCQuad>)CoverRenderer.itemQuadCache.getIfPresent((Object)cacheKey);
        if (renderQuads == null) {
            final List<BakedQuad> quads = new ArrayList<BakedQuad>();
            quads.addAll(model.func_188616_a((IBlockState)null, (EnumFacing)null, 0L));
            for (final EnumFacing face : EnumFacing.field_82609_l) {
                quads.addAll(model.func_188616_a((IBlockState)null, face, 0L));
            }
            renderQuads = applyItemTint(sliceQuads(CCQuad.fromArray((List)quads), side, bounds), renderStack);
            CoverRenderer.itemQuadCache.put((Object)cacheKey, (Object)renderQuads);
        }
        final CCRSConsumer consumer = new CCRSConsumer(ccrs);
        consumer.setOffset(Vector3.center.copy().subtract(bounds.center()));
        for (final CCQuad quad : renderQuads) {
            quad.pipe((IVertexConsumer)consumer);
        }
    }
    
    public static List<CCQuad> sliceQuads(final List<CCQuad> quads, final int side, final Cuboid6 bounds) {
        final double[][] quadPos = new double[4][3];
        final boolean[] flat = new boolean[3];
        final TextureAtlasSprite icon = TDTextures.COVER_SIDE;
        final int verticesPerFace = 4;
        final List<CCQuad> finalQuads = new LinkedList<CCQuad>();
        for (final CCQuad quad : quads) {
            boolean flag3;
            boolean flag2 = flag3 = false;
            for (int i = 0; i < 3; ++i) {
                flat[i] = true;
            }
            final Vector3 first = quad.vertices[0].vec;
            for (int v = 0; v < 4; ++v) {
                quadPos[v] = quad.vertices[v].vec.toArrayD();
                flag3 = (flag3 || quadPos[v][CoverRenderer.sideOffsets[side]] != CoverRenderer.sideSoftBounds[side]);
                flag2 = (flag2 || quadPos[v][CoverRenderer.sideOffsets[side]] != 1.0f - CoverRenderer.sideSoftBounds[side]);
                if (v != 0) {
                    flat[0] = (flat[0] && quad.vertices[v].vec.x == first.x);
                    flat[1] = (flat[1] && quad.vertices[v].vec.y == first.y);
                    flat[2] = (flat[2] && quad.vertices[v].vec.z == first.z);
                }
            }
            int s = -1;
            if (flag3 && flag2) {
                for (int vi = 0; vi < 3; ++vi) {
                    if (flat[vi]) {
                        if (vi != CoverRenderer.sideOffsets[side]) {
                            s = vi;
                            break;
                        }
                        flag3 = false;
                    }
                }
            }
            for (int k2 = 0; k2 < verticesPerFace; ++k2) {
                final boolean flag4 = quadPos[k2][CoverRenderer.sideOffsets[side]] != CoverRenderer.sideSoftBounds[side];
                for (int j = 0; j < 3; ++j) {
                    if (j == CoverRenderer.sideOffsets[side]) {
                        quadPos[k2][j] = clampF(quadPos[k2][j], bounds, j);
                    }
                    else if (flag3 && flag2 && flag4) {
                        quadPos[k2][j] = cofh.core.util.helpers.MathHelper.clamp(quadPos[k2][j], 0.00390625, 0.99609375);
                    }
                }
                if (s != -1) {
                    double u;
                    double v2;
                    if (s == 0) {
                        u = quadPos[k2][1];
                        v2 = quadPos[k2][2];
                    }
                    else if (s == 1) {
                        u = quadPos[k2][0];
                        v2 = quadPos[k2][2];
                    }
                    else {
                        u = quadPos[k2][0];
                        v2 = quadPos[k2][1];
                    }
                    u = cofh.core.util.helpers.MathHelper.clamp(u, 0.0, 1.0) * 16.0;
                    v2 = cofh.core.util.helpers.MathHelper.clamp(v2, 0.0, 1.0) * 16.0;
                    u = icon.func_94214_a(u);
                    v2 = icon.func_94207_b(v2);
                    quad.vertices[k2].uv.set(u, v2);
                    quad.tintIndex = -1;
                }
                quad.vertices[k2].vec.set(quadPos[k2]);
            }
            finalQuads.add(quad);
        }
        return finalQuads;
    }
    
    private static double clampF(final double x, final Cuboid6 b, final int j) {
        final double l = b.getSide(CoverRenderer.sides[j][0]);
        final double u = b.getSide(CoverRenderer.sides[j][1]);
        if (x < l) {
            return l - (l - x) * 0.001953125;
        }
        if (x > u) {
            return u + (x - u) * 0.001953125;
        }
        return x;
    }
    
    static {
        sideOffsets = new int[] { 1, 1, 2, 2, 0, 0 };
        sideSoftBounds = new float[] { 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f };
        lighterFlat = ThreadLocal.withInitial(() -> new VertexLighterFlat(Minecraft.func_71410_x().func_184125_al()));
        lighterSmooth = ThreadLocal.withInitial(() -> new VertexLighterSmoothAo(Minecraft.func_71410_x().func_184125_al()));
        itemQuadCache = CacheBuilder.newBuilder().expireAfterAccess(1L, TimeUnit.HOURS).build();
        sides = new int[][] { { 4, 5 }, { 0, 1 }, { 2, 3 } };
    }
}
