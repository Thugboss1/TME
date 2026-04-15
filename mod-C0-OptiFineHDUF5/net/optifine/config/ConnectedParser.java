// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.config;

import java.util.TreeSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.ints.IntArraySet;
import java.lang.reflect.Array;
import java.util.EnumSet;
import com.google.common.collect.Lists;
import java.util.Set;
import java.util.Iterator;
import java.util.Map;
import net.optifine.ConnectedProperties;
import java.util.HashMap;
import java.util.List;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;

public class ConnectedParser
{
    private String context;
    public static final VillagerProfession[] PROFESSIONS_INVALID;
    public static final ahs[] DYE_COLORS_INVALID;
    private static final INameGetter<Enum> NAME_GETTER_ENUM;
    private static final INameGetter<ahs> NAME_GETTER_DYE_COLOR;
    
    public ConnectedParser(final String context) {
        this.context = null;
        this.context = context;
    }
    
    public String parseName(final String path) {
        String str = path;
        final int pos = str.lastIndexOf(47);
        if (pos >= 0) {
            str = str.substring(pos + 1);
        }
        final int pos2 = str.lastIndexOf(46);
        if (pos2 >= 0) {
            str = str.substring(0, pos2);
        }
        return str;
    }
    
    public String parseBasePath(final String path) {
        final int pos = path.lastIndexOf(47);
        if (pos < 0) {
            return "";
        }
        return path.substring(0, pos);
    }
    
    public MatchBlock[] parseMatchBlocks(final String propMatchBlocks) {
        if (propMatchBlocks == null) {
            return null;
        }
        final List list = new ArrayList();
        final String[] blockStrs = Config.tokenize(propMatchBlocks, " ");
        for (int i = 0; i < blockStrs.length; ++i) {
            final String blockStr = blockStrs[i];
            final MatchBlock[] mbs = this.parseMatchBlock(blockStr);
            if (mbs != null) {
                list.addAll(Arrays.asList(mbs));
            }
        }
        final MatchBlock[] mbs2 = list.toArray(new MatchBlock[list.size()]);
        return mbs2;
    }
    
    public awt parseBlockState(final String str, final awt def) {
        final MatchBlock[] mbs = this.parseMatchBlock(str);
        if (mbs == null) {
            return def;
        }
        if (mbs.length != 1) {
            return def;
        }
        final MatchBlock mb = mbs[0];
        final int blockId = mb.getBlockId();
        final aow block = aow.c(blockId);
        return block.t();
    }
    
    public MatchBlock[] parseMatchBlock(String blockStr) {
        if (blockStr == null) {
            return null;
        }
        blockStr = blockStr.trim();
        if (blockStr.length() <= 0) {
            return null;
        }
        final String[] parts = Config.tokenize(blockStr, ":");
        String domain = "minecraft";
        int blockIndex = 0;
        if (parts.length > 1 && this.isFullBlockName(parts)) {
            domain = parts[0];
            blockIndex = 1;
        }
        else {
            domain = "minecraft";
            blockIndex = 0;
        }
        final String blockPart = parts[blockIndex];
        final String[] params = Arrays.copyOfRange(parts, blockIndex + 1, parts.length);
        final aow[] blocks = this.parseBlockPart(domain, blockPart);
        if (blocks == null) {
            return null;
        }
        final MatchBlock[] datas = new MatchBlock[blocks.length];
        for (int i = 0; i < blocks.length; ++i) {
            final aow block = blocks[i];
            final int blockId = aow.a(block);
            int[] metadatas = null;
            if (params.length > 0) {
                metadatas = this.parseBlockMetadatas(block, params);
                if (metadatas == null) {
                    return null;
                }
            }
            final MatchBlock bd = new MatchBlock(blockId, metadatas);
            datas[i] = bd;
        }
        return datas;
    }
    
    public boolean isFullBlockName(final String[] parts) {
        if (parts.length < 2) {
            return false;
        }
        final String part1 = parts[1];
        return part1.length() >= 1 && !this.startsWithDigit(part1) && !part1.contains("=");
    }
    
    public boolean startsWithDigit(final String str) {
        if (str == null) {
            return false;
        }
        if (str.length() < 1) {
            return false;
        }
        final char ch = str.charAt(0);
        return Character.isDigit(ch);
    }
    
