// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;
import biomesoplenty.common.init.ModBiomes;
import net.minecraft.world.WorldType;
import net.minecraft.client.gui.GuiCreateWorld;
import biomesoplenty.common.config.MiscConfigurationHandler;
import net.minecraftforge.client.event.GuiScreenEvent;

public class GuiEventHandler
{
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onPreInitCreateWorld(final GuiScreenEvent.InitGuiEvent.Pre event) {
        final GuiScreen screenGui = event.getGui();
        if (MiscConfigurationHandler.useBoPWorldTypeDefault && screenGui instanceof GuiCreateWorld) {
            final GuiCreateWorld createWorldGui = (GuiCreateWorld)screenGui;
            if (createWorldGui.field_146331_K == WorldType.field_77137_b.func_82747_f()) {
                createWorldGui.field_146331_K = ModBiomes.worldTypeBOP.func_82747_f();
            }
        }
    }
}
