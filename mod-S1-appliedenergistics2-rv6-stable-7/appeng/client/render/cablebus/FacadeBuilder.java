// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.cablebus;

import java.util.Collections;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import java.util.Iterator;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import java.util.Set;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import appeng.thirdparty.codechicken.lib.model.CachedFormat;
import net.minecraftforge.client.ForgeHooksClient;
import java.util.ArrayList;
import appeng.api.util.AEAxisAlignedBB;
import java.util.Collection;
import net.minecraft.block.state.IBlockState;
import appeng.parts.misc.PartCableAnchor;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import net.minecraft.client.Minecraft;
import appeng.api.AEApi;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.ResourceLocation;
import java.util.function.Function;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.BlockRenderLayer;
import java.util.function.Supplier;
import appeng.thirdparty.codechicken.lib.model.pipeline.transformers.QuadAlphaOverride;
import appeng.thirdparty.codechicken.lib.model.pipeline.transformers.QuadTinter;
import appeng.thirdparty.codechicken.lib.model.pipeline.transformers.QuadReInterpolator;
import appeng.thirdparty.codechicken.lib.model.pipeline.transformers.QuadCornerKicker;
import appeng.thirdparty.codechicken.lib.model.pipeline.transformers.QuadFaceStripper;
import appeng.thirdparty.codechicken.lib.model.pipeline.IPipelineElementFactory;
import appeng.thirdparty.codechicken.lib.model.pipeline.transformers.QuadClamper;
import appeng.thirdparty.codechicken.lib.model.Quad;
import appeng.thirdparty.codechicken.lib.model.pipeline.BakedPipeline;
import net.minecraft.util.math.AxisAlignedBB;

public class FacadeBuilder
{
    public static final double THICK_THICKNESS = 0.125;
    public static final double THIN_THICKNESS = 0.0625;
    public static final AxisAlignedBB[] THICK_FACADE_BOXES;
    public static final AxisAlignedBB[] THIN_FACADE_BOXES;
    private ThreadLocal<BakedPipeline> pipelines;
    private ThreadLocal<Quad> collectors;
    
    public FacadeBuilder() {
        this.pipelines = ThreadLocal.withInitial(() -> BakedPipeline.builder().addElement("clamper", QuadClamper.FACTORY).addElement("face_stripper", QuadFaceStripper.FACTORY).addElement("corner_kicker", QuadCornerKicker.FACTORY).addElement("interp", QuadReInterpolator.FACTORY).addElement("tinter", QuadTinter.FACTORY, false).addElement("transparent", QuadAlphaOverride.FACTORY, false, e -> e.setAlphaOverride(0.29803923f)).build());
        this.collectors = ThreadLocal.withInitial((Supplier<? extends Quad>)Quad::new);
    }
    