    public aow[] parseBlockPart(final String domain, final String blockPart) {
        if (this.startsWithDigit(blockPart)) {
            final int[] ids = this.parseIntList(blockPart);
            if (ids == null) {
                return null;
            }
            final aow[] blocks = new aow[ids.length];
            for (int i = 0; i < ids.length; ++i) {
                final int id = ids[i];
                final aow block = aow.c(id);
                if (block == null) {
                    this.warn("Block not found for id: " + id);
                    return null;
                }
                blocks[i] = block;
            }
            return blocks;
        }
        else {
            final String fullName = domain + ":" + blockPart;
            final aow block2 = aow.b(fullName);
            if (block2 == null) {
                this.warn("Block not found for name: " + fullName);
                return null;
            }
            final aow[] blocks2 = { block2 };
            return blocks2;
        }
    }
    
    public int[] parseBlockMetadatas(final aow block, final String[] params) {
        if (params.length <= 0) {
            return null;
        }
        final String param0 = params[0];
        if (this.startsWithDigit(param0)) {
            final int[] mds = this.parseIntList(param0);
            return mds;
        }
        final awt stateDefault = block.t();
        final Collection properties = stateDefault.s();
        final Map<axj, List<Comparable>> mapPropValues = new HashMap<axj, List<Comparable>>();
        for (int i = 0; i < params.length; ++i) {
            final String param2 = params[i];
            if (param2.length() > 0) {
                final String[] parts = Config.tokenize(param2, "=");
                if (parts.length != 2) {
                    this.warn("Invalid block property: " + param2);
                    return null;
                }
                final String key = parts[0];
                final String valStr = parts[1];
                final axj prop = ConnectedProperties.getProperty(key, properties);
                if (prop == null) {
                    this.warn("Property not found: " + key + ", block: " + block);
                    return null;
                }
                List<Comparable> list = mapPropValues.get(key);
                if (list == null) {
                    list = new ArrayList<Comparable>();
                    mapPropValues.put(prop, list);
                }
                final String[] vals = Config.tokenize(valStr, ",");
                for (int v = 0; v < vals.length; ++v) {
                    final String val = vals[v];
                    final Comparable propVal = parsePropertyValue(prop, val);
                    if (propVal == null) {
                        this.warn("Property value not found: " + val + ", property: " + key + ", block: " + block);
                        return null;
                    }
                    list.add(propVal);
                }
            }
        }
        if (mapPropValues.isEmpty()) {
            return null;
        }
        final List<Integer> listMetadatas = new ArrayList<Integer>();
        for (int j = 0; j < 16; ++j) {
            final int md = j;
            try {
                final awt bs = this.getStateFromMeta(block, md);
                if (this.matchState(bs, mapPropValues)) {
                    listMetadatas.add(md);
                }
            }
            catch (final IllegalArgumentException ex) {}
        }
        if (listMetadatas.size() == 16) {
            return null;
        }
        final int[] metadatas = new int[listMetadatas.size()];
        for (int k = 0; k < metadatas.length; ++k) {
            metadatas[k] = listMetadatas.get(k);
        }
        return metadatas;
    }
    
    private awt getStateFromMeta(final aow block, final int md) {
        try {
            awt bs = block.a(md);
            if (block == aox.cF && md > 7) {
                final awt bsLow = block.a(md & 0x7);
                bs = bs.a((axj)aqb.a, bsLow.c((axj)aqb.a));
            }
            if (block == aox.dk && (md & 0x8) != 0x0) {
                bs = bs.a((axj)asl.a, (Comparable)true);
            }
            return bs;
        }
        catch (final IllegalArgumentException e) {
            return block.t();
        }
    }
    
    public static Comparable parsePropertyValue(final axj prop, final String valStr) {
        final Class valueClass = prop.b();
        Comparable valueObj = parseValue(valStr, valueClass);
        if (valueObj == null) {
            final Collection propertyValues = prop.c();
            valueObj = getPropertyValue(valStr, propertyValues);
        }
        return valueObj;
    }
    
