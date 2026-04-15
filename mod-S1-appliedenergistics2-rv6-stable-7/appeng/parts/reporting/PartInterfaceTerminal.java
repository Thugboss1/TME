// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.reporting;

import appeng.parts.PartModel;
import appeng.core.sync.GuiBridge;
import appeng.util.Platform;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import appeng.api.parts.IPartModel;
import appeng.items.parts.PartModels;
import net.minecraft.util.ResourceLocation;

public class PartInterfaceTerminal extends AbstractPartDisplay
{
    @PartModels
    public static final ResourceLocation MODEL_OFF;
    @PartModels
    public static final ResourceLocation MODEL_ON;
    public static final IPartModel MODELS_OFF;
    public static final IPartModel MODELS_ON;
    public static final IPartModel MODELS_HAS_CHANNEL;
    
    public PartInterfaceTerminal(final ItemStack is) {
        super(is);
    }
    
    @Override
    public boolean onPartActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        if (!super.onPartActivate(player, hand, pos) && Platform.isServer()) {
            Platform.openGUI(player, this.getHost().getTile(), this.getSide(), GuiBridge.GUI_INTERFACE_TERMINAL);
        }
        return true;
    }
    
    @Override
    public IPartModel getStaticModels() {
        return this.selectModel(PartInterfaceTerminal.MODELS_OFF, PartInterfaceTerminal.MODELS_ON, PartInterfaceTerminal.MODELS_HAS_CHANNEL);
    }
    
    static {
        MODEL_OFF = new ResourceLocation("appliedenergistics2", "part/interface_terminal_off");
        MODEL_ON = new ResourceLocation("appliedenergistics2", "part/interface_terminal_on");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartInterfaceTerminal.MODEL_BASE, PartInterfaceTerminal.MODEL_OFF, PartInterfaceTerminal.MODEL_STATUS_OFF });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartInterfaceTerminal.MODEL_BASE, PartInterfaceTerminal.MODEL_ON, PartInterfaceTerminal.MODEL_STATUS_ON });
        MODELS_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartInterfaceTerminal.MODEL_BASE, PartInterfaceTerminal.MODEL_ON, PartInterfaceTerminal.MODEL_STATUS_HAS_CHANNEL });
    }
}
