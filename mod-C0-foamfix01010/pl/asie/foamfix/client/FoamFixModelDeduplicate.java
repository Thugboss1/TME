// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.client;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.lang.reflect.Field;
import java.util.Map;
import net.minecraft.client.renderer.block.model.MultipartBakedModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraftforge.client.model.IModel;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import pl.asie.foamfix.ProxyClient;
import net.minecraftforge.fml.common.ProgressManager;
import net.minecraft.util.ResourceLocation;
import pl.asie.foamfix.FoamFix;
import java.util.Collections;
import pl.asie.foamfix.util.MethodHandleHelper;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import pl.asie.foamfix.shared.FoamFixShared;
import java.util.Iterator;
import gnu.trove.map.TObjectIntMap;
import java.util.List;
import java.io.PrintWriter;
import java.io.File;
import java.util.function.ToIntFunction;
import java.util.Comparator;
import java.util.Collection;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import gnu.trove.map.hash.TObjectIntHashMap;
import java.util.ArrayList;
import net.minecraftforge.client.event.ModelBakeEvent;

public final class FoamFixModelDeduplicate
{
    public static final FoamFixModelDeduplicate INSTANCE;
    
    private FoamFixModelDeduplicate() {
    }
    
    private void debugCountModels(final ModelBakeEvent event) {
        final List<String> bmNames = new ArrayList<String>();
        final TObjectIntMap<String> bmCountMod = (TObjectIntMap<String>)new TObjectIntHashMap();
        final TObjectIntMap<String> bmCountVariant = (TObjectIntMap<String>)new TObjectIntHashMap();
        for (final ModelResourceLocation loc : event.getModelRegistry().func_148742_b()) {
            bmNames.add(loc.toString());
            bmCountMod.adjustOrPutValue((Object)loc.func_110624_b(), 1, 1);
            bmCountVariant.adjustOrPutValue((Object)(loc.func_110624_b() + ":" + loc.func_110623_a()), 1, 1);
        }
        final List<String> bmCountModKeys = new ArrayList<String>(bmCountMod.keySet());
        final List<String> bmCountVariantKeys = new ArrayList<String>(bmCountVariant.keySet());
        bmNames.sort(Comparator.naturalOrder());
        bmCountModKeys.sort(Comparator.comparingInt(bmCountMod::get).reversed());
        bmCountVariantKeys.sort(Comparator.comparingInt(bmCountVariant::get).reversed());
        try {
            File outFile = new File("foamfixBakedModelNames.txt");
            PrintWriter writer = new PrintWriter(outFile);
            for (final String s : bmNames) {
                writer.println(s);
            }
            writer.close();
            outFile = new File("foamfixBakedModelCountsPerMod.txt");
            writer = new PrintWriter(outFile);
            for (final String s : bmCountModKeys) {
                writer.println(s + ": " + bmCountMod.get((Object)s));
            }
            writer.close();
            outFile = new File("foamfixBakedModelCountsPerBlock.txt");
            writer = new PrintWriter(outFile);
            for (final String s : bmCountVariantKeys) {
                writer.println(s + ": " + bmCountVariant.get((Object)s));
            }
            writer.close();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void onModelBake(final ModelBakeEvent event) {
        if (FoamFixShared.config.dbgCountModels) {
            this.debugCountModels(event);
        }
        Map<ResourceLocation, IModel> cache;
        try {
            cache = MethodHandleHelper.findFieldGetter(ModelLoaderRegistry.class, "cache").invoke();
        }
        catch (final Throwable t) {
            t.printStackTrace();
            cache = Collections.emptyMap();
        }
        if (FoamFixShared.config.clWipeModelCache) {
            int itemsCleared = 0;
            FoamFix.logger.info("Clearing ModelLoaderRegistry cache (" + cache.size() + " items)...");
            final int cacheSize = cache.size();
            cache.entrySet().removeIf(e -> {
                final ResourceLocation r = e.getKey();
                if ("minecraft".equals(r.func_110624_b()) || "fml".equals(r.func_110624_b()) || "forge".equals(r.func_110624_b())) {
                    if (r.func_110623_a().endsWith("/generated")) {
                        return false;
                    }
                    else {
                        return !r.func_110623_a().startsWith("builtin/");
                    }
                }
                else {
                    return true;
                }
            });
            itemsCleared += cacheSize - cache.size();
            FoamFix.logger.info("Cleared " + itemsCleared + " objects.");
            cache = Collections.emptyMap();
        }
        if (FoamFixShared.config.geDeduplicate) {
            FoamFix.logger.info("Deduplicating models...");
            try {
                if (cache != null) {
                    int bakeBarLength = 2;
                    if (FoamFixShared.config.clDeduplicateIModels) {
                        bakeBarLength += cache.size();
                    }
                    final ProgressManager.ProgressBar bakeBar = ProgressManager.push("FoamFix: deduplicating", bakeBarLength);
                    if (ProxyClient.deduplicator == null) {
                        ProxyClient.deduplicator = new Deduplicator();
                    }
                    ProxyClient.deduplicator.maxRecursion = FoamFixShared.config.clDeduplicateRecursionLevel;
                    ProxyClient.deduplicator.addObjects(ForgeRegistries.BLOCKS.getKeys());
                    ProxyClient.deduplicator.addObjects(ForgeRegistries.ITEMS.getKeys());
                    try {
                        bakeBar.step("Vertex formats");
                        for (final Field f : DefaultVertexFormats.class.getDeclaredFields()) {
                            if (f.getType() == VertexFormat.class) {
                                f.setAccessible(true);
                                ProxyClient.deduplicator.deduplicateObject(f.get(null), 0);
                            }
                        }
                    }
                    catch (final Exception ex) {}
                    if (FoamFixShared.config.clDeduplicateIModels) {
                        for (final ResourceLocation loc : cache.keySet()) {
                            final IModel model = cache.get(loc);
                            final String modelName = loc.toString();
                            bakeBar.step(String.format("[%s]", modelName));
                            try {
                                ProxyClient.deduplicator.addObject(loc);
                                ProxyClient.deduplicator.deduplicateObject(model, 0);
                            }
                            catch (final Exception ex2) {}
                        }
                    }
                    try {
                        bakeBar.step("Stats");
                        for (final Field f : StatList.class.getDeclaredFields()) {
                            if (f.getType() == StatBase[].class) {
                                f.setAccessible(true);
                                for (final StatBase statBase : (StatBase[])f.get(null)) {
                                    ProxyClient.deduplicator.deduplicateObject(statBase, 0);
                                }
                            }
                        }
                        for (final StatBase statBase2 : StatList.field_75940_b) {
                            ProxyClient.deduplicator.deduplicateObject(statBase2, 0);
                        }
                    }
                    catch (final Exception ex3) {}
                    ProgressManager.pop(bakeBar);
                }
            }
            catch (final Throwable t) {
                t.printStackTrace();
            }
            if (FoamFixShared.config.clDeduplicateModels) {
                final ProgressManager.ProgressBar bakeBar2 = ProgressManager.push("FoamFix: deduplicating", event.getModelRegistry().func_148742_b().size());
                if (ProxyClient.deduplicator == null) {
                    ProxyClient.deduplicator = new Deduplicator();
                }
                ProxyClient.deduplicator.maxRecursion = FoamFixShared.config.clDeduplicateRecursionLevel;
                FoamFix.logger.info("Deduplicating models...");
                for (final ModelResourceLocation loc2 : event.getModelRegistry().func_148742_b()) {
                    IBakedModel model2 = (IBakedModel)event.getModelRegistry().func_82594_a((Object)loc2);
                    final String modelName2 = loc2.toString();
                    bakeBar2.step(String.format("[%s]", modelName2));
                    if (model2 instanceof MultipartBakedModel) {
                        final Deduplicator deduplicator = ProxyClient.deduplicator;
                        ++deduplicator.successfuls;
                        model2 = (IBakedModel)new FoamyMultipartBakedModel((MultipartBakedModel)model2);
                    }
                    try {
                        ProxyClient.deduplicator.addObject(loc2);
                        event.getModelRegistry().func_82595_a((Object)loc2, (Object)ProxyClient.deduplicator.deduplicateObject(model2, 0));
                    }
                    catch (final Exception ex4) {}
                }
                ProgressManager.pop(bakeBar2);
                FoamFix.logger.info("Deduplicated " + ProxyClient.deduplicator.successfuls + " (+ " + ProxyClient.deduplicator.successfulTrims + ") objects.");
            }
        }
        ProxyClient.deduplicator = null;
        FoamFix.updateRamSaved();
    }
    
    static {
        INSTANCE = new FoamFixModelDeduplicate();
    }
}
