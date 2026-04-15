// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.util.Hashtable;
import net.optifine.shaders.ShadersRender;
import net.optifine.shaders.Shaders;
import net.optifine.render.Blender;
import java.util.HashSet;
import net.optifine.config.NbtTagValue;
import java.util.Collection;
import java.util.LinkedHashMap;
import net.optifine.util.StrUtils;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Comparator;
import java.util.Arrays;
import net.optifine.util.ResUtils;
import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;
import java.io.FileNotFoundException;
import net.optifine.util.PropertiesOrdered;
import java.util.Map;

public class CustomItems
{
    private static CustomItemProperties[][] itemProperties;
    private static CustomItemProperties[][] enchantmentProperties;
    private static Map mapPotionIds;
    private static bvy itemModelGenerator;
    private static boolean useGlint;
    private static boolean renderOffHand;
    public static final int MASK_POTION_SPLASH = 16384;
    public static final int MASK_POTION_NAME = 63;
    public static final int MASK_POTION_EXTENDED = 64;
    public static final String KEY_TEXTURE_OVERLAY = "texture.potion_overlay";
    public static final String KEY_TEXTURE_SPLASH = "texture.potion_bottle_splash";
    public static final String KEY_TEXTURE_DRINKABLE = "texture.potion_bottle_drinkable";
    public static final String DEFAULT_TEXTURE_OVERLAY = "items/potion_overlay";
    public static final String DEFAULT_TEXTURE_SPLASH = "items/potion_bottle_splash";
    public static final String DEFAULT_TEXTURE_DRINKABLE = "items/potion_bottle_drinkable";
    private static final int[][] EMPTY_INT2_ARRAY;
    private static final Map<String, Integer> mapPotionDamages;
    private static final String TYPE_POTION_NORMAL = "normal";
    private static final String TYPE_POTION_SPLASH = "splash";
    private static final String TYPE_POTION_LINGER = "linger";
    
    public static void update() {
        CustomItems.itemProperties = null;
        CustomItems.enchantmentProperties = null;
        CustomItems.useGlint = true;
        if (!Config.isCustomItems()) {
            return;
        }
        readCitProperties("mcpatcher/cit.properties");
        final cer[] rps = Config.getResourcePacks();
        for (int i = rps.length - 1; i >= 0; --i) {
            final cer rp = rps[i];
            update(rp);
        }
        update((cer)Config.getDefaultResourcePack());
        if (CustomItems.itemProperties.length <= 0) {
            CustomItems.itemProperties = null;
        }
        if (CustomItems.enchantmentProperties.length <= 0) {
            CustomItems.enchantmentProperties = null;
        }
    }
    
    private static void readCitProperties(final String fileName) {
        try {
            final nf loc = new nf(fileName);
            final InputStream in = Config.getResourceStream(loc);
            if (in == null) {
                return;
            }
            Config.dbg("CustomItems: Loading " + fileName);
            final Properties props = new PropertiesOrdered();
            props.load(in);
            in.close();
            CustomItems.useGlint = Config.parseBoolean(props.getProperty("useGlint"), true);
        }
        catch (final FileNotFoundException e) {}
        catch (final IOException e2) {
            e2.printStackTrace();
        }
    }
    
