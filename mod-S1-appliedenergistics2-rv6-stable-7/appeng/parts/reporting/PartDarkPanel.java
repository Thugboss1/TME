// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.reporting;

import appeng.parts.PartModel;
import net.minecraft.item.ItemStack;
import appeng.api.parts.IPartModel;
import appeng.items.parts.PartModels;
import net.minecraft.util.ResourceLocation;

public class PartDarkPanel extends AbstractPartPanel
{
    @PartModels
    public static final ResourceLocation MODEL_OFF;
    @PartModels
    public static final ResourceLocation MODEL_ON;
    public static final IPartModel MODELS_OFF;
    public static final IPartModel MODELS_ON;
    
    public PartDarkPanel(final ItemStack is) {
        super(is);
    }
    
    @Override
    protected int getBrightnessColor() {
        return this.getColor().mediumVariant;
    }
    
    @Override
    public IPartModel getStaticModels() {
        return this.isPowered() ? PartDarkPanel.MODELS_ON : PartDarkPanel.MODELS_OFF;
    }
    
    static {
        MODEL_OFF = new ResourceLocation("appliedenergistics2", "part/monitor_dark_off");
        MODEL_ON = new ResourceLocation("appliedenergistics2", "part/monitor_dark_on");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartDarkPanel.MODEL_BASE, PartDarkPanel.MODEL_OFF });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartDarkPanel.MODEL_BASE, PartDarkPanel.MODEL_ON });
    }
}
