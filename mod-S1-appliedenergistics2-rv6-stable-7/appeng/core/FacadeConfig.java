// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core;

import net.minecraft.block.Block;
import java.util.Iterator;
import java.util.Set;
import net.minecraftforge.common.config.Property;
import java.util.Map;
import net.minecraftforge.common.config.ConfigCategory;
import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import net.minecraftforge.common.config.Configuration;
import java.io.File;
import net.minecraft.util.ResourceLocation;
import it.unimi.dsi.fastutil.objects.Object2IntMap;

public class FacadeConfig
{
    private static final String CONFIG_VERSION = "1";
    private static final String CONFIG_COMMON_KEY = "common";
    private static final String CONFIG_COMMON_COMMENT = "Settings applied to all facades.\n\nBy default full blocks with no tile entity and a model do not need whitelisting.\nThis will only be read once during client startup.";
    private static final String CONFIG_COMMON_ALLOW_TILEENTITIES_KEY = "allowTileEntityFacades";
    private static final String CONFIG_COMMON_ALLOW_TILEENTITIES_COMMENT = "Unsupported: Allows whitelisting TileEntity as facades. Could work, have render issues, or corrupt your world. USE AT YOUR OWN RISK.";
    private static final String CONFIG_FACADES_KEY = "facades";
    private static final String CONFIG_FACADES_COMMENT = "A way to explicitly handle certain blocks as facades.\n\nBlocks can be added by their resource location under the following rules.\n - One category per domain like minecraft or appliedenergistics2\n - One key per id. E.g. glass in case of minecraft:glass\n - An integer value ranging from 0 to 16 representing the metadata 0-15 and 16 as wildcard for all - Multiple entries for the same id but different metadata are possible when needed";
    private static FacadeConfig instance;
    private final boolean allowTileEntityFacades;
    private final Object2IntMap<ResourceLocation> whiteList;
    
    private FacadeConfig(final boolean allowTileEntityFacades, final Object2IntMap<ResourceLocation> whiteList) {
        this.allowTileEntityFacades = allowTileEntityFacades;
        this.whiteList = whiteList;
    }
    
    public static void init(final File configFile) {
        final Configuration configurartion = migrate(new Configuration(configFile, "1"));
        final boolean allowTileEntityFacades = configurartion.get("common", "allowTileEntityFacades", false, "Unsupported: Allows whitelisting TileEntity as facades. Could work, have render issues, or corrupt your world. USE AT YOUR OWN RISK.").setRequiresMcRestart(true).setShowInGui(false).getBoolean();
        final Object2IntMap<ResourceLocation> configWhiteList = (Object2IntMap<ResourceLocation>)new Object2IntArrayMap();
        final Set<ConfigCategory> whitelist = configurartion.getCategory("facades").getChildren();
        for (final ConfigCategory configCategory : whitelist) {
            final String domain = configCategory.getName();
            final Map<String, Property> values = configCategory.getValues();
            for (final Map.Entry<String, Property> entry : values.entrySet()) {
                configWhiteList.put((Object)new ResourceLocation(domain, (String)entry.getKey()), entry.getValue().getInt());
            }
        }
        if (configurartion.hasChanged()) {
            configurartion.save();
        }
        FacadeConfig.instance = new FacadeConfig(allowTileEntityFacades, configWhiteList);
    }
    
    private static Configuration migrate(final Configuration configurartion) {
        if (configurartion.getLoadedConfigVersion() == null) {
            for (final String category : configurartion.getCategoryNames()) {
                final ConfigCategory c = configurartion.getCategory(category);
                configurartion.removeCategory(c);
            }
        }
        if (!configurartion.hasCategory("common")) {
            configurartion.getCategory("common").setComment("Settings applied to all facades.\n\nBy default full blocks with no tile entity and a model do not need whitelisting.\nThis will only be read once during client startup.");
        }
        if (!configurartion.hasCategory("facades")) {
            final ConfigCategory category2 = configurartion.getCategory("facades");
            category2.setComment("A way to explicitly handle certain blocks as facades.\n\nBlocks can be added by their resource location under the following rules.\n - One category per domain like minecraft or appliedenergistics2\n - One key per id. E.g. glass in case of minecraft:glass\n - An integer value ranging from 0 to 16 representing the metadata 0-15 and 16 as wildcard for all - Multiple entries for the same id but different metadata are possible when needed");
            final ConfigCategory minecraft = new ConfigCategory("minecraft", category2);
            minecraft.put("glass", new Property("glass", "16", Property.Type.INTEGER));
            minecraft.put("stained_glass", new Property("stained_glass", "16", Property.Type.INTEGER));
            final ConfigCategory appliedenergistics = new ConfigCategory("appliedenergistics2", category2);
            appliedenergistics.put("quartz_glass", new Property("quartz_glass", "16", Property.Type.INTEGER));
            appliedenergistics.put("quartz_vibrant_glass", new Property("quartz_vibrant_glass", "16", Property.Type.INTEGER));
        }
        return configurartion;
    }
    
    public static FacadeConfig instance() {
        return FacadeConfig.instance;
    }
    
    public boolean allowTileEntityFacades() {
        return this.allowTileEntityFacades;
    }
    
    public boolean isWhiteListed(final Block block, final int metadata) {
        final Integer entry = (Integer)this.whiteList.get((Object)block.getRegistryName());
        return entry != null && (entry == metadata || entry == 16);
    }
}
