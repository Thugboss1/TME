// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.reporting;

import appeng.parts.PartModel;
import net.minecraft.item.ItemStack;
import appeng.api.parts.IPartModel;
import appeng.items.parts.PartModels;
import net.minecraft.util.ResourceLocation;

public class PartPanel extends AbstractPartPanel
{
    @PartModels
    public static final ResourceLocation MODEL_OFF;
    @PartModels
    public static final ResourceLocation MODEL_ON;
    public static final IPartModel MODELS_OFF;
    public static final IPartModel MODELS_ON;
    
    public PartPanel(final ItemStack is) {
        super(is);
    }
    
    @Override
    protected int getBrightnessColor() {
        return this.getColor().whiteVariant;
    }
    
    @Override
    public IPartModel getStaticModels() {
        return this.isPowered() ? PartPanel.MODELS_ON : PartPanel.MODELS_OFF;
    }
    
    static {
        MODEL_OFF = new ResourceLocation("appliedenergistics2", "part/monitor_bright_off");
        MODEL_ON = new ResourceLocation("appliedenergistics2", "part/monitor_bright_on");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartPanel.MODEL_BASE, PartPanel.MODEL_OFF });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartPanel.MODEL_BASE, PartPanel.MODEL_ON });
    }
}
