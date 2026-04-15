// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import net.optifine.reflect.ReflectorField;
import net.optifine.reflect.Reflector;
import net.optifine.config.Matches;
import java.util.Iterator;
import java.util.Set;
import net.optifine.util.StrUtils;
import java.util.HashMap;
import net.optifine.util.TextureUtils;
import net.optifine.config.ConnectedParser;
import java.util.Properties;
import net.optifine.config.VillagerProfession;
import net.optifine.config.RangeListInt;
import net.optifine.config.NbtTagValue;
import java.util.Map;

public class CustomGuiProperties
{
    private String fileName;
    private String basePath;
    private EnumContainer container;
    private Map<nf, nf> textureLocations;
    private NbtTagValue nbtName;
    private anh[] biomes;
    private RangeListInt heights;
    private Boolean large;
    private Boolean trapped;
    private Boolean christmas;
    private Boolean ender;
    private RangeListInt levels;
    private VillagerProfession[] professions;
    private EnumVariant[] variants;
    private ahs[] colors;
    private static final EnumVariant[] VARIANTS_HORSE;
    private static final EnumVariant[] VARIANTS_DISPENSER;
    private static final EnumVariant[] VARIANTS_INVALID;
    private static final ahs[] COLORS_INVALID;
    private static final nf ANVIL_GUI_TEXTURE;
    private static final nf BEACON_GUI_TEXTURE;
    private static final nf BREWING_STAND_GUI_TEXTURE;
    private static final nf CHEST_GUI_TEXTURE;
    private static final nf CRAFTING_TABLE_GUI_TEXTURE;
    private static final nf HORSE_GUI_TEXTURE;
    private static final nf DISPENSER_GUI_TEXTURE;
    private static final nf ENCHANTMENT_TABLE_GUI_TEXTURE;
    private static final nf FURNACE_GUI_TEXTURE;
    private static final nf HOPPER_GUI_TEXTURE;
    private static final nf INVENTORY_GUI_TEXTURE;
    private static final nf SHULKER_BOX_GUI_TEXTURE;
    private static final nf VILLAGER_GUI_TEXTURE;
    
    public CustomGuiProperties(final Properties props, final String path) {
        this.fileName = null;
        this.basePath = null;
        this.container = null;
        this.textureLocations = null;
        this.nbtName = null;
        this.biomes = null;
        this.heights = null;
        this.large = null;
        this.trapped = null;
        this.christmas = null;
        this.ender = null;
        this.levels = null;
        this.professions = null;
        this.variants = null;
        this.colors = null;
        final ConnectedParser cp = new ConnectedParser("CustomGuis");
        this.fileName = cp.parseName(path);
        this.basePath = cp.parseBasePath(path);
        this.container = (EnumContainer)cp.parseEnum(props.getProperty("container"), EnumContainer.values(), "container");
        this.textureLocations = parseTextureLocations(props, "texture", this.container, "textures/gui/", this.basePath);
        this.nbtName = cp.parseNbtTagValue("name", props.getProperty("name"));
        this.biomes = cp.parseBiomes(props.getProperty("biomes"));
        this.heights = cp.parseRangeListInt(props.getProperty("heights"));
        this.large = cp.parseBooleanObject(props.getProperty("large"));
        this.trapped = cp.parseBooleanObject(props.getProperty("trapped"));
        this.christmas = cp.parseBooleanObject(props.getProperty("christmas"));
        this.ender = cp.parseBooleanObject(props.getProperty("ender"));
        this.levels = cp.parseRangeListInt(props.getProperty("levels"));
        this.professions = cp.parseProfessions(props.getProperty("professions"));
        final EnumVariant[] vars = getContainerVariants(this.container);
        this.variants = (EnumVariant[])cp.parseEnums(props.getProperty("variants"), vars, "variants", CustomGuiProperties.VARIANTS_INVALID);
        this.colors = parseEnumDyeColors(props.getProperty("colors"));
    }
    
