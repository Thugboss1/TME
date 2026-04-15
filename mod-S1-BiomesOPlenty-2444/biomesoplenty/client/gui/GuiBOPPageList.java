// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.client.gui;

import net.minecraft.client.gui.GuiPageButtonList;
import com.google.common.base.MoreObjects;
import com.google.common.base.Predicates;
import com.google.common.base.Predicate;
import net.minecraft.client.gui.GuiLabel;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiSlider;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiListExtended;

public abstract class GuiBOPPageList extends GuiBOPPageDelegate
{
    public GuiBOPPageList(final int width, final int height, final int top, final int bottom, final int slotHeight, final int pageNumber) {
        super(width, height, top, bottom, slotHeight, pageNumber);
    }
    
    protected void func_148144_a(final int slotIndex, final boolean isDoubleClick, final int mouseX, final int mouseY) {
    }
    
    protected boolean func_148131_a(final int slotIndex) {
        return false;
    }
    
    protected void func_148123_a() {
    }
    
    protected void func_192637_a(final int entryID, final int p_180791_2_, final int p_180791_3_, final int p_180791_4_, final int mouseXIn, final int mouseYIn, final float partialTicks) {
        this.getListEntry(entryID).func_192634_a(entryID, p_180791_2_, p_180791_3_, this.func_148139_c(), p_180791_4_, mouseXIn, mouseYIn, this.func_148124_c(mouseXIn, mouseYIn) == entryID, partialTicks);
    }
    
    protected void func_192639_a(final int p_178040_1_, final int p_178040_2_, final int p_178040_3_, final float partialTicks) {
        this.getListEntry(p_178040_1_).func_192633_a(p_178040_1_, p_178040_2_, p_178040_3_, partialTicks);
    }
    
