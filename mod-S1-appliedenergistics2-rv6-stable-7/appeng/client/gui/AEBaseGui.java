// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fluids.Fluid;
import appeng.api.storage.data.IAEFluidStack;
import net.minecraft.world.World;
import appeng.container.slot.SlotRestrictedInput;
import appeng.container.slot.SlotInaccessible;
import appeng.container.slot.SlotDisabled;
import appeng.container.slot.AppEngCraftingSlot;
import appeng.container.slot.SlotOutput;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import appeng.fluids.container.slots.IMEFluidSlot;
import net.minecraftforge.items.SlotItemHandler;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Mouse;
import appeng.core.sync.packets.PacketSwapSlots;
import appeng.api.storage.data.IAEItemStack;
import java.util.concurrent.TimeUnit;
import appeng.client.me.SlotDisconnected;
import appeng.container.AEBaseContainer;
import org.lwjgl.input.Keyboard;
import appeng.container.slot.SlotCraftingTerm;
import appeng.core.AELog;
import appeng.container.slot.SlotPatternTerm;
import net.minecraft.client.Minecraft;
import net.minecraft.inventory.ClickType;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.network.NetworkHandler;
import appeng.core.sync.packets.PacketInventoryAction;
import appeng.helpers.InventoryAction;
import appeng.container.slot.SlotFake;
import java.io.IOException;
import appeng.container.slot.AppEngSlot;
import appeng.container.slot.IOptionalSlot;
import net.minecraft.util.text.TextFormatting;
import com.google.common.collect.Lists;
import java.util.Arrays;
import net.minecraft.entity.player.EntityPlayer;
import appeng.client.gui.widgets.ITooltip;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import appeng.client.me.SlotME;
import java.text.ParseException;
import java.text.DecimalFormat;
import net.minecraft.client.gui.GuiButton;
import com.google.common.base.Joiner;
import java.util.Collection;
import java.util.HashSet;
import java.util.ArrayList;
import net.minecraft.inventory.Container;
import appeng.client.gui.widgets.GuiCustomSlot;
import net.minecraft.item.ItemStack;
import com.google.common.base.Stopwatch;
import appeng.client.gui.widgets.GuiScrollbar;
import appeng.fluids.client.render.FluidStackSizeRenderer;
import appeng.client.render.StackSizeRenderer;
import net.minecraft.inventory.Slot;
import java.util.Set;
import appeng.client.me.InternalSlotME;
import java.util.List;
import net.minecraft.client.gui.inventory.GuiContainer;

public abstract class AEBaseGui extends GuiContainer
{
    private final List<InternalSlotME> meSlots;
    private final Set<Slot> drag_click;
    private final StackSizeRenderer stackSizeRenderer;
    private final FluidStackSizeRenderer fluidStackSizeRenderer;
    private GuiScrollbar myScrollBar;
    private boolean disableShiftClick;
    private Stopwatch dbl_clickTimer;
    private ItemStack dbl_whichItem;
    private Slot bl_clicked;
    protected final List<GuiCustomSlot> guiSlots;
    
    public AEBaseGui(final Container container) {
        super(container);
        this.meSlots = new ArrayList<InternalSlotME>();
        this.drag_click = new HashSet<Slot>();
        this.stackSizeRenderer = new StackSizeRenderer();
        this.fluidStackSizeRenderer = new FluidStackSizeRenderer();
        this.myScrollBar = null;
        this.disableShiftClick = false;
        this.dbl_clickTimer = Stopwatch.createStarted();
        this.dbl_whichItem = ItemStack.field_190927_a;
        this.guiSlots = new ArrayList<GuiCustomSlot>();
    }
    
    protected static String join(final Collection<String> toolTip, final String delimiter) {
        final Joiner joiner = Joiner.on(delimiter);
        return joiner.join((Iterable)toolTip);
    }
    
    protected int getQty(final GuiButton btn) {
        try {
            final DecimalFormat df = new DecimalFormat("+#;-#");
            return df.parse(btn.field_146126_j).intValue();
        }
        catch (final ParseException e) {
            return 0;
        }
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        final List<Slot> slots = this.getInventorySlots();
        final Iterator<Slot> i = slots.iterator();
        while (i.hasNext()) {
            if (i.next() instanceof SlotME) {
                i.remove();
            }
        }
        for (final InternalSlotME me : this.meSlots) {
            slots.add((Slot)new SlotME(me));
        }
    }
    
