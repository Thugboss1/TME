// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts;

import com.google.common.collect.ImmutableList;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import appeng.api.parts.IPartModel;

public class PartModel implements IPartModel
{
    private final boolean isSolid;
    private final List<ResourceLocation> resources;
    
    public PartModel(final ResourceLocation resource) {
        this(true, resource);
    }
    
    public PartModel(final ResourceLocation... resources) {
        this(true, resources);
    }
    
    public PartModel(final boolean isSolid, final ResourceLocation resource) {
        this(isSolid, (List<ResourceLocation>)ImmutableList.of((Object)resource));
    }
    
    public PartModel(final boolean isSolid, final ResourceLocation... resources) {
        this(isSolid, (List<ResourceLocation>)ImmutableList.copyOf((Object[])resources));
    }
    
    public PartModel(final List<ResourceLocation> resources) {
        this(true, resources);
    }
    
    public PartModel(final boolean isSolid, final List<ResourceLocation> resources) {
        this.isSolid = isSolid;
        this.resources = resources;
    }
    
    @Override
    public boolean requireCableConnection() {
        return this.isSolid;
    }
    
    @Override
    public List<ResourceLocation> getModels() {
        return this.resources;
    }
}
