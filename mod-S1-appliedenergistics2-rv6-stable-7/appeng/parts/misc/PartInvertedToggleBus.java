// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.misc;

import appeng.api.parts.IPartModel;
import appeng.api.networking.GridFlags;
import net.minecraft.item.ItemStack;
import appeng.parts.PartModel;
import appeng.items.parts.PartModels;
import net.minecraft.util.ResourceLocation;

public class PartInvertedToggleBus extends PartToggleBus
{
    @PartModels
    public static final ResourceLocation MODEL_BASE;
    public static final PartModel MODELS_OFF;
    public static final PartModel MODELS_ON;
    public static final PartModel MODELS_HAS_CHANNEL;
    
    public PartInvertedToggleBus(final ItemStack is) {
        super(is);
        this.getProxy().setIdlePowerUsage(0.0);
        this.getOuterProxy().setIdlePowerUsage(0.0);
        this.getProxy().setFlags(new GridFlags[0]);
        this.getOuterProxy().setFlags(new GridFlags[0]);
    }
    
    @Override
    protected boolean getIntention() {
        return !super.getIntention();
    }
    
    @Override
    public IPartModel getStaticModels() {
        if (this.hasRedstoneFlag() && this.isActive() && this.isPowered()) {
            return PartInvertedToggleBus.MODELS_HAS_CHANNEL;
        }
        if (this.hasRedstoneFlag() && this.isPowered()) {
            return PartInvertedToggleBus.MODELS_ON;
        }
        return PartInvertedToggleBus.MODELS_OFF;
    }
    
    static {
        MODEL_BASE = new ResourceLocation("appliedenergistics2", "part/inverted_toggle_bus_base");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartInvertedToggleBus.MODEL_BASE, PartInvertedToggleBus.MODEL_STATUS_OFF });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartInvertedToggleBus.MODEL_BASE, PartInvertedToggleBus.MODEL_STATUS_ON });
        MODELS_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartInvertedToggleBus.MODEL_BASE, PartInvertedToggleBus.MODEL_STATUS_HAS_CHANNEL });
    }
}
