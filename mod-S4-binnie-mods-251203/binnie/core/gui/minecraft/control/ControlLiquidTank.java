// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.minecraft.control;

import java.util.ArrayList;
import javax.annotation.Nullable;
import binnie.core.machines.Machine;
import binnie.core.machines.power.ITankMachine;
import net.minecraft.util.EnumFacing;
import java.util.Collection;
import java.text.NumberFormat;
import binnie.core.machines.inventory.TankSlot;
import binnie.core.machines.inventory.MachineSide;
import net.minecraft.util.text.TextFormatting;
import binnie.core.ModId;
import binnie.core.util.I18N;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fluids.Fluid;
import binnie.core.gui.minecraft.GuiCraftGUI;
import net.minecraft.client.renderer.texture.TextureMap;
import binnie.core.BinnieCore;
import org.lwjgl.opengl.GL11;
import binnie.core.api.gui.IArea;
import binnie.core.gui.geometry.Area;
import net.minecraft.client.renderer.GlStateManager;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.gui.minecraft.MinecraftTooltip;
import binnie.core.gui.Tooltip;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.gui.CraftGUI;
import binnie.core.machines.power.TankInfo;
import binnie.core.gui.minecraft.Window;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.gui.events.EventMouse;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import java.util.List;
import binnie.core.gui.ITooltip;
import binnie.core.gui.controls.core.Control;

public class ControlLiquidTank extends Control implements ITooltip
{
    public static final List<Integer> tankError;
    private int tankID;
    private boolean horizontal;
    
    public ControlLiquidTank(final IWidget parent, final int x, final int y, final int tankID) {
        this(parent, x, y, tankID, false);
    }
    
    public ControlLiquidTank(final IWidget parent, final int x, final int y, final int tankID, final boolean horizontal) {
        super(parent, x, y, horizontal ? 60 : 18, horizontal ? 18 : 60);
        this.tankID = tankID;
        this.horizontal = false;
        this.horizontal = horizontal;
        this.addAttribute(Attribute.MOUSE_OVER);
        this.addSelfEventHandler(EventMouse.Down.class, event -> {
            if (event.getButton() == 0) {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74774_a("id", (byte)this.tankID);
                Window.get(this.getWidget()).sendClientAction("tank-click", nbt);
            }
        });
    }
    
    private TankInfo getTank() {
        return Window.get(this).getContainer().getTankInfo(this.tankID);
    }
    
    public boolean isTankValid() {
        return !this.getTank().isEmpty();
    }
    
