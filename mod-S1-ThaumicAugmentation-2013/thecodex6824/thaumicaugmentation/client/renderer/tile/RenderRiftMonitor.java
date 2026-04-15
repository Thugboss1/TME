// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.tile;

import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import thecodex6824.thaumicaugmentation.api.world.BiomeMonitorColors;
import thecodex6824.thaumicaugmentation.api.entity.IDimensionalFracture;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import java.util.concurrent.ExecutionException;
import thaumcraft.common.entities.EntityFluxRift;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import thecodex6824.thaumicaugmentation.client.renderer.texture.TATextures;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.tileentity.TileEntity;
import thaumcraft.client.lib.obj.AdvancedModelLoader;
import net.minecraft.util.ResourceLocation;
import thaumcraft.client.lib.obj.IModelCustom;
import thecodex6824.thaumicaugmentation.api.util.FluxRiftReconstructor;
import com.google.common.cache.Cache;
import thecodex6824.thaumicaugmentation.common.tile.TileRiftMonitor;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderRiftMonitor extends TileEntitySpecialRenderer<TileRiftMonitor>
{
    protected static final Cache<Integer, FluxRiftReconstructor> RIFTS;
    protected IModelCustom meter;
    
    public RenderRiftMonitor() {
        this.meter = AdvancedModelLoader.loadModel(new ResourceLocation("thaumcraft", "models/item/scanner.obj"));
    }
    
    public void render(final TileRiftMonitor te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        super.func_192841_a((TileEntity)te, x, y, z, partialTicks, destroyStage, alpha);
        final Entity target = te.getTarget();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179094_E();
        if (target != null) {
            GlStateManager.func_179137_b(0.5, 0.875 + Math.sin((te.func_145831_w().func_82737_E() + partialTicks) / 40.0) / 15.0, 0.5);
            GlStateManager.func_179139_a(0.25, 0.25, 0.25);
            GlStateManager.func_179114_b(te.func_145831_w().func_82737_E() % 360L + partialTicks, 0.0f, 1.0f, 0.0f);
        }
        else {
            GlStateManager.func_179137_b(0.5, 0.875, 0.5);
            GlStateManager.func_179139_a(0.25, 0.25, 0.25);
        }
        this.func_147499_a(TATextures.MONITOR_BASE_TEXTURE);
        this.meter.renderPart("scanner");
        this.func_147499_a(TATextures.MONITOR_GLASS_TEXTURE);
        this.meter.renderOnly(new String[] { "screen", "screen_back" });
        GlStateManager.func_179121_F();
        GlStateManager.func_179137_b(0.0, 1.0, 0.0);
        GlStateManager.func_179140_f();
        float r = 1.0f;
        float g = 1.0f;
        float b = 1.0f;
        float a = 1.0f;
        if (!te.getMode()) {
            r = 0.5f;
            g = 0.5f;
            b = 1.0f;
            a = 1.0f;
        }
        else {
            r = 0.55f;
            g = 0.75f;
            b = 0.55f;
            a = 1.0f;
        }
        final Tessellator t = Tessellator.func_178181_a();
        final BufferBuilder buffer = t.func_178180_c();
        GlStateManager.func_179131_c(r, g, b, a);
        GlStateManager.func_179129_p();
        this.func_147499_a(TATextures.SIDE);
        for (int i = 0; i < 4; ++i) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(0.5, 0.5, 0.5);
            GlStateManager.func_179114_b(90.0f * i, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179137_b(-0.5, -0.5, -0.5);
            buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            buffer.func_181662_b(0.0, 1.0, 0.0).func_187315_a(0.0, 1.0).func_181675_d();
            buffer.func_181662_b(1.0, 1.0, 0.0).func_187315_a(1.0, 1.0).func_181675_d();
            buffer.func_181662_b(1.0, 0.0, 0.0).func_187315_a(1.0, 0.0).func_181675_d();
            buffer.func_181662_b(0.0, 0.0, 0.0).func_187315_a(0.0, 0.0).func_181675_d();
            t.func_78381_a();
            GlStateManager.func_179121_F();
        }
        this.func_147499_a(TATextures.GRID);
        GlStateManager.func_179131_c(r / 2.0f, g / 2.0f, b / 2.0f, a);
        GlStateManager.func_179132_a(false);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(0.0, 0.0, 1.0).func_187315_a(0.0, 16.0).func_181675_d();
        buffer.func_181662_b(1.0, 0.0, 1.0).func_187315_a(16.0, 16.0).func_181675_d();
        buffer.func_181662_b(1.0, 0.0, 0.0).func_187315_a(16.0, 0.0).func_181675_d();
        buffer.func_181662_b(0.0, 0.0, 0.0).func_187315_a(0.0, 0.0).func_181675_d();
        t.func_78381_a();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179131_c(r, g, b, a);
        GlStateManager.func_179089_o();
        if (target instanceof EntityFluxRift && ((EntityFluxRift)target).getRiftSize() > 0) {
            FluxRiftReconstructor rift = null;
            try {
                rift = (FluxRiftReconstructor)RenderRiftMonitor.RIFTS.get((Object)target.func_145782_y(), () -> new FluxRiftReconstructor(((EntityFluxRift)target).getRiftSeed(), ((EntityFluxRift)target).getRiftSize()));
            }
            catch (final ExecutionException ex) {
                throw new RuntimeException(ex);
            }
            if (!te.getMode()) {
                GlStateManager.func_179137_b(0.5, 0.4375, 0.5);
                GlStateManager.func_179139_a(0.0625, 0.0625, 0.0625);
                for (int j = 0; j < 2; ++j) {
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179114_b(180.0f * j, 0.0f, 1.0f, 0.0f);
                    for (int offset = 0; offset < 2; ++offset) {
                        buffer.func_181668_a(5, DefaultVertexFormats.field_181707_g);
                        buffer.func_181662_b(4.0, -6.0 - offset, 5.0).func_187315_a(0.0, 0.0).func_181675_d();
                        buffer.func_181662_b(5.0, -6.0 - offset, 5.0).func_187315_a(1.0, 0.0).func_181675_d();
                        buffer.func_181662_b(4.0, -5.0 - offset, 5.0).func_187315_a(0.0, 1.0).func_181675_d();
                        buffer.func_181662_b(5.0, -5.0 - offset, 5.0).func_187315_a(1.0, 1.0).func_181675_d();
                        buffer.func_181662_b(5.0, -5.0 - offset, 4.0).func_187315_a(1.0, 0.0).func_181675_d();
                        buffer.func_181662_b(5.0, -6.0 - offset, 5.0).func_187315_a(0.0, 1.0).func_181675_d();
                        buffer.func_181662_b(5.0, -6.0 - offset, 4.0).func_187315_a(0.0, 0.0).func_181675_d();
                        buffer.func_181662_b(4.0, -6.0 - offset, 5.0).func_187315_a(1.0, 1.0).func_181675_d();
                        buffer.func_181662_b(4.0, -6.0 - offset, 4.0).func_187315_a(1.0, 0.0).func_181675_d();
                        buffer.func_181662_b(4.0, -5.0 - offset, 5.0).func_187315_a(0.0, 1.0).func_181675_d();
                        buffer.func_181662_b(4.0, -5.0 - offset, 4.0).func_187315_a(0.0, 0.0).func_181675_d();
                        buffer.func_181662_b(5.0, -5.0 - offset, 4.0).func_187315_a(1.0, 0.0).func_181675_d();
                        buffer.func_181662_b(4.0, -6.0 - offset, 4.0).func_187315_a(0.0, 1.0).func_181675_d();
                        buffer.func_181662_b(5.0, -6.0 - offset, 4.0).func_187315_a(1.0, 1.0).func_181675_d();
                        t.func_78381_a();
                    }
                    GlStateManager.func_179121_F();
                }
            }
            else {
                rift = rift.onlyCenterPoints(Math.min(rift.getPoints().length, 24));
                final AxisAlignedBB box = rift.getBoundingBox();
                GlStateManager.func_179137_b(0.5, 0.5, 0.5);
                double largestFactor = Math.max(Math.max(Math.abs(box.field_72340_a), Math.abs(box.field_72336_d)), Math.max(Math.max(Math.abs(box.field_72338_b), Math.abs(box.field_72337_e)), Math.max(Math.abs(box.field_72339_c), Math.abs(box.field_72334_f))));
                largestFactor = Math.max(largestFactor, Math.max(box.field_72336_d - box.field_72340_a, Math.max(box.field_72337_e - box.field_72338_b, box.field_72334_f - box.field_72339_c)) + 1.0);
                GlStateManager.func_179139_a(1.0 / largestFactor, 1.0 / largestFactor, 1.0 / largestFactor);
                GlStateManager.func_179137_b(-(box.field_72336_d - Math.abs(box.field_72340_a)) / 2.0, -(box.field_72337_e - Math.abs(box.field_72338_b)) / 2.0, -(box.field_72334_f - Math.abs(box.field_72339_c)) / 2.0);
                GlStateManager.func_179129_p();
            }
            ThaumicAugmentation.proxy.getRenderHelper().renderFluxRiftSolidLayer(rift, (int)((EntityFluxRift)target).getRiftStability(), partialTicks, 6, r, g, b, a, false, 2);
            if (te.getMode()) {
                GlStateManager.func_179089_o();
            }
        }
        else if (target instanceof IDimensionalFracture) {
            if (!te.getMode()) {
                GlStateManager.func_179137_b(0.5, 0.05, 0.5);
                final Biome biome = ((IDimensionalFracture)target).getDestinationBiome();
                if (biome != null) {
                    final BiomeMonitorColors.MonitorColors colors = BiomeMonitorColors.getMonitorColors(biome);
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179139_a(0.0625, 0.0625, 0.0625);
                    final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
                    for (int cubeZ = -3; cubeZ < 4; ++cubeZ) {
                        for (int cubeX = -3; cubeX < 4; ++cubeX) {
                            pos.func_181079_c(cubeX, (int)y, cubeZ);
                            int color = 0;
                            if (Math.abs(cubeX) < 2 && Math.abs(cubeZ) < 2) {
                                color = (((colors.getGrassColor() & 0xFF000000) != 0x0) ? biome.func_180627_b((BlockPos)pos) : colors.getGrassColor());
                            }
                            else if (Math.abs(cubeX) < 3 && Math.abs(cubeZ) < 3) {
                                color = (((colors.getPlantColor() & 0xFF000000) != 0x0) ? biome.func_180625_c((BlockPos)pos) : colors.getPlantColor());
                            }
                            else {
                                color = (((colors.getWaterColor() & 0xFF000000) != 0x0) ? (0x3F76E4 & biome.func_185361_o()) : colors.getWaterColor());
                            }
                            final float cR = (color >> 16 & 0xFF) / 255.0f;
                            final float cG = (color >> 8 & 0xFF) / 255.0f;
                            final float cB = (color & 0xFF) / 255.0f;
                            GlStateManager.func_179131_c(cR, cG, cB, a);
                            buffer.func_181668_a(5, DefaultVertexFormats.field_181707_g);
                            buffer.func_181662_b(cubeX - 0.5, 0.0, cubeZ + 0.5).func_187315_a(0.0, 0.0).func_181675_d();
                            buffer.func_181662_b(cubeX + 0.5, 0.0, cubeZ + 0.5).func_187315_a(1.0, 0.0).func_181675_d();
                            buffer.func_181662_b(cubeX - 0.5, 1.0, cubeZ + 0.5).func_187315_a(0.0, 1.0).func_181675_d();
                            buffer.func_181662_b(cubeX + 0.5, 1.0, cubeZ + 0.5).func_187315_a(1.0, 1.0).func_181675_d();
                            buffer.func_181662_b(cubeX + 0.5, 1.0, cubeZ - 0.5).func_187315_a(1.0, 0.0).func_181675_d();
                            buffer.func_181662_b(cubeX + 0.5, 0.0, cubeZ + 0.5).func_187315_a(0.0, 1.0).func_181675_d();
                            buffer.func_181662_b(cubeX + 0.5, 0.0, cubeZ - 0.5).func_187315_a(0.0, 0.0).func_181675_d();
                            buffer.func_181662_b(cubeX - 0.5, 0.0, cubeZ + 0.5).func_187315_a(1.0, 1.0).func_181675_d();
                            buffer.func_181662_b(cubeX - 0.5, 0.0, cubeZ - 0.5).func_187315_a(1.0, 0.0).func_181675_d();
                            buffer.func_181662_b(cubeX - 0.5, 1.0, cubeZ + 0.5).func_187315_a(0.0, 1.0).func_181675_d();
                            buffer.func_181662_b(cubeX - 0.5, 1.0, cubeZ - 0.5).func_187315_a(0.0, 0.0).func_181675_d();
                            buffer.func_181662_b(cubeX + 0.5, 1.0, cubeZ - 0.5).func_187315_a(1.0, 0.0).func_181675_d();
                            buffer.func_181662_b(cubeX - 0.5, 0.0, cubeZ - 0.5).func_187315_a(0.0, 1.0).func_181675_d();
                            buffer.func_181662_b(cubeX + 0.5, 0.0, cubeZ - 0.5).func_187315_a(1.0, 1.0).func_181675_d();
                            t.func_78381_a();
                        }
                    }
                    GlStateManager.func_179121_F();
                }
                GlStateManager.func_179137_b(0.0, 0.1, 0.0);
                GlStateManager.func_179139_a(0.25, 0.25, 0.25);
            }
            else {
                final AxisAlignedBB box2 = target.func_174813_aQ().func_191194_a(target.func_174791_d().func_186678_a(-1.0));
                GlStateManager.func_179137_b(0.5, 0.0, 0.5);
                final double largestFactor2 = Math.max(Math.max(Math.abs(box2.field_72340_a), Math.abs(box2.field_72336_d)), Math.max(Math.max(Math.abs(box2.field_72338_b), Math.abs(box2.field_72337_e)), Math.max(Math.abs(box2.field_72339_c), Math.abs(box2.field_72334_f))));
                GlStateManager.func_179139_a(1.0 / largestFactor2, 1.0 / largestFactor2, 1.0 / largestFactor2);
            }
            final IDimensionalFracture frac = (IDimensionalFracture)target;
            ThaumicAugmentation.proxy.getRenderHelper().renderDimensionalFractureSolidLayer(frac.isOpen(), target.func_130014_f_().func_82737_E(), frac.getTimeOpened(), frac.getOpeningDuration(), partialTicks, 6, r, g, b, a, false, 2);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179084_k();
        GlStateManager.func_179145_e();
        GlStateManager.func_179121_F();
    }
    
    static {
        RIFTS = CacheBuilder.newBuilder().concurrencyLevel(1).expireAfterAccess(5L, TimeUnit.SECONDS).build();
    }
}
