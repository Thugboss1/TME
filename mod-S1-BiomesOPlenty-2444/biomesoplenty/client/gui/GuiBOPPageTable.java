// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.client.gui;

import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.GuiListExtended;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiListButton;
import net.minecraft.client.gui.GuiPageButtonList;
import net.minecraft.client.gui.GuiSlider;
import net.minecraft.client.gui.GuiLabel;
import net.minecraft.client.gui.GuiButton;
import java.util.HashMap;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.Gui;
import java.util.Map;
import java.util.List;

public class GuiBOPPageTable extends GuiBOPPageList
{
    private final List<GuiRowEntry> allRows;
    private final Map<Integer, Gui> fieldIdToGuiMap;
    private final List<GuiTextField> allTextFieldGuis;
    private final GuiFieldEntry[] fields;
    private GuiResponder responder;
    private Gui focusedGui;
    
    public GuiBOPPageTable(final int width, final int height, final int top, final int bottom, final int slotHeight, final int pageNumber, final GuiResponder responder, final GuiFieldEntry... fields) {
        super(width, height, top, bottom, slotHeight, pageNumber);
        this.allRows = new ArrayList<GuiRowEntry>();
        this.fieldIdToGuiMap = new HashMap<Integer, Gui>();
        this.allTextFieldGuis = new ArrayList<GuiTextField>();
        this.responder = responder;
        this.fields = fields;
    }
    
    @Override
    public void setVisible(final boolean isVisible) {
        if (isVisible) {
            for (final GuiFieldEntry field : this.fields) {
                if (field != null) {
                    final Gui gui = this.fieldIdToGuiMap.get(field.getFieldId());
                    this.setVisible(gui, true);
                }
            }
        }
        else {
            for (final GuiFieldEntry field : this.fields) {
                if (field != null) {
                    final Gui gui = this.fieldIdToGuiMap.get(field.getFieldId());
                    this.setVisible(gui, false);
                }
            }
        }
    }
    
    private void setVisible(final Gui gui, final boolean isVisible) {
        if (gui instanceof GuiButton) {
            ((GuiButton)gui).field_146125_m = isVisible;
        }
        else if (gui instanceof GuiTextField) {
            ((GuiTextField)gui).func_146189_e(isVisible);
        }
        else if (gui instanceof GuiLabel) {
            ((GuiLabel)gui).field_146172_j = isVisible;
        }
    }
    
    @Override
    public void setup() {
        for (int k = 0; k < this.fields.length; k += 2) {
            final GuiFieldEntry fieldLeft = this.fields[k];
            final GuiFieldEntry fieldRight = (k < this.fields.length - 1) ? this.fields[k + 1] : null;
            final Gui guiLeft = this.createGui(fieldLeft, 0, fieldRight == null);
            final Gui guiRight = this.createGui(fieldRight, 160, fieldLeft == null);
            final GuiRowEntry row = new GuiRowEntry(guiLeft, guiRight);
            this.allRows.add(row);
            if (fieldLeft != null && guiLeft != null) {
                this.fieldIdToGuiMap.put(fieldLeft.getFieldId(), guiLeft);
                if (guiLeft instanceof GuiTextField) {
                    this.allTextFieldGuis.add((GuiTextField)guiLeft);
                }
            }
            if (fieldRight != null && guiRight != null) {
                this.fieldIdToGuiMap.put(fieldRight.getFieldId(), guiRight);
                if (guiRight instanceof GuiTextField) {
                    this.allTextFieldGuis.add((GuiTextField)guiRight);
                }
            }
        }
        this.resetRows();
    }
    
    private void resetRows() {
        this.allRows.clear();
        for (int i = 0; i < this.fields.length; i += 2) {
            final GuiFieldEntry guilistentryLeft = this.fields[i];
            final GuiFieldEntry guilistentryRight = (i < this.fields.length - 1) ? this.fields[i + 1] : null;
            final Gui guiLeft = this.fieldIdToGuiMap.get(guilistentryLeft.getFieldId());
            final Gui guiRight = (guilistentryRight != null) ? this.fieldIdToGuiMap.get(guilistentryRight.getFieldId()) : null;
            final GuiRowEntry guientry = new GuiRowEntry(guiLeft, guiRight);
            this.allRows.add(guientry);
        }
    }
    
    @Override
    public Gui getFocusedGuiElement() {
        return this.focusedGui;
    }
    
    @Override
    public Gui getGui(final int fieldId) {
        return this.fieldIdToGuiMap.get(fieldId);
    }
    
    private Gui createGui(final GuiFieldEntry field, final int xOffset, final boolean hasNoNeighbor) {
        if (field instanceof GuiSlideEntry) {
            return (Gui)this.createSlider(this.field_148155_a / 2 - 155 + xOffset, 0, (GuiSlideEntry)field);
        }
        if (field instanceof GuiButtonEntry) {
            return (Gui)this.createListButton(this.field_148155_a / 2 - 155 + xOffset, 0, (GuiButtonEntry)field);
        }
        if (field instanceof EditBoxEntry) {
            return (Gui)this.createTextField(this.field_148155_a / 2 - 155 + xOffset, 0, (EditBoxEntry)field);
        }
        if (field instanceof GuiLabelEntry) {
            return (Gui)this.createLabel(this.field_148155_a / 2 - 155 + xOffset, 0, (GuiLabelEntry)field, hasNoNeighbor);
        }
        if (field instanceof GuiEnumButtonEntry) {
            return (Gui)this.createEnumButton(this.field_148155_a / 2 - 155 + xOffset, 0, (GuiEnumButtonEntry)field);
        }
        return null;
    }
    