    @Override
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseEvent) {
        if (this.func_148141_e(mouseY)) {
            final int l = this.func_148124_c(mouseX, mouseY);
            if (l >= 0) {
                final int i1 = this.field_148152_e + this.field_148155_a / 2 - this.func_148139_c() / 2 + 2;
                final int j1 = this.field_148153_b + 4 - this.func_148148_g() + l * this.field_148149_f + this.field_148160_j;
                final int k1 = mouseX - i1;
                final int l2 = mouseY - j1;
                if (this.getListEntry(l).func_148278_a(l, mouseX, mouseY, mouseEvent, k1, l2)) {
                    this.func_148143_b(false);
                }
            }
        }
    }
    
    @Override
    public void mouseReleased(final int mouseX, final int mouseY, final int state) {
        for (int l = 0; l < this.func_148127_b(); ++l) {
            final int i1 = this.field_148152_e + this.field_148155_a / 2 - this.func_148139_c() / 2 + 2;
            final int j1 = this.field_148153_b + 4 - this.func_148148_g() + l * this.field_148149_f + this.field_148160_j;
            final int k1 = mouseX - i1;
            final int l2 = mouseY - j1;
            this.getListEntry(l).func_148277_b(l, mouseX, mouseY, state, k1, l2);
        }
        this.func_148143_b(true);
    }
    
    public abstract GuiListExtended.IGuiListEntry getListEntry(final int p0);
    
    @SideOnly(Side.CLIENT)
    public static class GuiSlideEntry extends GuiFieldEntry
    {
        private final GuiSlider.FormatHelper formatHelper;
        private final float min;
        private final float max;
        private final float value;
        
        public GuiSlideEntry(final int fieldId, final String labelText, final boolean isVisible, final GuiSlider.FormatHelper formatHelper, final float min, final float max, final float value) {
            super(fieldId, labelText, isVisible);
            this.formatHelper = formatHelper;
            this.min = min;
            this.max = max;
            this.value = value;
        }
        
        public GuiSlider.FormatHelper getFormatHelper() {
            return this.formatHelper;
        }
        
        public float getMin() {
            return this.min;
        }
        
        public float getMax() {
            return this.max;
        }
        
        public float getValue() {
            return this.value;
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static class GuiFieldEntry
    {
        private final int fieldID;
        private final String labelText;
        private final boolean isVisible;
        
        public GuiFieldEntry(final int fieldId, final String labelText, final boolean isVisible) {
            this.fieldID = fieldId;
            this.labelText = labelText;
            this.isVisible = isVisible;
        }
        
        public int getFieldId() {
            return this.fieldID;
        }
        
        public String getLabelText() {
            return this.labelText;
        }
        
        public boolean isVisible() {
            return this.isVisible;
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static class GuiLabelEntry extends GuiFieldEntry
    {
        public GuiLabelEntry(final int fieldId, final String labelText, final boolean isVisible) {
            super(fieldId, labelText, isVisible);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static class GuiRowEntry implements GuiListExtended.IGuiListEntry
    {
        private final Minecraft minecraft;
        private final Gui guiLeft;
        private final Gui guiRight;
        Gui focusedGui;
        
        public GuiRowEntry(final Gui guiLeft, final Gui guiRight) {
            this.minecraft = Minecraft.func_71410_x();
            this.guiLeft = guiLeft;
            this.guiRight = guiRight;
        }
        
        public Gui getGuiLeft() {
            return this.guiLeft;
        }
        
        public Gui getGuiRight() {
            return this.guiRight;
        }
        
        public void func_192634_a(final int slotIndex, final int x, final int y, final int listWidth, final int slotHeight, final int mouseX, final int mouseY, final boolean isVisible, final float partialTicks) {
            this.drawGui(this.guiLeft, y, mouseX, mouseY, false, partialTicks);
            this.drawGui(this.guiRight, y, mouseX, mouseY, false, partialTicks);
        }
        
        private void drawGui(final Gui gui, final int y, final int mouseX, final int mouseY, final boolean isVisible, final float partialTicks) {
            if (gui != null) {
                if (gui instanceof GuiButton) {
                    this.drawGuiButton((GuiButton)gui, y, mouseX, mouseY, isVisible, partialTicks);
                }
                else if (gui instanceof GuiTextField) {
                    this.drawGuiTextField((GuiTextField)gui, y, isVisible);
                }
                else if (gui instanceof GuiLabel) {
                    this.drawGuiLabel((GuiLabel)gui, y, mouseX, mouseY, isVisible);
                }
            }
        }
        
        private void drawGuiButton(final GuiButton guiButton, final int y, final int mouseX, final int mouseY, final boolean isVisible, final float partialTicks) {
            guiButton.field_146129_i = y;
            if (!isVisible) {
                guiButton.func_191745_a(this.minecraft, mouseX, mouseY, partialTicks);
            }
        }
        
        private void drawGuiTextField(final GuiTextField guiTextField, final int y, final boolean isVisible) {
            guiTextField.field_146210_g = y;
            if (!isVisible) {
                guiTextField.func_146194_f();
            }
        }
        
        private void drawGuiLabel(final GuiLabel guiLabel, final int y, final int mouseX, final int mouseY, final boolean isVisible) {
            guiLabel.field_146174_h = y;
            if (!isVisible) {
                guiLabel.func_146159_a(this.minecraft, mouseX, mouseY);
            }
        }
        
        public void func_192633_a(final int p_178011_1_, final int p_178011_2_, final int p_178011_3_, final float partialTicks) {
            this.drawGui(this.guiLeft, p_178011_3_, 0, 0, true, partialTicks);
            this.drawGui(this.guiRight, p_178011_3_, 0, 0, true, partialTicks);
        }
        
        public boolean func_148278_a(final int slotIndex, final int x, final int y, final int mouseEvent, final int relativeX, final int relativeY) {
            return this.doMousePressed(this.guiLeft, x, y, mouseEvent) || this.doMousePressed(this.guiRight, x, y, mouseEvent);
        }
        
        private boolean doMousePressed(final Gui gui, final int x, final int y, final int mouseEvent) {
            if (gui == null) {
                return false;
            }
            if (gui instanceof GuiButton) {
                if (((GuiButton)gui).func_146116_c(this.minecraft, x, y)) {
                    this.focusedGui = gui;
                    return true;
                }
                return false;
            }
            else {
                if (gui instanceof GuiTextField) {
                    ((GuiTextField)gui).func_146192_a(x, y, mouseEvent);
                    if (((GuiTextField)gui).func_146206_l()) {
                        this.focusedGui = gui;
                    }
                    return false;
                }
                return false;
            }
        }
        
        public void func_148277_b(final int slotIndex, final int x, final int y, final int mouseEvent, final int relativeX, final int relativeY) {
            this.doMouseReleased(this.guiLeft, x, y);
            this.doMouseReleased(this.guiRight, x, y);
        }
        
        public void doMouseReleased(final Gui gui, final int x, final int y) {
            if (gui != null && gui instanceof GuiButton) {
                ((GuiButton)gui).func_146118_a(x, y);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static class GuiEnumButtonEntry<T extends Enum> extends GuiFieldEntry
    {
        private final T value;
        
        public GuiEnumButtonEntry(final int fieldId, final String textLabel, final boolean isVisible, final T value) {
            super(fieldId, textLabel, isVisible);
            this.value = value;
        }
        
        public T getValue() {
            return this.value;
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static class GuiButtonEntry extends GuiFieldEntry
    {
        private final boolean value;
        
        public GuiButtonEntry(final int fieldId, final String textLabel, final boolean isVisible, final boolean value) {
            super(fieldId, textLabel, isVisible);
            this.value = value;
        }
        
        public boolean getValue() {
            return this.value;
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static class EditBoxEntry extends GuiFieldEntry
    {
        private final Predicate validator;
        
        public EditBoxEntry(final int fieldId, final String labelText, final boolean isVisible, final Predicate validator) {
            super(fieldId, labelText, isVisible);
            this.validator = (Predicate)MoreObjects.firstNonNull((Object)validator, (Object)Predicates.alwaysTrue());
        }
        
        public Predicate getValidator() {
            return this.validator;
        }
    }
    
    @SideOnly(Side.CLIENT)
    public interface GuiResponder extends GuiPageButtonList.GuiResponder
    {
        void handleEnumSelection(final int p0, final int p1);
        
        void handleBooleanSelection(final int p0, final boolean p1);
        
        void handleFloatSelection(final int p0, final float p1);
        
        void handleStringSelection(final int p0, final String p1);
        
        void handleIntSelection(final int p0, final int p1);
    }
}
