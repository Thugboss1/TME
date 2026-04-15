// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;

public class GuiDropDown extends Gui
{
    public static final int DEFAULT_BACKGROUND = -939524096;
    public static final int SELECTED_DEFAULT_BACKGROUND = -922757376;
    public static final int SELECTED_DEFAULT_HOVERED_BACKGROUND = -10496;
    public static final int trim = -6250336;
    public static final int trimOpen = -1;
    public static final int trimInside = -13487566;
    protected static final int h = 11;
    private int x;
    private int y;
    private int xOffset;
    private int yOffset;
    private int w;
    private String[] realOptions;
    private String[] options;
    protected int selected;
    private boolean closed;
    private int scroll;
    private long scrollTime;
    private int autoScrolling;
    protected boolean openingUp;
    private IDropDownCallback callback;
    private boolean hasEmptyOption;
    protected int selectedBackground;
    protected int selectedHoveredBackground;
    protected boolean shortenFromTheRight;
    
    public GuiDropDown(final String[] options, final int x, final int y, final int w, final Integer selected, final IDropDownCallback callback) {
        this(options, x, y, w, selected, callback, true);
    }
    
    public GuiDropDown(final String[] options, final int x, final int y, final int w, final Integer selected, final IDropDownCallback callback, final boolean hasEmptyOption) {
        this(options, x, y, w, selected, false, callback, hasEmptyOption);
    }
    
    public GuiDropDown(final String[] options, final int x, final int y, final int w, final Integer selected, final boolean openingUp, final IDropDownCallback callback, final boolean hasEmptyOption) {
        this.xOffset = 0;
        this.yOffset = 0;
        this.realOptions = new String[0];
        this.options = new String[0];
        this.selected = 0;
        this.closed = true;
        this.x = x;
        this.y = y + (openingUp ? 11 : 0);
        this.w = w;
        this.realOptions = options;
        this.callback = callback;
        final int emptyOptionCount = hasEmptyOption ? 1 : 0;
        this.options = new String[this.realOptions.length + emptyOptionCount];
        System.arraycopy(this.realOptions, 0, this.options, emptyOptionCount, this.realOptions.length);
        this.selectId(selected, false);
        this.openingUp = openingUp;
        this.hasEmptyOption = hasEmptyOption;
        this.selectedBackground = -922757376;
        this.selectedHoveredBackground = -10496;
    }
    
    public int size() {
        return this.realOptions.length;
    }
    
    public int getXWithOffset() {
        return this.x + this.xOffset;
    }
    
    public int getYWithOffset() {
        return this.y + this.yOffset;
    }
    
    private void drawSlot(String text, final int slotIndex, int pos, final int mouseX, final int mouseY, final boolean scrolling, final int optionLimit, final int xWithOffset, final int yWithOffset) {
        final int emptyOptionCount = this.hasEmptyOption ? 1 : 0;
        int slotBackground;
        if ((this.closed && this.onDropDown(mouseX, mouseY, scrolling, optionLimit)) || (!this.closed && this.onDropDownSlot(mouseX, mouseY, slotIndex, scrolling, optionLimit))) {
            slotBackground = ((slotIndex - emptyOptionCount == this.selected) ? this.selectedHoveredBackground : -13487566);
        }
        else {
            slotBackground = ((slotIndex - emptyOptionCount == this.selected) ? this.selectedBackground : -939524096);
        }
        if (this.openingUp) {
            pos = -pos - 1;
        }
        func_73734_a(xWithOffset, yWithOffset + 11 * pos, xWithOffset + this.w, yWithOffset + 11 + 11 * pos, slotBackground);
        this.func_73730_a(xWithOffset + 1, xWithOffset + this.w - 1, yWithOffset + 11 * pos, -13487566);
        int textWidth = Minecraft.func_71410_x().field_71466_p.func_78256_a(text);
        boolean shortened = false;
        while (textWidth > this.w - 2) {
            text = (this.shortenFromTheRight ? text.substring(0, text.length() - 1) : text.substring(1));
            textWidth = Minecraft.func_71410_x().field_71466_p.func_78256_a("..." + text);
            shortened = true;
        }
        if (shortened) {
            if (this.shortenFromTheRight) {
                text += "...";
            }
            else {
                text = "..." + text;
            }
        }
        final int textColor = 16777215;
        this.func_73732_a(Minecraft.func_71410_x().field_71466_p, text, xWithOffset + this.w / 2, yWithOffset + 2 + 11 * pos, textColor);
    }
    
