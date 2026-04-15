// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Properties;
import net.optifine.config.ItemLocator;
import net.optifine.config.IObjectLocator;
import net.optifine.config.EntityClassLocator;
import net.optifine.config.ConnectedParser;
import net.optifine.util.PropertiesOrdered;
import java.io.InputStream;
import java.io.IOException;
import net.optifine.reflect.ReflectorForge;
import java.util.List;
import java.util.Map;

public class DynamicLights
{
    private static DynamicLightsMap mapDynamicLights;
    private static Map<Class, Integer> mapEntityLightLevels;
    private static Map<ain, Integer> mapItemLightLevels;
    private static long timeUpdateMs;
    private static final double MAX_DIST = 7.5;
    private static final double MAX_DIST_SQ = 56.25;
    private static final int LIGHT_LEVEL_MAX = 15;
    private static final int LIGHT_LEVEL_FIRE = 15;
    private static final int LIGHT_LEVEL_BLAZE = 10;
    private static final int LIGHT_LEVEL_MAGMA_CUBE = 8;
    private static final int LIGHT_LEVEL_MAGMA_CUBE_CORE = 13;
    private static final int LIGHT_LEVEL_GLOWSTONE_DUST = 8;
    private static final int LIGHT_LEVEL_PRISMARINE_CRYSTALS = 8;
    private static final my<aip> PARAMETER_ITEM_STACK;
    private static boolean initialized;
    
    public static void entityAdded(final vg entityIn, final buy renderGlobal) {
    }
    
    public static void entityRemoved(final vg entityIn, final buy renderGlobal) {
        synchronized (DynamicLights.mapDynamicLights) {
            final DynamicLight dynamicLight = DynamicLights.mapDynamicLights.remove(entityIn.S());
            if (dynamicLight != null) {
                dynamicLight.updateLitChunks(renderGlobal);
            }
        }
    }
    
    public static void update(final buy renderGlobal) {
        final long timeNowMs = System.currentTimeMillis();
        if (timeNowMs < DynamicLights.timeUpdateMs + 50L) {
            return;
        }
        DynamicLights.timeUpdateMs = timeNowMs;
        if (!DynamicLights.initialized) {
            initialize();
        }
        synchronized (DynamicLights.mapDynamicLights) {
            updateMapDynamicLights(renderGlobal);
            if (DynamicLights.mapDynamicLights.size() <= 0) {
                return;
            }
            final List<DynamicLight> dynamicLights = DynamicLights.mapDynamicLights.valueList();
            for (int i = 0; i < dynamicLights.size(); ++i) {
                final DynamicLight dynamicLight = dynamicLights.get(i);
                dynamicLight.update(renderGlobal);
            }
        }
    }
    
    private static void initialize() {
        DynamicLights.initialized = true;
        DynamicLights.mapEntityLightLevels.clear();
        DynamicLights.mapItemLightLevels.clear();
        final String[] modIds = ReflectorForge.getForgeModIds();
        for (int i = 0; i < modIds.length; ++i) {
            final String modId = modIds[i];
            try {
                final nf loc = new nf(modId, "optifine/dynamic_lights.properties");
                final InputStream in = Config.getResourceStream(loc);
                loadModConfiguration(in, loc.toString(), modId);
            }
            catch (final IOException ex) {}
        }
        if (DynamicLights.mapEntityLightLevels.size() > 0) {
            Config.dbg("DynamicLights entities: " + DynamicLights.mapEntityLightLevels.size());
        }
        if (DynamicLights.mapItemLightLevels.size() > 0) {
            Config.dbg("DynamicLights items: " + DynamicLights.mapItemLightLevels.size());
        }
    }
    
    private static void loadModConfiguration(final InputStream in, final String path, final String modId) {
        if (in == null) {
            return;
        }
        try {
            final Properties props = new PropertiesOrdered();
            props.load(in);
            in.close();
            Config.dbg("DynamicLights: Parsing " + path);
            final ConnectedParser cp = new ConnectedParser("DynamicLights");
            loadModLightLevels(props.getProperty("entities"), DynamicLights.mapEntityLightLevels, new EntityClassLocator(), cp, path, modId);
            loadModLightLevels(props.getProperty("items"), DynamicLights.mapItemLightLevels, new ItemLocator(), cp, path, modId);
        }
        catch (final IOException e) {
            Config.warn("DynamicLights: Error reading " + path);
        }
    }
    
