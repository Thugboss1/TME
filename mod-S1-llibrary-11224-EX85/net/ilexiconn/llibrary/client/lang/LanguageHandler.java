// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.lang;

import java.util.Iterator;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import com.google.common.base.Charsets;
import java.io.FileOutputStream;
import java.net.URL;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import net.ilexiconn.llibrary.server.core.plugin.LLibraryPlugin;
import net.minecraft.util.text.translation.LanguageMap;
import java.io.FileInputStream;
import java.io.File;
import java.io.InputStream;
import java.io.Reader;
import java.io.InputStreamReader;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public enum LanguageHandler
{
    INSTANCE;
    
    private Map<String, Map<String, String>> localizations;
    
    private LanguageHandler() {
        this.localizations = new HashMap<String, Map<String, String>>();
    }
    
    public RemoteLanguageContainer loadRemoteLocalization(final String modId) throws Exception {
        try (final InputStream in = LanguageHandler.class.getResourceAsStream("/assets/" + modId.toLowerCase() + "/lang.json")) {
            if (in != null) {
                return (RemoteLanguageContainer)new Gson().fromJson((Reader)new InputStreamReader(in), (Class)RemoteLanguageContainer.class);
            }
        }
        return null;
    }
    
    public void load() {
        final File cacheDir = new File("llibrary/lang");
        if (!cacheDir.exists()) {
            cacheDir.mkdirs();
        }
        for (final File child : cacheDir.listFiles()) {
            if (child.isFile()) {
                try (final FileInputStream cachedStream = new FileInputStream(child)) {
                    final Map<String, String> lang = LanguageMap.parseLangFile((InputStream)cachedStream);
                    this.localizations.put(child.getName().substring(0, child.getName().length() - ".lang".length()), lang);
                }
                catch (final Exception e) {
                    LLibraryPlugin.LOGGER.error("An exception occurred while loading {} from cache.", (Object)child.getName(), (Object)e);
                }
            }
        }
        for (final ModContainer mod : Loader.instance().getModList()) {
            final String modId = mod.getModId();
            try {
                final RemoteLanguageContainer container = this.loadRemoteLocalization(modId);
                if (container == null) {
                    continue;
                }
                for (final RemoteLanguageContainer.LangContainer language : container.languages) {
                    final Map<String, String> lang2 = LanguageMap.parseLangFile(new URL(language.downloadURL).openStream());
                    final String locale = language.locale;
                    if (this.localizations.containsKey(locale)) {
                        lang2.putAll(this.localizations.get(locale));
                    }
                    this.localizations.put(locale, lang2);
                }
            }
            catch (final Exception e2) {
                LLibraryPlugin.LOGGER.error("An exception occurred while loading remote lang container for {}", (Object)modId, (Object)e2);
            }
        }
        for (final Map.Entry<String, Map<String, String>> entry : this.localizations.entrySet()) {
            final String language2 = entry.getKey();
            final File cache = new File(cacheDir, language2 + ".lang");
            try (final BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(cache), Charsets.UTF_8))) {
                for (final Map.Entry<String, String> langEntry : entry.getValue().entrySet()) {
                    writer.append((CharSequence)langEntry.getKey()).append((CharSequence)"=").append((CharSequence)langEntry.getValue()).append((CharSequence)"\n");
                }
            }
            catch (final Exception e) {
                LLibraryPlugin.LOGGER.error("An exception occurred while saving cache for {}", (Object)language2);
            }
        }
    }
    
    public void addRemoteLocalizations(final String language, final Map<String, String> properties) {
        final Map<String, String> localizationsForLang = this.localizations.get(language);
        if (localizationsForLang != null) {
            properties.putAll(localizationsForLang);
        }
    }
}