    private void drawMenu(final int amount, final int mouseX, final int mouseY, final int scaledHeight, final int optionLimit) {
        final boolean scrolling = this.scrolling(optionLimit);
        final int totalH = 11 * (amount + (scrolling ? 2 : 0));
        final int height = scaledHeight;
        if (!this.openingUp && this.y + totalH + 1 > height) {
            this.yOffset = height - this.y - totalH - 1;
        }
        else if (this.openingUp && this.y - totalH < 0) {
            this.yOffset = totalH - this.y;
        }
        else {
            this.yOffset = 0;
        }
        final int xWithOffset = this.getXWithOffset();
        final int yWithOffset = this.getYWithOffset();
        final int first = this.closed ? 0 : this.scroll;
        if (scrolling) {
            this.drawSlot(((this.scroll == 0) ? "§8" : "§7") + I18n.func_135052_a(this.openingUp ? "gui.xaero_down" : "gui.xaero_up", new Object[0]), -1, 0, mouseX, mouseY, scrolling, optionLimit, xWithOffset, yWithOffset);
            this.drawSlot(((this.scroll + optionLimit >= this.options.length) ? "§8" : "§7") + I18n.func_135052_a(this.openingUp ? "gui.xaero_up" : "gui.xaero_down", new Object[0]), -2, amount + 1, mouseX, mouseY, scrolling, optionLimit, xWithOffset, yWithOffset);
        }
        for (int i = first; i < first + amount; ++i) {
            String slotText;
            if (this.hasEmptyOption && i == 0) {
                slotText = (this.closed ? I18n.func_135052_a(this.realOptions[this.selected], new Object[0]).replace("§§", ":") : "-");
            }
            else {
                slotText = I18n.func_135052_a(this.options[i], new Object[0]).replace("§§", ":");
            }
            this.drawSlot(slotText, i, i - first + (scrolling ? 1 : 0), mouseX, mouseY, scrolling, optionLimit, xWithOffset, yWithOffset);
        }
        final int trimPosY = yWithOffset - (this.openingUp ? totalH : 0);
        final int trim = this.closed ? -6250336 : -1;
        this.func_73728_b(xWithOffset, trimPosY, trimPosY + totalH, trim);
        this.func_73728_b(xWithOffset + this.w, trimPosY, trimPosY + totalH, trim);
        this.func_73730_a(xWithOffset, xWithOffset + this.w, trimPosY, trim);
        this.func_73730_a(xWithOffset, xWithOffset + this.w, trimPosY + totalH, trim);
    }
    
