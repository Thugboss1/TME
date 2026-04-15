// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.distillery.window;

import binnie.core.resource.IBinnieTexture;
import binnie.core.gui.resource.textures.StandardTexture;
import binnie.extratrees.core.ExtraTreeTexture;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.machines.Machine;
import binnie.extratrees.machines.distillery.DistilleryLogic;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.Alignment;
import binnie.core.api.gui.IPoint;
import binnie.core.api.gui.ITexture;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.CraftGUI;
import binnie.core.gui.minecraft.Window;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.events.EventMouse;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.resource.textures.Texture;
import binnie.core.gui.minecraft.control.ControlProgressBase;

public class ControlDistilleryProgress extends ControlProgressBase
{
    public static final Texture DISTILLERY_BASE;
    public static final Texture DISTILLERY_OVERLAY;
    public static final Texture LIQUID_FLOW;
    public static final Texture OUTPUT;
    
    protected ControlDistilleryProgress(final IWidget parent, final int x, final int y) {
        super(parent, x, y, 58, 66);
        this.addSelfEventHandler(EventMouse.Down.class, event -> {
            int distillationLevel = -1;
            if (new Area(45, 8, 19, 11).contains(this.getRelativeMousePosition())) {
                distillationLevel = 0;
            }
            else if (new Area(45, 23, 19, 11).contains(this.getRelativeMousePosition())) {
                distillationLevel = 1;
            }
            else if (new Area(45, 38, 19, 11).contains(this.getRelativeMousePosition())) {
                distillationLevel = 2;
            }
            if (distillationLevel >= 0) {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74774_a("i", (byte)distillationLevel);
                Window.get(this.getWidget()).sendClientAction("still-level", nbt);
            }
        });
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        CraftGUI.RENDER.texture(ControlDistilleryProgress.DISTILLERY_BASE, Point.ZERO);
        CraftGUI.RENDER.texturePercentage(ControlDistilleryProgress.LIQUID_FLOW, new Area(18, 0, 38, 66), Alignment.LEFT, this.progress);
        final DistilleryLogic component = Machine.getInterface(DistilleryLogic.class, Window.get(this).getInventory());
        FluidStack stack = null;
        if (component != null) {
            stack = component.getCurrentFluid();
        }
        if (stack != null) {
            for (int y = 0; y < 4; ++y) {
                RenderUtil.drawFluid(new Point(1, 1 + y * 16), stack);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderForeground(final int guiWidth, final int guiHeight) {
        final DistilleryLogic distilleryLogic = Machine.getInterface(DistilleryLogic.class, Window.get(this).getInventory());
        if (distilleryLogic != null) {
            final int level = distilleryLogic.getLevel();
            GlStateManager.func_179141_d();
            CraftGUI.RENDER.texture(ControlDistilleryProgress.OUTPUT, new Point(47, 14 + level * 15));
            CraftGUI.RENDER.texture(ControlDistilleryProgress.DISTILLERY_OVERLAY, Point.ZERO);
        }
    }
    
    static {
        DISTILLERY_BASE = new StandardTexture(43, 0, 58, 66, ExtraTreeTexture.GUI);
        DISTILLERY_OVERLAY = new StandardTexture(139, 0, 18, 66, ExtraTreeTexture.GUI);
        LIQUID_FLOW = new StandardTexture(101, 0, 38, 66, ExtraTreeTexture.GUI);
        OUTPUT = new StandardTexture(68, 66, 17, 7, ExtraTreeTexture.GUI);
    }
}
