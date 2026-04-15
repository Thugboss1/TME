// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.mca;

import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.common.MinecraftForge;
import de.teamlapen.vampirism_integrations.mca.client.ClientProxy;
import net.minecraftforge.fml.common.FMLCommonHandler;
import de.teamlapen.vampirism.api.entity.convertible.IConvertingHandler;
import mca.entity.EntityVillagerMCA;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraftforge.fml.common.event.FMLStateEvent;
import de.teamlapen.lib.lib.util.IInitListener;
import net.minecraftforge.common.config.ConfigCategory;
import javax.annotation.Nullable;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Iterator;
import net.minecraftforge.common.config.Property;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import java.io.OutputStream;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.common.config.Configuration;
import java.io.File;
import net.minecraftforge.fml.common.Loader;
import de.teamlapen.vampirism_integrations.VampirismIntegrationsMod;
import de.teamlapen.vampirism_integrations.IModCompat;

public class MCACompat implements IModCompat
{
    public static final String CONVERTED_VILLAGER_ID = "villagermcaconverted";
    public static final String ANGRY_VILLAGER_ID = "villagermcaangry";
    public static final String ID = "mca";
    protected static final String VILLAGER_ID = "villagermca";
    private int villager_blood_value;
    
    private static void extractAssetsForDev() throws IOException {
        VampirismIntegrationsMod.log.i("mca", "Preparing to extract MCA assets to mod dir", new Object[0]);
        final File modsDir = new File(Loader.instance().getConfigDir().getParentFile().getCanonicalPath(), "mods");
        if (!modsDir.exists()) {
            VampirismIntegrationsMod.log.e("mca", "Cannot find mods dir", new Object[0]);
            return;
        }
        final File versionInfo = new File(modsDir, "extractedModsInfo.cfg");
        final File mcaAssetFile = new File(modsDir, "mcaAssets.zip");
        final Configuration info = new Configuration(versionInfo);
        final Property oldVersionProp = info.get("general", "mca_version", "0.0");
        final boolean oldFileExist = mcaAssetFile.exists();
        ModContainer mcaContainer = null;
        for (final ModContainer m : Loader.instance().getModList()) {
            if ("mca".equals(m.getModId())) {
                mcaContainer = m;
                break;
            }
        }
        if (mcaContainer == null) {
            VampirismIntegrationsMod.log.e("mca", "Cannot find MCA container", new Object[0]);
            return;
        }
        if (oldFileExist) {
            if (oldVersionProp.getString().equals(mcaContainer.getVersion())) {
                VampirismIntegrationsMod.log.i("mca", "Assets already present", new Object[0]);
                return;
            }
            VampirismIntegrationsMod.log.i("mca", "Assets present but wrong version -> Deleting", new Object[0]);
            mcaAssetFile.delete();
        }
        oldVersionProp.set(mcaContainer.getVersion());
        VampirismIntegrationsMod.log.d("mca", "Preparing to copy assets", new Object[0]);
        final FileOutputStream dest = new FileOutputStream(mcaAssetFile);
        try (final ZipOutputStream out = new ZipOutputStream(new BufferedOutputStream(dest))) {
            final ZipFile mcaMod = new ZipFile(mcaContainer.getSource());
            final Enumeration<? extends ZipEntry> entries = mcaMod.entries();
            while (entries.hasMoreElements()) {
                final ZipEntry j = (ZipEntry)entries.nextElement();
                if (j.getName().startsWith("assets")) {
                    out.putNextEntry(j);
                    final byte[] data = new byte[1024];
                    try (final InputStream in = mcaMod.getInputStream(j)) {
                        int count;
                        while ((count = in.read(data, 0, 1024)) != -1) {
                            out.write(data, 0, count);
                        }
                    }
                    catch (final IOException e) {
                        VampirismIntegrationsMod.log.e("mca", (Throwable)e, "Failed read from input file", new Object[0]);
                        throw e;
                    }
                }
            }
        }
        catch (final IOException e2) {
            VampirismIntegrationsMod.log.e("mca", (Throwable)e2, "Failed to write to output zip file", new Object[0]);
        }
        info.save();
        VampirismIntegrationsMod.log.i("mca", "Finished extracting assets", new Object[0]);
    }
    
    @Override
    public String getModID() {
        return "mca";
    }
    
    @Nullable
    @Override
    public String getAcceptedVersionRange() {
        return "[1.12.2-5.2.0,1.12.2-5.4.0)";
    }
    
    @Override
    public void loadConfigs(final Configuration config, final ConfigCategory category) {
        this.villager_blood_value = config.getInt("villager_blood_value", category.getName(), 15, 1, 1000, "");
    }
    
    public void onInitStep(final IInitListener.Step step, final FMLStateEvent event) {
        if (step == IInitListener.Step.PRE_INIT) {
            if (VampirismIntegrationsMod.inDev) {
                try {
                    extractAssetsForDev();
                }
                catch (final IOException e) {
                    VampirismIntegrationsMod.log.e("mca", (Throwable)e, "Could not extract assets", new Object[0]);
                }
            }
            VampirismAPI.biteableRegistry().addBloodValue(new ResourceLocation("mca", "villagermca"), this.villager_blood_value);
            VampirismAPI.biteableRegistry().addConvertible((Class)EntityVillagerMCA.class, (String)null, (IConvertingHandler)new EntityConvertedVillagerMCA.ConvertingHandler());
            if (FMLCommonHandler.instance().getSide().isClient()) {
                ClientProxy.registerRenderer();
            }
            MinecraftForge.EVENT_BUS.register((Object)new EventHandlerMCA());
        }
        else if (step == IInitListener.Step.INIT) {
            int baseEntityId = 0;
            EntityRegistry.registerModEntity(new ResourceLocation("vampirism_integrations", "villagermcaconverted"), (Class)EntityConvertedVillagerMCA.class, EntityConvertedVillagerMCA.class.getSimpleName(), baseEntityId++, (Object)VampirismIntegrationsMod.instance, 50, 2, true);
            EntityRegistry.registerModEntity(new ResourceLocation("vampirism_integrations", "villagermcaangry"), (Class)EntityAngryVillagerMCA.class, EntityAngryVillagerMCA.class.getSimpleName(), baseEntityId++, (Object)VampirismIntegrationsMod.instance, 50, 2, true);
        }
    }
}