    private static void update(final cer rp) {
        String[] names = ResUtils.collectFiles(rp, "mcpatcher/cit/", ".properties", null);
        final Map mapAutoProperties = makeAutoImageProperties(rp);
        if (mapAutoProperties.size() > 0) {
            final Set keySetAuto = mapAutoProperties.keySet();
            final String[] keysAuto = keySetAuto.toArray(new String[keySetAuto.size()]);
            names = (String[])Config.addObjectsToArray(names, keysAuto);
        }
        Arrays.sort(names);
        final List itemList = makePropertyList(CustomItems.itemProperties);
        final List enchantmentList = makePropertyList(CustomItems.enchantmentProperties);
        for (int i = 0; i < names.length; ++i) {
            final String name = names[i];
            Config.dbg("CustomItems: " + name);
            try {
                CustomItemProperties cip = null;
                if (mapAutoProperties.containsKey(name)) {
                    cip = mapAutoProperties.get(name);
                }
                if (cip == null) {
                    final nf locFile = new nf(name);
                    final InputStream in = rp.a(locFile);
                    if (in == null) {
                        Config.warn("CustomItems file not found: " + name);
                        continue;
                    }
                    final Properties props = new PropertiesOrdered();
                    props.load(in);
                    cip = new CustomItemProperties(props, name);
                }
                if (cip.isValid(name)) {
                    addToItemList(cip, itemList);
                    addToEnchantmentList(cip, enchantmentList);
                }
            }
            catch (final FileNotFoundException e) {
                Config.warn("CustomItems file not found: " + name);
            }
            catch (final Exception e2) {
                e2.printStackTrace();
            }
        }
        CustomItems.itemProperties = propertyListToArray(itemList);
        CustomItems.enchantmentProperties = propertyListToArray(enchantmentList);
        final Comparator comp = getPropertiesComparator();
        for (int j = 0; j < CustomItems.itemProperties.length; ++j) {
            final CustomItemProperties[] cips = CustomItems.itemProperties[j];
            if (cips != null) {
                Arrays.sort(cips, comp);
            }
        }
        for (int j = 0; j < CustomItems.enchantmentProperties.length; ++j) {
            final CustomItemProperties[] cips = CustomItems.enchantmentProperties[j];
            if (cips != null) {
                Arrays.sort(cips, comp);
            }
        }
    }
    
    private static Comparator getPropertiesComparator() {
        final Comparator comp = new Comparator() {
            @Override
            public int compare(final Object o1, final Object o2) {
                final CustomItemProperties cip1 = (CustomItemProperties)o1;
                final CustomItemProperties cip2 = (CustomItemProperties)o2;
                if (cip1.layer != cip2.layer) {
                    return cip1.layer - cip2.layer;
                }
                if (cip1.weight != cip2.weight) {
                    return cip2.weight - cip1.weight;
                }
                if (!cip1.basePath.equals(cip2.basePath)) {
                    return cip1.basePath.compareTo(cip2.basePath);
                }
                return cip1.name.compareTo(cip2.name);
            }
        };
        return comp;
    }
    
    public static void updateIcons(final cdp textureMap) {
        final List<CustomItemProperties> cips = getAllProperties();
        for (final CustomItemProperties cip : cips) {
            cip.updateIcons(textureMap);
        }
    }
    
    public static void loadModels(final cgb modelBakery) {
        final List<CustomItemProperties> cips = getAllProperties();
        for (final CustomItemProperties cip : cips) {
            cip.loadModels(modelBakery);
        }
    }
    
    public static void updateModels() {
        final List<CustomItemProperties> cips = getAllProperties();
        for (final CustomItemProperties cip : cips) {
            if (cip.type != 1) {
                continue;
            }
            final cdp textureMap = bib.z().R();
            cip.updateModelTexture(textureMap, CustomItems.itemModelGenerator);
            cip.updateModelsFull();
        }
    }
    
    private static List<CustomItemProperties> getAllProperties() {
        final List<CustomItemProperties> list = new ArrayList<CustomItemProperties>();
        addAll(CustomItems.itemProperties, list);
        addAll(CustomItems.enchantmentProperties, list);
        return list;
    }
    
    private static void addAll(final CustomItemProperties[][] cipsArr, final List<CustomItemProperties> list) {
        if (cipsArr == null) {
            return;
        }
        for (int i = 0; i < cipsArr.length; ++i) {
            final CustomItemProperties[] cips = cipsArr[i];
            if (cips != null) {
                for (int k = 0; k < cips.length; ++k) {
                    final CustomItemProperties cip = cips[k];
                    if (cip != null) {
                        list.add(cip);
                    }
                }
            }
        }
    }
    
    private static Map makeAutoImageProperties(final cer rp) {
        final Map map = new HashMap();
        map.putAll(makePotionImageProperties(rp, "normal", ain.a((ain)air.bH)));
        map.putAll(makePotionImageProperties(rp, "splash", ain.a((ain)air.bI)));
        map.putAll(makePotionImageProperties(rp, "linger", ain.a((ain)air.bJ)));
        return map;
    }
    
