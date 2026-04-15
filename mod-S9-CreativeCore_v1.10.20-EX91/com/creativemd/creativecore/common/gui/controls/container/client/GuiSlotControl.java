// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.container.client;

import com.creativemd.creativecore.common.gui.client.style.ColoredDisplayStyle;
import com.creativemd.creativecore.common.gui.client.style.DisplayStyle;
import com.creativemd.creativecore.common.gui.client.style.TextureDisplayStyle;
import net.minecraft.util.math.MathHelper;
import net.minecraft.inventory.Container;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import com.mojang.realmsclient.gui.ChatFormatting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import java.util.ArrayList;
import java.util.List;
import com.creativemd.creativecore.common.slots.SlotInput;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import net.minecraft.item.ItemStack;
import com.creativemd.creativecore.common.gui.controls.container.SlotControl;
import com.creativemd.creativecore.common.gui.client.style.Style;
import com.creativemd.creativecore.common.gui.GuiControl;

public class GuiSlotControl extends GuiControl
{
    public static Style slotStyle;
    public SlotControl slot;
    public ItemStack dragged;
    public boolean isRightClick;
    public GuiSlotControl startSlot;
    public int[] stackSize;
    public int index;
    
    public GuiSlotControl(final int x, final int y, final SlotControl slot) {
        super(slot.slot.field_75224_c.func_70005_c_() + slot.slot.field_75222_d, x, y, 14, 14);
        this.dragged = null;
        this.isRightClick = false;
        this.startSlot = null;
        this.stackSize = null;
        this.index = -1;
        this.slot = slot;
        this.width -= this.marginWidth;
        this.height -= this.marginWidth;
        this.marginWidth = 0;
    }
    
    @Override
    public Style getDefaultStyle() {
        return GuiSlotControl.slotStyle;
    }
    
