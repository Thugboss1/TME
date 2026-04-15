// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.part;

import thaumicenergistics.integration.appeng.ThEPartModel;
import javax.annotation.Nonnull;
import thaumicenergistics.client.gui.GuiHandler;
import thaumicenergistics.init.ModGUIs;
import thaumicenergistics.util.ForgeUtil;
import thaumicenergistics.util.AEUtil;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.config.SortDir;
import appeng.api.config.SortOrder;
import appeng.api.config.Settings;
import thaumicenergistics.item.ItemPartBase;
import thaumicenergistics.item.part.ItemEssentiaTerminal;
import appeng.api.parts.IPartModel;
import net.minecraft.util.ResourceLocation;

public class PartEssentiaTerminal extends PartSharedTerminal
{
    public static ResourceLocation[] MODELS;
    private static IPartModel MODEL_ON;
    private static IPartModel MODEL_OFF;
    private static IPartModel MODEL_HAS_CHANNEL;
    
    public PartEssentiaTerminal(final ItemEssentiaTerminal itemEssentiaTerminal) {
        super(itemEssentiaTerminal);
        this.getConfigManager().registerSetting(Settings.SORT_BY, (Enum)SortOrder.NAME);
        this.getConfigManager().registerSetting(Settings.SORT_DIRECTION, (Enum)SortDir.ASCENDING);
    }
    
    @Override
    public boolean onActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        if (player.func_70093_af() && AEUtil.isWrench(player.func_184586_b(hand), player, this.getTile().func_174877_v())) {
            return false;
        }
        if (ForgeUtil.isServer()) {
            GuiHandler.openGUI(ModGUIs.ESSENTIA_TERMINAL, player, this.hostTile.func_174877_v(), this.side);
        }
        return true;
    }
    
    @Nonnull
    public IPartModel getStaticModels() {
        if (!this.isPowered()) {
            return PartEssentiaTerminal.MODEL_OFF;
        }
        if (this.isActive()) {
            return PartEssentiaTerminal.MODEL_HAS_CHANNEL;
        }
        return PartEssentiaTerminal.MODEL_ON;
    }
    
    static {
        PartEssentiaTerminal.MODELS = new ResourceLocation[] { new ResourceLocation("thaumicenergistics", "part/essentia_terminal/base"), new ResourceLocation("thaumicenergistics", "part/essentia_terminal/on"), new ResourceLocation("thaumicenergistics", "part/essentia_terminal/off"), new ResourceLocation("appliedenergistics2", "part/display_status_has_channel"), new ResourceLocation("appliedenergistics2", "part/display_status_on"), new ResourceLocation("appliedenergistics2", "part/display_status_off") };
        PartEssentiaTerminal.MODEL_ON = (IPartModel)new ThEPartModel(new ResourceLocation[] { PartEssentiaTerminal.MODELS[0], PartEssentiaTerminal.MODELS[1], PartEssentiaTerminal.MODELS[4] });
        PartEssentiaTerminal.MODEL_OFF = (IPartModel)new ThEPartModel(new ResourceLocation[] { PartEssentiaTerminal.MODELS[0], PartEssentiaTerminal.MODELS[2], PartEssentiaTerminal.MODELS[5] });
        PartEssentiaTerminal.MODEL_HAS_CHANNEL = (IPartModel)new ThEPartModel(new ResourceLocation[] { PartEssentiaTerminal.MODELS[0], PartEssentiaTerminal.MODELS[1], PartEssentiaTerminal.MODELS[3] });
    }
}