    private static Map makePotionImageProperties(final cer rp, final String type, final int itemId) {
        final Map map = new HashMap();
        final String typePrefix = type + "/";
        final String[] prefixes = { "mcpatcher/cit/potion/" + typePrefix, "mcpatcher/cit/Potion/" + typePrefix };
        final String[] suffixes = { ".png" };
        final String[] names = ResUtils.collectFiles(rp, prefixes, suffixes);
        for (int i = 0; i < names.length; ++i) {
            String name;
            final String path = name = names[i];
            name = StrUtils.removePrefixSuffix(name, prefixes, suffixes);
            final Properties props = makePotionProperties(name, type, itemId, path);
            if (props != null) {
                final String pathProp = StrUtils.removeSuffix(path, suffixes) + ".properties";
                final CustomItemProperties cip = new CustomItemProperties(props, pathProp);
                map.put(pathProp, cip);
            }
        }
        return map;
    }
    
    private static Properties makePotionProperties(final String name, final String type, int itemId, final String path) {
        if (StrUtils.endsWith(name, new String[] { "_n", "_s" })) {
            return null;
        }
        if (name.equals("empty") && type.equals("normal")) {
            itemId = ain.a(air.bK);
            final Properties props = new PropertiesOrdered();
            ((Hashtable<String, String>)props).put("type", "item");
            ((Hashtable<String, String>)props).put("items", "" + itemId);
            return props;
        }
        final int potionItemId = itemId;
        final int[] damages = getMapPotionIds().get(name);
        if (damages == null) {
            Config.warn("Potion not found for image: " + path);
            return null;
        }
        final StringBuffer bufDamage = new StringBuffer();
        for (int i = 0; i < damages.length; ++i) {
            int damage = damages[i];
            if (type.equals("splash")) {
                damage |= 0x4000;
            }
            if (i > 0) {
                bufDamage.append(" ");
            }
            bufDamage.append(damage);
        }
        int damageMask = 16447;
        if (name.equals("water") || name.equals("mundane")) {
            damageMask |= 0x40;
        }
        final Properties props2 = new PropertiesOrdered();
        ((Hashtable<String, String>)props2).put("type", "item");
        ((Hashtable<String, String>)props2).put("items", "" + potionItemId);
        ((Hashtable<String, String>)props2).put("damage", "" + bufDamage.toString());
        ((Hashtable<String, String>)props2).put("damageMask", "" + damageMask);
        if (type.equals("splash")) {
            ((Hashtable<String, String>)props2).put("texture.potion_bottle_splash", name);
        }
        else {
            ((Hashtable<String, String>)props2).put("texture.potion_bottle_drinkable", name);
        }
        return props2;
    }
    
    private static Map getMapPotionIds() {
        if (CustomItems.mapPotionIds == null) {
            (CustomItems.mapPotionIds = new LinkedHashMap()).put("water", getPotionId(0, 0));
            CustomItems.mapPotionIds.put("awkward", getPotionId(0, 1));
            CustomItems.mapPotionIds.put("thick", getPotionId(0, 2));
            CustomItems.mapPotionIds.put("potent", getPotionId(0, 3));
            CustomItems.mapPotionIds.put("regeneration", getPotionIds(1));
            CustomItems.mapPotionIds.put("movespeed", getPotionIds(2));
            CustomItems.mapPotionIds.put("fireresistance", getPotionIds(3));
            CustomItems.mapPotionIds.put("poison", getPotionIds(4));
            CustomItems.mapPotionIds.put("heal", getPotionIds(5));
            CustomItems.mapPotionIds.put("nightvision", getPotionIds(6));
            CustomItems.mapPotionIds.put("clear", getPotionId(7, 0));
            CustomItems.mapPotionIds.put("bungling", getPotionId(7, 1));
            CustomItems.mapPotionIds.put("charming", getPotionId(7, 2));
            CustomItems.mapPotionIds.put("rank", getPotionId(7, 3));
            CustomItems.mapPotionIds.put("weakness", getPotionIds(8));
            CustomItems.mapPotionIds.put("damageboost", getPotionIds(9));
            CustomItems.mapPotionIds.put("moveslowdown", getPotionIds(10));
            CustomItems.mapPotionIds.put("leaping", getPotionIds(11));
            CustomItems.mapPotionIds.put("harm", getPotionIds(12));
            CustomItems.mapPotionIds.put("waterbreathing", getPotionIds(13));
            CustomItems.mapPotionIds.put("invisibility", getPotionIds(14));
            CustomItems.mapPotionIds.put("thin", getPotionId(15, 0));
            CustomItems.mapPotionIds.put("debonair", getPotionId(15, 1));
            CustomItems.mapPotionIds.put("sparkling", getPotionId(15, 2));
            CustomItems.mapPotionIds.put("stinky", getPotionId(15, 3));
            CustomItems.mapPotionIds.put("mundane", getPotionId(0, 4));
            CustomItems.mapPotionIds.put("speed", CustomItems.mapPotionIds.get("movespeed"));
            CustomItems.mapPotionIds.put("fire_resistance", CustomItems.mapPotionIds.get("fireresistance"));
            CustomItems.mapPotionIds.put("instant_health", CustomItems.mapPotionIds.get("heal"));
            CustomItems.mapPotionIds.put("night_vision", CustomItems.mapPotionIds.get("nightvision"));
            CustomItems.mapPotionIds.put("strength", CustomItems.mapPotionIds.get("damageboost"));
            CustomItems.mapPotionIds.put("slowness", CustomItems.mapPotionIds.get("moveslowdown"));
            CustomItems.mapPotionIds.put("instant_damage", CustomItems.mapPotionIds.get("harm"));
            CustomItems.mapPotionIds.put("water_breathing", CustomItems.mapPotionIds.get("waterbreathing"));
        }
        return CustomItems.mapPotionIds;
    }
    
