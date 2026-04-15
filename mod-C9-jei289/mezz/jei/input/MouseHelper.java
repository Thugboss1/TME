// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.input;

import org.lwjgl.input.Mouse;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "jei", value = { Side.CLIENT })
public final class MouseHelper
{
    private static DisplayInfo INFO;
    
    private MouseHelper() {
    }
    
    public static int getX() {
        return MouseHelper.INFO.getX();
    }
    
    public static int getY() {
        return MouseHelper.INFO.getY();
    }
    
    @SubscribeEvent
    public static void onGuiInit(final GuiScreenEvent.InitGuiEvent.Post event) {
        MouseHelper.INFO = new DisplayInfo();
    }
    
    static {
        MouseHelper.INFO = new DisplayInfo();
    }
    
    private static class DisplayInfo
    {
        private final ScaledResolution scaledresolution;
        private final int displayWidth;
        private final int displayHeight;
        
        public DisplayInfo() {
            final Minecraft minecraft = Minecraft.func_71410_x();
            this.displayWidth = minecraft.field_71443_c;
            this.displayHeight = minecraft.field_71440_d;
            this.scaledresolution = new ScaledResolution(minecraft);
        }
        
        public int getX() {
            final int i = this.scaledresolution.func_78326_a();
            return Mouse.getX() * i / this.displayWidth;
        }
        
        public int getY() {
            final int j = this.scaledresolution.func_78328_b();
            return j - Mouse.getY() * j / this.displayHeight - 1;
        }
    }
}
