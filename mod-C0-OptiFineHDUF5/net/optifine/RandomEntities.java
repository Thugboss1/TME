// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import net.optifine.reflect.ReflectorRaw;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;
import net.optifine.util.ResUtils;
import java.util.ArrayList;
import net.optifine.util.StrUtils;
import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;
import java.io.FileNotFoundException;
import net.optifine.util.PropertiesOrdered;
import java.util.List;
import net.optifine.reflect.Reflector;
import net.optifine.util.IntegratedServerUtils;
import java.util.UUID;
import java.util.Map;

public class RandomEntities
{
    private static Map<String, RandomEntityProperties> mapProperties;
    private static boolean active;
    private static buy renderGlobal;
    private static RandomEntity randomEntity;
    private static bwx tileEntityRendererDispatcher;
    private static RandomTileEntity randomTileEntity;
    private static boolean working;
    public static final String SUFFIX_PNG = ".png";
    public static final String SUFFIX_PROPERTIES = ".properties";
    public static final String PREFIX_TEXTURES_ENTITY = "textures/entity/";
    public static final String PREFIX_TEXTURES_PAINTING = "textures/painting/";
    public static final String PREFIX_TEXTURES = "textures/";
    public static final String PREFIX_OPTIFINE_RANDOM = "optifine/random/";
    public static final String PREFIX_MCPATCHER_MOB = "mcpatcher/mob/";
    private static final String[] DEPENDANT_SUFFIXES;
    private static final String PREFIX_DYNAMIC_TEXTURE_HORSE = "horse/";
    private static final String[] HORSE_TEXTURES;
    private static final String[] HORSE_TEXTURES_ABBR;
    
    public static void entityLoaded(final vg entity, final amu world) {
        if (world == null) {
            return;
        }
        final nb edm = entity.V();
        edm.spawnPosition = entity.c();
        edm.spawnBiome = world.b(edm.spawnPosition);
        if (entity instanceof aah) {
            final aah esr = (aah)entity;
            checkEntityShoulder(esr, false);
        }
        final UUID uuid = entity.bm();
        if (entity instanceof ady) {
            updateEntityVillager(uuid, (ady)entity);
        }
    }
    
    public static void entityUnloaded(final vg entity, final amu world) {
        if (entity instanceof aah) {
            final aah esr = (aah)entity;
            checkEntityShoulder(esr, true);
        }
    }
    
    private static void checkEntityShoulder(final aah entity, final boolean attach) {
        vp owner = entity.do();
        if (owner == null) {
            owner = (vp)Config.getMinecraft().h;
        }
        if (!(owner instanceof bua)) {
            return;
        }
        final bua player = (bua)owner;
        final UUID entityUuid = entity.bm();
        if (attach) {
            final fy nbtLeft = player.dp();
            if (nbtLeft != null && Config.equals(nbtLeft.a("UUID"), entityUuid)) {
                player.entityShoulderLeft = entity;
            }
            final fy nbtRight = player.dq();
            if (nbtRight != null && Config.equals(nbtRight.a("UUID"), entityUuid)) {
                player.entityShoulderRight = entity;
            }
        }
        else {
            final nb edm = entity.V();
            if (player.entityShoulderLeft != null && Config.equals(player.entityShoulderLeft.bm(), entityUuid)) {
                final nb edmShoulderLeft = player.entityShoulderLeft.V();
                edm.spawnPosition = edmShoulderLeft.spawnPosition;
                edm.spawnBiome = edmShoulderLeft.spawnBiome;
                player.entityShoulderLeft = null;
            }
            if (player.entityShoulderRight != null && Config.equals(player.entityShoulderRight.bm(), entityUuid)) {
                final nb edmShoulderRight = player.entityShoulderRight.V();
                edm.spawnPosition = edmShoulderRight.spawnPosition;
                edm.spawnBiome = edmShoulderRight.spawnBiome;
                player.entityShoulderRight = null;
            }
        }
    }
    
    private static void updateEntityVillager(final UUID uuid, final ady ev) {
        final vg se = IntegratedServerUtils.getEntity(uuid);
        if (!(se instanceof ady)) {
            return;
        }
        final ady sev = (ady)se;
        final int profSev = sev.dl();
        ev.g(profSev);
        final int careerId = Reflector.getFieldValueInt(sev, Reflector.EntityVillager_careerId, 0);
        Reflector.setFieldValueInt(ev, Reflector.EntityVillager_careerId, careerId);
        final int careerLevel = Reflector.getFieldValueInt(sev, Reflector.EntityVillager_careerLevel, 0);
        Reflector.setFieldValueInt(ev, Reflector.EntityVillager_careerLevel, careerLevel);
    }
    
