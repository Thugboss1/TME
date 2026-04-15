// 
// Decompiled by Procyon v0.6.0
// 

package binnie.design.gui;

import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.GlStateManager;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.gui.CraftGUI;
import binnie.core.util.I18N;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.gui.events.EventMouse;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.gui.ITooltip;
import java.util.Iterator;
import java.util.Map;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.controls.ControlText;
import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import binnie.design.api.IDesignCategory;
import java.util.HashMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.minecraft.Window;
import binnie.core.machines.TileEntityMachine;
import binnie.design.EnumDesign;
import binnie.design.api.DesignAPI;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.scroll.IControlScrollable;
import binnie.design.api.IDesign;
import binnie.core.gui.controls.core.IControlValue;
import binnie.core.gui.controls.core.Control;

public class ControlTileSelect extends Control implements IControlValue<IDesign>, IControlScrollable
{
    private IDesign value;
    private final float shownHeight;
    
    protected ControlTileSelect(final IWidget parent, final int x, final int y) {
        super(parent, x, y, 102, 20 * (DesignAPI.manager.getSortedDesigns().size() / 4) + 22);
        this.value = EnumDesign.Blank;
        this.shownHeight = 92.0f;
        this.refresh("");
    }
    
    @Override
    public float getPercentageIndex() {
        return 0.0f;
    }
    
    @Override
    public void setPercentageIndex(final float index) {
    }
    
    @Override
    public float getPercentageShown() {
        return 0.0f;
    }
    
    @Override
    public IDesign getValue() {
        return this.value;
    }
    
    @Override
    public void setValue(final IDesign value) {
        this.value = value;
    }
    
    @Override
    public void movePercentage(final float percentage) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onUpdateClient() {
        super.onUpdateClient();
        final TileEntityMachine tile = (TileEntityMachine)Window.get(this).getInventory();
        if (tile == null) {
            return;
        }
        final ComponentDesignerRecipe recipe = tile.getMachine().getComponent(ComponentDesignerRecipe.class);
        this.setValue(recipe.getDesign());
    }
    
    public void refresh(final String filterText) {
        this.deleteAllChildren();
        int cx = 2;
        int cy = 2;
        final Map<IDesignCategory, List<IDesign>> designs = new HashMap<IDesignCategory, List<IDesign>>();
        for (final IDesignCategory category : DesignAPI.manager.getAllDesignCategories()) {
            designs.put(category, new ArrayList<IDesign>());
            for (final IDesign tile : category.getDesigns()) {
                if (Objects.equals(filterText, "") || tile.getName().toLowerCase().contains(filterText)) {
                    designs.get(category).add(tile);
                }
            }
            if (designs.get(category).isEmpty()) {
                designs.remove(category);
            }
        }
        for (final IDesignCategory category : designs.keySet()) {
            cx = 2;
            new ControlText(this, new Point(cx, cy + 3), category.getName());
            cy += 16;
            for (final IDesign tile : designs.get(category)) {
                if (cx > 90) {
                    cx = 2;
                    cy += 20;
                }
                new ControlTile(this, cx, cy, tile);
                cx += 20;
            }
            cy += 20;
        }
        final int height = cy;
        this.setSize(new Point(this.getSize().xPos(), height));
    }
    
    @Override
    public float getMovementRange() {
        return 0.0f;
    }
    
    public static class ControlTile extends Control implements IControlValue<IDesign>, ITooltip
    {
        private IDesign value;
        
        protected ControlTile(final IWidget parent, final int x, final int y, final IDesign value) {
            super(parent, x, y, 18, 18);
            this.value = value;
            this.addAttribute(Attribute.MOUSE_OVER);
            this.addSelfEventHandler(EventMouse.Down.class, event -> {
                final TileEntityMachine tile = (TileEntityMachine)Window.get(this.getWidget()).getInventory();
                if (tile != null) {
                    final ComponentDesignerRecipe recipe = tile.getMachine().getComponent(ComponentDesignerRecipe.class);
                    final NBTTagCompound nbt = new NBTTagCompound();
                    nbt.func_74777_a("d", (short)DesignAPI.manager.getDesignIndex(this.getValue()));
                    Window.get(this.getWidget()).sendClientAction("design", nbt);
                }
            });
        }
        
        @Override
        public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
            tooltip.add(I18N.localise(new ResourceLocation("binniedesign", "gui.designer.pattern"), this.getValue().getName()));
        }
        
        @Override
        public IDesign getValue() {
            return this.value;
        }
        
        @Override
        public void setValue(final IDesign value) {
            this.value = value;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void onRenderBackground(final int guiWidth, final int guiHeight) {
            CraftGUI.RENDER.texture(CraftGUITexture.SLOT, Point.ZERO);
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void onRenderForeground(final int guiWidth, final int guiHeight) {
            final ItemStack image = ((WindowDesigner)this.getTopParent()).getDesignerType().getDisplayStack(this.getValue());
            RenderUtil.drawItem(new Point(1, 1), image);
            GlStateManager.func_179084_k();
            if (((IControlValue)this.getParent()).getValue() != this.getValue()) {
                if (Window.get(this).getMousedOverWidget() == this) {
                    RenderUtil.drawGradientRect(this.getArea().inset(1), 1157627903, 1157627903);
                }
                else {
                    RenderUtil.drawGradientRect(this.getArea().inset(1), -1433892728, -1433892728);
                }
            }
            GlStateManager.func_179147_l();
        }
    }
}
