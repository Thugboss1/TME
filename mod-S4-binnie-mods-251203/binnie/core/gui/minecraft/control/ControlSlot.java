// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.minecraft.control;

import binnie.core.gui.minecraft.InventoryType;
import java.util.EnumMap;
import javax.annotation.Nullable;
import binnie.core.gui.minecraft.CustomSlot;
import net.minecraft.util.EnumFacing;
import java.util.Collection;
import net.minecraft.entity.player.InventoryPlayer;
import binnie.core.gui.minecraft.WindowInventory;
import binnie.core.util.I18N;
import binnie.core.machines.inventory.MachineSide;
import binnie.core.ModId;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import java.util.Iterator;
import binnie.core.api.gui.IArea;
import binnie.core.gui.geometry.Area;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import binnie.core.machines.inventory.SlotValidator;
import binnie.core.machines.inventory.InventorySlot;
import binnie.core.gui.renderer.RenderUtil;
import net.minecraft.client.renderer.GlStateManager;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.gui.CraftGUI;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.Minecraft;
import binnie.core.gui.minecraft.GuiCraftGUI;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.inventory.ClickType;
import binnie.core.gui.minecraft.Window;
import binnie.core.gui.events.EventMouse;
import binnie.core.api.gui.IWidget;
import net.minecraft.inventory.Slot;
import java.util.List;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ControlSlot extends ControlSlotBase
{
    public static final Map<EnumHighlighting, List<Integer>> highlighting;
    public static boolean shiftClickActive;
    public final Slot slot;
    
    public ControlSlot(final IWidget parent, final int x, final int y, final Slot slot) {
        super(parent, x, y);
        this.slot = slot;
        this.addSelfEventHandler(EventMouse.Down.class, event -> {
            final Window superParent = (Window)this.getTopParent();
            final GuiCraftGUI superParentGui = superParent.getGui();
            final Minecraft mc = superParentGui.getMinecraft();
            final PlayerControllerMP playerController = mc.field_71442_b;
            final int windowId = superParent.getContainer().field_75152_c;
            final int slotNumber = this.slot.field_75222_d;
            final int button = event.getButton();
            Window.get(this.getWidget()).getGui();
            if (playerController != null) {
                final boolean clone = mc.field_71474_y.field_74322_I.isActiveAndMatches(button - 100);
                ClickType clickType;
                if (clone) {
                    clickType = ClickType.CLONE;
                }
                else if (GuiScreen.func_146272_n()) {
                    clickType = ClickType.QUICK_MOVE;
                }
                else {
                    clickType = ClickType.PICKUP;
                }
                playerController.func_187098_a(windowId, slotNumber, button, clickType, (EntityPlayer)mc.field_71439_g);
            }
        });
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        CraftGUI.RENDER.texture(CraftGUITexture.SLOT, Point.ZERO);
        final InventorySlot islot = this.getInventorySlot();
        if (islot != null) {
            final SlotValidator validator = islot.getValidator();
            if (validator != null) {
                final TextureAtlasSprite icon = validator.getIcon(!islot.getInputSides().isEmpty());
                if (icon != null && icon != Minecraft.func_71410_x().func_147117_R().func_174944_f()) {
                    GlStateManager.func_179147_l();
                    RenderUtil.drawSprite(new Point(1, 1), icon);
                    GlStateManager.func_179084_k();
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderForeground(final int guiWidth, final int guiHeight) {
        boolean highlighted = false;
        for (final Map.Entry<EnumHighlighting, List<Integer>> highlight : ControlSlot.highlighting.entrySet()) {
            if (highlight.getKey() == EnumHighlighting.SHIFT_CLICK && !ControlSlot.shiftClickActive) {
                continue;
            }
            if (highlighted) {
                continue;
            }
            if (!highlight.getValue().contains(this.slot.field_75222_d)) {
                continue;
            }
            highlighted = true;
            final int c = -1442840576 + Math.min(highlight.getKey().getColour(), 16777215);
            GlStateManager.func_179084_k();
            GlStateManager.func_179097_i();
            RenderUtil.drawGradientRect(new Area(1, 1, 16, 16), c, c);
            GlStateManager.func_179147_l();
            GlStateManager.func_179126_j();
        }
        if (!highlighted && this.getTopParent().getMousedOverWidget() == this) {
            final GuiCraftGUI gui = Window.get(this).getGui();
            GlStateManager.func_179084_k();
            GlStateManager.func_179097_i();
            if (!gui.getDraggedItem().func_190926_b() && !this.slot.func_75214_a(gui.getDraggedItem())) {
                RenderUtil.drawGradientRect(new Area(1, 1, 16, 16), -1426089575, -1426089575);
            }
            else {
                RenderUtil.drawGradientRect(new Area(1, 1, 16, 16), -2130706433, -2130706433);
            }
            GlStateManager.func_179147_l();
            GlStateManager.func_179126_j();
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderOverlay() {
        boolean highlighted = false;
        for (final Map.Entry<EnumHighlighting, List<Integer>> highlight : ControlSlot.highlighting.entrySet()) {
            if (highlight.getKey() == EnumHighlighting.SHIFT_CLICK && !ControlSlot.shiftClickActive) {
                continue;
            }
            if (highlighted) {
                continue;
            }
            if (!highlight.getValue().contains(this.slot.field_75222_d)) {
                continue;
            }
            highlighted = true;
            final int c = highlight.getKey().getColour();
            IArea area = this.getArea();
            if (this.getParent() instanceof ControlSlotArray || this.getParent() instanceof ControlPlayerInventory) {
                area = this.getParent().getArea();
                area.setPosition(Point.ZERO.sub(this.getPosition()));
            }
            RenderUtil.setColour(c);
            CraftGUI.RENDER.texture(CraftGUITexture.OUTLINE, area.outset(1));
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onUpdateClient() {
        super.onUpdateClient();
        if (this.isMouseOver() && GuiScreen.func_146272_n()) {
            Window.get(this).getContainer().setMouseOverSlot(this.slot);
            ControlSlot.shiftClickActive = true;
        }
        if (Window.get(this).getGui().isHelpMode() && this.isMouseOver()) {
            for (final ControlSlot slot2 : this.getControlSlots()) {
                ControlSlot.highlighting.get(EnumHighlighting.HELP).add(slot2.slot.field_75222_d);
            }
        }
    }
    
    private List<ControlSlot> getControlSlots() {
        final List<ControlSlot> slots = new ArrayList<ControlSlot>();
        if (this.getParent() instanceof ControlSlotArray || this.getParent() instanceof ControlPlayerInventory) {
            for (final IWidget child : this.getParent().getChildren()) {
                slots.add((ControlSlot)child);
            }
        }
        else {
            slots.add(this);
        }
        return slots;
    }
    
    @Override
    public ItemStack getItemStack() {
        return this.slot.func_75211_c();
    }
    
    @Override
    public void getHelpTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        final InventorySlot slot = this.getInventorySlot();
        if (slot != null) {
            tooltip.add(slot.getName());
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
                    tooltip.add(TextFormatting.GRAY + I18N.localise(ModId.CORE, "gui.slot.pickup.only", new Object[0]));
                }
            }
        }
        else if (this.slot.field_75224_c instanceof WindowInventory) {
            if (tooltipFlag.func_194127_a()) {
                final SlotValidator s = ((WindowInventory)this.slot.field_75224_c).getValidator(this.slot.getSlotIndex());
                tooltip.add("Accepts: " + ((s == null) ? "Any Item" : s.getTooltip()));
            }
        }
        else if (this.slot.field_75224_c instanceof InventoryPlayer && tooltipFlag.func_194127_a()) {
            tooltip.add(I18N.localise(ModId.CORE, "gui.slot.player.inventory", new Object[0]));
        }
    }
    
    @Nullable
    public InventorySlot getInventorySlot() {
        if (this.slot instanceof CustomSlot) {
            final CustomSlot customSlot = (CustomSlot)this.slot;
            return customSlot.getInventorySlot();
        }
        return null;
    }
    
    static {
        highlighting = new EnumMap<EnumHighlighting, List<Integer>>(EnumHighlighting.class);
        for (final EnumHighlighting h : EnumHighlighting.values()) {
            ControlSlot.highlighting.put(h, new ArrayList<Integer>());
        }
    }
    
    public static class Builder
    {
        private final IWidget parent;
        private final int x;
        private final int y;
        
        public Builder(final IWidget parent, final int x, final int y) {
            this.parent = parent;
            this.x = x;
            this.y = y;
        }
        
        public ControlSlot assign(final int index) {
            return this.assign(InventoryType.MACHINE, index);
        }
        
        public ControlSlot assign(final InventoryType inventory, final int index) {
            final Slot slot = ((Window)this.parent.getTopParent()).getContainer().createClientSlot(inventory, index);
            return new ControlSlot(this.parent, this.x, this.y, slot);
        }
    }
}
