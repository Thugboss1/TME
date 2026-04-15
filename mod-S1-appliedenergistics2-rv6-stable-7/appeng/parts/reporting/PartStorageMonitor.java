// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.reporting;

import appeng.parts.PartModel;
import net.minecraft.item.ItemStack;
import appeng.api.parts.IPartModel;
import appeng.items.parts.PartModels;
import net.minecraft.util.ResourceLocation;

public class PartStorageMonitor extends AbstractPartMonitor
{
    @PartModels
    public static final ResourceLocation MODEL_OFF;
    @PartModels
    public static final ResourceLocation MODEL_ON;
    @PartModels
    public static final ResourceLocation MODEL_LOCKED_OFF;
    @PartModels
    public static final ResourceLocation MODEL_LOCKED_ON;
    public static final IPartModel MODELS_OFF;
    public static final IPartModel MODELS_ON;
    public static final IPartModel MODELS_HAS_CHANNEL;
    public static final IPartModel MODELS_LOCKED_OFF;
    public static final IPartModel MODELS_LOCKED_ON;
    public static final IPartModel MODELS_LOCKED_HAS_CHANNEL;
    
    public PartStorageMonitor(final ItemStack is) {
        super(is);
    }
    
    @Override
    public IPartModel getStaticModels() {
        return this.selectModel(PartStorageMonitor.MODELS_OFF, PartStorageMonitor.MODELS_ON, PartStorageMonitor.MODELS_HAS_CHANNEL, PartStorageMonitor.MODELS_LOCKED_OFF, PartStorageMonitor.MODELS_LOCKED_ON, PartStorageMonitor.MODELS_LOCKED_HAS_CHANNEL);
    }
    
    static {
        MODEL_OFF = new ResourceLocation("appliedenergistics2", "part/storage_monitor_off");
        MODEL_ON = new ResourceLocation("appliedenergistics2", "part/storage_monitor_on");
        MODEL_LOCKED_OFF = new ResourceLocation("appliedenergistics2", "part/storage_monitor_locked_off");
        MODEL_LOCKED_ON = new ResourceLocation("appliedenergistics2", "part/storage_monitor_locked_on");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartStorageMonitor.MODEL_BASE, PartStorageMonitor.MODEL_OFF, PartStorageMonitor.MODEL_STATUS_OFF });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartStorageMonitor.MODEL_BASE, PartStorageMonitor.MODEL_ON, PartStorageMonitor.MODEL_STATUS_ON });
        MODELS_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartStorageMonitor.MODEL_BASE, PartStorageMonitor.MODEL_ON, PartStorageMonitor.MODEL_STATUS_HAS_CHANNEL });
        MODELS_LOCKED_OFF = new PartModel(new ResourceLocation[] { PartStorageMonitor.MODEL_BASE, PartStorageMonitor.MODEL_LOCKED_OFF, PartStorageMonitor.MODEL_STATUS_OFF });
        MODELS_LOCKED_ON = new PartModel(new ResourceLocation[] { PartStorageMonitor.MODEL_BASE, PartStorageMonitor.MODEL_LOCKED_ON, PartStorageMonitor.MODEL_STATUS_ON });
        MODELS_LOCKED_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartStorageMonitor.MODEL_BASE, PartStorageMonitor.MODEL_LOCKED_ON, PartStorageMonitor.MODEL_STATUS_HAS_CHANNEL });
    }
}
