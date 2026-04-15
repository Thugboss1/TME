// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.json;

import java.util.HashMap;
import net.minecraft.world.World;
import java.util.Iterator;
import java.io.IOException;
import net.minecraftforge.common.DimensionManager;
import java.util.Set;
import com.google.common.collect.Sets;
import java.io.Writer;
import com.google.gson.stream.JsonWriter;
import java.io.FileWriter;
import jeresources.util.LogHelper;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import jeresources.config.ConfigHandler;
import java.util.Map;

public class ProfilingAdapter
{
    public static void write(final Map<Integer, DimensionData> allDimensionData) {
        final File oldWorldGenFile = ConfigHandler.getWorldGenFile();
        if (oldWorldGenFile.exists()) {
            final Date date = new Date();
            final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss");
            final boolean renamed = oldWorldGenFile.renameTo(new File(ConfigHandler.getConfigDir(), "world-gen-old-" + dateFormat.format(date) + ".json"));
            if (!renamed) {
                LogHelper.warn("Could not rename old world-gen file. Aborting.", new Object[0]);
                return;
            }
        }
        try {
            final JsonWriter writer = new JsonWriter((Writer)new FileWriter(ConfigHandler.getWorldGenFile()));
            writer.setIndent("\t");
            writer.beginArray();
            for (final int dim : allDimensionData.keySet()) {
                final DimensionData dimensionData = allDimensionData.get(dim);
                final Set<String> blockKeys = (Set<String>)Sets.union((Set)dimensionData.distribution.keySet(), (Set)dimensionData.dropsMap.keySet());
                for (final String blockKey : blockKeys) {
                    writer.beginObject();
                    writer.name("block").value(blockKey);
                    final Float[] distribution = dimensionData.distribution.get(blockKey);
                    if (distribution != null && distribution.length > 0) {
                        final StringBuilder sb = new StringBuilder();
                        int lastPrint = 0;
                        sb.append(0).append(",").append(distribution[0]).append(";");
                        for (int i = 1; i < distribution.length; ++i) {
                            if (distribution[i - 1].compareTo(distribution[i]) != 0) {
                                if (lastPrint != i - 1) {
                                    sb.append(i - 1).append(",").append(distribution[i - 1]).append(";");
                                }
                                sb.append(i).append(",").append(distribution[i]).append(";");
                                lastPrint = i;
                            }
                        }
                        writer.name("distrib").value(sb.toString());
                    }
                    final Map<String, Map<Integer, Float>> drops = dimensionData.dropsMap.get(blockKey);
                    Boolean canSilkTouch = dimensionData.silkTouchMap.get(blockKey);
                    if (canSilkTouch != null) {
                        if (drops != null && !drops.isEmpty() && canSilkTouch && drops.containsKey(blockKey)) {
                            drops.remove(blockKey);
                            canSilkTouch = false;
                        }
                        writer.name("silktouch").value(canSilkTouch);
                    }
                    if (drops != null && !drops.isEmpty()) {
                        writer.name("dropsList");
                        writer.beginArray();
                        for (final Map.Entry<String, Map<Integer, Float>> dropEntry : drops.entrySet()) {
                            writer.beginObject();
                            writer.name("itemStack").value((String)dropEntry.getKey());
                            writer.name("fortunes");
                            writer.beginObject();
                            for (final Map.Entry<Integer, Float> fortuneEntry : dropEntry.getValue().entrySet()) {
                                writer.name(String.valueOf(fortuneEntry.getKey())).value((Number)fortuneEntry.getValue());
                            }
                            writer.endObject();
                            writer.endObject();
                        }
                        writer.endArray();
                    }
                    final World world = (World)DimensionManager.getWorld(dim);
                    if (world == null || world.field_73011_w == null) {
                        writer.name("dim").value("Dim " + dim + ": " + dim);
                    }
                    else {
                        writer.name("dim").value("Dim " + dim + ": " + DimensionManager.getProvider(dim).func_186058_p().func_186065_b());
                    }
                    writer.endObject();
                }
            }
            writer.endArray();
            writer.flush();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public static class DimensionData
    {
        public Map<String, Float[]> distribution;
        public Map<String, Boolean> silkTouchMap;
        public Map<String, Map<String, Map<Integer, Float>>> dropsMap;
        
        public DimensionData() {
            this.distribution = new HashMap<String, Float[]>();
            this.silkTouchMap = new HashMap<String, Boolean>();
            this.dropsMap = new HashMap<String, Map<String, Map<Integer, Float>>>();
        }
    }
}
