// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.client;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import li.cil.scannable.integration.optifine.ProxyOptiFine;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import li.cil.scannable.client.renderer.ScannerRenderer;
import java.util.Comparator;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.util.math.MathHelper;
import li.cil.scannable.common.init.Items;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import li.cil.scannable.common.capabilities.CapabilityScanResultProvider;
import li.cil.scannable.common.config.Settings;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import javax.annotation.Nullable;
import net.minecraft.util.math.Vec3d;
import li.cil.scannable.api.scanning.ScanResult;
import java.util.List;
import java.util.Map;
import li.cil.scannable.api.scanning.ScanResultProvider;
import java.util.Set;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public enum ScanManager
{
    INSTANCE;
    
    private final Set<ScanResultProvider> collectingProviders;
    private final Map<ScanResultProvider, List<ScanResult>> collectingResults;
    private final Map<ScanResultProvider, List<ScanResult>> pendingResults;
    private final Map<ScanResultProvider, List<ScanResult>> renderingResults;
    private final List<ScanResult> renderingList;
    private int scanningTicks;
    private long currentStart;
    @Nullable
    private Vec3d lastScanCenter;
    
    private ScanManager() {
        this.collectingProviders = new HashSet<ScanResultProvider>();
        this.collectingResults = new HashMap<ScanResultProvider, List<ScanResult>>();
        this.pendingResults = new HashMap<ScanResultProvider, List<ScanResult>>();
        this.renderingResults = new HashMap<ScanResultProvider, List<ScanResult>>();
        this.renderingList = new ArrayList<ScanResult>();
        this.scanningTicks = -1;
        this.currentStart = -1L;
    }
    
    private static int computeTargetRadius() {
        return Minecraft.func_71410_x().field_71474_y.field_151451_c * 16 - 10;
    }
    
    public static int computeScanGrowthDuration() {
        return 2000 * Minecraft.func_71410_x().field_71474_y.field_151451_c / 12;
    }
    
    public static float computeRadius(final long start, final float duration) {
        final float r1 = (float)computeTargetRadius();
        final float t1 = duration;
        final float b = 200.0f;
        final float n = 1.0f / ((t1 + 200.0f) * (t1 + 200.0f) - 40000.0f);
        final float a = -r1 * 200.0f * 200.0f * n;
        final float c = r1 * n;
        final float t2 = (float)(System.currentTimeMillis() - start);
        return 10.0f + a + (t2 + 200.0f) * (t2 + 200.0f) * c;
    }
    
    public void beginScan(final EntityPlayer player, final List<ItemStack> modules) {
        this.cancelScan();
        float scanRadius = (float)Settings.getBaseScanRadius();
        for (final ItemStack module : modules) {
            final ScanResultProvider provider = (ScanResultProvider)module.getCapability((Capability)CapabilityScanResultProvider.SCAN_RESULT_PROVIDER_CAPABILITY, (EnumFacing)null);
            if (provider != null) {
                this.collectingProviders.add(provider);
            }
            if (Items.isModuleRange(module)) {
                scanRadius += MathHelper.func_76123_f(Settings.getBaseScanRadius() / 2.0f);
            }
        }
        if (this.collectingProviders.isEmpty()) {
            return;
        }
        final Vec3d center = player.func_174791_d();
        final Iterator<ScanResultProvider> iterator2 = this.collectingProviders.iterator();
        while (iterator2.hasNext()) {
            final ScanResultProvider provider = iterator2.next();
            provider.initialize(player, modules, center, scanRadius, 40);
        }
    }
    
    public void updateScan(final Entity entity, final boolean finish) {
        final int remaining = 40 - this.scanningTicks;
        ScanResultProvider provider = null;
        if (finish) {
            for (int i = 0; i < remaining; ++i) {
                final Iterator<ScanResultProvider> iterator = this.collectingProviders.iterator();
                while (iterator.hasNext()) {
                    provider = iterator.next();
                    provider.computeScanResults(result -> this.collectingResults.computeIfAbsent(provider, p -> new ArrayList()).add(result));
                }
            }
            for (final ScanResultProvider provider2 : this.collectingProviders) {
                provider2.reset();
            }
            this.clear();
            this.lastScanCenter = entity.func_174791_d();
            this.currentStart = System.currentTimeMillis();
            this.pendingResults.putAll(this.collectingResults);
            this.pendingResults.values().forEach(list -> list.sort(Comparator.comparing(result -> -this.lastScanCenter.func_72438_d(result.getPosition()))));
            ScannerRenderer.INSTANCE.ping(this.lastScanCenter);
            this.cancelScan();
            return;
        }
        if (remaining <= 0) {
            return;
        }
        for (final ScanResultProvider provider2 : this.collectingProviders) {
            provider2.computeScanResults(result -> this.collectingResults.computeIfAbsent(provider, p -> new ArrayList()).add(result));
        }
        ++this.scanningTicks;
    }
    
    public void cancelScan() {
        this.collectingProviders.clear();
        this.collectingResults.clear();
        this.scanningTicks = 0;
    }
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        if (this.lastScanCenter == null || this.currentStart < 0L) {
            return;
        }
        if (10000 < (int)(System.currentTimeMillis() - this.currentStart)) {
            this.pendingResults.clear();
            synchronized (this.renderingResults) {
                if (!this.renderingResults.isEmpty()) {
                    final Iterator<Map.Entry<ScanResultProvider, List<ScanResult>>> iterator = this.renderingResults.entrySet().iterator();
                    while (iterator.hasNext()) {
                        final Map.Entry<ScanResultProvider, List<ScanResult>> entry = iterator.next();
                        final List<ScanResult> list = entry.getValue();
                        for (int i = MathHelper.func_76123_f(list.size() / 2.0f); i > 0; --i) {
                            list.remove(list.size() - 1);
                        }
                        if (list.isEmpty()) {
                            iterator.remove();
                        }
                    }
                }
                if (this.renderingResults.isEmpty()) {
                    this.clear();
                }
            }
            return;
        }
        if (this.pendingResults.size() <= 0) {
            return;
        }
        final float radius = computeRadius(this.currentStart, (float)computeScanGrowthDuration());
        final float sqRadius = radius * radius;
        final Iterator<Map.Entry<ScanResultProvider, List<ScanResult>>> iterator2 = this.pendingResults.entrySet().iterator();
        while (iterator2.hasNext()) {
            final Map.Entry<ScanResultProvider, List<ScanResult>> entry2 = iterator2.next();
            final ScanResultProvider provider = entry2.getKey();
            final List<ScanResult> results = entry2.getValue();
            while (results.size() > 0) {
                final ScanResult result = results.get(results.size() - 1);
                final Vec3d position = result.getPosition();
                if (this.lastScanCenter.func_72436_e(position) > sqRadius) {
                    break;
                }
                results.remove(results.size() - 1);
                if (!provider.isValid(result)) {
                    continue;
                }
                synchronized (this.renderingResults) {
                    this.renderingResults.computeIfAbsent(provider, p -> new ArrayList()).add(result);
                }
            }
            if (results.size() == 0) {
                iterator2.remove();
            }
        }
    }
    
    @SubscribeEvent
    public void onRenderLast(final RenderWorldLastEvent event) {
        final boolean isUsingShaders = ProxyOptiFine.INSTANCE.isShaderPackLoaded();
        if (isUsingShaders) {
            return;
        }
        synchronized (this.renderingResults) {
            if (this.renderingResults.isEmpty()) {
                return;
            }
            this.render(event.getPartialTicks());
        }
    }
    
    @SubscribeEvent
    public void onPreRenderGameOverlay(final RenderGameOverlayEvent.Pre event) {
        if (event.getType() != RenderGameOverlayEvent.ElementType.ALL) {
            return;
        }
        final boolean isUsingShaders = ProxyOptiFine.INSTANCE.isShaderPackLoaded();
        if (!isUsingShaders) {
            return;
        }
        synchronized (this.renderingResults) {
            if (this.renderingResults.isEmpty()) {
                return;
            }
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
    
    private void render(final float partialTicks) {
        final Minecraft mc = Minecraft.func_71410_x();
        final Entity entity = mc.func_175606_aa();
        if (entity == null) {
            return;
        }
        final ICamera frustum = (ICamera)new Frustum();
        final double posX = entity.field_70142_S + (entity.field_70165_t - entity.field_70142_S) * partialTicks;
        final double posY = entity.field_70137_T + (entity.field_70163_u - entity.field_70137_T) * partialTicks;
        final double posZ = entity.field_70136_U + (entity.field_70161_v - entity.field_70136_U) * partialTicks;
        frustum.func_78547_a(posX, posY, posZ);
        GlStateManager.func_179144_i(0);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        for (final Map.Entry<ScanResultProvider, List<ScanResult>> entry : this.renderingResults.entrySet()) {
            for (final ScanResult result : entry.getValue()) {
                final AxisAlignedBB bounds = result.getRenderBounds();
                if (bounds == null || frustum.func_78546_a(bounds)) {
                    this.renderingList.add(result);
                }
            }
            if (!this.renderingList.isEmpty()) {
                entry.getKey().render(entity, this.renderingList, partialTicks);
                this.renderingList.clear();
            }
        }
    }
    
    private void clear() {
        this.pendingResults.clear();
        synchronized (this.renderingResults) {
            this.renderingResults.forEach((provider, results) -> provider.reset());
            this.renderingResults.clear();
        }
        this.lastScanCenter = null;
        this.currentStart = -1L;
    }
}