    private static int[] getPotionIds(final int baseId) {
        return new int[] { baseId, baseId + 16, baseId + 32, baseId + 48 };
    }
    
    private static int[] getPotionId(final int baseId, final int subId) {
        return new int[] { baseId + subId * 16 };
    }
    
    private static int getPotionNameDamage(final String name) {
        final String fullName = "effect." + name;
        final Set<nf> keys = uz.b.c();
        for (final nf rl : keys) {
            final uz potion = (uz)uz.b.c((Object)rl);
            final String potionName = potion.a();
            if (fullName.equals(potionName)) {
                return uz.a(potion);
            }
        }
        return -1;
    }
    
    private static List makePropertyList(final CustomItemProperties[][] propsArr) {
        final List list = new ArrayList();
        if (propsArr != null) {
            for (int i = 0; i < propsArr.length; ++i) {
                final CustomItemProperties[] props = propsArr[i];
                List propList = null;
                if (props != null) {
                    propList = new ArrayList(Arrays.asList(props));
                }
                list.add(propList);
            }
        }
        return list;
    }
    
    private static CustomItemProperties[][] propertyListToArray(final List list) {
        final CustomItemProperties[][] propArr = new CustomItemProperties[list.size()][];
        for (int i = 0; i < list.size(); ++i) {
            final List subList = list.get(i);
            if (subList != null) {
                final CustomItemProperties[] subArr = subList.toArray(new CustomItemProperties[subList.size()]);
                Arrays.sort(subArr, new CustomItemsComparator());
                propArr[i] = subArr;
            }
        }
        return propArr;
    }
    
    private static void addToItemList(final CustomItemProperties cp, final List itemList) {
        if (cp.items == null) {
            return;
        }
        for (int i = 0; i < cp.items.length; ++i) {
            final int itemId = cp.items[i];
            if (itemId <= 0) {
                Config.warn("Invalid item ID: " + itemId);
            }
            else {
                addToList(cp, itemList, itemId);
            }
        }
    }
    
    private static void addToEnchantmentList(final CustomItemProperties cp, final List enchantmentList) {
        if (cp.type != 2) {
            return;
        }
        if (cp.enchantmentIds == null) {
            return;
        }
        for (int i = 0; i < 256; ++i) {
            final int id = i;
            if (cp.enchantmentIds.isInRange(id)) {
                addToList(cp, enchantmentList, id);
            }
        }
    }
    
    private static void addToList(final CustomItemProperties cp, final List list, final int id) {
        while (id >= list.size()) {
            list.add(null);
        }
        List subList = list.get(id);
        if (subList == null) {
            subList = new ArrayList();
            list.set(id, subList);
        }
        subList.add(cp);
    }
    
    public static cfy getCustomItemModel(final aip itemStack, final cfy model, final nf modelLocation, final boolean fullModel) {
        if (!fullModel && model.b()) {
            return model;
        }
        if (CustomItems.itemProperties == null) {
            return model;
        }
        final CustomItemProperties props = getCustomItemProperties(itemStack, 1);
        if (props == null) {
            return model;
        }
        final cfy customModel = props.getBakedModel(modelLocation, fullModel);
        if (customModel != null) {
            return customModel;
        }
        return model;
    }
    
