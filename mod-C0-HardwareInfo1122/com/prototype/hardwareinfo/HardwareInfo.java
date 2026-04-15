// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.hardwareinfo;

import java.util.Map;
import oshi.hardware.Processor;
import java.nio.file.StandardOpenOption;
import java.nio.file.OpenOption;
import java.io.DataOutputStream;
import java.net.HttpURLConnection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.lang.management.ManagementFactory;
import com.sun.management.OperatingSystemMXBean;
import java.util.HashMap;
import java.net.URL;
import oshi.SystemInfo;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import java.time.Instant;
import java.time.temporal.TemporalUnit;
import java.time.temporal.ChronoUnit;
import java.nio.file.attribute.FileTime;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.io.File;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.nio.file.Path;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "hardwareinfo", name = "HardwareInfo", version = "1.0", acceptedMinecraftVersions = "[1.12.2]")
public final class HardwareInfo
{
    public static final String MOD_ID = "hardwareinfo";
    public static final String MOD_NAME = "HardwareInfo";
    public static final String VERSION = "1.0";
    private boolean should;
    private Path path;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        try {
            final File file = new File(event.getModConfigurationDirectory(), "hardwareinfo.txt");
            this.path = file.toPath();
            Instant fileInstant = null;
            if (Files.exists(this.path, new LinkOption[0])) {
                final FileTime creationTime = (FileTime)Files.getAttribute(this.path, "creationTime", new LinkOption[0]);
                if (creationTime != null) {
                    fileInstant = creationTime.toInstant().plus(7L, (TemporalUnit)ChronoUnit.DAYS);
                }
            }
            if (fileInstant == null || Instant.now().isAfter(fileInstant)) {
                this.should = true;
            }
        }
        catch (final Exception ex) {}
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        if (this.should) {
            String renderer;
            String version;
            int glMaximumTextureSize;
            String cpuName;
            int cpuCores;
            try {
                renderer = GlStateManager.func_187416_u(7937);
                version = GlStateManager.func_187416_u(7938);
                glMaximumTextureSize = Minecraft.func_71369_N();
                final Processor[] processors = new SystemInfo().getHardware().getProcessors();
                cpuName = processors[0].getName().replaceAll("\\s+", " ");
                cpuCores = processors.length;
            }
            catch (final Exception ignore) {
                return;
            }
            final Thread thread = new Thread(() -> {
                try {
                    final URL api = new URL("http://ex-server.ru/hardwareinfo.php");
                    final HashMap<String, String> parameters = new HashMap<String, String>();
                    parameters.put("username", Minecraft.func_71410_x().func_110432_I().func_111285_a());
                    parameters.put("memory_pc", String.valueOf(Hardware.bytesToMb(((OperatingSystemMXBean)ManagementFactory.getOperatingSystemMXBean()).getTotalPhysicalMemorySize())));
                    parameters.put("memory_jvm", String.valueOf(Hardware.bytesToMb(Runtime.getRuntime().maxMemory())));
                    parameters.put("cpu", cpuName);
                    parameters.put("cpu_cores", String.valueOf(cpuCores));
                    parameters.put("gpu", renderer);
                    parameters.put("gpu_driver", version);
                    parameters.put("max_texture_size", String.valueOf(glMaximumTextureSize));
                    parameters.put("os_name", System.getProperty("os.name"));
                    parameters.put("os_architecture", System.getProperty("os.arch"));
                    parameters.put("version", "1.12.2");
                    final String query = parameters.keySet().stream().map(parameterName -> parameterName + '=' + parameters.get(parameterName)).collect((Collector<? super Object, ?, String>)Collectors.joining("&"));
                    final HttpURLConnection connection = (HttpURLConnection)api.openConnection();
                    connection.setRequestMethod("POST");
                    connection.setRequestProperty("Content-length", String.valueOf(query.length()));
                    connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                    connection.setRequestProperty("User-Agent", "Mozilla/5.0");
                    connection.setDoOutput(true);
                    connection.setDoInput(true);
                    final DataOutputStream output = new DataOutputStream(connection.getOutputStream());
                    output.writeBytes(query);
                    output.close();
                    connection.getInputStream();
                    if (Files.exists(this.path, new LinkOption[0])) {
                        Files.delete(this.path);
                    }
                    Files.write(this.path, new byte[0], StandardOpenOption.WRITE, StandardOpenOption.CREATE);
                }
                catch (final Exception ex) {}
                return;
            });
            thread.setName("HardwareInfo");
            thread.start();
        }
    }
}