    private static EnumVariant[] getContainerVariants(final EnumContainer cont) {
        if (cont == EnumContainer.HORSE) {
            return CustomGuiProperties.VARIANTS_HORSE;
        }
        if (cont == EnumContainer.DISPENSER) {
            return CustomGuiProperties.VARIANTS_DISPENSER;
        }
        return new EnumVariant[0];
    }
    
    private static ahs[] parseEnumDyeColors(String str) {
        if (str == null) {
            return null;
        }
        str = str.toLowerCase();
        final String[] tokens = Config.tokenize(str, " ");
        final ahs[] cols = new ahs[tokens.length];
        for (int i = 0; i < tokens.length; ++i) {
            final String token = tokens[i];
            final ahs col = parseEnumDyeColor(token);
            if (col == null) {
                warn("Invalid color: " + token);
                return CustomGuiProperties.COLORS_INVALID;
            }
            cols[i] = col;
        }
        return cols;
    }
    
    private static ahs parseEnumDyeColor(final String str) {
        if (str == null) {
            return null;
        }
        final ahs[] colors = ahs.values();
        for (int i = 0; i < colors.length; ++i) {
            final ahs enumDyeColor = colors[i];
            if (enumDyeColor.m().equals(str)) {
                return enumDyeColor;
            }
            if (enumDyeColor.d().equals(str)) {
                return enumDyeColor;
            }
        }
        return null;
    }
    
    private static nf parseTextureLocation(String str, final String basePath) {
        if (str == null) {
            return null;
        }
        str = str.trim();
        String tex = TextureUtils.fixResourcePath(str, basePath);
        if (!tex.endsWith(".png")) {
            tex += ".png";
        }
        return new nf(basePath + "/" + tex);
    }
    
    private static Map<nf, nf> parseTextureLocations(final Properties props, final String property, final EnumContainer container, final String pathPrefix, final String basePath) {
        final Map<nf, nf> map = new HashMap<nf, nf>();
        final String propVal = props.getProperty(property);
        if (propVal != null) {
            final nf locKey = getGuiTextureLocation(container);
            final nf locVal = parseTextureLocation(propVal, basePath);
            if (locKey != null && locVal != null) {
                map.put(locKey, locVal);
            }
        }
        final String keyPrefix = property + ".";
        final Set keys = props.keySet();
        for (final String key : keys) {
            if (!key.startsWith(keyPrefix)) {
                continue;
            }
            String pathRel = key.substring(keyPrefix.length());
            pathRel = pathRel.replace('\\', '/');
            pathRel = StrUtils.removePrefixSuffix(pathRel, "/", ".png");
            final String path = pathPrefix + pathRel + ".png";
            final String val = props.getProperty(key);
            final nf locKey2 = new nf(path);
            final nf locVal2 = parseTextureLocation(val, basePath);
            map.put(locKey2, locVal2);
        }
        return map;
    }
    
    private static nf getGuiTextureLocation(final EnumContainer container) {
        switch (container) {
            case ANVIL: {
                return CustomGuiProperties.ANVIL_GUI_TEXTURE;
            }
            case BEACON: {
                return CustomGuiProperties.BEACON_GUI_TEXTURE;
            }
            case BREWING_STAND: {
                return CustomGuiProperties.BREWING_STAND_GUI_TEXTURE;
            }
            case CHEST: {
                return CustomGuiProperties.CHEST_GUI_TEXTURE;
            }
            case CRAFTING: {
                return CustomGuiProperties.CRAFTING_TABLE_GUI_TEXTURE;
            }
            case CREATIVE: {
                return null;
            }
            case DISPENSER: {
                return CustomGuiProperties.DISPENSER_GUI_TEXTURE;
            }
            case ENCHANTMENT: {
                return CustomGuiProperties.ENCHANTMENT_TABLE_GUI_TEXTURE;
            }
            case FURNACE: {
                return CustomGuiProperties.FURNACE_GUI_TEXTURE;
            }
            case HOPPER: {
                return CustomGuiProperties.HOPPER_GUI_TEXTURE;
            }
            case HORSE: {
                return CustomGuiProperties.HORSE_GUI_TEXTURE;
            }
            case INVENTORY: {
                return CustomGuiProperties.INVENTORY_GUI_TEXTURE;
            }
            case SHULKER_BOX: {
                return CustomGuiProperties.SHULKER_BOX_GUI_TEXTURE;
            }
            case VILLAGER: {
                return CustomGuiProperties.VILLAGER_GUI_TEXTURE;
            }
            default: {
                return null;
            }
        }
    }
    
