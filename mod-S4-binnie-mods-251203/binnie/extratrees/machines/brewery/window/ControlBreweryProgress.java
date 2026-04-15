// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.brewery.window;

import binnie.core.resource.IBinnieTexture;
import binnie.core.gui.resource.textures.StandardTexture;
import binnie.extratrees.core.ExtraTreeTexture;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import java.util.Collections;
import binnie.core.util.ItemStackSet;
import binnie.core.gui.renderer.RenderUtil;
import org.lwjgl.opengl.GL11;
import binnie.core.api.gui.IArea;
import binnie.core.gui.geometry.Area;
import binnie.extratrees.machines.brewery.recipes.BreweryRecipeManager;
import binnie.core.machines.Machine;
import binnie.core.gui.minecraft.Window;
import binnie.extratrees.machines.brewery.BreweryLogic;
import binnie.core.api.gui.IPoint;
import binnie.core.api.gui.ITexture;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.CraftGUI;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.resource.textures.Texture;
import binnie.core.gui.minecraft.control.ControlProgressBase;

public class ControlBreweryProgress extends ControlProgressBase
{
    private static final Texture BREWERY;
    private static final Texture BREWERY_OVERLAY;
    
    protected ControlBreweryProgress(final IWidget parent, final int x, final int y) {
        super(parent, x, y, 34, 39);
        this.addAttribute(Attribute.MOUSE_OVER);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        CraftGUI.RENDER.texture(ControlBreweryProgress.BREWERY, Point.ZERO);
        final BreweryLogic logic = Machine.getInterface(BreweryLogic.class, Window.get(this).getInventory());
        if (logic == null || logic.getCurrentCrafting() == null || logic.getCurrentCrafting().getInputFluid() == null) {
            return;
        }
        final FluidStack output = BreweryRecipeManager.getOutput(logic.getCurrentCrafting());
        final FluidStack input = logic.getCurrentCrafting().getInputFluid();
        final int fermentedHeight = (int)(32.0f * logic.getProgress() / 100.0f);
        CraftGUI.RENDER.limitArea(new Area(new Point(1, 6).add(this.getAbsolutePosition()), new Point(32, 32 - fermentedHeight)), guiWidth, guiHeight);
        GL11.glEnable(3089);
        RenderUtil.drawFluid(new Point(1, 6), input);
        RenderUtil.drawFluid(new Point(17, 6), input);
        RenderUtil.drawFluid(new Point(1, 22), input);
        RenderUtil.drawFluid(new Point(17, 22), input);
        GL11.glDisable(3089);
        CraftGUI.RENDER.limitArea(new Area(new Point(1, 38 - fermentedHeight).add(this.getAbsolutePosition()), new Point(32, fermentedHeight)), guiWidth, guiHeight);
        GL11.glEnable(3089);
        RenderUtil.drawFluid(new Point(1, 6), output);
        RenderUtil.drawFluid(new Point(17, 6), output);
        RenderUtil.drawFluid(new Point(1, 22), output);
        RenderUtil.drawFluid(new Point(17, 22), output);
        GL11.glDisable(3089);
        final ItemStackSet stacks = new ItemStackSet();
        Collections.addAll(stacks, logic.getCurrentCrafting().getInputGrains());
        stacks.add(logic.getCurrentCrafting().getIngredient());
        int x = 1;
        int y = 6;
        for (final ItemStack stack : stacks) {
            RenderUtil.drawItem(new Point(x, y), stack);
            x += 16;
            if (x > 18) {
                x = 1;
                y += 16;
            }
        }
    }
    
    static {
        BREWERY = new StandardTexture(0, 69, 34, 39, ExtraTreeTexture.GUI);
        BREWERY_OVERLAY = new StandardTexture(34, 69, 34, 39, ExtraTreeTexture.GUI);
    }
}
