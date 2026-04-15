// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.network.NetworkManager;
import codechicken.lib.render.CCRenderEventHandler;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;

public class ClientUtils extends CommonUtils
{
    private static Minecraft mc() {
        return Minecraft.func_71410_x();
    }
    
    public static World getWorld() {
        return (World)mc().field_71441_e;
    }
    
    public static boolean inWorld() {
        return mc().func_147114_u() != null;
    }
    
    public static void openSMPGui(final int windowId, final GuiScreen gui) {
        mc().func_147108_a(gui);
        if (windowId != 0) {
            mc().field_71439_g.field_71070_bA.field_75152_c = windowId;
        }
    }
    
    public static float getRenderFrame() {
        return CCRenderEventHandler.renderFrame;
    }
    
    public static double getRenderTime() {
        return CCRenderEventHandler.renderTime + getRenderFrame();
    }
    
    public static String getServerIP() {
        try {
            final NetworkManager networkManager = mc().func_147114_u().func_147298_b();
            String s = networkManager.func_74430_c().toString();
            s = s.substring(s.indexOf("/") + 1);
            return s;
        }
        catch (final RuntimeException e) {
            throw e;
        }
        catch (final Exception e2) {
            throw new RuntimeException(e2);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static String getWorldSaveName() {
        return mc().func_71356_B() ? FMLCommonHandler.instance().getMinecraftServerInstance().func_71270_I() : null;
    }
}