    public boolean isValid(final String path) {
        if (this.fileName == null || this.fileName.length() <= 0) {
            warn("No name found: " + path);
            return false;
        }
        if (this.basePath == null) {
            warn("No base path found: " + path);
            return false;
        }
        if (this.container == null) {
            warn("No container found: " + path);
            return false;
        }
        if (this.textureLocations.isEmpty()) {
            warn("No texture found: " + path);
            return false;
        }
        if (this.professions == ConnectedParser.PROFESSIONS_INVALID) {
            warn("Invalid professions or careers: " + path);
            return false;
        }
        if (this.variants == CustomGuiProperties.VARIANTS_INVALID) {
            warn("Invalid variants: " + path);
            return false;
        }
        if (this.colors == CustomGuiProperties.COLORS_INVALID) {
            warn("Invalid colors: " + path);
            return false;
        }
        return true;
    }
    
    private static void warn(final String str) {
        Config.warn("[CustomGuis] " + str);
    }
    
    private boolean matchesGeneral(final EnumContainer ec, final et pos, final amy blockAccess) {
        if (this.container != ec) {
            return false;
        }
        if (this.biomes != null) {
            final anh biome = blockAccess.b(pos);
            if (!Matches.biome(biome, this.biomes)) {
                return false;
            }
        }
        return this.heights == null || this.heights.isInRange(pos.q());
    }
    
    public boolean matchesPos(final EnumContainer ec, final et pos, final amy blockAccess, final blk screen) {
        if (!this.matchesGeneral(ec, pos, blockAccess)) {
            return false;
        }
        if (this.nbtName != null) {
            final String name = getName(screen);
            if (!this.nbtName.matchesValue(name)) {
                return false;
            }
        }
        switch (ec) {
            case BEACON: {
                return this.matchesBeacon(pos, blockAccess);
            }
            case CHEST: {
                return this.matchesChest(pos, blockAccess);
            }
            case DISPENSER: {
                return this.matchesDispenser(pos, blockAccess);
            }
            case SHULKER_BOX: {
                return this.matchesShulker(pos, blockAccess);
            }
            default: {
                return true;
            }
        }
    }
    
    public static String getName(final blk screen) {
        final ui nameable = getWorldNameable(screen);
        if (nameable == null) {
            return null;
        }
        return nameable.i_().c();
    }
    
    private static ui getWorldNameable(final blk screen) {
        if (screen instanceof bmi) {
            return getWorldNameable(screen, Reflector.GuiBeacon_tileBeacon);
        }
        if (screen instanceof bmk) {
            return getWorldNameable(screen, Reflector.GuiBrewingStand_tileBrewingStand);
        }
        if (screen instanceof bmm) {
            return getWorldNameable(screen, Reflector.GuiChest_lowerChestInventory);
        }
        if (screen instanceof bmq) {
            return (ui)((bmq)screen).v;
        }
        if (screen instanceof bmt) {
            return getWorldNameable(screen, Reflector.GuiEnchantment_nameable);
        }
        if (screen instanceof bmu) {
            return getWorldNameable(screen, Reflector.GuiFurnace_tileFurnace);
        }
        if (screen instanceof bmv) {
            return getWorldNameable(screen, Reflector.GuiHopper_hopperInventory);
        }
        if (screen instanceof bna) {
            return getWorldNameable(screen, Reflector.GuiShulkerBox_inventory);
        }
        return null;
    }
    
