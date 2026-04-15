// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.fruitpress.window;

import binnie.core.resource.IBinnieTexture;
import binnie.core.gui.resource.textures.StandardTexture;
import binnie.extratrees.core.ExtraTreeTexture;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import binnie.core.gui.minecraft.ContainerCraftGUI;
import binnie.core.gui.renderer.RenderUtil;
import binnie.extratrees.machines.fruitpress.recipes.FruitPressRecipeManager;
import binnie.core.api.gui.IPoint;
import binnie.core.api.gui.ITexture;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.CraftGUI;
import binnie.core.gui.minecraft.Window;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.gui.events.EventMouse;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.resource.textures.Texture;
import binnie.core.gui.minecraft.control.ControlProgressBase;

public class ControlFruitPressProgress extends ControlProgressBase
{
    private static final Texture PressTexture;
    private static final Texture PressSlot;
    
    protected ControlFruitPressProgress(final IWidget parent, final int x, final int y) {
        super(parent, x, y, 37, 69);
        this.addAttribute(Attribute.MOUSE_OVER);
        this.addSelfEventHandler(EventMouse.Down.class, event -> {
            if (event.getY() - event.getOrigin().getAbsolutePosition().yPos() > 52 + Math.round(16.0f * this.progress)) {
                final NBTTagCompound action = new NBTTagCompound();
                Window.get(this.getWidget()).sendClientAction("clear-fruit", action);
            }
            else {
                final NBTTagCompound action2 = new NBTTagCompound();
                Window.get(this.getWidget()).sendClientAction("fruitpress-click", action2);
            }
        });
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        CraftGUI.RENDER.texture(ControlFruitPressProgress.PressSlot, new Point(3, 52));
        final ContainerCraftGUI container = Window.get(this).getContainer();
        final IInventory inventory = Window.get(this).getInventory();
        final Slot slotFromInventory = container.func_75147_a(inventory, 1);
        if (slotFromInventory == null) {
            return;
        }
        final ItemStack input = slotFromInventory.func_75211_c();
        if (input.func_190926_b() || FruitPressRecipeManager.getOutput(input) == null) {
            return;
        }
        final FluidStack fluid = FruitPressRecipeManager.getOutput(input);
        RenderUtil.drawFluid(new Point(4, 52), fluid);
        RenderUtil.drawItem(new Point(4, 52), input);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderForeground(final int guiWidth, final int guiHeight) {
        GlStateManager.func_179147_l();
        CraftGUI.RENDER.texture(ControlFruitPressProgress.PressTexture, new Point(0, Math.round(16.0f * this.progress)));
    }
    
    static {
        PressTexture = new StandardTexture(6, 0, 24, 52, ExtraTreeTexture.GUI);
        PressSlot = new StandardTexture(9, 52, 34, 17, ExtraTreeTexture.GUI);
    }
}
