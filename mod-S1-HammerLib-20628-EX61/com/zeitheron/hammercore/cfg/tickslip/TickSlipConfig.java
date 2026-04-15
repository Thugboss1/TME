// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg.tickslip;

import net.minecraft.block.Block;
import java.io.InputStream;
import com.zeitheron.hammercore.lib.zlib.json.JSONTokener;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import com.zeitheron.hammercore.lib.zlib.json.JSONObject;
import java.io.FileOutputStream;
import java.io.File;
import net.minecraft.util.ResourceLocation;
import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;

public class TickSlipConfig
{
    public static Object2IntArrayMap<ResourceLocation> tileTicks;
    public static File ioFile;
    
    public static void reload(File file) {
        if (TickSlipConfig.ioFile != null) {
            file = TickSlipConfig.ioFile;
        }
        else {
            TickSlipConfig.ioFile = file;
        }
        TickSlipConfig.tileTicks.clear();
        JSONObject body = null;
        if (!file.isFile()) {
            file.mkdirs();
            file.delete();
            try (final FileOutputStream fos = new FileOutputStream(file)) {
                body = new JSONObject();
                body.put("modid:block_id", 5);
                fos.write(body.toString(2).getBytes(StandardCharsets.UTF_8));
            }
            catch (final IOException ioe) {
                ioe.printStackTrace();
            }
        }
        if (file.isFile()) {
            try (final FileInputStream fis = new FileInputStream(file)) {
                new JSONTokener(fis).nextValueOBJ().ifPresent(body -> body.keyStream().forEach(key -> {
                    final int val = body.getInt(key);
                    TickSlipConfig.tileTicks.put((Object)new ResourceLocation(key), val);
                }));
            }
            catch (final IOException ioe) {
                ioe.printStackTrace();
            }
        }
    }
    
    public static int getTickRate(final Block block) {
        return Math.max(1, TickSlipConfig.tileTicks.getInt((Object)block.getRegistryName()));
    }
    
    static {
        TickSlipConfig.tileTicks = (Object2IntArrayMap<ResourceLocation>)new Object2IntArrayMap();
    }
}
