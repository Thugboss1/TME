// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.meteor;

import com.google.common.collect.Maps;
import java.io.PrintWriter;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import java.util.Set;
import java.util.Iterator;
import java.util.List;
import com.google.common.collect.Sets;
import WayofTime.bloodmagic.ConfigHandler;
import org.apache.commons.io.FilenameUtils;
import java.io.Reader;
import java.io.FileReader;
import com.google.common.collect.Lists;
import java.io.FileFilter;
import org.apache.commons.io.filefilter.FileFilterUtils;
import java.io.FileWriter;
import WayofTime.bloodmagic.gson.Serializers;
import org.apache.commons.lang3.tuple.Pair;
import WayofTime.bloodmagic.util.BMLog;
import java.io.File;
import java.util.Map;

public class MeteorConfigHandler
{
    private static final Map<String, Meteor> DEFAULT_METEORS;
    private static File meteorDir;
    
    public static void init(final File meteorDirectory) {
        MeteorConfigHandler.meteorDir = meteorDirectory;
        handleMeteors(true);
    }
    
    public static void handleMeteors(final boolean checkNewVersion) {
        if (MeteorConfigHandler.meteorDir == null) {
            BMLog.DEFAULT.error("Attempted to handle meteor config but the folder has not been initialized. Was this run too early?", new Object[0]);
            return;
        }
        MeteorRegistry.meteorMap.clear();
        final List<Pair<String, Meteor>> defaultMeteors = getDefaultMeteors();
        try {
            if (!MeteorConfigHandler.meteorDir.exists() && MeteorConfigHandler.meteorDir.mkdir()) {
                for (final Pair<String, Meteor> meteor : defaultMeteors) {
                    final String json = Serializers.GSON.toJson(meteor.getRight());
                    final FileWriter writer = new FileWriter(new File(MeteorConfigHandler.meteorDir, (String)meteor.getLeft() + ".json"));
                    writer.write(json);
                    writer.close();
                }
            }
            final File[] meteorFiles = MeteorConfigHandler.meteorDir.listFiles((FileFilter)FileFilterUtils.suffixFileFilter(".json"));
            if (meteorFiles == null) {
                return;
            }
            final List<Pair<String, Meteor>> meteors = Lists.newArrayList();
            for (final File meteorFile : meteorFiles) {
                final FileReader reader = new FileReader(meteorFile);
                final Meteor meteor2 = (Meteor)Serializers.GSON.fromJson((Reader)reader, (Class)Meteor.class);
                meteors.add((Pair<String, Meteor>)Pair.of((Object)FilenameUtils.removeExtension(meteorFile.getName()), (Object)meteor2));
                reader.close();
            }
            if (checkNewVersion && ConfigHandler.values.shouldResyncMeteors) {
                final Set<String> discoveredDefaults = Sets.newHashSet();
                for (final Pair<String, Meteor> meteor3 : meteors) {
                    final Meteor defaultMeteor = MeteorConfigHandler.DEFAULT_METEORS.get(meteor3.getLeft());
                    if (defaultMeteor != null) {
                        discoveredDefaults.add((String)meteor3.getLeft());
                        if (defaultMeteor.version <= ((Meteor)meteor3.getRight()).version) {
                            continue;
                        }
                        writeMeteor((String)meteor3.getLeft(), defaultMeteor);
                        meteors.set(meteors.indexOf(meteor3), (Pair<String, Meteor>)Pair.of(meteor3.getLeft(), (Object)defaultMeteor));
                    }
                }
                for (final Map.Entry<String, Meteor> entry : MeteorConfigHandler.DEFAULT_METEORS.entrySet()) {
                    if (discoveredDefaults.contains(entry.getKey())) {
                        continue;
                    }
                    writeMeteor(entry.getKey(), entry.getValue());
                }
            }
            for (final Pair<String, Meteor> meteor4 : meteors) {
                MeteorRegistry.registerMeteor(((Meteor)meteor4.getRight()).getCatalystStack(), (Meteor)meteor4.getRight());
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    private static List<Pair<String, Meteor>> getDefaultMeteors() {
        final List<Pair<String, Meteor>> holders = Lists.newArrayList();
        final List<MeteorComponent> ironMeteorList = Lists.newArrayList();
        ironMeteorList.add(new MeteorComponent(400, "oreIron"));
        ironMeteorList.add(new MeteorComponent(200, "oreCopper"));
        ironMeteorList.add(new MeteorComponent(140, "oreTin"));
        ironMeteorList.add(new MeteorComponent(70, "oreSilver"));
        ironMeteorList.add(new MeteorComponent(80, "oreLead"));
        ironMeteorList.add(new MeteorComponent(30, "oreGold"));
        ironMeteorList.add(new MeteorComponent(60, "oreLapis"));
        ironMeteorList.add(new MeteorComponent(100, "oreRedstone"));
        final Meteor ironMeteor = new Meteor(new ItemStack(Blocks.field_150339_S), ironMeteorList, 15.0f, 5);
        ironMeteor.setVersion(3);
        ironMeteor.setCost(1000000);
        final List<MeteorComponent> goldMeteorList = Lists.newArrayList();
        goldMeteorList.add(new MeteorComponent(200, "oreIron"));
        goldMeteorList.add(new MeteorComponent(100, "oreCopper"));
        goldMeteorList.add(new MeteorComponent(60, "oreTin"));
        goldMeteorList.add(new MeteorComponent(100, "oreGold"));
        goldMeteorList.add(new MeteorComponent(120, "oreLapis"));
        goldMeteorList.add(new MeteorComponent(30, "oreDiamond"));
        goldMeteorList.add(new MeteorComponent(20, "oreEmerald"));
        goldMeteorList.add(new MeteorComponent(20, "oreCoal"));
        final Meteor goldMeteor = new Meteor(new ItemStack(Blocks.field_150340_R), goldMeteorList, 18.0f, 6);
        goldMeteor.setVersion(4);
        goldMeteor.setCost(2500000);
        final List<MeteorComponent> diamondMeteorList = Lists.newArrayList();
        diamondMeteorList.add(new MeteorComponent(50, "oreIron"));
        diamondMeteorList.add(new MeteorComponent(100, "oreGold"));
        diamondMeteorList.add(new MeteorComponent(10, "oreLapis"));
        diamondMeteorList.add(new MeteorComponent(250, "oreDiamond"));
        diamondMeteorList.add(new MeteorComponent(180, "oreEmerald"));
        diamondMeteorList.add(new MeteorComponent(50, "oreRedstone"));
        diamondMeteorList.add(new MeteorComponent(400, "oreDiamond"));
        final Meteor diamondMeteor = new Meteor(new ItemStack(Blocks.field_150484_ah), diamondMeteorList, 10.0f, 3);
        diamondMeteor.setVersion(4);
        diamondMeteor.setCost(5000000);
        holders.add((Pair<String, Meteor>)Pair.of((Object)"iron", (Object)ironMeteor));
        MeteorConfigHandler.DEFAULT_METEORS.put("iron", ironMeteor);
        holders.add((Pair<String, Meteor>)Pair.of((Object)"gold", (Object)goldMeteor));
        MeteorConfigHandler.DEFAULT_METEORS.put("gold", goldMeteor);
        holders.add((Pair<String, Meteor>)Pair.of((Object)"diamond", (Object)diamondMeteor));
        MeteorConfigHandler.DEFAULT_METEORS.put("diamond", diamondMeteor);
        return holders;
    }
    
    private static void writeMeteor(final String name, final Meteor meteor) {
        try {
            final String json = Serializers.GSON.toJson((Object)meteor);
            final File meteorFile = new File(MeteorConfigHandler.meteorDir, name + ".json");
            new PrintWriter(meteorFile).close();
            final FileWriter fileWriter = new FileWriter(meteorFile);
            fileWriter.write(json);
            fileWriter.close();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    static {
        DEFAULT_METEORS = Maps.newHashMap();
    }
}
