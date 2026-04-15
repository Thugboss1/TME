// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.client;

import net.minecraftforge.client.resource.IResourceType;
import java.util.function.Predicate;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.resource.ISelectiveResourceReloadListener;

public class QuestFileCacheReloader implements ISelectiveResourceReloadListener
{
    public void onResourceManagerReload(final IResourceManager resourceManager, final Predicate<IResourceType> resourcePredicate) {
        if (ClientQuestFile.exists()) {
            ClientQuestFile.INSTANCE.clearCachedData();
        }
    }
}