    private static ui getWorldNameable(final blk screen, final ReflectorField fieldInventory) {
        final Object obj = Reflector.getFieldValue(screen, fieldInventory);
        if (!(obj instanceof ui)) {
            return null;
        }
        return (ui)obj;
    }
    
    private boolean matchesBeacon(final et pos, final amy blockAccess) {
        final avj te = blockAccess.r(pos);
        if (!(te instanceof avh)) {
            return false;
        }
        final avh teb = (avh)te;
        if (this.levels != null) {
            final int l = teb.s();
            if (!this.levels.isInRange(l)) {
                return false;
            }
        }
        return true;
    }
    
    private boolean matchesChest(final et pos, final amy blockAccess) {
        final avj te = blockAccess.r(pos);
        if (te instanceof avl) {
            final avl tec = (avl)te;
            return this.matchesChest(tec, pos, blockAccess);
        }
        if (te instanceof avs) {
            final avs teec = (avs)te;
            return this.matchesEnderChest(teec, pos, blockAccess);
        }
        return false;
    }
    
    private boolean matchesChest(final avl tec, final et pos, final amy blockAccess) {
        final boolean isLarge = tec.h != null || tec.g != null || tec.f != null || tec.i != null;
        final boolean isTrapped = tec.p() == api.a.b;
        final boolean isChristmas = CustomGuis.isChristmas;
        final boolean isEnder = false;
        return this.matchesChest(isLarge, isTrapped, isChristmas, isEnder);
    }
    
    private boolean matchesEnderChest(final avs teec, final et pos, final amy blockAccess) {
        return this.matchesChest(false, false, false, true);
    }
    
    private boolean matchesChest(final boolean isLarge, final boolean isTrapped, final boolean isChristmas, final boolean isEnder) {
        return (this.large == null || this.large == isLarge) && (this.trapped == null || this.trapped == isTrapped) && (this.christmas == null || this.christmas == isChristmas) && (this.ender == null || this.ender == isEnder);
    }
    
    private boolean matchesDispenser(final et pos, final amy blockAccess) {
        final avj te = blockAccess.r(pos);
        if (!(te instanceof avp)) {
            return false;
        }
        final avp ted = (avp)te;
        if (this.variants != null) {
            final EnumVariant var = this.getDispenserVariant(ted);
            if (!Config.equalsOne(var, this.variants)) {
                return false;
            }
        }
        return true;
    }
    
    private EnumVariant getDispenserVariant(final avp ted) {
        if (ted instanceof avq) {
            return EnumVariant.DROPPER;
        }
        return EnumVariant.DISPENSER;
    }
    
    private boolean matchesShulker(final et pos, final amy blockAccess) {
        final avj te = blockAccess.r(pos);
        if (!(te instanceof awb)) {
            return false;
        }
        final awb tesb = (awb)te;
        if (this.colors != null) {
            final ahs col = tesb.s();
            if (!Config.equalsOne(col, this.colors)) {
                return false;
            }
        }
        return true;
    }
    
    public boolean matchesEntity(final EnumContainer ec, final vg entity, final amy blockAccess) {
        if (!this.matchesGeneral(ec, entity.c(), blockAccess)) {
            return false;
        }
        if (this.nbtName != null) {
            final String entityName = entity.h_();
            if (!this.nbtName.matchesValue(entityName)) {
                return false;
            }
        }
        switch (ec) {
            case VILLAGER: {
                return this.matchesVillager(entity, blockAccess);
            }
            case HORSE: {
                return this.matchesHorse(entity, blockAccess);
            }
            default: {
                return true;
            }
        }
    }
    
    private boolean matchesVillager(final vg entity, final amy blockAccess) {
        if (!(entity instanceof ady)) {
            return false;
        }
        final ady entityVillager = (ady)entity;
        if (this.professions != null) {
            final int profInt = entityVillager.dl();
            final int careerInt = Reflector.getFieldValueInt(entityVillager, Reflector.EntityVillager_careerId, -1);
            if (careerInt < 0) {
                return false;
            }
            boolean matchProfession = false;
            for (int i = 0; i < this.professions.length; ++i) {
                final VillagerProfession prof = this.professions[i];
                if (prof.matches(profInt, careerInt)) {
                    matchProfession = true;
                    break;
                }
            }
            if (!matchProfession) {
                return false;
            }
        }
        return true;
    }
    
