// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.gui.client;

import java.util.Iterator;
import cofh.core.gui.element.listbox.ListBoxElementText;
import java.util.Locale;
import cofh.thermalfoundation.util.LexiconManager;
import cofh.thermalfoundation.network.PacketTFBase;
import org.lwjgl.input.Keyboard;
import cofh.core.gui.element.ElementBase;
import cofh.core.gui.GuiColor;
import cofh.core.gui.element.tab.TabInfo;
import cofh.core.gui.element.listbox.IListBoxElement;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalfoundation.gui.container.ContainerLexiconStudy;
import cofh.core.gui.element.ElementButton;
import cofh.core.gui.element.listbox.SliderVertical;
import cofh.core.gui.element.ElementListBox;
import cofh.core.gui.element.ElementTextField;
import net.minecraft.util.ResourceLocation;
import cofh.core.gui.GuiContainerCore;

public class GuiLexiconStudy extends GuiContainerCore
{
    private static final String TEX_PATH = "thermalfoundation:textures/gui/lexicon_study.png";
    private static final ResourceLocation TEXTURE;
    private String searchLocal;
    private ElementTextField searchBox;
    ElementListBox oreList;
    SliderVertical oreSlider;
    ElementButton prevOre;
    ElementButton nextOre;
    ElementButton setPreferredOre;
    ElementButton clearPreferredOre;
    ContainerLexiconStudy lexicon;
    
    public GuiLexiconStudy(final InventoryPlayer inventory, final ContainerLexiconStudy container) {
        super((Container)container);
        this.searchLocal = "<" + StringHelper.localize("gui.thermalfoundation.lexicon.search") + ">";
        this.searchBox = new ElementTextField((GuiContainerCore)this, 42, 87, 124, 10) {
            public boolean searchUp = true;
            boolean rightClick = false;
            
            public ElementTextField setFocused(final boolean focused) {
                if (focused && this.searchUp) {
                    this.setText("");
                    this.searchUp = false;
                }
                return super.setFocused(focused);
            }
            
            public boolean onKeyTyped(final char charTyped, final int keyTyped) {
                if (!super.onKeyTyped(charTyped, keyTyped)) {
                    return false;
                }
                if (this.textLength <= 0) {
                    GuiLexiconStudy.this.buildFullOreList();
                }
                else {
                    GuiLexiconStudy.this.buildOreList(this.getText());
                }
                if (GuiLexiconStudy.this.oreList.getElementCount() <= 0) {
                    GuiLexiconStudy.this.oreList.setSelectedIndex(-1);
                }
                else {
                    GuiLexiconStudy.this.oreList.setSelectedIndex(0);
                }
                if (GuiLexiconStudy.this.oreList.getSelectedElement() != null) {
                    GuiLexiconStudy.this.lexicon.onSelectionChanged((String)GuiLexiconStudy.this.oreList.getSelectedElement().getValue());
                }
                GuiLexiconStudy.this.oreSlider.setLimits(0, GuiLexiconStudy.this.oreList.getElementCount() - 8);
                return true;
            }
            
            protected void onFocusLost() {
                if (this.textLength <= 0) {
                    GuiLexiconStudy.this.buildFullOreList();
                    GuiLexiconStudy.this.oreSlider.setLimits(0, GuiLexiconStudy.this.oreList.getElementCount() - 8);
                    this.setText("");
                    this.searchUp = true;
                }
            }
            
            public boolean onMousePressed(final int mouseX, final int mouseY, final int mouseButton) {
                if (mouseButton == 1) {
                    this.rightClick = true;
                    GuiLexiconStudy.this.buildFullOreList();
                    GuiLexiconStudy.this.oreList.setSelectedIndex(0);
                    GuiLexiconStudy.this.oreSlider.setLimits(0, GuiLexiconStudy.this.oreList.getElementCount() - 8);
                    this.setText("");
                    this.setFocused(true);
                }
                return super.onMousePressed(mouseX, mouseY, mouseButton);
            }
            
            public void onMouseReleased(final int mouseX, final int mouseY) {
                if (this.rightClick) {
                    this.rightClick = false;
                }
                else {
                    super.onMouseReleased(mouseX, mouseY);
                }
            }
            
            public void drawBackground(final int mouseX, final int mouseY, final float gameTicks) {
            }
        };
        this.oreList = new ElementListBox((GuiContainerCore)this, 22, 104, 162, 82) {
            protected void onSelectionChanged(final int newIndex, final IListBoxElement newElement) {
                if (newIndex > -1) {
                    GuiLexiconStudy.this.lexicon.onSelectionChanged((String)newElement.getValue());
                }
            }
            
            protected void onScrollV(final int newStartIndex) {
                GuiLexiconStudy.this.oreSlider.setValue(newStartIndex);
            }
            
            protected void onScrollH(final int newStartIndex) {
            }
        };
        this.lexicon = container;
        this.texture = GuiLexiconStudy.TEXTURE;
        this.name = "gui.thermalfoundation.lexicon.study";
        this.field_146291_p = false;
        this.drawTitle = false;
        this.drawInventory = false;
        this.field_146999_f = 206;
        this.field_147000_g = 204;
        this.myInfo = StringHelper.localize("tab.thermalfoundation.lexicon.study.0") + "\n\n" + StringHelper.localize("tab.thermalfoundation.lexicon.study.1");
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.addTab(new TabInfo((GuiContainerCore)this, this.myInfo).setOffsets(12, 10));
        this.prevOre = new ElementButton((GuiContainerCore)this, 57, 31, "PrevOre", 206, 0, 206, 20, 206, 40, 20, 20, "thermalfoundation:textures/gui/lexicon_study.png");
        this.nextOre = new ElementButton((GuiContainerCore)this, 129, 31, "NextOre", 226, 0, 226, 20, 226, 40, 20, 20, "thermalfoundation:textures/gui/lexicon_study.png");
        this.setPreferredOre = new ElementButton((GuiContainerCore)this, 78, 59, "SetPreferred", 206, 60, 206, 80, 206, 100, 20, 20, "thermalfoundation:textures/gui/lexicon_study.png");
        this.clearPreferredOre = new ElementButton((GuiContainerCore)this, 108, 59, "ClearPreferred", 226, 60, 226, 80, 226, 100, 20, 20, "thermalfoundation:textures/gui/lexicon_study.png");
        this.oreList.borderColor = new GuiColor(120, 120, 120, 0).getColor();
        this.oreList.backgroundColor = new GuiColor(0, 0, 0, 48).getColor();
        this.addElement((ElementBase)this.prevOre);
        this.addElement((ElementBase)this.nextOre);
        this.addElement((ElementBase)this.setPreferredOre);
        this.addElement((ElementBase)this.clearPreferredOre);
        this.addElement((ElementBase)this.searchBox);
        this.addElement((ElementBase)this.oreList);
        this.buildFullOreList();
        this.lexicon.onSelectionChanged((String)this.oreList.getSelectedElement().getValue());
        this.addElement((ElementBase)(this.oreSlider = new SliderVertical(this, 184, 105, 8, 80, this.oreList.getElementCount() - 8) {
            public void onValueChanged(final int value) {
                GuiLexiconStudy.this.oreList.scrollToV(value);
            }
        }));
        Keyboard.enableRepeatEvents(true);
    }
    