    public static void worldChanged(final amu oldWorld, final amu newWorld) {
        if (newWorld != null) {
            final List entityList = newWorld.L();
            for (int e = 0; e < entityList.size(); ++e) {
                final vg entity = entityList.get(e);
                entityLoaded(entity, newWorld);
            }
        }
        RandomEntities.randomEntity.setEntity(null);
        RandomEntities.randomTileEntity.setTileEntity(null);
    }
    
    public static nf getTextureLocation(final nf loc) {
        if (!RandomEntities.active) {
            return loc;
        }
        if (RandomEntities.working) {
            return loc;
        }
        try {
            RandomEntities.working = true;
            final IRandomEntity re = getRandomEntityRendered();
            if (re == null) {
                return loc;
            }
            String name = loc.a();
            if (name.startsWith("horse/")) {
                name = getHorseTexturePath(name, "horse/".length());
            }
            if (!name.startsWith("textures/entity/") && !name.startsWith("textures/painting/")) {
                return loc;
            }
            final RandomEntityProperties props = RandomEntities.mapProperties.get(name);
            if (props == null) {
                return loc;
            }
            return props.getTextureLocation(loc, re);
        }
        finally {
            RandomEntities.working = false;
        }
    }
    
    private static String getHorseTexturePath(final String path, final int pos) {
        if (RandomEntities.HORSE_TEXTURES == null || RandomEntities.HORSE_TEXTURES_ABBR == null) {
            return path;
        }
        for (int i = 0; i < RandomEntities.HORSE_TEXTURES_ABBR.length; ++i) {
            final String abbr = RandomEntities.HORSE_TEXTURES_ABBR[i];
            if (path.startsWith(abbr, pos)) {
                return RandomEntities.HORSE_TEXTURES[i];
            }
        }
        return path;
    }
    
    private static IRandomEntity getRandomEntityRendered() {
        if (RandomEntities.renderGlobal.renderedEntity != null) {
            RandomEntities.randomEntity.setEntity(RandomEntities.renderGlobal.renderedEntity);
            return RandomEntities.randomEntity;
        }
        if (RandomEntities.tileEntityRendererDispatcher.tileEntityRendered != null) {
            final avj te = RandomEntities.tileEntityRendererDispatcher.tileEntityRendered;
            if (te.D() != null) {
                RandomEntities.randomTileEntity.setTileEntity(te);
                return RandomEntities.randomTileEntity;
            }
        }
        return null;
    }
    
    private static RandomEntityProperties makeProperties(final nf loc, final boolean mcpatcher) {
        final String path = loc.a();
        final nf locProps = getLocationProperties(loc, mcpatcher);
        if (locProps != null) {
            final RandomEntityProperties props = parseProperties(locProps, loc);
            if (props != null) {
                return props;
            }
        }
        final nf[] variants = getLocationsVariants(loc, mcpatcher);
        if (variants == null) {
            return null;
        }
        return new RandomEntityProperties(path, variants);
    }
    
