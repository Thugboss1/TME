// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load;

import java.io.Writer;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.util.Random;
import java.io.File;
import java.io.IOException;
import java.io.BufferedWriter;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import alexiil.mc.mod.load.render.MainSplashRenderer;
import net.minecraftforge.fml.common.event.FMLConstructionEvent;
import alexiil.mc.mod.load.frame.FrameDisplayer;
import net.minecraftforge.common.config.Property;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "customloadingscreen", guiFactory = "alexiil.mc.mod.load.ConfigGuiFactory", acceptableRemoteVersions = "*", clientSideOnly = true, acceptedMinecraftVersions = "[1.12.2]")
public class CustomLoadingScreen
{
    public static final Configuration CONFIG;
    private static final Property PROP_FRAME;
    private static final Property PROP_USE_CUSTOM;
    private static final Property PROP_CONFIG;
    private static final Property PROP_CONFIG_RANDOMS;
    private static final Property PROP_WAIT;
    private static final Property PROP_FPS_LIMIT;
    private static final Property PROP_DEBUG_RESOURCE_LOADING;
    public static final boolean shouldWait;
    public static final boolean useFrame;
    public static final boolean useCustom;
    public static final boolean darkMode;
    public static final boolean debugResourceLoading;
    public static final String customConfigPath;
    public static final int fpsLimit;
    private static FrameDisplayer displayer;
    
    public static void finish() {
        if (CustomLoadingScreen.displayer != null) {
            CustomLoadingScreen.displayer.finish();
        }
    }
    
    @Mod.EventHandler
    public static void construct(final FMLConstructionEvent event) {
        ModLoadingListener.setup();
        MainSplashRenderer.onReachConstruct();
    }
    
    @Mod.EventHandler
    public static void preInit(final FMLPreInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register((Object)CustomLoadingScreen.class);
    }
    
