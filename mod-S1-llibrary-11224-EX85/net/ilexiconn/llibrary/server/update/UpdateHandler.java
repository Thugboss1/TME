// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.update;

import net.minecraftforge.fml.common.versioning.ArtifactVersion;
import com.google.gson.JsonSyntaxException;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import net.ilexiconn.llibrary.server.util.WebUtils;
import com.google.gson.Gson;
import net.ilexiconn.llibrary.LLibrary;
import java.lang.annotation.Annotation;
import net.minecraftforge.fml.common.Mod;
import java.util.ArrayList;
import java.util.List;

@Deprecated
public enum UpdateHandler
{
    INSTANCE;
    
    private List<UpdateContainer> updateContainerList;
    private List<UpdateContainer> outdatedModList;
    
    private UpdateHandler() {
        this.updateContainerList = new ArrayList<UpdateContainer>();
        this.outdatedModList = new ArrayList<UpdateContainer>();
    }
    
    @Deprecated
    public void registerUpdateChecker(final Object mod, final String url) {
        final Thread thread = new Thread(() -> {
            if (!mod.getClass().isAnnotationPresent((Class<? extends Annotation>)Mod.class)) {
                LLibrary.LOGGER.warn("Please register the update checker using the main mod class. Skipping registration of object {}.", mod);
                return;
            }
            else {
                final Mod annotation = mod.getClass().getAnnotation(Mod.class);
                try {
                    final UpdateContainer updateContainer = (UpdateContainer)new Gson().fromJson(WebUtils.readURL(url), (Class)UpdateContainer.class);
                    if (updateContainer != null) {
                        final ModContainer[] modContainer = { null };
                        Loader.instance().getModList().stream().filter(container -> container.getModId().equals(annotation.modid())).forEach(container -> modContainer[0] = container);
                        if (modContainer[0] == null) {
                            LLibrary.LOGGER.warn("Couldn't find mod container with id {}. Skipping registration of object {}.", (Object)annotation.modid(), mod);
                        }
                        else {
                            updateContainer.setModContainer(modContainer[0]);
                            if (!updateContainer.getIconURL().isEmpty()) {
                                updateContainer.setIcon(WebUtils.downloadImage(updateContainer.getIconURL()));
                            }
                            this.updateContainerList.add(updateContainer);
                        }
                    }
                    else {
                        LLibrary.LOGGER.warn("Failed to load update container for mod {} ({})!", (Object)annotation.name(), (Object)annotation.modid());
                    }
                }
                catch (final JsonSyntaxException e) {
                    LLibrary.LOGGER.warn("Failed to load update container for mod {} ({})!", (Object)annotation.name(), (Object)annotation.modid());
                }
                return;
            }
        });
        thread.setName("Update Checker: " + mod);
        thread.start();
    }
    
    @Deprecated
    public void searchForUpdates() {
        this.updateContainerList.stream().filter(updateContainer -> updateContainer.getLatestVersion().compareTo((Object)updateContainer.getModContainer().getProcessedVersion()) > 0).forEach(updateContainer -> this.outdatedModList.add(updateContainer));
    }
    
    @Deprecated
    public List<UpdateContainer> getOutdatedModList() {
        return this.outdatedModList;
    }
    
    @Deprecated
    public String[] getChangelog(final UpdateContainer updateContainer, final ArtifactVersion version) {
        if (this.hasChangelog(updateContainer, version)) {
            return updateContainer.getVersions().get(version.getVersionString());
        }
        return new String[0];
    }
    
    @Deprecated
    public boolean hasChangelog(final UpdateContainer updateContainer, final ArtifactVersion version) {
        return updateContainer.getVersions().containsKey(version.getVersionString());
    }
}
