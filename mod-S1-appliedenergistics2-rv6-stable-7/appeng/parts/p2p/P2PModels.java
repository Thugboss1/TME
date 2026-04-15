// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.p2p;

import java.util.ArrayList;
import java.util.List;
import appeng.parts.PartModel;
import appeng.api.parts.IPartModel;
import net.minecraft.util.ResourceLocation;

class P2PModels
{
    public static final ResourceLocation MODEL_STATUS_OFF;
    public static final ResourceLocation MODEL_STATUS_ON;
    public static final ResourceLocation MODEL_STATUS_HAS_CHANNEL;
    public static final ResourceLocation MODEL_FREQUENCY;
    private final IPartModel modelsOff;
    private final IPartModel modelsOn;
    private final IPartModel modelsHasChannel;
    
    public P2PModels(final String frontModelPath) {
        final ResourceLocation frontModel = new ResourceLocation("appliedenergistics2", frontModelPath);
        this.modelsOff = new PartModel(new ResourceLocation[] { P2PModels.MODEL_STATUS_OFF, P2PModels.MODEL_FREQUENCY, frontModel });
        this.modelsOn = new PartModel(new ResourceLocation[] { P2PModels.MODEL_STATUS_ON, P2PModels.MODEL_FREQUENCY, frontModel });
        this.modelsHasChannel = new PartModel(new ResourceLocation[] { P2PModels.MODEL_STATUS_HAS_CHANNEL, P2PModels.MODEL_FREQUENCY, frontModel });
    }
    
    public IPartModel getModel(final boolean hasPower, final boolean hasChannel) {
        if (hasPower && hasChannel) {
            return this.modelsHasChannel;
        }
        if (hasPower) {
            return this.modelsOn;
        }
        return this.modelsOff;
    }
    
    public List<IPartModel> getModels() {
        final List<IPartModel> result = new ArrayList<IPartModel>();
        result.add(this.modelsOff);
        result.add(this.modelsOn);
        result.add(this.modelsHasChannel);
        return result;
    }
    
    static {
        MODEL_STATUS_OFF = new ResourceLocation("appliedenergistics2", "part/p2p/p2p_tunnel_status_off");
        MODEL_STATUS_ON = new ResourceLocation("appliedenergistics2", "part/p2p/p2p_tunnel_status_on");
        MODEL_STATUS_HAS_CHANNEL = new ResourceLocation("appliedenergistics2", "part/p2p/p2p_tunnel_status_has_channel");
        MODEL_FREQUENCY = new ResourceLocation("appliedenergistics2", "part/builtin/p2p_tunnel_frequency");
    }
}
