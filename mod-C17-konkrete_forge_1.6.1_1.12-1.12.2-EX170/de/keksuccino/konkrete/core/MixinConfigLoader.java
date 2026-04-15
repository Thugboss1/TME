// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.core;

import java.io.InputStream;
import java.util.Iterator;
import java.util.Enumeration;
import org.spongepowered.asm.mixin.Mixins;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.net.URL;
import java.util.Collections;

public class MixinConfigLoader
{
    public static void loadConfigs() {
        try {
            final Enumeration<URL> resources = MixinConfigLoader.class.getClassLoader().getResources("META-INF/MANIFEST.MF");
            for (final URL url : Collections.list(resources)) {
                try {
                    final InputStream in = url.openStream();
                    final BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
                    for (String line = reader.readLine(); line != null; line = reader.readLine()) {
                        if (line.startsWith("loadMixinConfigInKonkrete:")) {
                            String mixinConfig = line.split("[:]", 2)[1];
                            if (mixinConfig.startsWith(" ")) {
                                mixinConfig = mixinConfig.substring(1);
                                System.out.println("[KONKRETE] Loading Mixin Config: " + mixinConfig);
                                Mixins.addConfiguration(mixinConfig);
                            }
                        }
                    }
                    reader.close();
                }
                catch (final Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        catch (final Exception e3) {
            e3.printStackTrace();
        }
    }
}