    public static boolean bindCustomArmorTexture(final aip itemStack, final vl slot, final String overlay) {
        if (CustomItems.itemProperties == null) {
            return false;
        }
        final nf loc = getCustomArmorLocation(itemStack, slot, overlay);
        if (loc == null) {
            return false;
        }
        Config.getTextureManager().a(loc);
        return true;
    }
    
    private static nf getCustomArmorLocation(final aip itemStack, final vl slot, final String overlay) {
        final CustomItemProperties props = getCustomItemProperties(itemStack, 3);
        if (props == null) {
            return null;
        }
        if (props.mapTextureLocations == null) {
            return props.textureLocation;
        }
        final ain item = itemStack.c();
        if (!(item instanceof agv)) {
            return null;
        }
        final agv itemArmor = (agv)item;
        final String material = itemArmor.d().d();
        final int layer = (slot == vl.d) ? 2 : 1;
        final StringBuffer sb = new StringBuffer();
        sb.append("texture.");
        sb.append(material);
        sb.append("_layer_");
        sb.append(layer);
        if (overlay != null) {
            sb.append("_");
            sb.append(overlay);
        }
        final String key = sb.toString();
        final nf loc = props.mapTextureLocations.get(key);
        if (loc == null) {
            return props.textureLocation;
        }
        return loc;
    }
    
    public static nf getCustomElytraTexture(final aip itemStack, final nf locElytra) {
        if (CustomItems.itemProperties == null) {
            return locElytra;
        }
        final CustomItemProperties props = getCustomItemProperties(itemStack, 4);
        if (props == null) {
            return locElytra;
        }
        if (props.textureLocation == null) {
            return locElytra;
        }
        return props.textureLocation;
    }
    
    private static CustomItemProperties getCustomItemProperties(final aip itemStack, final int type) {
        if (CustomItems.itemProperties == null) {
            return null;
        }
        if (itemStack == null) {
            return null;
        }
        final ain item = itemStack.c();
        final int itemId = ain.a(item);
        if (itemId >= 0 && itemId < CustomItems.itemProperties.length) {
            final CustomItemProperties[] cips = CustomItems.itemProperties[itemId];
            if (cips != null) {
                for (int i = 0; i < cips.length; ++i) {
                    final CustomItemProperties cip = cips[i];
                    if (cip.type == type) {
                        if (matchesProperties(cip, itemStack, null)) {
                            return cip;
                        }
                    }
                }
            }
        }
        return null;
    }
    
    private static boolean matchesProperties(final CustomItemProperties cip, final aip itemStack, final int[][] enchantmentIdLevels) {
        final ain item = itemStack.c();
        if (cip.damage != null) {
            int damage = getItemStackDamage(itemStack);
            if (damage < 0) {
                return false;
            }
            if (cip.damageMask != 0) {
                damage &= cip.damageMask;
            }
            if (cip.damagePercent) {
                final int damageMax = item.l();
                damage = (int)(damage * 100 / (double)damageMax);
            }
            if (!cip.damage.isInRange(damage)) {
                return false;
            }
        }
        if (cip.stackSize != null && !cip.stackSize.isInRange(itemStack.E())) {
            return false;
        }
        int[][] idLevels = enchantmentIdLevels;
        if (cip.enchantmentIds != null) {
            if (idLevels == null) {
                idLevels = getEnchantmentIdLevels(itemStack);
            }
            boolean idMatch = false;
            for (int i = 0; i < idLevels.length; ++i) {
                final int id = idLevels[i][0];
                if (cip.enchantmentIds.isInRange(id)) {
                    idMatch = true;
                    break;
                }
            }
            if (!idMatch) {
                return false;
            }
        }
        if (cip.enchantmentLevels != null) {
            if (idLevels == null) {
                idLevels = getEnchantmentIdLevels(itemStack);
            }
            boolean levelMatch = false;
            for (int i = 0; i < idLevels.length; ++i) {
                final int level = idLevels[i][1];
                if (cip.enchantmentLevels.isInRange(level)) {
                    levelMatch = true;
                    break;
                }
            }
            if (!levelMatch) {
                return false;
            }
        }
        if (cip.nbtTagValues != null) {
            final fy nbt = itemStack.p();
            for (int i = 0; i < cip.nbtTagValues.length; ++i) {
                final NbtTagValue ntv = cip.nbtTagValues[i];
                if (!ntv.matches(nbt)) {
                    return false;
                }
            }
        }
        if (cip.hand != 0) {
            if (cip.hand == 1 && CustomItems.renderOffHand) {
                return false;
            }
            if (cip.hand == 2 && !CustomItems.renderOffHand) {
                return false;
            }
        }
        return true;
    }
    
