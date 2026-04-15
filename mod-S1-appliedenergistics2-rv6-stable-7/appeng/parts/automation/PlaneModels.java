// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.automation;

import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import com.google.common.collect.ImmutableMap;
import appeng.parts.PartModel;
import java.util.HashMap;
import appeng.api.parts.IPartModel;
import java.util.Map;
import net.minecraft.util.ResourceLocation;

public class PlaneModels
{
    public static final ResourceLocation MODEL_CHASSIS_OFF;
    public static final ResourceLocation MODEL_CHASSIS_ON;
    public static final ResourceLocation MODEL_CHASSIS_HAS_CHANNEL;
    private final Map<PlaneConnections, IPartModel> modelsOff;
    private final Map<PlaneConnections, IPartModel> modelsOn;
    private final Map<PlaneConnections, IPartModel> modelsHasChannel;
    
    public PlaneModels(final String prefixOff, final String prefixOn) {
        final Map<PlaneConnections, IPartModel> modelsOff = new HashMap<PlaneConnections, IPartModel>();
        final Map<PlaneConnections, IPartModel> modelsOn = new HashMap<PlaneConnections, IPartModel>();
        final Map<PlaneConnections, IPartModel> modelsHasChannel = new HashMap<PlaneConnections, IPartModel>();
        for (final PlaneConnections permutation : PlaneConnections.PERMUTATIONS) {
            final ResourceLocation planeOff = new ResourceLocation("appliedenergistics2", prefixOff + permutation.getFilenameSuffix());
            final ResourceLocation planeOn = new ResourceLocation("appliedenergistics2", prefixOn + permutation.getFilenameSuffix());
            modelsOff.put(permutation, new PartModel(new ResourceLocation[] { PlaneModels.MODEL_CHASSIS_OFF, planeOff }));
            modelsOn.put(permutation, new PartModel(new ResourceLocation[] { PlaneModels.MODEL_CHASSIS_ON, planeOff }));
            modelsHasChannel.put(permutation, new PartModel(new ResourceLocation[] { PlaneModels.MODEL_CHASSIS_HAS_CHANNEL, planeOn }));
        }
        this.modelsOff = (Map<PlaneConnections, IPartModel>)ImmutableMap.copyOf((Map)modelsOff);
        this.modelsOn = (Map<PlaneConnections, IPartModel>)ImmutableMap.copyOf((Map)modelsOn);
        this.modelsHasChannel = (Map<PlaneConnections, IPartModel>)ImmutableMap.copyOf((Map)modelsHasChannel);
    }
    
    public IPartModel getModel(final PlaneConnections connections, final boolean hasPower, final boolean hasChannel) {
        if (hasPower && hasChannel) {
            return this.modelsHasChannel.get(connections);
        }
        if (hasPower) {
            return this.modelsOn.get(connections);
        }
        return this.modelsOff.get(connections);
    }
    
    public List<IPartModel> getModels() {
        final List<IPartModel> result = new ArrayList<IPartModel>();
        this.modelsOff.values().forEach(result::add);
        this.modelsOn.values().forEach(result::add);
        this.modelsHasChannel.values().forEach(result::add);
        return result;
    }
    
    static {
        MODEL_CHASSIS_OFF = new ResourceLocation("appliedenergistics2", "part/transition_plane_off");
        MODEL_CHASSIS_ON = new ResourceLocation("appliedenergistics2", "part/transition_plane_on");
        MODEL_CHASSIS_HAS_CHANNEL = new ResourceLocation("appliedenergistics2", "part/transition_plane_has_channel");
    }
}