    private boolean matchesHorse(final vg entity, final amy blockAccess) {
        if (!(entity instanceof aao)) {
            return false;
        }
        final aao ah = (aao)entity;
        if (this.variants != null) {
            final EnumVariant var = this.getHorseVariant(ah);
            if (!Config.equalsOne(var, this.variants)) {
                return false;
            }
        }
        if (this.colors != null && ah instanceof aas) {
            final aas el = (aas)ah;
            final ahs col = el.dT();
            if (!Config.equalsOne(col, this.colors)) {
                return false;
            }
        }
        return true;
    }
    
    private EnumVariant getHorseVariant(final aao entity) {
        if (entity instanceof aaq) {
            return EnumVariant.HORSE;
        }
        if (entity instanceof aap) {
            return EnumVariant.DONKEY;
        }
        if (entity instanceof aat) {
            return EnumVariant.MULE;
        }
        if (entity instanceof aas) {
            return EnumVariant.LLAMA;
        }
        return null;
    }
    
    public EnumContainer getContainer() {
        return this.container;
    }
    
    public nf getTextureLocation(final nf loc) {
        final nf locNew = this.textureLocations.get(loc);
        if (locNew == null) {
            return loc;
        }
        return locNew;
    }
    
    @Override
    public String toString() {
        return "name: " + this.fileName + ", container: " + this.container + ", textures: " + this.textureLocations;
    }
    
    static {
        VARIANTS_HORSE = new EnumVariant[] { EnumVariant.HORSE, EnumVariant.DONKEY, EnumVariant.MULE, EnumVariant.LLAMA };
        VARIANTS_DISPENSER = new EnumVariant[] { EnumVariant.DISPENSER, EnumVariant.DROPPER };
        VARIANTS_INVALID = new EnumVariant[0];
        COLORS_INVALID = new ahs[0];
        ANVIL_GUI_TEXTURE = new nf("textures/gui/container/anvil.png");
        BEACON_GUI_TEXTURE = new nf("textures/gui/container/beacon.png");
        BREWING_STAND_GUI_TEXTURE = new nf("textures/gui/container/brewing_stand.png");
        CHEST_GUI_TEXTURE = new nf("textures/gui/container/generic_54.png");
        CRAFTING_TABLE_GUI_TEXTURE = new nf("textures/gui/container/crafting_table.png");
        HORSE_GUI_TEXTURE = new nf("textures/gui/container/horse.png");
        DISPENSER_GUI_TEXTURE = new nf("textures/gui/container/dispenser.png");
        ENCHANTMENT_TABLE_GUI_TEXTURE = new nf("textures/gui/container/enchanting_table.png");
        FURNACE_GUI_TEXTURE = new nf("textures/gui/container/furnace.png");
        HOPPER_GUI_TEXTURE = new nf("textures/gui/container/hopper.png");
        INVENTORY_GUI_TEXTURE = new nf("textures/gui/container/inventory.png");
        SHULKER_BOX_GUI_TEXTURE = new nf("textures/gui/container/shulker_box.png");
        VILLAGER_GUI_TEXTURE = new nf("textures/gui/container/villager.png");
    }
    
    public enum EnumContainer
    {
        ANVIL, 
        BEACON, 
        BREWING_STAND, 
        CHEST, 
        CRAFTING, 
        DISPENSER, 
        ENCHANTMENT, 
        FURNACE, 
        HOPPER, 
        HORSE, 
        VILLAGER, 
        SHULKER_BOX, 
        CREATIVE, 
        INVENTORY;
    }
    
    private enum EnumVariant
    {
        HORSE, 
        DONKEY, 
        MULE, 
        LLAMA, 
        DISPENSER, 
        DROPPER;
    }
}