    public static Comparable getPropertyValue(final String value, final Collection propertyValues) {
        for (final Comparable obj : propertyValues) {
            if (getValueName(obj).equals(value)) {
                return obj;
            }
        }
        return null;
    }
    
    private static Object getValueName(final Comparable obj) {
        if (obj instanceof ro) {
            final ro iss = (ro)obj;
            return iss.m();
        }
        return obj.toString();
    }
    
    public static Comparable parseValue(final String str, final Class cls) {
        if (cls == String.class) {
            return str;
        }
        if (cls == Boolean.class) {
            return Boolean.valueOf(str);
        }
        if (cls == Float.class) {
            return Float.valueOf(str);
        }
        if (cls == Double.class) {
            return Double.valueOf(str);
        }
        if (cls == Integer.class) {
            return Integer.valueOf(str);
        }
        if (cls == Long.class) {
            return Long.valueOf(str);
        }
        return null;
    }
    
    public boolean matchState(final awt bs, final Map<axj, List<Comparable>> mapPropValues) {
        final Set<axj> keys = mapPropValues.keySet();
        for (final axj prop : keys) {
            final List<Comparable> vals = mapPropValues.get(prop);
            final Comparable bsVal = bs.c(prop);
            if (bsVal == null) {
                return false;
            }
            if (!vals.contains(bsVal)) {
                return false;
            }
        }
        return true;
    }
    
    public anh[] parseBiomes(String str) {
        if (str == null) {
            return null;
        }
        str = str.trim();
        boolean negative = false;
        if (str.startsWith("!")) {
            negative = true;
            str = str.substring(1);
        }
        final String[] biomeNames = Config.tokenize(str, " ");
        List list = new ArrayList();
        for (int i = 0; i < biomeNames.length; ++i) {
            final String biomeName = biomeNames[i];
            final anh biome = this.findBiome(biomeName);
            if (biome == null) {
                this.warn("Biome not found: " + biomeName);
            }
            else {
                list.add(biome);
            }
        }
        if (negative) {
            final List<anh> listAllBiomes = Lists.newArrayList(anh.p.iterator());
            listAllBiomes.removeAll(list);
            list = listAllBiomes;
        }
        final anh[] biomeArr = list.toArray(new anh[list.size()]);
        return biomeArr;
    }
    
    public anh findBiome(String biomeName) {
        biomeName = biomeName.toLowerCase();
        if (biomeName.equals("nether")) {
            return anm.j;
        }
        final Set<nf> biomeIds = anh.p.c();
        for (final nf loc : biomeIds) {
            final anh biome = (anh)anh.p.c((Object)loc);
            if (biome == null) {
                continue;
            }
            final String name = biome.l().replace(" ", "").toLowerCase();
            if (name.equals(biomeName)) {
                return biome;
            }
        }
        return null;
    }
    
    public int parseInt(String str, final int defVal) {
        if (str == null) {
            return defVal;
        }
        str = str.trim();
        final int num = Config.parseInt(str, -1);
        if (num < 0) {
            this.warn("Invalid number: " + str);
            return defVal;
        }
        return num;
    }
    
    public int[] parseIntList(final String str) {
        if (str == null) {
            return null;
        }
        final List<Integer> list = new ArrayList<Integer>();
        final String[] intStrs = Config.tokenize(str, " ,");
        for (int i = 0; i < intStrs.length; ++i) {
            final String intStr = intStrs[i];
            if (intStr.contains("-")) {
                final String[] subStrs = Config.tokenize(intStr, "-");
                if (subStrs.length != 2) {
                    this.warn("Invalid interval: " + intStr + ", when parsing: " + str);
                }
                else {
                    final int min = Config.parseInt(subStrs[0], -1);
                    final int max = Config.parseInt(subStrs[1], -1);
                    if (min < 0 || max < 0 || min > max) {
                        this.warn("Invalid interval: " + intStr + ", when parsing: " + str);
                    }
                    else {
                        for (int n = min; n <= max; ++n) {
                            list.add(n);
                        }
                    }
                }
            }
            else {
                final int val = Config.parseInt(intStr, -1);
                if (val < 0) {
                    this.warn("Invalid number: " + intStr + ", when parsing: " + str);
                }
                else {
                    list.add(val);
                }
            }
        }
        final int[] ints = new int[list.size()];
        for (int j = 0; j < ints.length; ++j) {
            ints[j] = list.get(j);
        }
        return ints;
    }
    