    private List<Slot> getInventorySlots() {
        return this.field_147002_h.field_75151_b;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)this.field_147003_i, (float)this.field_147009_r, 0.0f);
        GlStateManager.func_179126_j();
        for (final GuiCustomSlot c : this.guiSlots) {
            this.drawGuiSlot(c, mouseX, mouseY, partialTicks);
        }
        GlStateManager.func_179097_i();
        for (final GuiCustomSlot c : this.guiSlots) {
            this.drawTooltip(c, mouseX - this.field_147003_i, mouseY - this.field_147009_r);
        }
        GlStateManager.func_179121_F();
        this.func_191948_b(mouseX, mouseY);
        for (final Object c2 : this.field_146292_n) {
            if (c2 instanceof ITooltip) {
                this.drawTooltip((ITooltip)c2, mouseX, mouseY);
            }
        }
    }
    
    protected void drawGuiSlot(final GuiCustomSlot slot, final int mouseX, final int mouseY, final float partialTicks) {
        if (slot.isSlotEnabled()) {
            final int left = slot.xPos();
            final int top = slot.yPos();
            final int right = left + slot.getWidth();
            final int bottom = top + slot.getHeight();
            slot.drawContent(this.field_146297_k, mouseX, mouseY, partialTicks);
            if (this.func_146978_c(left, top, slot.getWidth(), slot.getHeight(), mouseX, mouseY) && slot.canClick((EntityPlayer)this.field_146297_k.field_71439_g)) {
                GlStateManager.func_179140_f();
                GlStateManager.func_179135_a(true, true, true, false);
                this.func_73733_a(left, top, right, bottom, -2130706433, -2130706433);
                GlStateManager.func_179135_a(true, true, true, true);
                GlStateManager.func_179145_e();
            }
        }
    }
    
    private void drawTooltip(final ITooltip tooltip, final int mouseX, final int mouseY) {
        final int x = tooltip.xPos();
        int y = tooltip.yPos();
        if (x < mouseX && x + tooltip.getWidth() > mouseX && tooltip.isVisible() && y < mouseY && y + tooltip.getHeight() > mouseY) {
            if (y < 15) {
                y = 15;
            }
            final String msg = tooltip.getMessage();
            if (msg != null) {
                this.drawTooltip(x + 11, y + 4, msg);
            }
        }
    }
    
    protected void drawTooltip(final int x, final int y, final String message) {
        final String[] lines = message.split("\n");
        this.drawTooltip(x, y, Arrays.asList(lines));
    }
    
    protected void drawTooltip(final int x, final int y, List<String> lines) {
        if (lines.isEmpty()) {
            return;
        }
        lines = Lists.newArrayList((Iterable)lines);
        lines.set(0, TextFormatting.WHITE + lines.get(0));
        for (int i = 1; i < lines.size(); ++i) {
            lines.set(i, TextFormatting.GRAY + lines.get(i));
        }
        this.drawHoveringText((List)lines, x, y, this.field_146289_q);
    }
    
    protected final void func_146979_b(final int x, final int y) {
        final int ox = this.field_147003_i;
        final int oy = this.field_147009_r;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.getScrollBar() != null) {
            this.getScrollBar().draw(this);
        }
        this.drawFG(ox, oy, x, y);
    }
    
    public abstract void drawFG(final int p0, final int p1, final int p2, final int p3);
    
    protected final void func_146976_a(final float f, final int x, final int y) {
        final int ox = this.field_147003_i;
        final int oy = this.field_147009_r;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.drawBG(ox, oy, x, y);
        final List<Slot> slots = this.getInventorySlots();
        for (final Slot slot : slots) {
            if (slot instanceof IOptionalSlot) {
                final IOptionalSlot optionalSlot = (IOptionalSlot)slot;
                if (!optionalSlot.isRenderDisabled()) {
                    continue;
                }
                final AppEngSlot aeSlot = (AppEngSlot)slot;
                if (aeSlot.isSlotEnabled()) {
                    this.func_73729_b(ox + aeSlot.field_75223_e - 1, oy + aeSlot.field_75221_f - 1, optionalSlot.getSourceX() - 1, optionalSlot.getSourceY() - 1, 18, 18);
                }
                else {
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.4f);
                    GlStateManager.func_179147_l();
                    this.func_73729_b(ox + aeSlot.field_75223_e - 1, oy + aeSlot.field_75221_f - 1, optionalSlot.getSourceX() - 1, optionalSlot.getSourceY() - 1, 18, 18);
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                }
            }
        }
        for (final GuiCustomSlot slot2 : this.guiSlots) {
            slot2.drawBackground(ox, oy);
        }
    }
    
    protected void func_73864_a(final int xCoord, final int yCoord, final int btn) throws IOException {
        this.drag_click.clear();
        if (btn == 1) {
            for (final Object o : this.field_146292_n) {
                final GuiButton guibutton = (GuiButton)o;
                if (guibutton.func_146116_c(this.field_146297_k, xCoord, yCoord)) {
                    super.func_73864_a(xCoord, yCoord, 0);
                    return;
                }
            }
        }
        for (final GuiCustomSlot slot : this.guiSlots) {
            if (this.func_146978_c(slot.xPos(), slot.yPos(), slot.getWidth(), slot.getHeight(), xCoord, yCoord) && slot.canClick((EntityPlayer)this.field_146297_k.field_71439_g)) {
                slot.slotClicked(this.field_146297_k.field_71439_g.field_71071_by.func_70445_o(), btn);
            }
        }
        if (this.getScrollBar() != null) {
            this.getScrollBar().click(this, xCoord - this.field_147003_i, yCoord - this.field_147009_r);
        }
        super.func_73864_a(xCoord, yCoord, btn);
    }
    
    protected void func_146273_a(final int x, final int y, final int c, final long d) {
        final Slot slot = this.getSlot(x, y);
        final ItemStack itemstack = this.field_146297_k.field_71439_g.field_71071_by.func_70445_o();
        if (this.getScrollBar() != null) {
            this.getScrollBar().click(this, x - this.field_147003_i, y - this.field_147009_r);
        }
        if (slot instanceof SlotFake && !itemstack.func_190926_b()) {
            this.drag_click.add(slot);
            if (this.drag_click.size() > 1) {
                for (final Slot dr : this.drag_click) {
                    final PacketInventoryAction p = new PacketInventoryAction((c == 0) ? InventoryAction.PICKUP_OR_SET_DOWN : InventoryAction.PLACE_SINGLE, dr.field_75222_d, 0L);
                    NetworkHandler.instance().sendToServer(p);
                }
            }
        }
        else {
            super.func_146273_a(x, y, c, d);
        }
    }
    
    protected void func_184098_a(final Slot slot, final int slotIdx, final int mouseButton, final ClickType clickType) {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (slot instanceof SlotFake) {
            final InventoryAction action = (mouseButton == 1) ? InventoryAction.SPLIT_OR_PLACE_SINGLE : InventoryAction.PICKUP_OR_SET_DOWN;
            if (this.drag_click.size() > 1) {
                return;
            }
            final PacketInventoryAction p = new PacketInventoryAction(action, slotIdx, 0L);
            NetworkHandler.instance().sendToServer(p);
        }
        else {
            if (slot instanceof SlotPatternTerm) {
                if (mouseButton == 6) {
                    return;
                }
                try {
                    NetworkHandler.instance().sendToServer(((SlotPatternTerm)slot).getRequest(func_146272_n()));
                }
                catch (final IOException e) {
                    AELog.debug(e);
                }
            }
            else if (slot instanceof SlotCraftingTerm) {
                if (mouseButton == 6) {
                    return;
                }
                InventoryAction action = null;
                if (func_146272_n()) {
                    action = InventoryAction.CRAFT_SHIFT;
                }
                else {
                    action = ((mouseButton == 1) ? InventoryAction.CRAFT_STACK : InventoryAction.CRAFT_ITEM);
                }
                final PacketInventoryAction p = new PacketInventoryAction(action, slotIdx, 0L);
                NetworkHandler.instance().sendToServer(p);
                return;
            }
            if (Keyboard.isKeyDown(57) && this.enableSpaceClicking()) {
                IAEItemStack stack = null;
                if (slot instanceof SlotME) {
                    stack = ((SlotME)slot).getAEStack();
                }
                int slotNum = this.getInventorySlots().size();
                if (!(slot instanceof SlotME) && slot != null) {
                    slotNum = slot.field_75222_d;
                }
                ((AEBaseContainer)this.field_147002_h).setTargetStack(stack);
                final PacketInventoryAction p2 = new PacketInventoryAction(InventoryAction.MOVE_REGION, slotNum, 0L);
                NetworkHandler.instance().sendToServer(p2);
                return;
            }
            if (slot instanceof SlotDisconnected) {
                InventoryAction action = null;
                switch (clickType) {
                    case PICKUP: {
                        action = ((mouseButton == 1) ? InventoryAction.SPLIT_OR_PLACE_SINGLE : InventoryAction.PICKUP_OR_SET_DOWN);
                        break;
                    }
                    case QUICK_MOVE: {
                        action = ((mouseButton == 1) ? InventoryAction.PICKUP_SINGLE : InventoryAction.SHIFT_CLICK);
                        break;
                    }
                    case CLONE: {
                        if (player.field_71075_bZ.field_75098_d) {
                            action = InventoryAction.CREATIVE_DUPLICATE;
                            break;
                        }
                        break;
                    }
                }
                if (action != null) {
                    final PacketInventoryAction p = new PacketInventoryAction(action, slot.getSlotIndex(), ((SlotDisconnected)slot).getSlot().getId());
                    NetworkHandler.instance().sendToServer(p);
                }
                return;
            }
            if (slot instanceof SlotME) {
                InventoryAction action = null;
                IAEItemStack stack2 = null;
                switch (clickType) {
                    case PICKUP: {
                        action = ((mouseButton == 1) ? InventoryAction.SPLIT_OR_PLACE_SINGLE : InventoryAction.PICKUP_OR_SET_DOWN);
                        stack2 = ((SlotME)slot).getAEStack();
                        if (stack2 != null && action == InventoryAction.PICKUP_OR_SET_DOWN && stack2.getStackSize() == 0L && player.field_71071_by.func_70445_o().func_190926_b()) {
                            action = InventoryAction.AUTO_CRAFT;
                            break;
                        }
                        break;
                    }
                    case QUICK_MOVE: {
                        action = ((mouseButton == 1) ? InventoryAction.PICKUP_SINGLE : InventoryAction.SHIFT_CLICK);
                        stack2 = ((SlotME)slot).getAEStack();
                        break;
                    }
                    case CLONE: {
                        stack2 = ((SlotME)slot).getAEStack();
                        if (stack2 != null && stack2.isCraftable()) {
                            action = InventoryAction.AUTO_CRAFT;
                            break;
                        }
                        if (player.field_71075_bZ.field_75098_d) {
                            final IAEItemStack slotItem = ((SlotME)slot).getAEStack();
                            if (slotItem != null) {
                                action = InventoryAction.CREATIVE_DUPLICATE;
                            }
                            break;
                        }
                        break;
                    }
                }
                if (action != null) {
                    ((AEBaseContainer)this.field_147002_h).setTargetStack(stack2);
                    final PacketInventoryAction p2 = new PacketInventoryAction(action, this.getInventorySlots().size(), 0L);
                    NetworkHandler.instance().sendToServer(p2);
                }
                return;
            }
            if (!this.disableShiftClick && func_146272_n() && mouseButton == 0) {
                this.disableShiftClick = true;
                if (this.dbl_whichItem.func_190926_b() || this.bl_clicked != slot || this.dbl_clickTimer.elapsed(TimeUnit.MILLISECONDS) > 250L) {
                    this.bl_clicked = slot;
                    this.dbl_clickTimer = Stopwatch.createStarted();
                    if (slot != null) {
                        this.dbl_whichItem = (slot.func_75216_d() ? slot.func_75211_c().func_77946_l() : ItemStack.field_190927_a);
                    }
                    else {
                        this.dbl_whichItem = ItemStack.field_190927_a;
                    }
                }
                else if (!this.dbl_whichItem.func_190926_b()) {
                    final List<Slot> slots = this.getInventorySlots();
                    for (final Slot inventorySlot : slots) {
                        if (inventorySlot != null && inventorySlot.func_82869_a((EntityPlayer)this.field_146297_k.field_71439_g) && inventorySlot.func_75216_d() && inventorySlot.isSameInventory(slot) && Container.func_94527_a(inventorySlot, this.dbl_whichItem, true)) {
                            this.func_184098_a(inventorySlot, inventorySlot.field_75222_d, 0, ClickType.QUICK_MOVE);
                        }
                    }
                    this.dbl_whichItem = ItemStack.field_190927_a;
                }
                this.disableShiftClick = false;
            }
            super.func_184098_a(slot, slotIdx, mouseButton, clickType);
        }
    }
    
    protected boolean func_146983_a(final int keyCode) {
        final Slot theSlot = this.getSlotUnderMouse();
        if (this.field_146297_k.field_71439_g.field_71071_by.func_70445_o().func_190926_b() && theSlot != null) {
            for (int j = 0; j < 9; ++j) {
                if (keyCode == this.field_146297_k.field_71474_y.field_151456_ac[j].func_151463_i()) {
                    final List<Slot> slots = this.getInventorySlots();
                    for (final Slot s : slots) {
                        if (s.getSlotIndex() == j && s.field_75224_c == ((AEBaseContainer)this.field_147002_h).getPlayerInv() && !s.func_82869_a(((AEBaseContainer)this.field_147002_h).getPlayerInv().field_70458_d)) {
                            return false;
                        }
                    }
                    if (theSlot.func_75219_a() == 64) {
                        this.func_184098_a(theSlot, theSlot.field_75222_d, j, ClickType.SWAP);
                        return true;
                    }
                    for (final Slot s : slots) {
                        if (s.getSlotIndex() == j && s.field_75224_c == ((AEBaseContainer)this.field_147002_h).getPlayerInv()) {
                            NetworkHandler.instance().sendToServer(new PacketSwapSlots(s.field_75222_d, theSlot.field_75222_d));
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
    
    public void func_146281_b() {
        super.func_146281_b();
    }
    
    protected Slot getSlot(final int mouseX, final int mouseY) {
        final List<Slot> slots = this.getInventorySlots();
        for (final Slot slot : slots) {
            if (this.func_146978_c(slot.field_75223_e, slot.field_75221_f, 16, 16, mouseX, mouseY)) {
                return slot;
            }
        }
        return null;
    }
    
    public abstract void drawBG(final int p0, final int p1, final int p2, final int p3);
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        final int i = Mouse.getEventDWheel();
        if (i != 0 && func_146272_n()) {
            final int x = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c;
            final int y = this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1;
            this.mouseWheelEvent(x, y, i / Math.abs(i));
        }
        else if (i != 0 && this.getScrollBar() != null) {
            this.getScrollBar().wheel(i);
        }
    }
    
    private void mouseWheelEvent(final int x, final int y, final int wheel) {
        final Slot slot = this.getSlot(x, y);
        if (slot instanceof SlotME) {
            final IAEItemStack item = ((SlotME)slot).getAEStack();
            if (item != null) {
                ((AEBaseContainer)this.field_147002_h).setTargetStack(item);
                final InventoryAction direction = (wheel > 0) ? InventoryAction.ROLL_DOWN : InventoryAction.ROLL_UP;
                final int times = Math.abs(wheel);
                final int inventorySize = this.getInventorySlots().size();
                for (int h = 0; h < times; ++h) {
                    final PacketInventoryAction p = new PacketInventoryAction(direction, inventorySize, 0L);
                    NetworkHandler.instance().sendToServer(p);
                }
            }
        }
    }
    
    protected boolean enableSpaceClicking() {
        return true;
    }
    
    public void bindTexture(final String base, final String file) {
        final ResourceLocation loc = new ResourceLocation(base, "textures/" + file);
        this.field_146297_k.func_110434_K().func_110577_a(loc);
    }
    
    protected void drawItem(final int x, final int y, final ItemStack is) {
        this.field_73735_i = 100.0f;
        this.field_146296_j.field_77023_b = 100.0f;
        RenderHelper.func_74520_c();
        GlStateManager.func_179126_j();
        this.field_146296_j.func_180450_b(is, x, y);
        GlStateManager.func_179097_i();
        this.field_146296_j.field_77023_b = 0.0f;
        this.field_73735_i = 0.0f;
    }
    
    protected String getGuiDisplayName(final String in) {
        return this.hasCustomInventoryName() ? this.getInventoryName() : in;
    }
    
    private boolean hasCustomInventoryName() {
        return this.field_147002_h instanceof AEBaseContainer && ((AEBaseContainer)this.field_147002_h).getCustomName() != null;
    }
    
    private String getInventoryName() {
        return ((AEBaseContainer)this.field_147002_h).getCustomName();
    }
    
    public void func_146977_a(final Slot s) {
        if (s instanceof SlotME) {
            try {
                this.field_73735_i = 100.0f;
                this.field_146296_j.field_77023_b = 100.0f;
                if (!this.isPowered()) {
                    func_73734_a(s.field_75223_e, s.field_75221_f, 16 + s.field_75223_e, 16 + s.field_75221_f, 1712394513);
                }
                this.field_73735_i = 0.0f;
                this.field_146296_j.field_77023_b = 0.0f;
                super.func_146977_a((Slot)new Size1Slot((SlotItemHandler)s));
                this.stackSizeRenderer.renderStackSize(this.field_146289_q, ((SlotME)s).getAEStack(), s.field_75223_e, s.field_75221_f);
            }
            catch (final Exception err) {
                AELog.warn("[AppEng] AE prevented crash while drawing slot: " + err.toString(), new Object[0]);
            }
            return;
        }
        if (s instanceof IMEFluidSlot && ((IMEFluidSlot)s).shouldRenderAsFluid()) {
            final IMEFluidSlot slot = (IMEFluidSlot)s;
            final IAEFluidStack fs = slot.getAEFluidStack();
            if (fs != null && this.isPowered()) {
                GlStateManager.func_179140_f();
                GlStateManager.func_179084_k();
                final Fluid fluid = fs.getFluid();
                Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
                final TextureAtlasSprite sprite = Minecraft.func_71410_x().func_147117_R().func_110572_b(fluid.getStill().toString());
                final float red = (fluid.getColor() >> 16 & 0xFF) / 255.0f;
                final float green = (fluid.getColor() >> 8 & 0xFF) / 255.0f;
                final float blue = (fluid.getColor() & 0xFF) / 255.0f;
                GlStateManager.func_179124_c(red, green, blue);
                this.func_175175_a(s.field_75223_e, s.field_75221_f, sprite, 16, 16);
                GlStateManager.func_179145_e();
                GlStateManager.func_179147_l();
                this.fluidStackSizeRenderer.renderStackSize(this.field_146289_q, fs, s.field_75223_e, s.field_75221_f);
            }
            else if (!this.isPowered()) {
                func_73734_a(s.field_75223_e, s.field_75221_f, 16 + s.field_75223_e, 16 + s.field_75221_f, 1712394513);
            }
            return;
        }
        try {
            final ItemStack is = s.func_75211_c();
            if (s instanceof AppEngSlot && (((AppEngSlot)s).renderIconWithItem() || is.func_190926_b()) && ((AppEngSlot)s).shouldDisplay()) {
                final AppEngSlot aes = (AppEngSlot)s;
                if (aes.getIcon() >= 0) {
                    this.bindTexture("guis/states.png");
                    try {
                        final int uv_y = (int)Math.floor(aes.getIcon() / 16);
                        final int uv_x = aes.getIcon() - uv_y * 16;
                        GlStateManager.func_179147_l();
                        GlStateManager.func_179140_f();
                        GlStateManager.func_179098_w();
                        GlStateManager.func_179112_b(770, 771);
                        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                        final float par1 = (float)aes.field_75223_e;
                        final float par2 = (float)aes.field_75221_f;
                        final float par3 = (float)(uv_x * 16);
                        final float par4 = (float)(uv_y * 16);
                        final Tessellator tessellator = Tessellator.func_178181_a();
                        final BufferBuilder vb = tessellator.func_178180_c();
                        vb.func_181668_a(7, DefaultVertexFormats.field_181709_i);
                        final float f1 = 0.00390625f;
                        final float f2 = 0.00390625f;
                        final float par5 = 16.0f;
                        vb.func_181662_b((double)(par1 + 0.0f), (double)(par2 + 16.0f), (double)this.field_73735_i).func_187315_a((double)((par3 + 0.0f) * 0.00390625f), (double)((par4 + 16.0f) * 0.00390625f)).func_181666_a(1.0f, 1.0f, 1.0f, aes.getOpacityOfIcon()).func_181675_d();
                        final float par6 = 16.0f;
                        vb.func_181662_b((double)(par1 + 16.0f), (double)(par2 + 16.0f), (double)this.field_73735_i).func_187315_a((double)((par3 + 16.0f) * 0.00390625f), (double)((par4 + 16.0f) * 0.00390625f)).func_181666_a(1.0f, 1.0f, 1.0f, aes.getOpacityOfIcon()).func_181675_d();
                        vb.func_181662_b((double)(par1 + 16.0f), (double)(par2 + 0.0f), (double)this.field_73735_i).func_187315_a((double)((par3 + 16.0f) * 0.00390625f), (double)((par4 + 0.0f) * 0.00390625f)).func_181666_a(1.0f, 1.0f, 1.0f, aes.getOpacityOfIcon()).func_181675_d();
                        vb.func_181662_b((double)(par1 + 0.0f), (double)(par2 + 0.0f), (double)this.field_73735_i).func_187315_a((double)((par3 + 0.0f) * 0.00390625f), (double)((par4 + 0.0f) * 0.00390625f)).func_181666_a(1.0f, 1.0f, 1.0f, aes.getOpacityOfIcon()).func_181675_d();
                        tessellator.func_78381_a();
                    }
                    catch (final Exception ex) {}
                }
            }
            if (!is.func_190926_b() && s instanceof AppEngSlot) {
                if (((AppEngSlot)s).getIsValid() == AppEngSlot.hasCalculatedValidness.NotAvailable) {
                    boolean isValid = s.func_75214_a(is) || s instanceof SlotOutput || s instanceof AppEngCraftingSlot || s instanceof SlotDisabled || s instanceof SlotInaccessible || s instanceof SlotFake || s instanceof SlotRestrictedInput || s instanceof SlotDisconnected;
                    if (isValid && s instanceof SlotRestrictedInput) {
                        try {
                            isValid = ((SlotRestrictedInput)s).isValid(is, (World)this.field_146297_k.field_71441_e);
                        }
                        catch (final Exception err2) {
                            AELog.debug(err2);
                        }
                    }
                    ((AppEngSlot)s).setIsValid(isValid ? AppEngSlot.hasCalculatedValidness.Valid : AppEngSlot.hasCalculatedValidness.Invalid);
                }
                if (((AppEngSlot)s).getIsValid() == AppEngSlot.hasCalculatedValidness.Invalid) {
                    this.field_73735_i = 100.0f;
                    this.field_146296_j.field_77023_b = 100.0f;
                    GlStateManager.func_179140_f();
                    func_73734_a(s.field_75223_e, s.field_75221_f, 16 + s.field_75223_e, 16 + s.field_75221_f, 1728013926);
                    GlStateManager.func_179145_e();
                    this.field_73735_i = 0.0f;
                    this.field_146296_j.field_77023_b = 0.0f;
                }
            }
            if (s instanceof AppEngSlot) {
                ((AppEngSlot)s).setDisplay(true);
                super.func_146977_a(s);
            }
            else {
                super.func_146977_a(s);
            }
        }
        catch (final Exception err) {
            AELog.warn("[AppEng] AE prevented crash while drawing slot: " + err.toString(), new Object[0]);
            super.func_146977_a(s);
        }
    }
    
    protected boolean isPowered() {
        return true;
    }
    
    public void bindTexture(final String file) {
        final ResourceLocation loc = new ResourceLocation("appliedenergistics2", "textures/" + file);
        this.field_146297_k.func_110434_K().func_110577_a(loc);
    }
    
    protected GuiScrollbar getScrollBar() {
        return this.myScrollBar;
    }
    
    protected void setScrollBar(final GuiScrollbar myScrollBar) {
        this.myScrollBar = myScrollBar;
    }
    
    protected List<InternalSlotME> getMeSlots() {
        return this.meSlots;
    }
}