    @SubscribeEvent
    public static void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (CustomLoadingScreen.CONFIG.hasChanged()) {
            CustomLoadingScreen.CONFIG.save();
        }
    }
    
    private static void ln(final BufferedWriter bw, final String str) throws IOException {
        bw.write(str.replace('#', '\"'));
        bw.newLine();
    }
    
    private static void writeExampleCfg(final BufferedWriter bw) throws IOException {
        ln(bw, "{");
        ln(bw, "    #renders#: [");
        ln(bw, "        {");
        ln(bw, "            #image#: {");
        ln(bw, "                #parent#: #builtin/panorama#,");
        ln(bw, "                #image#: #textures/gui/title/background/panorama_x.png#");
        ln(bw, "            }");
        ln(bw, "        },");
        ln(bw, "        {");
        ln(bw, "            #image#: {");
        ln(bw, "                #parent#: #builtin/image#,");
        ln(bw, "                #image#: #customloadingscreen:textures/generic/darkened_blur_horizontal_strip.png#,");
        ln(bw, "                #position_type#: #CENTER#,");
        ln(bw, "                #offset_pos#: #CENTER#,");
        ln(bw, "                #position#: {");
        ln(bw, "                    #x#: #0#,");
        ln(bw, "                    #y#: #0#,");
        ln(bw, "                    #width#: #screen_width#,");
        ln(bw, "                    #height#: #100#");
        ln(bw, "                },");
        ln(bw, "                #texture#: {");
        ln(bw, "                    #x#: #0#,");
        ln(bw, "                    #y#: #0#,");
        ln(bw, "                    #width#: #1#,");
        ln(bw, "                    #height#: #1#");
        ln(bw, "                }");
        ln(bw, "            }");
        ln(bw, "        },");
        ln(bw, "        {");
        ln(bw, "            #image#: {");
        ln(bw, "                #parent#:#builtin/image#,");
        ln(bw, "                #image#: #customloadingscreen:textures/progress_bars.png#,");
        ln(bw, "                #position_type#: #CENTER#,");
        ln(bw, "                #offset_pos#: #CENTER#,");
        ln(bw, "                #position#:{");
        ln(bw, "                    #x#: #0#,");
        ln(bw, "                    #y#:#20#,");
        ln(bw, "                    #width#:#182 * 2#,");
        ln(bw, "                    #height#:#20#");
        ln(bw, "                },");
        ln(bw, "                #texture#:{");
        ln(bw, "                    #x#: #0#,");
        ln(bw, "                    #y#: #70 / 256.0#,");
        ln(bw, "                    #width#: #182 / 256.0#,");
        ln(bw, "                    #height#: #10 / 256.0#");
        ln(bw, "                }");
        ln(bw, "            }");
        ln(bw, "        },");
        ln(bw, "        {");
        ln(bw, "            #image#: {");
        ln(bw, "                #parent#: #builtin/image#,");
        ln(bw, "                #image#: #customloadingscreen:textures/progress_bars.png#,");
        ln(bw, "                #position_type#: #CENTER#,");
        ln(bw, "                #offset_pos#: #CENTER#,");
        ln(bw, "                #position#:{");
        ln(bw, "                    #x#:#percentage * 182 - 182#,");
        ln(bw, "                    #y#:#20#,");
        ln(bw, "                    #width#:#percentage * 182 * 2#,");
        ln(bw, "                    #height#:#20#");
        ln(bw, "                },");
        ln(bw, "                #texture#:{");
        ln(bw, "                    #x#:#0#,");
        ln(bw, "                    #y#:#80 / 256.0#,");
        ln(bw, "                    #width#: #percentage * 182 / 256.0#,");
        ln(bw, "                    #height#:#10 / 256.0#");
        ln(bw, "                }");
        ln(bw, "            }");
        ln(bw, "        },");
        ln(bw, "        {");
        ln(bw, "            #image#: {");
        ln(bw, "                #parent#: #builtin/text#,");
        ln(bw, "                #image#: #textures/font/ascii.png#,");
        ln(bw, "                #position_type#: #CENTER#,");
        ln(bw, "                #offset_pos#: #CENTER#,");
        ln(bw, "                #text#: #is_reloading ? status : (status  + ': ' + sub_status)#,");
        ln(bw, "                #position#: {");
        ln(bw, "                    #x#: #0#,");
        ln(bw, "                    #y#: #-20#,");
        ln(bw, "                    #width#: #0#,");
        ln(bw, "                    #height#: #0#");
        ln(bw, "                },");
        ln(bw, "                #colour#:#0xFF_FF_FF_FF#");
        ln(bw, "            }");
        ln(bw, "        },");
        ln(bw, "        {");
        ln(bw, "            #image#: {");
        ln(bw, "                #parent#: #builtin/text#,");
        ln(bw, "                #image#: #textures/font/ascii.png#,");
        ln(bw, "                #position_type#: #CENTER#,");
        ln(bw, "                #offset_pos#: #CENTER#,");
        ln(bw, "                #text#: #is_reloading ? sub_status : ''#,");
        ln(bw, "                #position#: {");
        ln(bw, "                    #x#: #0#,");
        ln(bw, "                    #y#: #0#,");
        ln(bw, "                    #width#: #0#,");
        ln(bw, "                    #height#: #0#");
        ln(bw, "                },");
        ln(bw, "                #colour#:#0xFF_FF_FF_FF#");
        ln(bw, "            }");
        ln(bw, "        },");
        ln(bw, "        {");
        ln(bw, "            #image#: {");
        ln(bw, "                #parent#: #builtin/text#,");
        ln(bw, "                #image#: #textures/font/ascii.png#,");
        ln(bw, "                #position_type#: #CENTER#,");
        ln(bw, "                #offset_pos#: #CENTER#,");
        ln(bw, "                #text#: #(floor(percentage * 100)) + '%'#,");
        ln(bw, "                #position#: {");
        ln(bw, "                    #x#: #0#,");
        ln(bw, "                    #y#: #-10#,");
        ln(bw, "                    #width#: #0#,");
        ln(bw, "                    #height#: #0#");
        ln(bw, "                },");
        ln(bw, "                #colour#:#0xFF_FF_FF_FF#");
        ln(bw, "            }");
        ln(bw, "        }");
        ln(bw, "    ],");
        ln(bw, "    #functions#:[");
        ln(bw, "    ],");
        ln(bw, "    #factories#:[");
        ln(bw, "    ],");
        ln(bw, "    #actions#:[");
        ln(bw, "    ],");
        ln(bw, "    #variables#:{");
        ln(bw, "    }");
        ln(bw, "}");
    }
    
    static {
        CONFIG = new Configuration(new File("./config/customloadingscreen.cfg"));
        PROP_FRAME = CustomLoadingScreen.CONFIG.get("general", "use_frame", false);
        PROP_USE_CUSTOM = CustomLoadingScreen.CONFIG.get("general", "use_custom", true);
        (PROP_CONFIG = CustomLoadingScreen.CONFIG.get("general", "screen_config", "builtin/random")).setComment("Sets the config to use for the custom loading screen. Use 'builtin/random' for a random loading screen on each load.\nAlternatively you can prefix this with 'config/' to load from the 'config/customloadingscreen/' directory.\nOr you can use 'sample/slideshow' to display images from config/customloadingscreen/slideshow_#.png.\nOr you can set this to 'config/example' to use the default example config.");
        final String[] defaultRandoms = { "sample/default", "sample/white", "sample/scrolling", "sample_panorama_lower" };
        PROP_CONFIG_RANDOMS = CustomLoadingScreen.CONFIG.get("general", "random_configs", defaultRandoms);
        (PROP_WAIT = CustomLoadingScreen.CONFIG.get("general", "smooth_init", true)).setComment("Sleep for a tiny amount of time each mod progress stage to make configs that rely on receiving all mod load stages work a bit better.");
        darkMode = false;
        PROP_DEBUG_RESOURCE_LOADING = CustomLoadingScreen.CONFIG.get("debug", "resource_loading", false);
        debugResourceLoading = CustomLoadingScreen.PROP_DEBUG_RESOURCE_LOADING.getBoolean();
        (PROP_FPS_LIMIT = CustomLoadingScreen.CONFIG.get("general", "fps_limit", 75)).setComment("The maximum fps to target for the loading screen. The default is 75. Values between 2 and 300 are allowed.");
        CustomLoadingScreen.PROP_FPS_LIMIT.setMinValue(2);
        CustomLoadingScreen.PROP_FPS_LIMIT.setMaxValue(300);
        fpsLimit = Math.max(2, Math.min(300, CustomLoadingScreen.PROP_FPS_LIMIT.getInt()));
        useCustom = CustomLoadingScreen.PROP_USE_CUSTOM.getBoolean();
        final String customName = CustomLoadingScreen.PROP_CONFIG.getString();
        if ("builtin/random".equals(customName)) {
            final String[] possible = CustomLoadingScreen.PROP_CONFIG_RANDOMS.getStringList();
            if (possible.length == 0) {
                CLSLog.info("No randoms! Defaulting to sample/generic_error...");
                customConfigPath = "sample/generic_error";
            }
            else {
                customConfigPath = possible[new Random().nextInt(possible.length)];
            }
        }
        else {
            customConfigPath = ((customName == null) ? "" : customName);
        }
        useFrame = CustomLoadingScreen.PROP_FRAME.getBoolean();
        if (CustomLoadingScreen.useFrame) {
            (CustomLoadingScreen.displayer = new FrameDisplayer()).start();
        }
        shouldWait = CustomLoadingScreen.PROP_WAIT.getBoolean();
        if (CustomLoadingScreen.CONFIG.hasChanged()) {
            CustomLoadingScreen.CONFIG.save();
        }
        final File clsRoot = new File("./config/customloadingscreen/");
        if (!clsRoot.exists()) {
            clsRoot.mkdir();
        }
        final File clsExample = new File(clsRoot, "example.json");
        if (!clsExample.exists()) {
            try (final OutputStream out = new FileOutputStream(clsExample)) {
                final BufferedOutputStream bos = new BufferedOutputStream(out);
                final BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(bos));
                writeExampleCfg(bw);
                bw.flush();
            }
            catch (final IOException e) {
                CLSLog.warn("Failed to write the example config file!", e);
            }
        }
    }
}