    private static int getItemStackDamage(final aip itemStack) {
        final ain item = itemStack.c();
        if (item instanceof ajd) {
            return getPotionDamage(itemStack);
        }
        return itemStack.i();
    }
    
    private static int getPotionDamage(final aip itemStack) {
        final fy nbt = itemStack.p();
        if (nbt == null) {
            return 0;
        }
        final String name = nbt.l("Potion");
        if (name == null || name.equals("")) {
            return 0;
        }
        final Integer value = CustomItems.mapPotionDamages.get(name);
        if (value == null) {
            return -1;
        }
        int val = value;
        if (itemStack.c() == air.bI) {
            val |= 0x4000;
        }
        return val;
    }
    
    private static Map<String, Integer> makeMapPotionDamages() {
        final Map<String, Integer> map = new HashMap<String, Integer>();
        addPotion("water", 0, false, map);
        addPotion("awkward", 16, false, map);
        addPotion("thick", 32, false, map);
        addPotion("mundane", 64, false, map);
        addPotion("regeneration", 1, true, map);
        addPotion("swiftness", 2, true, map);
        addPotion("fire_resistance", 3, true, map);
        addPotion("poison", 4, true, map);
        addPotion("healing", 5, true, map);
        addPotion("night_vision", 6, true, map);
        addPotion("weakness", 8, true, map);
        addPotion("strength", 9, true, map);
        addPotion("slowness", 10, true, map);
        addPotion("leaping", 11, true, map);
        addPotion("harming", 12, true, map);
        addPotion("water_breathing", 13, true, map);
        addPotion("invisibility", 14, true, map);
        return map;
    }
    
    private static void addPotion(final String name, int value, final boolean extended, final Map<String, Integer> map) {
        if (extended) {
            value |= 0x2000;
        }
        map.put("minecraft:" + name, value);
        if (extended) {
            final int valueStrong = value | 0x20;
            map.put("minecraft:strong_" + name, valueStrong);
            final int valueLong = value | 0x40;
            map.put("minecraft:long_" + name, valueLong);
        }
    }
    
    private static int[][] getEnchantmentIdLevels(final aip itemStack) {
        final ain item = itemStack.c();
        ge ge;
        if (item == air.co) {
            final ahy ahy = (ahy)air.co;
            ge = ahy.h(itemStack);
        }
        else {
            ge = itemStack.q();
        }
        final ge nbt = ge;
        if (nbt == null || nbt.c() <= 0) {
            return CustomItems.EMPTY_INT2_ARRAY;
        }
        final int[][] arr = new int[nbt.c()][2];
        for (int i = 0; i < nbt.c(); ++i) {
            final fy tag = nbt.b(i);
            final int id = tag.g("id");
            final int lvl = tag.g("lvl");
            arr[i][0] = id;
            arr[i][1] = lvl;
        }
        return arr;
    }
    
