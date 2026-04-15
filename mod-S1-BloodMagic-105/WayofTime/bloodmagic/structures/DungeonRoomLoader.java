// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.structures;

import java.io.InputStream;
import org.apache.commons.io.IOUtils;
import java.net.URL;
import com.google.common.reflect.TypeToken;
import com.google.common.io.Resources;
import com.google.common.base.Charsets;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import java.io.Writer;
import java.io.IOException;
import java.io.FileWriter;
import java.util.Random;
import java.io.File;
import WayofTime.bloodmagic.gson.Serializers;
import java.util.Iterator;

public class DungeonRoomLoader
{
    public static void saveDungeons() {
        for (final DungeonRoom room : DungeonRoomRegistry.dungeonWeightMap.keySet()) {
            saveSingleDungeon(room);
        }
    }
    
    public static void saveSingleDungeon(final DungeonRoom room) {
        final String json = Serializers.GSON.toJson((Object)room);
        try {
            final File file = new File("config/BloodMagic/schematics");
            file.mkdirs();
            final Writer writer = new FileWriter("config/BloodMagic/schematics/" + new Random().nextInt() + ".json");
            writer.write(json);
            writer.close();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void loadDungeons() {
        try {
            final URL schematicURL = DungeonRoomLoader.class.getResource(resLocToResourcePath(new ResourceLocation("bloodmagic:schematics")));
            final List<String> schematics = (List<String>)Serializers.GSON.fromJson(Resources.toString(schematicURL, Charsets.UTF_8), new TypeToken<List<String>>() {}.getType());
            for (final String schematicKey : schematics) {
                final ResourceLocation schematic = new ResourceLocation(schematicKey);
                final URL dungeonURL = DungeonRoomLoader.class.getResource(resLocToResourcePath(schematic));
                final DungeonRoom dungeonRoom = (DungeonRoom)Serializers.GSON.fromJson(Resources.toString(dungeonURL, Charsets.UTF_8), (Class)DungeonRoom.class);
                DungeonRoomRegistry.registerDungeonRoom(dungeonRoom, Math.max(1, dungeonRoom.dungeonWeight));
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void test() {
        final ResourceLocation id = new ResourceLocation("bloodmagic", "testGson");
        final String s = id.func_110624_b();
        final String s2 = id.func_110623_a();
        InputStream inputstream = null;
        try {
            inputstream = DungeonRoomLoader.class.getResourceAsStream("/assets/" + s + "/schematics/" + s2 + ".nbt");
        }
        catch (final Throwable t) {}
        finally {
            IOUtils.closeQuietly(inputstream);
        }
    }
    
    public static String resLocToResourcePath(final ResourceLocation resourceLocation) {
        return "/assets/" + resourceLocation.func_110624_b() + "/schematics/" + resourceLocation.func_110623_a() + ".json";
    }
}