    protected ItemStack getStackToRender() {
        return this.slot.slot.func_75211_c();
    }
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height) {
        if (this.isDragged()) {
            style.getMouseOverBackground(this).renderStyle(helper, width, height);
        }
        ItemStack stack = this.getStackToRender();
        ItemStack newStack = null;
        if (this.isDragged() && this.stackSize.length > 1) {
            this.updateHandStack();
            newStack = this.getItemStackByIndex(this.index);
        }
        else if (this.startSlot != null) {
            this.updateStackSize();
            newStack = this.startSlot.getItemStackByIndex(this.index);
        }
        if (newStack != null) {
            if (stack != null) {
                newStack.func_190917_f(stack.func_190916_E());
            }
            stack = newStack;
        }
        if (this.slot.slot instanceof SlotInput) {
            ItemStack backgroundStack = null;
            if (((SlotInput)this.slot.slot).input != null) {
                backgroundStack = ((SlotInput)this.slot.slot).input.getItemStack(1);
            }
            if (backgroundStack != null && !backgroundStack.func_190926_b()) {
                try {
                    helper.drawItemStackAndOverlay(backgroundStack, 0, 0, 16, 16);
                }
                catch (final Exception e) {
                    helper.font.func_78276_b("X", 0, 0, -1);
                }
            }
        }
        if (stack != null && !stack.func_190926_b()) {
            try {
                helper.drawItemStackAndOverlay(stack, 0, 0, 16, 16);
            }
            catch (final Exception e2) {
                helper.font.func_78276_b("X", 0, 0, -1);
            }
        }
    }
    
    @Override
    public List<String> getTooltip() {
        if (this.slot.slot.func_75216_d() && this.getPlayer().field_71071_by.func_70445_o().func_190926_b()) {
            return getTooltip(this.slot.slot.func_75211_c());
        }
        return null;
    }
    
    public static List<String> getTooltip(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        final List<String> tips = new ArrayList<String>();
        List<String> list = null;
        try {
            list = stack.func_82840_a((EntityPlayer)GuiSlotControl.mc.field_71439_g, (ITooltipFlag)(GuiSlotControl.mc.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
            for (int k = 0; k < list.size(); ++k) {
                if (k == 0) {
                    list.set(k, stack.func_77953_t().field_77937_e + list.get(k));
                }
                else {
                    list.set(k, ChatFormatting.GRAY + list.get(k));
                }
                tips.add(list.get(k));
            }
        }
        catch (final Exception e) {
            try {
                tips.add(((ResourceLocation)Item.field_150901_e.func_177774_c((Object)stack.func_77973_b())).toString());
                tips.add("Damage: " + stack.func_77952_i());
                tips.add("NBT: " + (stack.func_77942_o() ? "null" : stack.func_77978_p().toString()));
            }
            catch (final Exception e2) {
                tips.add("<ERRORED>");
            }
        }
        return tips;
    }
    
    @Override
    public boolean onKeyPressed(final char character, final int key) {
        if (key == GuiSlotControl.mc.field_71474_y.field_74316_C.func_151463_i() && this.isMouseOver()) {
            final NBTTagCompound nbt = new NBTTagCompound();
            nbt.func_74757_a("ctrl", GuiScreen.func_146271_m());
            nbt.func_74768_a("type", 2);
            this.slot.sendPacket(nbt);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean mouseScrolled(final int posX, final int posY, final int scrolled) {
        if (!GuiContainer.func_146272_n()) {
            return false;
        }
        this.sendClickedPacket(3, scrolled);
        return true;
    }
    
    public void sendClickedPacket(final int button, final int scrolled) {
        final NBTTagCompound nbt = new NBTTagCompound();
        nbt.func_74768_a("button", button);
        final boolean shift = GuiScreen.func_146272_n();
        nbt.func_74757_a("shift", shift);
        nbt.func_74768_a("scrolled", scrolled);
        nbt.func_74768_a("type", 1);
        this.slot.sendPacket(nbt);
        this.slot.onSlotClicked(button, shift, scrolled);
    }
    
    public boolean isDragged() {
        return this.dragged != null;
    }
    
    @Override
    public boolean mousePressed(final int posX, final int posY, final int button) {
        for (int i = 0; i < this.getParent().controls.size(); ++i) {
            if (this.getParent().controls.get(i) instanceof GuiSlotControl && this.getParent().controls.get(i).isDragged()) {
                return true;
            }
        }
        final ItemStack stack = this.getPlayer().field_71071_by.func_70445_o();
        if (!stack.func_190926_b() && button < 2) {
            this.dragged = stack.func_77946_l();
            this.isRightClick = (button == 1);
            final boolean canStack = Container.func_94527_a(this.slot.slot, this.dragged, true);
            int stackSize = Math.min(this.slot.slot.func_75219_a(), this.dragged.func_77976_d());
            if (this.slot.slot.func_75216_d()) {
                stackSize -= this.slot.slot.func_75211_c().func_190916_E();
            }
            if (!this.slot.slot.func_75214_a(this.dragged)) {
                stackSize = 0;
            }
            if (stackSize > 0 && canStack) {
                (this.stackSize = new int[1])[0] = stackSize;
                this.index = 0;
                return true;
            }
            this.dragged = null;
        }
        this.sendClickedPacket(button, 0);
        return true;
    }
    
    @Override
    public void mouseMove(final int posX, final int posY, final int button) {
        if (this.startSlot == null && !this.isDragged() && this.isMouseOver(posX, posY)) {
            for (int i = 0; i < this.getParent().controls.size(); ++i) {
                if (this.getParent().controls.get(i) instanceof GuiSlotControl && this.getParent().controls.get(i).isDragged()) {
                    this.startSlot = this.getParent().controls.get(i);
                    final boolean canStack = Container.func_94527_a(this.slot.slot, this.startSlot.dragged, true);
                    int stackSize = Math.min(this.slot.slot.func_75219_a(), this.startSlot.dragged.func_77976_d());
                    if (this.slot.slot.func_75216_d()) {
                        stackSize -= this.slot.slot.func_75211_c().func_190916_E();
                    }
                    if (!this.slot.slot.func_75214_a(this.dragged)) {
                        stackSize = 0;
                    }
                    if (stackSize > 0 && canStack) {
                        final int[] newStackSize = new int[this.startSlot.stackSize.length + 1];
                        for (int j = 0; j < this.startSlot.stackSize.length; ++j) {
                            newStackSize[j] = this.startSlot.stackSize[j];
                        }
                        newStackSize[this.startSlot.stackSize.length] = stackSize;
                        this.index = this.startSlot.stackSize.length;
                        this.startSlot.stackSize = newStackSize;
                    }
                    else {
                        this.startSlot = null;
                    }
                }
            }
        }
    }
    
    @Override
    public void mouseReleased(final int posX, final int posY, final int button) {
        if (this.isDragged() && this.stackSize.length > 1) {
            final NBTTagCompound nbt = new NBTTagCompound();
            final int[] slotArray = new int[this.stackSize.length];
            slotArray[this.index] = this.slot.getID();
            for (int i = 0; i < this.getParent().controls.size(); ++i) {
                if (this.getParent().controls.get(i) instanceof GuiSlotControl && this.getParent().controls.get(i).startSlot != null) {
                    slotArray[this.getParent().controls.get(i).index] = this.getParent().controls.get(i).slot.getID();
                    this.getParent().controls.get(i).startSlot = null;
                    this.getParent().controls.get(i).index = -1;
                }
            }
            nbt.func_74783_a("slots", slotArray);
            nbt.func_74757_a("right", this.isRightClick);
            nbt.func_74768_a("type", 3);
            this.slot.sendPacket(nbt);
            this.slot.splitStack(slotArray, this.dragged, this.isRightClick);
        }
        else if (this.isDragged()) {
            this.sendClickedPacket(this.isRightClick ? 1 : 0, 0);
        }
        this.dragged = null;
        this.stackSize = null;
    }
    
    public void updateStackSize() {
        if (this.startSlot != null) {
            int stackSize = Math.min(this.slot.slot.func_75219_a(), this.startSlot.dragged.func_77976_d());
            if (this.slot.slot.func_75216_d()) {
                stackSize -= this.slot.slot.func_75211_c().func_190916_E();
            }
            this.startSlot.stackSize[this.index] = stackSize;
        }
    }
    
    public ItemStack getItemStackByIndex(final int index) {
        if (index >= this.dragged.func_190916_E()) {
            return null;
        }
        final ItemStack result = this.dragged.func_77946_l();
        if (this.isRightClick) {
            result.func_190920_e(1);
        }
        else {
            int used = 0;
            final int StackPerSlot = MathHelper.func_76141_d(result.func_190916_E() / (float)this.stackSize.length);
            for (int i = 0; i < index; ++i) {
                used += Math.min(StackPerSlot, this.stackSize[i]);
            }
            if (used < result.func_190916_E()) {
                result.func_190920_e(Math.min(StackPerSlot, this.stackSize[index]));
            }
        }
        return result;
    }
    
    public void updateHandStack() {
        int used = 0;
        int StackPerSlot = MathHelper.func_76141_d(this.dragged.func_190916_E() / (float)this.stackSize.length);
        if (this.isRightClick) {
            StackPerSlot = 1;
        }
        for (int i = 0; i < this.stackSize.length; ++i) {
            used += Math.min(StackPerSlot, this.stackSize[i]);
        }
        final int left = this.dragged.func_190916_E() - used;
        final ItemStack hand = this.dragged.func_77946_l();
        hand.func_190920_e(left);
        this.getPlayer().field_71071_by.func_70437_b(hand);
    }
    
    static {
        GuiSlotControl.slotStyle = new Style("slot", new TextureDisplayStyle(GuiSlotControl.guiUtilsImage, 176, 0), DisplayStyle.emptyDisplay, new ColoredDisplayStyle(197, 197, 197), new ColoredDisplayStyle(139, 139, 139), new ColoredDisplayStyle(0, 0, 0, 100));
    }
}
