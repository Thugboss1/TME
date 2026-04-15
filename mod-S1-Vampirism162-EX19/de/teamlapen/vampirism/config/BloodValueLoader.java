// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.config;

import net.minecraft.server.MinecraftServer;
import java.io.FileWriter;
import de.teamlapen.vampirism.entity.converted.VampirismEntityRegistry;
import java.io.InputStream;
import java.io.FileInputStream;
import net.minecraftforge.fml.common.Loader;
import java.util.Iterator;
import java.io.BufferedWriter;
import java.io.Writer;
import org.apache.commons.lang3.StringUtils;
import java.io.BufferedReader;
import java.util.HashMap;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import java.io.FileReader;
import java.io.IOException;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.api.VampirismAPI;
import java.io.Reader;
import java.io.InputStreamReader;
import javax.annotation.Nullable;
import java.io.File;

public class BloodValueLoader
{
    private static final String TAG = "BloodValueLoader";
    @Nullable
    private static File bloodValueWorldFile;
    
    public static void init(final File configDir) {
        final File bloodConfigFile = new File(configDir, "vampirism_blood_values.txt");
        try {
            final Map<ResourceLocation, Integer> defaultValues = loadBloodValuesFromReader(new InputStreamReader(BloodValueLoader.class.getResourceAsStream("/blood_values/default_blood_values.txt")), "default_blood_values.txt");
            VampirismAPI.entityRegistry().addBloodValues(defaultValues);
        }
        catch (final IOException e) {
            VampirismMod.log.bigWarning("BloodValueLoader", "Could not read default blood values, this should not happen and destroys the mod experience", new Object[0]);
            VampirismMod.log.e("BloodValueLoader", e, "Exception", new Object[0]);
        }
        if (bloodConfigFile.exists()) {
            try {
                final Map<ResourceLocation, Integer> override = loadBloodValuesFromReader(new FileReader(bloodConfigFile), bloodConfigFile.getName());
                VampirismAPI.entityRegistry().overrideBloodValues(override);
                VampirismMod.log.i("BloodValueLoader", "Successfully loaded additional blood value file", new Object[0]);
            }
            catch (final IOException e) {
                VampirismMod.log.e("BloodValueLoader", "Could not read blood values from config file %s", bloodConfigFile.getName());
            }
        }
        loadBloodValuesModCompat("animania");
        loadBloodValuesModCompat("ancientwarfarenpc");
        loadBloodValuesModCompat("twilightforest");
        loadBloodValuesModCompat("sophisticatedwolves");
        loadBloodValuesModCompat("erebus");
        loadBloodValuesModCompat("grimoireofgaia");
        loadBloodValuesModCompat("tektopia");
    }
    
    private static Map<ResourceLocation, Integer> loadBloodValuesFromReader(final Reader r, final String file) throws IOException {
        final Map<ResourceLocation, Integer> bloodValues = new HashMap<ResourceLocation, Integer>();
        BufferedReader br = null;
        try {
            br = new BufferedReader(r);
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("#")) {
                    continue;
                }
                if (StringUtils.isBlank((CharSequence)line)) {
                    continue;
                }
                final String[] p = line.split("=");
                if (p.length != 2) {
                    VampirismMod.log.w("ReadBlood", "Line %s  in %s is not formatted properly", line, file);
                }
                else {
                    int val;
                    try {
                        val = Integer.parseInt(p[1]);
                    }
                    catch (final NumberFormatException e) {
                        VampirismMod.log.w("ReadBlood", "Line %s  in %s is not formatted properly", line, file);
                        continue;
                    }
                    bloodValues.put(new ResourceLocation(p[0]), val);
                }
            }
        }
        finally {
            if (br != null) {
                br.close();
            }
            r.close();
        }
        return bloodValues;
    }
    
    private static boolean writeBloodValues(final Writer w, final Map<ResourceLocation, Integer> values, final String comment) throws IOException {
        BufferedWriter bw = null;
        try {
            bw = new BufferedWriter(w);
            bw.write(35);
            bw.write(comment);
            bw.newLine();
            for (final Map.Entry<ResourceLocation, Integer> entry : values.entrySet()) {
                bw.write(entry.getKey().toString());
                bw.write(61);
                bw.write(String.valueOf(entry.getValue()));
                bw.newLine();
            }
            bw.flush();
            return true;
        }
        catch (final IOException e) {
            VampirismMod.log.e("BloodValueLoader", e, "Failed to write blood values (%s)", comment);
        }
        finally {
            if (bw != null) {
                bw.close();
            }
            w.close();
        }
        return false;
    }
    
    public static void loadBloodValuesModCompat(final String modid) {
        if (!Loader.isModLoaded(modid)) {
            return;
        }
        try {
            final Map<ResourceLocation, Integer> defaultValues = loadBloodValuesFromReader(new InputStreamReader(BloodValueLoader.class.getResourceAsStream("/blood_values/" + modid + ".txt")), modid + ".txt");
            VampirismAPI.entityRegistry().addBloodValues(defaultValues);
        }
        catch (final IOException e) {
            VampirismMod.log.e("BloodValueLoader", e, "[ModCompat]Could not read default blood values for mod %s, this should not happen", modid);
        }
        catch (final NullPointerException e2) {
            VampirismMod.log.e("BloodValueLoader", e2, "[ModCompat]Could not find packed (in JAR) blood value file for mod %s", modid);
        }
    }
    
    public static void loadDynamicBloodValues(final File f) {
        try {
            final Map<ResourceLocation, Integer> saved = loadBloodValuesFromReader(new InputStreamReader(new FileInputStream(f)), f.getName());
            VampirismEntityRegistry.getBiteableEntryManager().addDynamic(saved);
        }
        catch (final IOException e) {
            VampirismMod.log.e("BloodValueLoader", e, "[ModCompat]Could not read saved blood values from world from file  %s", f);
        }
    }
    
    public static void saveDynamicBloodValues(final File f) {
        final Map<ResourceLocation, Integer> values = VampirismEntityRegistry.getBiteableEntryManager().getValuesToSave();
        if (!f.exists() && values.isEmpty()) {
            return;
        }
        if (!f.exists() && f.getParentFile() != null) {
            f.getParentFile().mkdirs();
        }
        try {
            if (!writeBloodValues(new FileWriter(f), values, "Dynamically calculated blood values - DON'T EDIT")) {
                VampirismMod.log.w("BloodValueLoader", "Could not write dynamic values to file", new Object[0]);
            }
        }
        catch (final IOException e) {
            VampirismMod.log.e("BloodValueLoader", e, "Failed to write dynamic values to file", new Object[0]);
        }
    }
    
    public static void onServerStarting(final MinecraftServer server) {
        BloodValueLoader.bloodValueWorldFile = new File(new File(server.func_71218_a(0).func_72860_G().func_75765_b(), "vampirism"), "dynamic-blood-values.txt");
        if (BloodValueLoader.bloodValueWorldFile.exists()) {
            loadDynamicBloodValues(BloodValueLoader.bloodValueWorldFile);
        }
    }
    
    public static void onServerStopping() {
        if (BloodValueLoader.bloodValueWorldFile != null) {
            saveDynamicBloodValues(BloodValueLoader.bloodValueWorldFile);
            VampirismEntityRegistry.getBiteableEntryManager().resetDynamic();
        }
        else {
            VampirismMod.log.w("BloodValueLoader", "Can't save blood values. File does not exist", new Object[0]);
        }
    }
}