    private static void loadModLightLevels(final String prop, final Map mapLightLevels, final IObjectLocator ol, final ConnectedParser cp, final String path, final String modId) {
        if (prop == null) {
            return;
        }
        final String[] parts = Config.tokenize(prop, " ");
        for (int i = 0; i < parts.length; ++i) {
            final String part = parts[i];
            final String[] tokens = Config.tokenize(part, ":");
            if (tokens.length != 2) {
                cp.warn("Invalid entry: " + part + ", in:" + path);
            }
            else {
                final String name = tokens[0];
                final String light = tokens[1];
                final String nameFull = modId + ":" + name;
                final nf loc = new nf(nameFull);
                final Object obj = ol.getObject(loc);
                if (obj == null) {
                    cp.warn("Object not found: " + nameFull);
                }
                else {
                    final int lightLevel = cp.parseInt(light, -1);
                    if (lightLevel < 0 || lightLevel > 15) {
                        cp.warn("Invalid light level: " + part);
                    }
                    else {
                        mapLightLevels.put(obj, new Integer(lightLevel));
                    }
                }
            }
        }
    }
    
    private static void updateMapDynamicLights(final buy renderGlobal) {
        final amu world = (amu)renderGlobal.getWorld();
        if (world == null) {
            return;
        }
        final List<vg> entities = world.L();
        for (final vg entity : entities) {
            final int lightLevel = getLightLevel(entity);
            if (lightLevel > 0) {
                final int key = entity.S();
                DynamicLight dynamicLight = DynamicLights.mapDynamicLights.get(key);
                if (dynamicLight != null) {
                    continue;
                }
                dynamicLight = new DynamicLight(entity);
                DynamicLights.mapDynamicLights.put(key, dynamicLight);
            }
            else {
                final int key = entity.S();
                final DynamicLight dynamicLight = DynamicLights.mapDynamicLights.remove(key);
                if (dynamicLight == null) {
                    continue;
                }
                dynamicLight.updateLitChunks(renderGlobal);
            }
        }
    }
    
    public static int getCombinedLight(final et pos, int combinedLight) {
        final double lightPlayer = getLightLevel(pos);
        combinedLight = getCombinedLight(lightPlayer, combinedLight);
        return combinedLight;
    }
    
    public static int getCombinedLight(final vg entity, int combinedLight) {
        final double lightPlayer = getLightLevel(entity);
        combinedLight = getCombinedLight(lightPlayer, combinedLight);
        return combinedLight;
    }
    
    public static int getCombinedLight(final double lightPlayer, int combinedLight) {
        if (lightPlayer > 0.0) {
            final int lightPlayerFF = (int)(lightPlayer * 16.0);
            final int lightBlockFF = combinedLight & 0xFF;
            if (lightPlayerFF > lightBlockFF) {
                combinedLight &= 0xFFFFFF00;
                combinedLight |= lightPlayerFF;
            }
        }
        return combinedLight;
    }
    
    public static double getLightLevel(final et pos) {
        double lightLevelMax = 0.0;
        synchronized (DynamicLights.mapDynamicLights) {
            final List<DynamicLight> dynamicLights = DynamicLights.mapDynamicLights.valueList();
            for (int i = 0; i < dynamicLights.size(); ++i) {
                final DynamicLight dynamicLight = dynamicLights.get(i);
                int dynamicLightLevel = dynamicLight.getLastLightLevel();
                if (dynamicLightLevel > 0) {
                    final double px = dynamicLight.getLastPosX();
                    final double py = dynamicLight.getLastPosY();
                    final double pz = dynamicLight.getLastPosZ();
                    final double dx = pos.p() - px;
                    final double dy = pos.q() - py;
                    final double dz = pos.r() - pz;
                    double distSq = dx * dx + dy * dy + dz * dz;
                    if (dynamicLight.isUnderwater() && !Config.isClearWater()) {
                        dynamicLightLevel = Config.limit(dynamicLightLevel - 2, 0, 15);
                        distSq *= 2.0;
                    }
                    if (distSq <= 56.25) {
                        final double dist = Math.sqrt(distSq);
                        final double light = 1.0 - dist / 7.5;
                        final double lightLevel = light * dynamicLightLevel;
                        if (lightLevel > lightLevelMax) {
                            lightLevelMax = lightLevel;
                        }
                    }
                }
            }
        }
        final double lightPlayer = Config.limit(lightLevelMax, 0.0, 15.0);
        return lightPlayer;
    }
    