    private static RandomEntityProperties parseProperties(final nf propLoc, final nf resLoc) {
        try {
            final String path = propLoc.a();
            dbg(resLoc.a() + ", properties: " + path);
            final InputStream in = Config.getResourceStream(propLoc);
            if (in == null) {
                warn("Properties not found: " + path);
                return null;
            }
            final Properties props = new PropertiesOrdered();
            props.load(in);
            in.close();
            final RandomEntityProperties rmp = new RandomEntityProperties(props, path, resLoc);
            if (!rmp.isValid(path)) {
                return null;
            }
            return rmp;
        }
        catch (final FileNotFoundException e) {
            warn("File not found: " + resLoc.a());
            return null;
        }
        catch (final IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }
    
    private static nf getLocationProperties(final nf loc, final boolean mcpatcher) {
        final nf locMcp = getLocationRandom(loc, mcpatcher);
        if (locMcp == null) {
            return null;
        }
        final String domain = locMcp.b();
        final String path = locMcp.a();
        final String pathBase = StrUtils.removeSuffix(path, ".png");
        final String pathProps = pathBase + ".properties";
        final nf locProps = new nf(domain, pathProps);
        if (Config.hasResource(locProps)) {
            return locProps;
        }
        final String pathParent = getParentTexturePath(pathBase);
        if (pathParent == null) {
            return null;
        }
        final nf locParentProps = new nf(domain, pathParent + ".properties");
        if (Config.hasResource(locParentProps)) {
            return locParentProps;
        }
        return null;
    }
    
    protected static nf getLocationRandom(final nf loc, final boolean mcpatcher) {
        final String domain = loc.b();
        final String path = loc.a();
        String prefixTextures = "textures/";
        String prefixRandom = "optifine/random/";
        if (mcpatcher) {
            prefixTextures = "textures/entity/";
            prefixRandom = "mcpatcher/mob/";
        }
        if (!path.startsWith(prefixTextures)) {
            return null;
        }
        final String pathRandom = StrUtils.replacePrefix(path, prefixTextures, prefixRandom);
        return new nf(domain, pathRandom);
    }
    
    private static String getPathBase(final String pathRandom) {
        if (pathRandom.startsWith("optifine/random/")) {
            return StrUtils.replacePrefix(pathRandom, "optifine/random/", "textures/");
        }
        if (pathRandom.startsWith("mcpatcher/mob/")) {
            return StrUtils.replacePrefix(pathRandom, "mcpatcher/mob/", "textures/entity/");
        }
        return null;
    }
    
    protected static nf getLocationIndexed(final nf loc, final int index) {
        if (loc == null) {
            return null;
        }
        final String path = loc.a();
        final int pos = path.lastIndexOf(46);
        if (pos < 0) {
            return null;
        }
        final String prefix = path.substring(0, pos);
        final String suffix = path.substring(pos);
        final String pathNew = prefix + index + suffix;
        final nf locNew = new nf(loc.b(), pathNew);
        return locNew;
    }
    
    private static String getParentTexturePath(final String path) {
        for (int i = 0; i < RandomEntities.DEPENDANT_SUFFIXES.length; ++i) {
            final String suffix = RandomEntities.DEPENDANT_SUFFIXES[i];
            if (path.endsWith(suffix)) {
                final String pathParent = StrUtils.removeSuffix(path, suffix);
                return pathParent;
            }
        }
        return null;
    }
    
    private static nf[] getLocationsVariants(final nf loc, final boolean mcpatcher) {
        final List list = new ArrayList();
        list.add(loc);
        final nf locRandom = getLocationRandom(loc, mcpatcher);
        if (locRandom == null) {
            return null;
        }
        for (int i = 1; i < list.size() + 10; ++i) {
            final int index = i + 1;
            final nf locIndex = getLocationIndexed(locRandom, index);
            if (Config.hasResource(locIndex)) {
                list.add(locIndex);
            }
        }
        if (list.size() <= 1) {
            return null;
        }
        final nf[] locs = list.toArray(new nf[list.size()]);
        dbg(loc.a() + ", variants: " + locs.length);
        return locs;
    }
    
    public static void update() {
        RandomEntities.mapProperties.clear();
        RandomEntities.active = false;
        if (!Config.isRandomEntities()) {
            return;
        }
        initialize();
    }
    
    private static void initialize() {
        RandomEntities.renderGlobal = Config.getRenderGlobal();
        RandomEntities.tileEntityRendererDispatcher = bwx.a;
        final String[] prefixes = { "optifine/random/", "mcpatcher/mob/" };
        final String[] suffixes = { ".png", ".properties" };
        final String[] pathsRandom = ResUtils.collectFiles(prefixes, suffixes);
        final Set basePathsChecked = new HashSet();
        for (int i = 0; i < pathsRandom.length; ++i) {
            String path = pathsRandom[i];
            path = StrUtils.removeSuffix(path, suffixes);
            path = StrUtils.trimTrailing(path, "0123456789");
            path += ".png";
            final String pathBase = getPathBase(path);
            if (!basePathsChecked.contains(pathBase)) {
                basePathsChecked.add(pathBase);
                final nf locBase = new nf(pathBase);
                if (Config.hasResource(locBase)) {
                    RandomEntityProperties props = RandomEntities.mapProperties.get(pathBase);
                    if (props == null) {
                        props = makeProperties(locBase, false);
                        if (props == null) {
                            props = makeProperties(locBase, true);
                        }
                        if (props != null) {
                            RandomEntities.mapProperties.put(pathBase, props);
                        }
                    }
                }
            }
        }
        RandomEntities.active = !RandomEntities.mapProperties.isEmpty();
    }
    
    public static void dbg(final String str) {
        Config.dbg("RandomEntities: " + str);
    }
    
    public static void warn(final String str) {
        Config.warn("RandomEntities: " + str);
    }
    
    static {
        RandomEntities.mapProperties = new HashMap<String, RandomEntityProperties>();
        RandomEntities.active = false;
        RandomEntities.randomEntity = new RandomEntity();
        RandomEntities.randomTileEntity = new RandomTileEntity();
        RandomEntities.working = false;
        DEPENDANT_SUFFIXES = new String[] { "_armor", "_eyes", "_exploding", "_shooting", "_fur", "_eyes", "_invulnerable", "_angry", "_tame", "_collar" };
        HORSE_TEXTURES = (String[])ReflectorRaw.getFieldValue(null, aaq.class, String[].class, 0);
        HORSE_TEXTURES_ABBR = (String[])ReflectorRaw.getFieldValue(null, aaq.class, String[].class, 1);
    }
}