    public static boolean renderCustomEffect(final bzw renderItem, final aip itemStack, final cfy model) {
        if (CustomItems.enchantmentProperties == null) {
            return false;
        }
        if (itemStack == null) {
            return false;
        }
        final int[][] idLevels = getEnchantmentIdLevels(itemStack);
        if (idLevels.length <= 0) {
            return false;
        }
        Set layersRendered = null;
        boolean rendered = false;
        final cdr textureManager = Config.getTextureManager();
        for (int i = 0; i < idLevels.length; ++i) {
            final int id = idLevels[i][0];
            if (id >= 0) {
                if (id < CustomItems.enchantmentProperties.length) {
                    final CustomItemProperties[] cips = CustomItems.enchantmentProperties[id];
                    if (cips != null) {
                        for (int p = 0; p < cips.length; ++p) {
                            final CustomItemProperties cip = cips[p];
                            if (layersRendered == null) {
                                layersRendered = new HashSet();
                            }
                            if (layersRendered.add(id)) {
                                if (matchesProperties(cip, itemStack, idLevels)) {
                                    if (cip.textureLocation != null) {
                                        textureManager.a(cip.textureLocation);
                                        final float width = cip.getTextureWidth(textureManager);
                                        if (!rendered) {
                                            rendered = true;
                                            bus.a(false);
                                            bus.c(514);
                                            bus.g();
                                            bus.n(5890);
                                        }
                                        Blender.setupBlend(cip.blend, 1.0f);
                                        bus.G();
                                        bus.b(width / 2.0f, width / 2.0f, width / 2.0f);
                                        final float offset = cip.speed * (bib.I() % 3000L) / 3000.0f / 8.0f;
                                        bus.c(offset, 0.0f, 0.0f);
                                        bus.b(cip.rotation, 0.0f, 0.0f, 1.0f);
                                        renderItem.a(model, -1);
                                        bus.H();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (rendered) {
            bus.e();
            bus.m();
            bus.b(770, 771);
            bus.c(1.0f, 1.0f, 1.0f, 1.0f);
            bus.n(5888);
            bus.f();
            bus.c(515);
            bus.a(true);
            textureManager.a(cdp.g);
        }
        return rendered;
    }
    
    public static boolean renderCustomArmorEffect(final vp entity, final aip itemStack, final bqf model, final float limbSwing, final float prevLimbSwing, final float partialTicks, final float timeLimbSwing, final float yaw, final float pitch, final float scale) {
        if (CustomItems.enchantmentProperties == null) {
            return false;
        }
        if (Config.isShaders() && Shaders.isShadowPass) {
            return false;
        }
        if (itemStack == null) {
            return false;
        }
        final int[][] idLevels = getEnchantmentIdLevels(itemStack);
        if (idLevels.length <= 0) {
            return false;
        }
        Set layersRendered = null;
        boolean rendered = false;
        final cdr textureManager = Config.getTextureManager();
        for (int i = 0; i < idLevels.length; ++i) {
            final int id = idLevels[i][0];
            if (id >= 0) {
                if (id < CustomItems.enchantmentProperties.length) {
                    final CustomItemProperties[] cips = CustomItems.enchantmentProperties[id];
                    if (cips != null) {
                        for (int p = 0; p < cips.length; ++p) {
                            final CustomItemProperties cip = cips[p];
                            if (layersRendered == null) {
                                layersRendered = new HashSet();
                            }
                            if (layersRendered.add(id)) {
                                if (matchesProperties(cip, itemStack, idLevels)) {
                                    if (cip.textureLocation != null) {
                                        textureManager.a(cip.textureLocation);
                                        final float width = cip.getTextureWidth(textureManager);
                                        if (!rendered) {
                                            rendered = true;
                                            if (Config.isShaders()) {
                                                ShadersRender.renderEnchantedGlintBegin();
                                            }
                                            bus.m();
                                            bus.c(514);
                                            bus.a(false);
                                        }
                                        Blender.setupBlend(cip.blend, 1.0f);
                                        bus.g();
                                        bus.n(5890);
                                        bus.F();
                                        bus.b(cip.rotation, 0.0f, 0.0f, 1.0f);
                                        final float texScale = width / 8.0f;
                                        bus.b(texScale, texScale / 2.0f, texScale);
                                        final float offset = cip.speed * (bib.I() % 3000L) / 3000.0f / 8.0f;
                                        bus.c(0.0f, offset, 0.0f);
                                        bus.n(5888);
                                        model.a((vg)entity, limbSwing, prevLimbSwing, timeLimbSwing, yaw, pitch, scale);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (rendered) {
            bus.e();
            bus.m();
            bus.b(770, 771);
            bus.c(1.0f, 1.0f, 1.0f, 1.0f);
            bus.n(5890);
            bus.F();
            bus.n(5888);
            bus.f();
            bus.a(true);
            bus.c(515);
            bus.l();
            if (Config.isShaders()) {
                ShadersRender.renderEnchantedGlintEnd();
            }
        }
        return rendered;
    }
    
    public static boolean isUseGlint() {
        return CustomItems.useGlint;
    }
    
    public static void setRenderOffHand(final boolean renderOffHand) {
        CustomItems.renderOffHand = renderOffHand;
    }
    
    static {
        CustomItems.itemProperties = null;
        CustomItems.enchantmentProperties = null;
        CustomItems.mapPotionIds = null;
        CustomItems.itemModelGenerator = new bvy();
        CustomItems.useGlint = true;
        CustomItems.renderOffHand = false;
        EMPTY_INT2_ARRAY = new int[0][];
        mapPotionDamages = makeMapPotionDamages();
    }
}