    public void buildFacadeQuads(final BlockRenderLayer layer, final CableBusRenderState renderState, final long rand, final List<BakedQuad> quads, final Function<ResourceLocation, IBakedModel> modelLookup) {
        final BakedPipeline pipeline = this.pipelines.get();
        final Quad collectorQuad = this.collectors.get();
        final boolean transparent = AEApi.instance().partHelper().getCableRenderMode().transparentFacades;
        final Map<EnumFacing, FacadeRenderState> facadeStates = renderState.getFacades();
        final List<AxisAlignedBB> partBoxes = renderState.getBoundingBoxes();
        final Set<EnumFacing> sidesWithParts = renderState.getAttachments().keySet();
        final IBlockAccess parentWorld = renderState.getWorld();
        final BlockPos pos = renderState.getPos();
        final BlockColors blockColors = Minecraft.func_71410_x().func_184125_al();
        final boolean thinFacades = isUseThinFacades(partBoxes);
        for (final Map.Entry<EnumFacing, FacadeRenderState> entry : facadeStates.entrySet()) {
            final EnumFacing side = entry.getKey();
            final int sideIndex = side.ordinal();
            final FacadeRenderState facadeRenderState = entry.getValue();
            final boolean renderStilt = !sidesWithParts.contains(side);
            if (layer == BlockRenderLayer.CUTOUT && renderStilt) {
                for (final ResourceLocation part : PartCableAnchor.FACADE_MODELS.getModels()) {
                    final IBakedModel partModel = modelLookup.apply(part);
                    final QuadRotator rotator = new QuadRotator();
                    quads.addAll(rotator.rotateQuads(gatherQuads(partModel, null, rand), side, EnumFacing.UP));
                }
            }
            if (transparent && layer != BlockRenderLayer.TRANSLUCENT) {
                continue;
            }
            IBlockState blockState = facadeRenderState.getSourceBlock();
            if (!transparent && layer != null && !blockState.func_177230_c().canRenderInLayer(blockState, layer)) {
                continue;
            }
            AxisAlignedBB facadeBox;
            final AxisAlignedBB fullBounds = facadeBox = (thinFacades ? FacadeBuilder.THIN_FACADE_BOXES[sideIndex] : FacadeBuilder.THICK_FACADE_BOXES[sideIndex]);
            if (facadeRenderState.isTransparent()) {
                final double offset = thinFacades ? 0.0625 : 0.125;
                AEAxisAlignedBB tmpBB = null;
                for (final EnumFacing face : EnumFacing.field_82609_l) {
                    if (face.func_176740_k() != side.func_176740_k()) {
                        final FacadeRenderState otherState = facadeStates.get(face);
                        if (otherState != null && !otherState.isTransparent()) {
                            if (tmpBB == null) {
                                tmpBB = AEAxisAlignedBB.fromBounds(facadeBox);
                            }
                            switch (face) {
                                case DOWN: {
                                    final AEAxisAlignedBB aeAxisAlignedBB = tmpBB;
                                    aeAxisAlignedBB.minY += offset;
                                    break;
                                }
                                case UP: {
                                    final AEAxisAlignedBB aeAxisAlignedBB2 = tmpBB;
                                    aeAxisAlignedBB2.maxY -= offset;
                                    break;
                                }
                                case NORTH: {
                                    final AEAxisAlignedBB aeAxisAlignedBB3 = tmpBB;
                                    aeAxisAlignedBB3.minZ += offset;
                                    break;
                                }
                                case SOUTH: {
                                    final AEAxisAlignedBB aeAxisAlignedBB4 = tmpBB;
                                    aeAxisAlignedBB4.maxZ -= offset;
                                    break;
                                }
                                case WEST: {
                                    final AEAxisAlignedBB aeAxisAlignedBB5 = tmpBB;
                                    aeAxisAlignedBB5.minX += offset;
                                    break;
                                }
                                case EAST: {
                                    final AEAxisAlignedBB aeAxisAlignedBB6 = tmpBB;
                                    aeAxisAlignedBB6.maxX -= offset;
                                    break;
                                }
                                default: {
                                    throw new RuntimeException("Switch falloff. " + String.valueOf(face));
                                }
                            }
                        }
                    }
                }
                if (tmpBB != null) {
                    facadeBox = tmpBB.getBoundingBox();
                }
            }
            final AEAxisAlignedBB cutOutBox = getCutOutBox(facadeBox, partBoxes);
            final List<AxisAlignedBB> holeStrips = getBoxes(facadeBox, cutOutBox, side.func_176740_k());
            final IBlockAccess facadeAccess = (IBlockAccess)new FacadeBlockAccess(parentWorld, pos, side, blockState);
            final BlockRendererDispatcher dispatcher = Minecraft.func_71410_x().func_175602_ab();
            try {
                blockState = blockState.func_185899_b(facadeAccess, pos);
            }
            catch (final Exception ex) {}
            final IBakedModel model = dispatcher.func_184389_a(blockState);
            try {
                blockState = blockState.func_177230_c().getExtendedState(blockState, facadeAccess, pos);
            }
            catch (final Exception ex2) {}
            final List<BakedQuad> modelQuads = new ArrayList<BakedQuad>();
            if (transparent || layer == null) {
                for (final BlockRenderLayer forcedLayer : BlockRenderLayer.values()) {
                    if (blockState.func_177230_c().canRenderInLayer(blockState, forcedLayer)) {
                        ForgeHooksClient.setRenderLayer(forcedLayer);
                        modelQuads.addAll(gatherQuads(model, blockState, rand));
                    }
                }
                ForgeHooksClient.setRenderLayer(layer);
            }
            else {
                modelQuads.addAll(gatherQuads(model, blockState, rand));
            }
            if (modelQuads.isEmpty()) {
                continue;
            }
            final QuadClamper clamper = pipeline.getElement("clamper", QuadClamper.class);
            final QuadFaceStripper edgeStripper = pipeline.getElement("face_stripper", QuadFaceStripper.class);
            final QuadTinter tinter = pipeline.getElement("tinter", QuadTinter.class);
            final QuadCornerKicker kicker = pipeline.getElement("corner_kicker", QuadCornerKicker.class);
            int facadeMask = 0;
            for (final Map.Entry<EnumFacing, FacadeRenderState> ent : facadeStates.entrySet()) {
                final EnumFacing s = ent.getKey();
                if (s.func_176740_k() != side.func_176740_k()) {
                    final FacadeRenderState otherState2 = ent.getValue();
                    if (otherState2.isTransparent()) {
                        continue;
                    }
                    facadeMask |= 1 << s.ordinal();
                }
            }
            edgeStripper.setBounds(fullBounds);
            edgeStripper.setMask(facadeMask);
            kicker.setSide(sideIndex);
            kicker.setFacadeMask(facadeMask);
            kicker.setBox(fullBounds);
            kicker.setThickness(thinFacades ? 0.0625 : 0.125);
            for (final BakedQuad quad : modelQuads) {
                final CachedFormat format = CachedFormat.lookup(quad.getFormat());
                if (quad.func_178212_b()) {
                    tinter.setTint(blockColors.func_186724_a(blockState, facadeAccess, pos, quad.func_178211_c()));
                }
                for (final AxisAlignedBB box : holeStrips) {
                    clamper.setClampBounds(box);
                    pipeline.reset(format);
                    collectorQuad.reset(format);
                    pipeline.setElementState("tinter", quad.func_178212_b());
                    pipeline.setElementState("transparent", transparent);
                    pipeline.prepare((IVertexConsumer)collectorQuad);
                    quad.pipe((IVertexConsumer)pipeline);
                    if (collectorQuad.full) {
                        quads.add(collectorQuad.bake());
                    }
                }
            }
        }
    }
    
