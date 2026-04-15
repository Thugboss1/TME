// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client;

import java.util.Iterator;
import java.io.FileNotFoundException;
import com.google.gson.JsonElement;
import com.feed_the_beast.ftblib.lib.io.DataReader;
import net.minecraft.client.resources.IResource;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.resource.IResourceType;
import java.util.function.Predicate;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.resource.ISelectiveResourceReloadListener;

public enum FTBLibClientConfigManager implements ISelectiveResourceReloadListener
{
    INSTANCE;
    
    public void onResourceManagerReload(final IResourceManager manager, final Predicate<IResourceType> resourcePredicate) {
        if (!resourcePredicate.test((IResourceType)FTBLibResourceType.FTB_CONFIG)) {
            return;
        }
        FTBLibClient.CLIENT_CONFIG_MAP.clear();
        for (final String domain : manager.func_135055_a()) {
            try {
                for (final IResource resource : manager.func_135056_b(new ResourceLocation(domain, "client_config.json"))) {
                    for (final JsonElement e : DataReader.get(resource).json().getAsJsonArray()) {
                        final ClientConfig c = new ClientConfig(e.getAsJsonObject());
                        FTBLibClient.CLIENT_CONFIG_MAP.put(c.id, c);
                    }
                }
            }
            catch (final Exception ex) {
                if (ex instanceof FileNotFoundException) {
                    continue;
                }
                ex.printStackTrace();
            }
        }
    }
}