    private GuiSlider createSlider(final int xPosition, final int yPosition, final GuiSlideEntry field) {
        final GuiSlider guislider = new GuiSlider((GuiPageButtonList.GuiResponder)this.responder, field.getFieldId(), xPosition, yPosition, field.getLabelText(), field.getMin(), field.getMax(), field.getValue(), field.getFormatHelper());
        guislider.field_146125_m = field.isVisible();
        return guislider;
    }
    
    private GuiListButton createListButton(final int xPosition, final int yPosition, final GuiButtonEntry field) {
        final GuiListButton guilistbutton = new GuiListButton((GuiPageButtonList.GuiResponder)this.responder, field.getFieldId(), xPosition, yPosition, field.getLabelText(), field.getValue());
        guilistbutton.field_146125_m = field.isVisible();
        return guilistbutton;
    }
    
    private GuiEnumButton createEnumButton(final int xPosition, final int yPosition, final GuiEnumButtonEntry field) {
        final GuiEnumButton guienumbutton = new GuiEnumButton(this.responder, field.getFieldId(), xPosition, yPosition, field.getLabelText(), field.getValue());
        guienumbutton.field_146125_m = field.isVisible();
        return guienumbutton;
    }
    
    private GuiTextField createTextField(final int xPosition, final int yPosition, final EditBoxEntry field) {
        final GuiTextField guitextfield = new GuiTextField(field.getFieldId(), this.field_148161_k.field_71466_p, xPosition, yPosition, 150, 20);
        guitextfield.func_146180_a(field.getLabelText());
        guitextfield.func_175207_a((GuiPageButtonList.GuiResponder)this.responder);
        guitextfield.func_146189_e(field.isVisible());
        guitextfield.func_175205_a(field.getValidator());
        return guitextfield;
    }
    
    private GuiLabel createLabel(final int xPosition, final int yPosition, final GuiLabelEntry field, final boolean hasNoNeighbor) {
        GuiLabel guilabel;
        if (hasNoNeighbor) {
            guilabel = new GuiLabel(this.field_148161_k.field_71466_p, field.getFieldId(), xPosition, yPosition, this.field_148155_a - xPosition * 2, 20, -1);
        }
        else {
            guilabel = new GuiLabel(this.field_148161_k.field_71466_p, field.getFieldId(), xPosition, yPosition, 150, 20, -1);
        }
        guilabel.field_146172_j = field.isVisible();
        guilabel.func_175202_a(field.getLabelText());
        guilabel.func_175203_a();
        return guilabel;
    }
    
    @Override
    public void keyTyped(final char typedChar, final int keyCode) {
        if (this.focusedGui instanceof GuiTextField) {
            GuiTextField guitextfield = (GuiTextField)this.focusedGui;
            if (!GuiScreen.func_175279_e(keyCode)) {
                if (keyCode == 15) {
                    guitextfield.func_146195_b(false);
                    int focusedGuiIndex = this.allTextFieldGuis.indexOf(this.focusedGui);
                    if (GuiScreen.func_146272_n()) {
                        if (focusedGuiIndex == 0) {
                            focusedGuiIndex = this.allTextFieldGuis.size() - 1;
                        }
                        else {
                            --focusedGuiIndex;
                        }
                    }
                    else if (focusedGuiIndex == this.allTextFieldGuis.size() - 1) {
                        focusedGuiIndex = 0;
                    }
                    else {
                        ++focusedGuiIndex;
                    }
                    this.focusedGui = (Gui)this.allTextFieldGuis.get(focusedGuiIndex);
                    guitextfield = (GuiTextField)this.focusedGui;
                    guitextfield.func_146195_b(true);
                    final int k1 = guitextfield.field_146210_g + this.field_148149_f;
                    final int j = guitextfield.field_146210_g;
                    if (k1 > this.field_148154_c) {
                        this.field_148169_q += k1 - this.field_148154_c;
                    }
                    else if (j < this.field_148153_b) {
                        this.field_148169_q = (float)j;
                    }
                }
                else {
                    guitextfield.func_146201_a(typedChar, keyCode);
                }
            }
            else {
                final String s = GuiScreen.func_146277_j();
                final String[] astring = s.split(";");
                int i;
                final int j = i = this.allTextFieldGuis.indexOf(this.focusedGui);
                final String[] astring2 = astring;
                for (int l = astring.length, i2 = 0; i2 < l; ++i2) {
                    final String s2 = astring2[i2];
                    this.allTextFieldGuis.get(i).func_146180_a(s2);
                    if (i == this.allTextFieldGuis.size() - 1) {
                        i = 0;
                    }
                    else {
                        ++i;
                    }
                    if (i == j) {
                        break;
                    }
                }
            }
        }
    }
    
    public GuiRowEntry getRow(final int rowNum) {
        return this.allRows.get(rowNum);
    }
    
    public int func_148127_b() {
        return this.allRows.size();
    }
    
    public int func_148139_c() {
        return 400;
    }
    
    protected int func_148137_d() {
        return super.func_148137_d() + 32;
    }
    
    @Override
    public GuiListExtended.IGuiListEntry getListEntry(final int rowNum) {
        return (GuiListExtended.IGuiListEntry)this.getRow(rowNum);
    }
    
    @Override
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        super.mouseClicked(mouseX, mouseY, Mouse.getEventButton());
        final int l = this.func_148124_c(mouseX, mouseY);
        if (l >= 0) {
            final GuiRowEntry row = this.getRow(l);
            if (this.focusedGui != row.focusedGui && this.focusedGui != null && this.focusedGui instanceof GuiTextField) {
                ((GuiTextField)this.focusedGui).func_146195_b(false);
            }
            this.focusedGui = row.focusedGui;
        }
    }
}