    public List<BakedQuad> buildFacadeItemQuads(final ItemStack textureItem, final EnumFacing side) {
        final List<BakedQuad> facadeQuads = new ArrayList<BakedQuad>();
        final IBakedModel model = Minecraft.func_71410_x().func_175599_af().func_184393_a(textureItem, (World)null, (EntityLivingBase)null);
        final List<BakedQuad> modelQuads = gatherQuads(model, null, 0L);
        final BakedPipeline pipeline = this.pipelines.get();
        final Quad collectorQuad = this.collectors.get();
        final QuadClamper clamper = pipeline.getElement("clamper", QuadClamper.class);
        final QuadTinter tinter = pipeline.getElement("tinter", QuadTinter.class);
        for (final BakedQuad quad : modelQuads) {
            final CachedFormat format = CachedFormat.lookup(quad.getFormat());
            pipeline.reset(format);
            collectorQuad.reset(format);
            if (quad.func_178212_b()) {
                tinter.setTint(Minecraft.func_71410_x().getItemColors().func_186728_a(textureItem, quad.func_178211_c()));
                pipeline.enableElement("tinter");
            }
            pipeline.disableElement("face_stripper");
            pipeline.disableElement("corner_kicker");
            clamper.setClampBounds(FacadeBuilder.THICK_FACADE_BOXES[side.ordinal()]);
            pipeline.prepare((IVertexConsumer)collectorQuad);
            quad.pipe((IVertexConsumer)pipeline);
            if (collectorQuad.full) {
                facadeQuads.add((BakedQuad)collectorQuad.bakeUnpacked());
            }
        }
        return facadeQuads;
    }
    
