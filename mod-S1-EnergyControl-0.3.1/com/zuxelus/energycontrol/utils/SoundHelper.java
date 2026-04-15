// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.utils;

import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.FolderResourcePack;
import net.minecraft.client.resources.SimpleReloadableResourceManager;
import net.minecraftforge.client.resource.VanillaResourceType;
import net.minecraftforge.client.resource.IResourceType;
import java.util.function.Predicate;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.resource.ISelectiveResourceReloadListener;
import net.minecraft.client.audio.SoundListSerializer;
import com.google.gson.GsonBuilder;
import java.io.Writer;
import com.google.gson.stream.JsonWriter;
import java.io.FileWriter;
import net.minecraft.client.audio.SoundList;
import java.util.List;
import java.lang.reflect.Type;
import java.io.Reader;
import java.io.InputStreamReader;
import java.util.Map;
import net.minecraft.client.resources.IResource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import com.zuxelus.energycontrol.EnergyControl;
import java.io.IOException;
import com.zuxelus.energycontrol.EnergyControlConfig;
import java.lang.reflect.ParameterizedType;
import java.io.File;
import com.google.gson.Gson;

public class SoundHelper
{
    private static final Gson gson;
    private static File alarms;
    private static final ParameterizedType type;
    
    public static void initSound(final File configFolder) {
        if (configFolder == null || !EnergyControlConfig.useCustomSounds) {
            return;
        }
        SoundHelper.alarms = new File(configFolder, "alarms");
        final File audioLoc = new File(SoundHelper.alarms, "assets" + File.separator + "energycontrol" + File.separator + "sounds");
        if (!SoundHelper.alarms.exists()) {
            try {
                SoundHelper.alarms.mkdir();
                audioLoc.mkdirs();
                buildJSON();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public static void importSound() {
        EnergyControl.instance.availableAlarms = new ArrayList<String>();
        try {
            final List<IResource> list = Minecraft.func_71410_x().func_110442_L().func_135056_b(new ResourceLocation("energycontrol", "sounds.json"));
            for (int i = list.size() - 1; i >= 0; --i) {
                final IResource iresource = list.get(i);
                final Map<String, SoundList> map = (Map<String, SoundList>)SoundHelper.gson.fromJson((Reader)new InputStreamReader(iresource.func_110527_b()), (Type)SoundHelper.type);
                map.forEach((str, soundList) -> EnergyControl.instance.availableAlarms.add(str.replace("alarm-", "")));
            }
        }
        catch (final Throwable ex) {
            if (ex.getMessage() != null) {
                EnergyControl.logger.error(ex.getMessage());
            }
        }
    }
    
    private static void buildJSON() throws IOException {
        final JsonWriter parse = new JsonWriter((Writer)new FileWriter(SoundHelper.alarms.getAbsolutePath() + File.separator + "assets" + File.separator + "energycontrol" + File.separator + "sounds.json"));
        parse.beginObject();
        parse.name("_comment").value("EXAMPLE 'alarm-name': {'category': 'master','sounds': [{'name': 'energycontrol:alarm-name','stream': true}]}");
        parse.endObject();
        parse.close();
    }
    
    static {
        gson = new GsonBuilder().registerTypeAdapter((Type)SoundList.class, (Object)new SoundListSerializer()).create();
        type = new ParameterizedType() {
            @Override
            public Type[] getActualTypeArguments() {
                return new Type[] { String.class, SoundList.class };
            }
            
            @Override
            public Type getRawType() {
                return Map.class;
            }
            
            @Override
            public Type getOwnerType() {
                return null;
            }
        };
    }
    
    public static class SoundLoader implements ISelectiveResourceReloadListener
    {
        public void onResourceManagerReload(final IResourceManager resourceManager, final Predicate<IResourceType> resourcePredicate) {
            if (resourcePredicate.test((IResourceType)VanillaResourceType.SOUNDS) && resourceManager instanceof SimpleReloadableResourceManager && SoundHelper.alarms != null) {
                final FolderResourcePack pack = new FolderResourcePack(SoundHelper.alarms);
                ((SimpleReloadableResourceManager)resourceManager).func_110545_a((IResourcePack)pack);
            }
        }
    }
}