    public int getTankCapacity() {
        return (int)this.getTank().getCapacity();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        CraftGUI.RENDER.texture(this.horizontal ? CraftGUITexture.HORIZONTAL_LIQUID_TANK : CraftGUITexture.LIQUID_TANK, Point.ZERO);
        final GuiCraftGUI gui = Window.get(this).getGui();
        if (this.isMouseOver() && gui.isHelpMode()) {
            final int c = -1442840576 + MinecraftTooltip.getOutline(Tooltip.Type.HELP);
            RenderUtil.drawGradientRect(this.getArea().inset(1), c, c);
        }
        else if (ControlLiquidTank.tankError.contains(this.tankID)) {
            final int c = -1442840576 + MinecraftTooltip.getOutline(MinecraftTooltip.Type.ERROR);
            RenderUtil.drawGradientRect(this.getArea().inset(1), c, c);
        }
        else if (this.getTopParent().getMousedOverWidget() == this) {
            if (!gui.getDraggedItem().func_190926_b()) {
                RenderUtil.drawGradientRect(this.getArea().inset(1), -1426089575, -1426089575);
            }
            else {
                RenderUtil.drawGradientRect(this.getArea().inset(1), -2130706433, -2130706433);
            }
        }
        if (this.isTankValid()) {
            final int height = this.horizontal ? 16 : 58;
            final int squaled = Math.round(height * (this.getTank().getAmount() / this.getTank().getCapacity()));
            final int yPos = height + 1;
            final Fluid fluid = this.getTank().getLiquid().getFluid();
            final int hex = fluid.getColor(this.getTank().getLiquid());
            final int r = (hex & 0xFF0000) >> 16;
            final int g = (hex & 0xFF00) >> 8;
            final int b = hex & 0xFF;
            GlStateManager.func_179131_c(r / 255.0f, g / 255.0f, b / 255.0f, 1.0f);
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            final IPoint pos = this.getAbsolutePosition();
            final IPoint offset = new Point(0, height - squaled);
            final IArea limited = this.getArea().inset(1);
            if (this.horizontal) {
                limited.setSize(new Point(limited.width() - 1, limited.height()));
            }
            CraftGUI.RENDER.limitArea(new Area(limited.pos().add(pos).add(offset), limited.size().sub(offset)), guiWidth, guiHeight);
            GL11.glEnable(3089);
            BinnieCore.getBinnieProxy().bindTexture(TextureMap.field_110575_b);
            for (int y = 0; y < height; y += 16) {
                for (int x = 0; x < (this.horizontal ? 58 : 16); x += 16) {
                    final TextureAtlasSprite icon = BinnieCore.getBinnieProxy().getTextureAtlasSprite(fluid.getStill());
                    RenderUtil.drawSprite(new Point(1 + x, 1 + y), icon);
                }
            }
            GL11.glDisable(3089);
            GlStateManager.func_179084_k();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderForeground(final int guiWidth, final int guiHeight) {
        CraftGUI.RENDER.texture(this.horizontal ? CraftGUITexture.HORIZONTAL_LIQUID_TANK_OVERLAY : CraftGUITexture.LIQUID_TANK_OVERLAY, Point.ZERO);
        final GuiCraftGUI gui = Window.get(this).getGui();
        if (this.isMouseOver() && gui.isHelpMode()) {
            final IArea area = this.getArea();
            RenderUtil.setColour(MinecraftTooltip.getOutline(Tooltip.Type.HELP));
            CraftGUI.RENDER.texture(CraftGUITexture.OUTLINE, area.outset(1));
        }
        if (ControlLiquidTank.tankError.contains(this.tankID)) {
            final IArea area = this.getArea();
            RenderUtil.setColour(MinecraftTooltip.getOutline(MinecraftTooltip.Type.ERROR));
            CraftGUI.RENDER.texture(CraftGUITexture.OUTLINE, area.outset(1));
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getHelpTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        if (this.getTankSlot() != null) {
            final TankSlot slot = this.getTankSlot();
            tooltip.add(slot.getName());
            final NumberFormat numberFormat = I18N.getNumberFormat();
            tooltip.add(I18N.localise(ModId.CORE, "gui.tank.capacity", numberFormat.format(this.getTankCapacity())));
            if (tooltipFlag.func_194127_a()) {
                final Collection<EnumFacing> inputSides = slot.getInputSides();
                if (inputSides.size() > 0) {
                    tooltip.add(TextFormatting.GRAY + I18N.localise(ModId.CORE, "gui.side.insert", MachineSide.asString(inputSides)));
                }
                final Collection<EnumFacing> outputSides = slot.getOutputSides();
                if (outputSides.size() > 0) {
                    tooltip.add(TextFormatting.GRAY + I18N.localise(ModId.CORE, "gui.side.extract", MachineSide.asString(outputSides)));
                }
                if (slot.isReadOnly()) {
                    tooltip.add(TextFormatting.GRAY + I18N.localise(ModId.CORE, "gui.tank.output", new Object[0]));
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        if (this.isTankValid()) {
            final NumberFormat numberFormat = I18N.getNumberFormat();
            final NumberFormat percentFormat = I18N.getPercentFormat();
            final float percentage = this.getTank().getAmount() / this.getTankCapacity();
            tooltip.add(this.getTank().getName());
            final String percentFull = percentFormat.format(percentage);
            tooltip.add(I18N.localise(ModId.CORE, "gui.tank.percent.full", percentFull));
            final String tankAmount = numberFormat.format((int)this.getTank().getAmount());
            tooltip.add(I18N.localise(ModId.CORE, "gui.tank.amount", tankAmount));
            return;
        }
        tooltip.add("Empty");
    }
    
    @Nullable
    private TankSlot getTankSlot() {
        final ITankMachine tank = Machine.getInterface(ITankMachine.class, Window.get(this).getInventory());
        return (tank != null) ? tank.getTankSlot(this.tankID) : null;
    }
    
    @Nullable
    @Override
    public Object getIngredient() {
        return this.getTank().getLiquid();
    }
    
    @Override
    public boolean showBasicHelpTooltipsByDefault() {
        return this.getIngredient() == null;
    }
    
    static {
        tankError = new ArrayList<Integer>();
    }
}