    private static List<BakedQuad> gatherQuads(final IBakedModel model, final IBlockState state, final long rand) {
        final List<BakedQuad> modelQuads = new ArrayList<BakedQuad>();
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            modelQuads.addAll(model.func_188616_a(state, face, rand));
        }
        modelQuads.addAll(model.func_188616_a(state, (EnumFacing)null, rand));
        return modelQuads;
    }
    
    @Nullable
    private static AEAxisAlignedBB getCutOutBox(final AxisAlignedBB facadeBox, final List<AxisAlignedBB> partBoxes) {
        AEAxisAlignedBB b = null;
        for (final AxisAlignedBB bb : partBoxes) {
            if (bb.func_72326_a(facadeBox)) {
                if (b == null) {
                    b = AEAxisAlignedBB.fromBounds(bb);
                }
                else {
                    b.maxX = Math.max(b.maxX, bb.field_72336_d);
                    b.maxY = Math.max(b.maxY, bb.field_72337_e);
                    b.maxZ = Math.max(b.maxZ, bb.field_72334_f);
                    b.minX = Math.min(b.minX, bb.field_72340_a);
                    b.minY = Math.min(b.minY, bb.field_72338_b);
                    b.minZ = Math.min(b.minZ, bb.field_72339_c);
                }
            }
        }
        return b;
    }
    
    private static List<AxisAlignedBB> getBoxes(final AxisAlignedBB fb, final AEAxisAlignedBB hole, final EnumFacing.Axis axis) {
        if (hole == null) {
            return Collections.singletonList(fb);
        }
        final List<AxisAlignedBB> boxes = new ArrayList<AxisAlignedBB>();
        switch (axis) {
            case Y: {
                boxes.add(new AxisAlignedBB(fb.field_72340_a, fb.field_72338_b, fb.field_72339_c, hole.minX, fb.field_72337_e, fb.field_72334_f));
                boxes.add(new AxisAlignedBB(hole.maxX, fb.field_72338_b, fb.field_72339_c, fb.field_72336_d, fb.field_72337_e, fb.field_72334_f));
                boxes.add(new AxisAlignedBB(hole.minX, fb.field_72338_b, fb.field_72339_c, hole.maxX, fb.field_72337_e, hole.minZ));
                boxes.add(new AxisAlignedBB(hole.minX, fb.field_72338_b, hole.maxZ, hole.maxX, fb.field_72337_e, fb.field_72334_f));
                break;
            }
            case Z: {
                boxes.add(new AxisAlignedBB(fb.field_72340_a, fb.field_72338_b, fb.field_72339_c, fb.field_72336_d, hole.minY, fb.field_72334_f));
                boxes.add(new AxisAlignedBB(fb.field_72340_a, hole.maxY, fb.field_72339_c, fb.field_72336_d, fb.field_72337_e, fb.field_72334_f));
                boxes.add(new AxisAlignedBB(fb.field_72340_a, hole.minY, fb.field_72339_c, hole.minX, hole.maxY, fb.field_72334_f));
                boxes.add(new AxisAlignedBB(hole.maxX, hole.minY, fb.field_72339_c, fb.field_72336_d, hole.maxY, fb.field_72334_f));
                break;
            }
            case X: {
                boxes.add(new AxisAlignedBB(fb.field_72340_a, fb.field_72338_b, fb.field_72339_c, fb.field_72336_d, hole.minY, fb.field_72334_f));
                boxes.add(new AxisAlignedBB(fb.field_72340_a, hole.maxY, fb.field_72339_c, fb.field_72336_d, fb.field_72337_e, fb.field_72334_f));
                boxes.add(new AxisAlignedBB(fb.field_72340_a, hole.minY, fb.field_72339_c, fb.field_72336_d, hole.maxY, hole.minZ));
                boxes.add(new AxisAlignedBB(fb.field_72340_a, hole.minY, hole.maxZ, fb.field_72336_d, hole.maxY, fb.field_72334_f));
                break;
            }
            default: {
                throw new RuntimeException("switch falloff. " + String.valueOf(axis));
            }
        }
        return boxes;
    }
    
    private static boolean isUseThinFacades(final List<AxisAlignedBB> partBoxes) {
        final double min = 0.125;
        final double max = 0.875;
        for (final AxisAlignedBB bb : partBoxes) {
            int o = 0;
            o += ((bb.field_72336_d > 0.875) ? 1 : 0);
            o += ((bb.field_72337_e > 0.875) ? 1 : 0);
            o += ((bb.field_72334_f > 0.875) ? 1 : 0);
            o += ((bb.field_72340_a < 0.125) ? 1 : 0);
            o += ((bb.field_72338_b < 0.125) ? 1 : 0);
            o += ((bb.field_72339_c < 0.125) ? 1 : 0);
            if (o >= 2) {
                return true;
            }
        }
        return false;
    }
    
    static {
        THICK_FACADE_BOXES = new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.125, 1.0), new AxisAlignedBB(0.0, 0.875, 0.0, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.125), new AxisAlignedBB(0.0, 0.0, 0.875, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 0.125, 1.0, 1.0), new AxisAlignedBB(0.875, 0.0, 0.0, 1.0, 1.0, 1.0) };
        THIN_FACADE_BOXES = new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.0625, 1.0), new AxisAlignedBB(0.0, 0.9375, 0.0, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.0625), new AxisAlignedBB(0.0, 0.0, 0.9375, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 0.0625, 1.0, 1.0), new AxisAlignedBB(0.9375, 0.0, 0.0, 1.0, 1.0, 1.0) };
    }
}