    public boolean[] parseFaces(final String str, final boolean[] defVal) {
        if (str == null) {
            return defVal;
        }
        final EnumSet setFaces = EnumSet.allOf(fa.class);
        final String[] faceStrs = Config.tokenize(str, " ,");
        for (int i = 0; i < faceStrs.length; ++i) {
            final String faceStr = faceStrs[i];
            if (faceStr.equals("sides")) {
                setFaces.add(fa.c);
                setFaces.add(fa.d);
                setFaces.add(fa.e);
                setFaces.add(fa.f);
            }
            else if (faceStr.equals("all")) {
                setFaces.addAll(Arrays.asList(fa.n));
            }
            else {
                final fa face = this.parseFace(faceStr);
                if (face != null) {
                    setFaces.add(face);
                }
            }
        }
        final boolean[] faces = new boolean[fa.n.length];
        for (int j = 0; j < faces.length; ++j) {
            faces[j] = setFaces.contains(fa.n[j]);
        }
        return faces;
    }
    
    public fa parseFace(String str) {
        str = str.toLowerCase();
        if (str.equals("bottom") || str.equals("down")) {
            return fa.a;
        }
        if (str.equals("top") || str.equals("up")) {
            return fa.b;
        }
        if (str.equals("north")) {
            return fa.c;
        }
        if (str.equals("south")) {
            return fa.d;
        }
        if (str.equals("east")) {
            return fa.f;
        }
        if (str.equals("west")) {
            return fa.e;
        }
        Config.warn("Unknown face: " + str);
        return null;
    }
    
    public void dbg(final String str) {
        Config.dbg("" + this.context + ": " + str);
    }
    
    public void warn(final String str) {
        Config.warn("" + this.context + ": " + str);
    }
    
    public RangeListInt parseRangeListInt(final String str) {
        if (str == null) {
            return null;
        }
        final RangeListInt list = new RangeListInt();
        final String[] parts = Config.tokenize(str, " ,");
        for (int i = 0; i < parts.length; ++i) {
            final String part = parts[i];
            final RangeInt ri = this.parseRangeInt(part);
            if (ri == null) {
                return null;
            }
            list.addRange(ri);
        }
        return list;
    }
    
    private RangeInt parseRangeInt(final String str) {
        if (str == null) {
            return null;
        }
        if (str.indexOf(45) >= 0) {
            final String[] parts = Config.tokenize(str, "-");
            if (parts.length != 2) {
                this.warn("Invalid range: " + str);
                return null;
            }
            final int min = Config.parseInt(parts[0], -1);
            final int max = Config.parseInt(parts[1], -1);
            if (min < 0 || max < 0) {
                this.warn("Invalid range: " + str);
                return null;
            }
            return new RangeInt(min, max);
        }
        else {
            final int val = Config.parseInt(str, -1);
            if (val < 0) {
                this.warn("Invalid integer: " + str);
                return null;
            }
            return new RangeInt(val, val);
        }
    }
    
    public boolean parseBoolean(final String str, final boolean defVal) {
        if (str == null) {
            return defVal;
        }
        final String strLower = str.toLowerCase().trim();
        if (strLower.equals("true")) {
            return true;
        }
        if (strLower.equals("false")) {
            return false;
        }
        this.warn("Invalid boolean: " + str);
        return defVal;
    }
    
    public Boolean parseBooleanObject(final String str) {
        if (str == null) {
            return null;
        }
        final String strLower = str.toLowerCase().trim();
        if (strLower.equals("true")) {
            return Boolean.TRUE;
        }
        if (strLower.equals("false")) {
            return Boolean.FALSE;
        }
        this.warn("Invalid boolean: " + str);
        return null;
    }
    
    public static int parseColor(String str, final int defVal) {
        if (str == null) {
            return defVal;
        }
        str = str.trim();
        try {
            final int val = Integer.parseInt(str, 16) & 0xFFFFFF;
            return val;
        }
        catch (final NumberFormatException e) {
            return defVal;
        }
    }
    
