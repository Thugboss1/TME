// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.entity.model.anim.ModelUpdater;
import java.util.Iterator;
import java.util.Set;
import net.optifine.entity.model.anim.IModelResolver;
import java.util.Collection;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import net.optifine.entity.model.anim.ModelResolver;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CustomEntityModels
{
    private static boolean active;
    private static Map<Class, bzg> originalEntityRenderMap;
    private static Map<Class, bwy> originalTileEntityRenderMap;
    
    public static void update() {
        final Map<Class, bzg> entityRenderMap = getEntityRenderMap();
        final Map<Class, bwy> tileEntityRenderMap = getTileEntityRenderMap();
        if (entityRenderMap == null) {
            Config.warn("Entity render map not found, custom entity models are DISABLED.");
            return;
        }
        if (tileEntityRenderMap == null) {
            Config.warn("Tile entity render map not found, custom entity models are DISABLED.");
            return;
        }
        CustomEntityModels.active = false;
        entityRenderMap.clear();
        tileEntityRenderMap.clear();
        entityRenderMap.putAll(CustomEntityModels.originalEntityRenderMap);
        tileEntityRenderMap.putAll(CustomEntityModels.originalTileEntityRenderMap);
        if (!Config.isCustomEntityModels()) {
            return;
        }
        final nf[] locs = getModelLocations();
        for (int i = 0; i < locs.length; ++i) {
            final nf loc = locs[i];
            Config.dbg("CustomEntityModel: " + loc.a());
            final IEntityRenderer rc = parseEntityRender(loc);
            if (rc != null) {
                final Class entityClass = rc.getEntityClass();
                if (entityClass != null) {
                    if (rc instanceof bzg) {
                        entityRenderMap.put(entityClass, (bzg)rc);
                    }
                    else if (rc instanceof bwy) {
                        tileEntityRenderMap.put(entityClass, (bwy)rc);
                    }
                    else {
                        Config.warn("Unknown renderer type: " + rc.getClass().getName());
                    }
                    CustomEntityModels.active = true;
                }
            }
        }
    }
    
    private static Map<Class, bzg> getEntityRenderMap() {
        final bzf rm = bib.z().ac();
        final Map<Class, bzg> entityRenderMap = rm.getEntityRenderMap();
        if (entityRenderMap == null) {
            return null;
        }
        if (CustomEntityModels.originalEntityRenderMap == null) {
            CustomEntityModels.originalEntityRenderMap = new HashMap<Class, bzg>(entityRenderMap);
        }
        return entityRenderMap;
    }
    
    private static Map<Class, bwy> getTileEntityRenderMap() {
        final Map<Class, bwy> tileEntityRenderMap = bwx.a.n;
        if (CustomEntityModels.originalTileEntityRenderMap == null) {
            CustomEntityModels.originalTileEntityRenderMap = new HashMap<Class, bwy>(tileEntityRenderMap);
        }
        return tileEntityRenderMap;
    }
    
    private static nf[] getModelLocations() {
        final String prefix = "optifine/cem/";
        final String suffix = ".jem";
        final List<nf> resourceLocations = new ArrayList<nf>();
        final String[] names = CustomModelRegistry.getModelNames();
        for (int i = 0; i < names.length; ++i) {
            final String name = names[i];
            final String path = prefix + name + suffix;
            final nf loc = new nf(path);
            if (Config.hasResource(loc)) {
                resourceLocations.add(loc);
            }
        }
        final nf[] locs = resourceLocations.toArray(new nf[resourceLocations.size()]);
        return locs;
    }
    
    private static IEntityRenderer parseEntityRender(final nf location) {
        try {
            final JsonObject jo = CustomEntityModelParser.loadJson(location);
            final IEntityRenderer render = parseEntityRender(jo, location.a());
            return render;
        }
        catch (final IOException e) {
            Config.error("" + e.getClass().getName() + ": " + e.getMessage());
            return null;
        }
        catch (final JsonParseException e2) {
            Config.error("" + e2.getClass().getName() + ": " + e2.getMessage());
            return null;
        }
        catch (final Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }
    
    private static IEntityRenderer parseEntityRender(final JsonObject obj, final String path) {
        final CustomEntityRenderer cer = CustomEntityModelParser.parseEntityRender(obj, path);
        final String name = cer.getName();
        final ModelAdapter modelAdapter = CustomModelRegistry.getModelAdapter(name);
        checkNull(modelAdapter, "Entity not found: " + name);
        final Class entityClass = modelAdapter.getEntityClass();
        checkNull(entityClass, "Entity class not found: " + name);
        final IEntityRenderer render = makeEntityRender(modelAdapter, cer);
        if (render == null) {
            return null;
        }
        render.setEntityClass(entityClass);
        return render;
    }
    
    private static IEntityRenderer makeEntityRender(final ModelAdapter modelAdapter, final CustomEntityRenderer cer) {
        final nf textureLocation = cer.getTextureLocation();
        final CustomModelRenderer[] modelRenderers = cer.getCustomModelRenderers();
        float shadowSize = cer.getShadowSize();
        if (shadowSize < 0.0f) {
            shadowSize = modelAdapter.getShadowSize();
        }
        final bqf model = modelAdapter.makeModel();
        if (model == null) {
            return null;
        }
        final ModelResolver mr = new ModelResolver(modelAdapter, model, modelRenderers);
        if (!modifyModel(modelAdapter, model, modelRenderers, mr)) {
            return null;
        }
        final IEntityRenderer r = modelAdapter.makeEntityRender(model, shadowSize);
        if (r == null) {
            throw new JsonParseException("Entity renderer is null, model: " + modelAdapter.getName() + ", adapter: " + modelAdapter.getClass().getName());
        }
        if (textureLocation != null) {
            r.setLocationTextureCustom(textureLocation);
        }
        return r;
    }
    
    private static boolean modifyModel(final ModelAdapter modelAdapter, final bqf model, final CustomModelRenderer[] modelRenderers, final ModelResolver mr) {
        for (int i = 0; i < modelRenderers.length; ++i) {
            final CustomModelRenderer cmr = modelRenderers[i];
            if (!modifyModel(modelAdapter, model, cmr, mr)) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean modifyModel(final ModelAdapter modelAdapter, final bqf model, final CustomModelRenderer customModelRenderer, final ModelResolver modelResolver) {
        final String modelPart = customModelRenderer.getModelPart();
        final brs parent = modelAdapter.getModelRenderer(model, modelPart);
        if (parent == null) {
            Config.warn("Model part not found: " + modelPart + ", model: " + model);
            return false;
        }
        if (!customModelRenderer.isAttach()) {
            if (parent.l != null) {
                parent.l.clear();
            }
            if (parent.spriteList != null) {
                parent.spriteList.clear();
            }
            if (parent.m != null) {
                final brs[] mrs = modelAdapter.getModelRenderers(model);
                final Set<brs> setMrs = Collections.newSetFromMap(new IdentityHashMap<brs, Boolean>());
                setMrs.addAll(Arrays.asList(mrs));
                final List<brs> childModels = parent.m;
                final Iterator it = childModels.iterator();
                while (it.hasNext()) {
                    final brs mr = it.next();
                    if (setMrs.contains(mr)) {
                        continue;
                    }
                    it.remove();
                }
            }
        }
        parent.a(customModelRenderer.getModelRenderer());
        final ModelUpdater mu = customModelRenderer.getModelUpdater();
        if (mu != null) {
            modelResolver.setThisModelRenderer(customModelRenderer.getModelRenderer());
            modelResolver.setPartModelRenderer(parent);
            if (!mu.initialize(modelResolver)) {
                return false;
            }
            customModelRenderer.getModelRenderer().setModelUpdater(mu);
        }
        return true;
    }
    
    private static void checkNull(final Object obj, final String msg) {
        if (obj == null) {
            throw new JsonParseException(msg);
        }
    }
    
    public static boolean isActive() {
        return CustomEntityModels.active;
    }
    
    static {
        CustomEntityModels.active = false;
        CustomEntityModels.originalEntityRenderMap = null;
        CustomEntityModels.originalTileEntityRenderMap = null;
    }
}