    private boolean scrolling(final int optionLimit) {
        return this.options.length > optionLimit && !this.closed;
    }
    
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton, final int scaledHeight) {
        if (!this.closed) {
            final int optionLimit = this.optionLimit(scaledHeight);
            final int clickedId = this.getHoveredId(mouseX, mouseY, this.scrolling(optionLimit), optionLimit);
            if (clickedId >= 0) {
                this.selectId(clickedId - (this.hasEmptyOption ? 1 : 0), true);
            }
            else {
                this.autoScrolling = ((clickedId == -1) ? 1 : -1);
                this.scrollTime = System.currentTimeMillis();
                this.mouseScrolledInternal(this.autoScrolling, mouseX, mouseY, optionLimit);
            }
            Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
        }
        else if (this.options.length > 1) {
            this.setClosed(false);
            this.scroll = 0;
        }
    }
    
    public void mouseReleased(final int mouseX, final int mouseY, final int mouseButton, final int scaledHeight) {
        this.autoScrolling = 0;
    }
    
    private int getHoveredId(final int mouseX, final int mouseY, final boolean scrolling, final int optionLimit) {
        final int yOnMenu = mouseY - this.getYWithOffset();
        final int visibleSlotIndex = (this.openingUp ? (-yOnMenu - 1) : yOnMenu) / 11;
        if (scrolling && visibleSlotIndex == 0) {
            return -1;
        }
        if (visibleSlotIndex >= optionLimit + (scrolling ? 1 : 0)) {
            return -2;
        }
        int slot = this.scroll + visibleSlotIndex - (scrolling ? 1 : 0);
        if (slot >= this.options.length) {
            slot = this.options.length - 1;
        }
        return slot;
    }
    
    public boolean onDropDown(final int mouseX, final int mouseY, final int scaledHeight) {
        final int optionLimit = this.optionLimit(scaledHeight);
        return this.onDropDown(mouseX, mouseY, this.scrolling(optionLimit), optionLimit);
    }
    
    public boolean onDropDown(final int mouseX, final int mouseY, final boolean scrolling, final int optionLimit) {
        int menuTop = this.getYWithOffset();
        final int menuHeight = this.closed ? 11 : ((Math.min(this.options.length, optionLimit) + (scrolling ? 2 : 0)) * 11);
        if (this.openingUp) {
            menuTop -= menuHeight;
        }
        final int xOnMenu = mouseX - this.getXWithOffset();
        final int yOnMenu = mouseY - menuTop;
        return xOnMenu >= 0 && yOnMenu >= 0 && xOnMenu <= this.w && yOnMenu < menuHeight;
    }
    
    private boolean onDropDownSlot(final int mouseX, final int mouseY, final int id, final boolean scrolling, final int optionLimit) {
        if (!this.onDropDown(mouseX, mouseY, scrolling, optionLimit)) {
            return false;
        }
        final int hoveredSlot = this.getHoveredId(mouseX, mouseY, scrolling, optionLimit);
        return hoveredSlot == id;
    }
    
    public void selectId(final int id, final boolean callCallback) {
        if (id == -1) {
            this.setClosed(true);
            return;
        }
        final boolean newId = id != this.selected;
        if (newId && (!callCallback || this.callback.onSelected(this, id))) {
            this.selected = id;
        }
        this.setClosed(true);
    }
    
    public void drawButton(final int mouseX, final int mouseY, final int scaledHeight) {
        final int optionLimit = this.optionLimit(scaledHeight);
        if (this.autoScrolling != 0 && System.currentTimeMillis() - this.scrollTime > 100L) {
            this.scrollTime = System.currentTimeMillis();
            this.mouseScrolledInternal(this.autoScrolling, mouseX, mouseY, optionLimit);
        }
        this.drawMenu(this.closed ? 1 : Math.min(optionLimit, this.options.length), mouseX, mouseY, scaledHeight, optionLimit);
    }
    
    public boolean isClosed() {
        return this.closed;
    }
    
    public void setClosed(final boolean closed) {
        if (!closed && this.closed) {
            Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
        }
        this.closed = closed;
    }
    
    public void mouseScrolled(final int wheel, final int mouseXScaled, final int mouseYScaled, final int scaledHeight) {
        this.mouseScrolledInternal(wheel * (this.openingUp ? -1 : 1), mouseXScaled, mouseYScaled, this.optionLimit(scaledHeight));
    }
    
    private void mouseScrolledInternal(final int wheel, final int mouseXScaled, final int mouseYScaled, final int optionLimit) {
        int newScroll = this.scroll - wheel;
        if (newScroll + optionLimit > this.options.length) {
            newScroll = this.options.length - optionLimit;
        }
        if (newScroll < 0) {
            newScroll = 0;
        }
        this.scroll = newScroll;
    }
    
    private int optionLimit(final int scaledHeight) {
        return Math.max(1, scaledHeight / 11 - 2);
    }
    
    public int getSelected() {
        return this.selected;
    }
}
