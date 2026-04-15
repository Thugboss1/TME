// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.config;

import me.paulf.wings.server.item.WingsItems;
import java.util.stream.Collector;
import java.util.function.Function;
import java.util.stream.Stream;
import me.paulf.wings.server.item.WingSettings;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.common.config.Config;

@Config(modid = "wings", name = "wings/items", category = "")
public final class WingsItemsConfig
{
    private static final int EASIEST = 960;
    private static final int MODERATE = 1920;
    private static final int HARDEST = 2880;
    @Config.LangKey("config.wings.items.entry.angel")
    @Config.RequiresMcRestart
    public static final ConfigWingSettings ANGEL;
    @Config.LangKey("config.wings.items.entry.slime")
    @Config.RequiresMcRestart
    public static final ConfigWingSettings SLIME;
    @Config.LangKey("config.wings.items.entry.blue_butterfly")
    @Config.RequiresMcRestart
    public static final ConfigWingSettings BLUE_BUTTERFLY;
    @Config.LangKey("config.wings.items.entry.monarch_butterfly")
    @Config.RequiresMcRestart
    public static final ConfigWingSettings MONARCH_BUTTERFLY;
    @Config.LangKey("config.wings.items.entry.fire")
    @Config.RequiresMcRestart
    public static final ConfigWingSettings FIRE;
    @Config.LangKey("config.wings.items.entry.bat")
    @Config.RequiresMcRestart
    public static final ConfigWingSettings BAT;
    @Config.LangKey("config.wings.items.entry.fairy")
    @Config.RequiresMcRestart
    public static final ConfigWingSettings FAIRY;
    @Config.LangKey("config.wings.items.entry.evil")
    @Config.RequiresMcRestart
    public static final ConfigWingSettings EVIL;
    @Config.LangKey("config.wings.items.entry.dragon")
    @Config.RequiresMcRestart
    public static final ConfigWingSettings DRAGON;
    
    private WingsItemsConfig() {
    }
    
    public static ImmutableMap<ResourceLocation, WingSettings> createWingAttributes() {
        return (ImmutableMap<ResourceLocation, WingSettings>)Stream.of(new ConfigWingSettings[] { WingsItemsConfig.ANGEL, WingsItemsConfig.SLIME, WingsItemsConfig.BLUE_BUTTERFLY, WingsItemsConfig.MONARCH_BUTTERFLY, WingsItemsConfig.FIRE, WingsItemsConfig.BAT, WingsItemsConfig.FAIRY, WingsItemsConfig.EVIL, WingsItemsConfig.DRAGON }).collect((Collector<? super ConfigWingSettings, Object, ImmutableMap>)ImmutableMap.toImmutableMap((Function)ConfigWingSettings::getKey, (Function)ConfigWingSettings::toImmutable));
    }
    
    static {
        ANGEL = new ConfigWingSettings(WingsItems.Names.ANGEL, 960);
        SLIME = new ConfigWingSettings(WingsItems.Names.SLIME, 960);
        BLUE_BUTTERFLY = new ConfigWingSettings(WingsItems.Names.BLUE_BUTTERFLY, 960);
        MONARCH_BUTTERFLY = new ConfigWingSettings(WingsItems.Names.MONARCH_BUTTERFLY, 960);
        FIRE = new ConfigWingSettings(WingsItems.Names.FIRE, 1920);
        BAT = new ConfigWingSettings(WingsItems.Names.BAT, 1920);
        FAIRY = new ConfigWingSettings(WingsItems.Names.FAIRY, 960);
        EVIL = new ConfigWingSettings(WingsItems.Names.EVIL, 1920);
        DRAGON = new ConfigWingSettings(WingsItems.Names.DRAGON, 2880);
    }
}
