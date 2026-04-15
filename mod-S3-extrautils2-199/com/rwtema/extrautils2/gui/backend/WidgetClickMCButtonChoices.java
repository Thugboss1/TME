// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import java.util.Iterator;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.utils.Lang;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.GlStateManager;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.client.renderer.texture.TextureManager;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;

public abstract class WidgetClickMCButtonChoices<T> extends WidgetClickMCButtonBase implements IWidgetServerNetwork
{
    public final ArrayList<Choice<T>> choices;
    int selected;
    int networkState;
    
    public WidgetClickMCButtonChoices(final int x, final int y) {
        super(x, y, 18, 18);
        this.choices = new ArrayList<Choice<T>>();
        this.selected = 0;
        this.networkState = 0;
    }
    
    public <V extends WidgetClickMCButtonChoices<T>> V addChoice(final T marker, final ItemStack stack, final String tooltip) {
        final int ordinal = this.choices.size();
        final Choice<T> choice = new Choice<T>(ordinal, marker, stack, tooltip);
        this.choices.add(choice);
        return (V)this;
    }
    
    public <V extends WidgetClickMCButtonChoices<T>> V addChoice(final T marker, final String displayText, final ItemStack stack, final String tooltip) {
        final int ordinal = this.choices.size();
        final Choice<T> choice = new Choice<T>(ordinal, marker, displayText, stack, tooltip);
        this.choices.add(choice);
        this.w = Math.max(this.w, 26 + ExtraUtils2.proxy.apply(DynamicContainer.STRING_WIDTH_FUNCTION, displayText));
        return (V)this;
    }
    
    public <V extends WidgetClickMCButtonChoices<T>> V addChoice(final T marker, final String displayText, final String tooltip) {
        final int ordinal = this.choices.size();
        final Choice<T> choice = new Choice<T>(ordinal, marker, displayText, tooltip);
        this.choices.add(choice);
        this.w = Math.max(this.w, 8 + ExtraUtils2.proxy.apply(DynamicContainer.STRING_WIDTH_FUNCTION, displayText));
        return (V)this;
    }
    
    @Override
    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        super.renderBackground(manager, gui, guiLeft, guiTop);
        final String displayText = this.choices.get(this.selected).displayText;
        if (displayText == null) {
            return;
        }
        int x;
        if (!StackHelper.isNull(this.choices.get(this.selected).stack)) {
            x = this.getX() + 18 + (this.getW() - 18 - gui.getFontRenderer().func_78256_a(displayText)) / 2;
        }
        else {
            x = this.getX() + (this.getW() - gui.getFontRenderer().func_78256_a(displayText)) / 2;
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        int col = 14737632;
        if (!this.enabled) {
            col = 10526880;
        }
        else if (this.hover) {
            col = 16777120;
        }
        gui.getFontRenderer().func_78276_b(displayText, guiLeft + x, guiTop + this.getY() + 4, col);
        manager.func_110577_a(gui.getWidgetTexture());
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        gui.renderStack(this.choices.get(this.selected).stack, guiLeft + this.getX() + 1, guiTop + this.getY() + 1, "");
    }
    
    @Override
    public List<String> getToolTip() {
        final String tooltip = this.choices.get(this.selected).tooltip;
        return (List<String>)((tooltip != null) ? ImmutableList.of((Object)Lang.translate(tooltip)) : null);
    }
    
    @Nullable
    @Override
    public XUPacketBuffer getPacketToSend(final int mouseButton) {
        if (mouseButton == 1) {
            --this.selected;
            if (this.selected < 0) {
                this.selected = this.choices.size() - 1;
            }
        }
        else {
            if (mouseButton != 0) {
                return null;
            }
            ++this.selected;
            if (this.selected >= this.choices.size()) {
                this.selected = 0;
            }
        }
        ++this.networkState;
        final XUPacketBuffer buffer = new XUPacketBuffer();
        buffer.writeVarInt(this.networkState);
        buffer.writeVarInt(this.selected);
        return buffer;
    }
    
    @Override
    public void receiveClientPacket(final XUPacketBuffer buffer) {
        final int newState = buffer.readVarInt();
        final int selection = buffer.readVarInt();
        if (newState > this.networkState) {
            this.networkState = newState;
            this.selected = selection;
            final Choice<T> choice = this.choices.get(selection);
            this.onSelectedServer(choice.marker);
        }
    }
    
    protected abstract void onSelectedServer(final T p0);
    
    public abstract T getSelectedValue();
    
    @Override
    public void addToDescription(final XUPacketBuffer packet) {
        final T value = this.getSelectedValue();
        for (final Choice<T> choice : this.choices) {
            if (choice.marker.equals(value)) {
                this.selected = choice.ordinal;
                break;
            }
        }
        packet.writeVarInt(this.networkState);
        packet.writeVarInt(this.selected);
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        final int newNetworkState = packet.readVarInt();
        final int newSelected = packet.readVarInt();
        if (newNetworkState < this.networkState) {
            return;
        }
        this.networkState = newNetworkState;
        this.selected = newSelected;
        if (this.selected < 0 || this.selected >= this.choices.size()) {
            throw new RuntimeException("Invalid packet " + this.selected);
        }
    }
    
    static class Choice<T>
    {
        final int ordinal;
        final T marker;
        final ItemStack stack;
        @Nullable
        final String tooltip;
        final String displayText;
        
        public Choice(final int ordinal, final T marker, final String displayText, @Nullable final String tooltip) {
            this.ordinal = ordinal;
            this.marker = marker;
            this.displayText = displayText;
            this.tooltip = tooltip;
            this.stack = StackHelper.empty();
        }
        
        public Choice(final int ordinal, final T marker, final ItemStack stack, final String tooltip) {
            this(ordinal, marker, null, stack, tooltip);
        }
        
        public Choice(final int ordinal, final T marker, final String displayText, final ItemStack stack, @Nullable final String tooltip) {
            this.ordinal = ordinal;
            this.marker = marker;
            this.stack = stack;
            this.tooltip = tooltip;
            this.displayText = displayText;
        }
    }
}