    public static int parseColor4(String str, final int defVal) {
        if (str == null) {
            return defVal;
        }
        str = str.trim();
        try {
            final int val = (int)(Long.parseLong(str, 16) & -1L);
            return val;
        }
        catch (final NumberFormatException e) {
            return defVal;
        }
    }
    
    public amm parseBlockRenderLayer(String str, final amm def) {
        if (str == null) {
            return def;
        }
        str = str.toLowerCase().trim();
        final amm[] layers = amm.values();
        for (int i = 0; i < layers.length; ++i) {
            final amm layer = layers[i];
            if (str.equals(layer.name().toLowerCase())) {
                return layer;
            }
        }
        return def;
    }
    
    public <T> T parseObject(final String str, final T[] objs, final INameGetter nameGetter, final String property) {
        if (str == null) {
            return null;
        }
        final String strLower = str.toLowerCase().trim();
        for (int i = 0; i < objs.length; ++i) {
            final T obj = objs[i];
            final String name = nameGetter.getName(obj);
            if (name != null) {
                if (name.toLowerCase().equals(strLower)) {
                    return obj;
                }
            }
        }
        this.warn("Invalid " + property + ": " + str);
        return null;
    }
    
    public <T> T[] parseObjects(String str, final T[] objs, final INameGetter nameGetter, final String property, final T[] errValue) {
        if (str == null) {
            return null;
        }
        str = str.toLowerCase().trim();
        final String[] parts = Config.tokenize(str, " ");
        final T[] arr = (T[])Array.newInstance(objs.getClass().getComponentType(), parts.length);
        for (int i = 0; i < parts.length; ++i) {
            final String part = parts[i];
            final T obj = this.parseObject(part, objs, nameGetter, property);
            if (obj == null) {
                return errValue;
            }
            arr[i] = obj;
        }
        return arr;
    }
    
    public Enum parseEnum(final String str, final Enum[] enums, final String property) {
        return this.parseObject(str, enums, ConnectedParser.NAME_GETTER_ENUM, property);
    }
    
    public Enum[] parseEnums(final String str, final Enum[] enums, final String property, final Enum[] errValue) {
        return this.parseObjects(str, enums, ConnectedParser.NAME_GETTER_ENUM, property, errValue);
    }
    
    public ahs[] parseDyeColors(final String str, final String property, final ahs[] errValue) {
        return this.parseObjects(str, ahs.values(), ConnectedParser.NAME_GETTER_DYE_COLOR, property, errValue);
    }
    
    public Weather[] parseWeather(final String str, final String property, final Weather[] errValue) {
        return this.parseObjects(str, Weather.values(), ConnectedParser.NAME_GETTER_ENUM, property, errValue);
    }
    
    public NbtTagValue parseNbtTagValue(final String path, final String value) {
        if (path == null || value == null) {
            return null;
        }
        return new NbtTagValue(path, value);
    }
    
    public VillagerProfession[] parseProfessions(final String profStr) {
        if (profStr == null) {
            return null;
        }
        final List<VillagerProfession> list = new ArrayList<VillagerProfession>();
        final String[] tokens = Config.tokenize(profStr, " ");
        for (int i = 0; i < tokens.length; ++i) {
            final String str = tokens[i];
            final VillagerProfession prof = this.parseProfession(str);
            if (prof == null) {
                this.warn("Invalid profession: " + str);
                return ConnectedParser.PROFESSIONS_INVALID;
            }
            list.add(prof);
        }
        if (list.isEmpty()) {
            return null;
        }
        final VillagerProfession[] arr = list.toArray(new VillagerProfession[list.size()]);
        return arr;
    }
    
    private VillagerProfession parseProfession(String str) {
        str = str.toLowerCase();
        final String[] parts = Config.tokenize(str, ":");
        if (parts.length > 2) {
            return null;
        }
        final String profStr = parts[0];
        String carStr = null;
        if (parts.length > 1) {
            carStr = parts[1];
        }
        final int prof = parseProfessionId(profStr);
        if (prof < 0) {
            return null;
        }
        int[] cars = null;
        if (carStr != null) {
            cars = parseCareerIds(prof, carStr);
            if (cars == null) {
                return null;
            }
        }
        return new VillagerProfession(prof, cars);
    }
    