    public static int getLightLevel(final aip itemStack) {
        if (itemStack == null) {
            return 0;
        }
        final ain item = itemStack.c();
        if (item instanceof ahb) {
            final ahb itemBlock = (ahb)item;
            final aow block = itemBlock.d();
            if (block != null) {
                return block.o(block.t());
            }
        }
        if (item == air.aB) {
            return aox.l.o(aox.l.t());
        }
        if (item == air.bD || item == air.bO) {
            return 10;
        }
        if (item == air.bb) {
            return 8;
        }
        if (item == air.cO) {
            return 8;
        }
        if (item == air.bP) {
            return 8;
        }
        if (item == air.ck) {
            return aox.bY.o(aox.bY.t()) / 2;
        }
        if (!DynamicLights.mapItemLightLevels.isEmpty()) {
            final Integer level = DynamicLights.mapItemLightLevels.get(item);
            if (level != null) {
                return level;
            }
        }
        return 0;
    }
    
    public static int getLightLevel(final vg entity) {
        if (entity == Config.getMinecraft().aa() && !Config.isDynamicHandLight()) {
            return 0;
        }
        if (entity instanceof aed) {
            final aed player = (aed)entity;
            if (player.y()) {
                return 0;
            }
        }
        if (entity.aR()) {
            return 15;
        }
        if (!DynamicLights.mapEntityLightLevels.isEmpty()) {
            final Integer level = DynamicLights.mapEntityLightLevels.get(entity.getClass());
            if (level != null) {
                return level;
            }
        }
        if (entity instanceof ael) {
            return 15;
        }
        if (entity instanceof acm) {
            return 15;
        }
        if (entity instanceof acq) {
            final acq entityBlaze = (acq)entity;
            if (entityBlaze.p()) {
                return 15;
            }
            return 10;
        }
        else if (entity instanceof add) {
            final add emc = (add)entity;
            if (emc.b > 0.6) {
                return 13;
            }
            return 8;
        }
        else {
            if (entity instanceof acs) {
                final acs entityCreeper = (acs)entity;
                if (entityCreeper.a(0.0f) > 0.001) {
                    return 15;
                }
            }
            if (entity instanceof vp) {
                final vp player2 = (vp)entity;
                final aip stackMain = player2.co();
                final int levelMain = getLightLevel(stackMain);
                final aip stackOff = player2.cp();
                final int levelOff = getLightLevel(stackOff);
                final aip stackHead = player2.b(vl.f);
                final int levelHead = getLightLevel(stackHead);
                final int levelHandMax = Math.max(levelMain, levelOff);
                return Math.max(levelHandMax, levelHead);
            }
            if (entity instanceof acl) {
                final acl entityItem = (acl)entity;
                final aip itemStack = getItemStack(entityItem);
                return getLightLevel(itemStack);
            }
            return 0;
        }
    }
    
    public static void removeLights(final buy renderGlobal) {
        synchronized (DynamicLights.mapDynamicLights) {
            final List<DynamicLight> dynamicLights = DynamicLights.mapDynamicLights.valueList();
            for (int i = 0; i < dynamicLights.size(); ++i) {
                final DynamicLight dynamicLight = dynamicLights.get(i);
                dynamicLight.updateLitChunks(renderGlobal);
            }
            DynamicLights.mapDynamicLights.clear();
        }
    }
    
    public static void clear() {
        synchronized (DynamicLights.mapDynamicLights) {
            DynamicLights.mapDynamicLights.clear();
        }
    }
    
    public static int getCount() {
        synchronized (DynamicLights.mapDynamicLights) {
            return DynamicLights.mapDynamicLights.size();
        }
    }
    
    public static aip getItemStack(final acl entityItem) {
        final aip itemstack = (aip)entityItem.V().a((my)DynamicLights.PARAMETER_ITEM_STACK);
        return itemstack;
    }
    
    static {
        DynamicLights.mapDynamicLights = new DynamicLightsMap();
        DynamicLights.mapEntityLightLevels = new HashMap<Class, Integer>();
        DynamicLights.mapItemLightLevels = new HashMap<ain, Integer>();
        DynamicLights.timeUpdateMs = 0L;
        PARAMETER_ITEM_STACK = new my(6, na.f);
    }
}
