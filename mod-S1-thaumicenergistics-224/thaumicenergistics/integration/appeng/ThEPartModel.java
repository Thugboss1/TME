// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.appeng;

import javax.annotation.Nonnull;
import java.util.Arrays;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import appeng.api.parts.IPartModel;

public class ThEPartModel implements IPartModel
{
    private boolean requireCableConnection;
    private List<ResourceLocation> models;
    
    public ThEPartModel(final ResourceLocation models) {
        this(true, new ResourceLocation[] { models });
    }
    
    public ThEPartModel(final ResourceLocation... models) {
        this(true, models);
    }
    
    public ThEPartModel(final boolean requireCableConnection, final ResourceLocation... models) {
        this.models = Arrays.asList(models);
        this.requireCableConnection = requireCableConnection;
    }
    
    public boolean requireCableConnection() {
        return this.requireCableConnection;
    }
    
    @Nonnull
    public List<ResourceLocation> getModels() {
        return this.models;
    }
}