    private static int parseProfessionId(final String str) {
        final int id = Config.parseInt(str, -1);
        if (id >= 0) {
            return id;
        }
        if (str.equals("farmer")) {
            return 0;
        }
        if (str.equals("librarian")) {
            return 1;
        }
        if (str.equals("priest")) {
            return 2;
        }
        if (str.equals("blacksmith")) {
            return 3;
        }
        if (str.equals("butcher")) {
            return 4;
        }
        if (str.equals("nitwit")) {
            return 5;
        }
        return -1;
    }
    
    private static int[] parseCareerIds(final int prof, final String str) {
        final IntSet set = (IntSet)new IntArraySet();
        final String[] parts = Config.tokenize(str, ",");
        for (int i = 0; i < parts.length; ++i) {
            final String part = parts[i];
            final int id = parseCareerId(prof, part);
            if (id < 0) {
                return null;
            }
            set.add(id);
        }
        final int[] arr = set.toIntArray();
        return arr;
    }
    
    private static int parseCareerId(final int prof, final String str) {
        final int id = Config.parseInt(str, -1);
        if (id >= 0) {
            return id;
        }
        if (prof == 0) {
            if (str.equals("farmer")) {
                return 1;
            }
            if (str.equals("fisherman")) {
                return 2;
            }
            if (str.equals("shepherd")) {
                return 3;
            }
            if (str.equals("fletcher")) {
                return 4;
            }
        }
        if (prof == 1) {
            if (str.equals("librarian")) {
                return 1;
            }
            if (str.equals("cartographer")) {
                return 2;
            }
        }
        if (prof == 2 && str.equals("cleric")) {
            return 1;
        }
        if (prof == 3) {
            if (str.equals("armor")) {
                return 1;
            }
            if (str.equals("weapon")) {
                return 2;
            }
            if (str.equals("tool")) {
                return 3;
            }
        }
        if (prof == 4) {
            if (str.equals("butcher")) {
                return 1;
            }
            if (str.equals("leather")) {
                return 2;
            }
        }
        if (prof == 5 && str.equals("nitwit")) {
            return 1;
        }
        return -1;
    }
    
    public int[] parseItems(String str) {
        str = str.trim();
        final Set<Integer> setIds = new TreeSet<Integer>();
        final String[] tokens = Config.tokenize(str, " ");
        for (int i = 0; i < tokens.length; ++i) {
            final String token = tokens[i];
            final nf loc = new nf(token);
            final ain item = (ain)ain.g.c((Object)loc);
            if (item == null) {
                this.warn("Item not found: " + token);
            }
            else {
                final int id = ain.a(item);
                if (id < 0) {
                    this.warn("Item has no ID: " + item + ", name: " + token);
                }
                else {
                    setIds.add(new Integer(id));
                }
            }
        }
        final Integer[] integers = setIds.toArray(new Integer[setIds.size()]);
        final int[] ints = Config.toPrimitive(integers);
        return ints;
    }
    
    public int[] parseEntities(String str) {
        str = str.trim();
        final Set<Integer> setIds = new TreeSet<Integer>();
        final String[] tokens = Config.tokenize(str, " ");
        for (int i = 0; i < tokens.length; ++i) {
            final String token = tokens[i];
            final nf loc = new nf(token);
            final Class type = (Class)vi.b.c((Object)loc);
            if (type == null) {
                this.warn("Entity not found: " + token);
            }
            else {
                final int id = vi.b.a((Object)type);
                if (id < 0) {
                    this.warn("Entity has no ID: " + type + ", name: " + token);
                }
                else {
                    setIds.add(new Integer(id));
                }
            }
        }
        final Integer[] integers = setIds.toArray(new Integer[setIds.size()]);
        final int[] ints = Config.toPrimitive(integers);
        return ints;
    }
    
    static {
        PROFESSIONS_INVALID = new VillagerProfession[0];
        DYE_COLORS_INVALID = new ahs[0];
        NAME_GETTER_ENUM = new INameGetter<Enum>() {
            @Override
            public String getName(final Enum en) {
                return en.name();
            }
        };
        NAME_GETTER_DYE_COLOR = new INameGetter<ahs>() {
            @Override
            public String getName(final ahs col) {
                return col.m();
            }
        };
    }
}
