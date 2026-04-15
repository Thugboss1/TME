// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.config;

import com.google.common.collect.ImmutableMap;
import net.minecraftforge.fml.common.Loader;
import org.apache.commons.lang3.StringUtils;
import java.io.BufferedReader;
import java.util.HashMap;
import java.io.FileReader;
import java.io.IOException;
import de.teamlapen.vampirism.VampirismMod;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.File;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class BloodGrinderValueLoader
{
    private static final String TAG = "BloodValueGrinderLoader";
    private static final Map<ResourceLocation, Integer> bloodValues;
    
    public static void init(final File configDir) {
        final File bloodConfigFile = new File(configDir, "vampirism_blood_values_grinder.txt");
        try {
            BloodGrinderValueLoader.bloodValues.putAll(loadBloodValuesFromReader(new InputStreamReader(BloodGrinderValueLoader.class.getResourceAsStream("/blood_values_grinder/default_blood_values.txt")), "default_blood_values.txt"));
        }
        catch (final IOException e) {
            VampirismMod.log.bigWarning("BloodValueGrinderLoader", "Could not read default blood grinder values, this should not happen and destroys the mod experience", new Object[0]);
            VampirismMod.log.e("BloodValueGrinderLoader", e, "Exception", new Object[0]);
        }
        if (bloodConfigFile.exists()) {
            try {
                BloodGrinderValueLoader.bloodValues.putAll(loadBloodValuesFromReader(new FileReader(bloodConfigFile), bloodConfigFile.getName()));
                VampirismMod.log.i("BloodValueGrinderLoader", "Successfully loaded additional blood grinder value file", new Object[0]);
            }
            catch (final IOException e) {
                VampirismMod.log.e("BloodValueGrinderLoader", "Could not read blood grinder values from config file %s", bloodConfigFile.getName());
            }
        }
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
    
    public static void loadBloodValuesModCompat(final String modid) {
        if (!Loader.isModLoaded(modid)) {
            return;
        }
        try {
            BloodGrinderValueLoader.bloodValues.putAll(loadBloodValuesFromReader(new InputStreamReader(BloodGrinderValueLoader.class.getResourceAsStream("/blood_values_grinder/" + modid + ".txt")), modid + ".txt"));
        }
        catch (final IOException e) {
            VampirismMod.log.e("BloodValueGrinderLoader", e, "[ModCompat]Could not read default blood values for mod %s, this should not happen", modid);
        }
        catch (final NullPointerException e2) {
            VampirismMod.log.e("BloodValueGrinderLoader", e2, "[ModCompat]Could not find packed (in JAR) blood value file for mod %s", modid);
        }
    }
    
    public static Map<ResourceLocation, Integer> getBloodGrinderValues() {
        return (Map<ResourceLocation, Integer>)ImmutableMap.copyOf((Map)BloodGrinderValueLoader.bloodValues);
    }
    
    static {
        bloodValues = new HashMap<ResourceLocation, Integer>();
    }
}