    public void func_146281_b() {
        Keyboard.enableRepeatEvents(false);
        super.func_146281_b();
    }
    
    protected void updateElementInformation() {
        if (this.lexicon.hasMultipleOres()) {
            this.prevOre.setActive();
            this.nextOre.setActive();
            this.prevOre.setToolTip("gui.thermalfoundation.lexicon.prevEntry");
            this.nextOre.setToolTip("gui.thermalfoundation.lexicon.nextEntry");
        }
        else {
            this.prevOre.setDisabled();
            this.nextOre.setDisabled();
            this.prevOre.setToolTip("gui.thermalfoundation.lexicon.singleEntry");
            this.nextOre.setToolTip("gui.thermalfoundation.lexicon.singleEntry");
        }
        if (this.lexicon.canSetPreferred()) {
            this.setPreferredOre.setActive();
            this.setPreferredOre.setToolTip("gui.thermalfoundation.lexicon.setPreference");
        }
        else {
            this.setPreferredOre.setDisabled();
            this.setPreferredOre.clearToolTip();
        }
        if (this.lexicon.hasPreferredOre()) {
            this.clearPreferredOre.setActive();
            this.clearPreferredOre.setToolTip("gui.thermalfoundation.lexicon.clearPreference");
        }
        else {
            this.clearPreferredOre.setDisabled();
            this.clearPreferredOre.clearToolTip();
        }
    }
    
    public void handleElementButtonClick(final String buttonName, final int mouseButton) {
        if (buttonName.equalsIgnoreCase("PrevOre")) {
            PacketTFBase.sendLexiconStudyPacketToServer(0);
        }
        else if (buttonName.equalsIgnoreCase("NextOre")) {
            PacketTFBase.sendLexiconStudyPacketToServer(1);
        }
        else if (buttonName.equalsIgnoreCase("SetPreferred")) {
            PacketTFBase.sendLexiconStudyPacketToServer(2);
        }
        else if (buttonName.equalsIgnoreCase("ClearPreferred")) {
            PacketTFBase.sendLexiconStudyPacketToServer(3);
        }
    }
    
    protected void func_146979_b(final int x, final int y) {
        this.field_146289_q.func_78276_b(StringHelper.localize(this.name), this.getCenteredOffset(StringHelper.localize(this.name)), 16, 14531357);
        if (!this.searchBox.isFocused() && this.searchBox.getText().isEmpty()) {
            this.field_146289_q.func_78276_b(this.searchLocal, this.getCenteredOffset(this.searchLocal), 88, 14737632);
        }
        super.func_146979_b(x, y);
    }
    
    protected void buildOreList(final String search) {
        this.oreList.removeAll();
        for (final String oreName : LexiconManager.getSortedOreNames()) {
            if (oreName.toLowerCase(Locale.US).contains(search.toLowerCase(Locale.US))) {
                this.oreList.add((IListBoxElement)new ListBoxElementText(oreName));
            }
        }
    }
    
    protected void buildFullOreList() {
        this.oreList.removeAll();
        for (final String oreName : LexiconManager.getSortedOreNames()) {
            this.oreList.add((IListBoxElement)new ListBoxElementText(oreName));
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalfoundation:textures/gui/lexicon_study.png");
    }
}
