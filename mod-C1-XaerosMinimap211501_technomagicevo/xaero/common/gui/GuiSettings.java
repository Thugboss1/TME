// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import com.google.common.base.Objects;
import xaero.common.XaeroMinimapSession;
import net.minecraft.client.settings.KeyBinding;
import xaero.common.misc.Misc;
import net.minecraft.client.gui.ScaledResolution;
import xaero.common.gui.widget.GuiWidgetButton;
import xaero.common.settings.ModOptions;
import java.io.IOException;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.gui.GuiButton;
import java.util.Collection;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import java.util.function.Function;
import xaero.common.misc.KeySortableByOther;
import java.util.ArrayList;
import xaero.common.settings.ModSettings;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;
import net.minecraft.client.gui.GuiTextField;
import xaero.common.gui.widget.WidgetScreen;

public abstract class GuiSettings extends ScreenBase implements WidgetScreen
{
    protected int entriesPerPage;
    protected ISettingEntry[] entries;
    private boolean buttonClicked;
    private GuiTextField focusedField;
    protected String entryFilter;
    private boolean foundSomething;
    protected String title;
    protected String screenTitle;
    protected int page;
    protected int maxPage;
    private MyTinyButton nextButton;
    private MyTinyButton prevButton;
    private GuiTextField searchField;
    protected boolean canSearch;
    private boolean shouldRefocusSearch;
    
    public GuiSettings(final IXaeroMinimap modMain, final String title, final GuiScreen backScreen, final GuiScreen escScreen) {
        super(modMain, backScreen, escScreen);
        this.entriesPerPage = 12;
        this.entryFilter = "";
        this.canSearch = true;
        this.title = title;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.screenTitle = this.title;
        this.field_146292_n.clear();
        this.field_146292_n.add(new GuiActionButton(this.field_146294_l / 2 - 100, this.field_146295_m / 6 + 168, 200, 20, I18n.func_135052_a("gui.xaero_back", new Object[0])) {
            @Override
            protected void onPress() {
                GuiSettings.this.goBack();
            }
        });
        final int verticalOffset = this.canSearch ? 24 : 0;
        if (this.entries != null) {
            final boolean canEditIngameSettings = ModSettings.canEditIngameSettings();
            final ArrayList<KeySortableByOther<ISettingEntry>> sortingList = new ArrayList<KeySortableByOther<ISettingEntry>>();
            final String comparisonFilter = this.entryFilter.toLowerCase();
            for (int i = 0; i < this.entries.length; ++i) {
                final ISettingEntry entry = this.entries[i];
                final String entrySearchString = entry.getStringForSearch(this.modMain).toLowerCase();
                if (entrySearchString != null) {
                    final int positionInEntryString = entrySearchString.indexOf(comparisonFilter);
                    if (positionInEntryString != -1) {
                        final KeySortableByOther<ISettingEntry> sortableEntry = new KeySortableByOther<ISettingEntry>(entry, new Comparable[] { positionInEntryString });
                        sortingList.add(sortableEntry);
                    }
                }
            }
            final ArrayList<ISettingEntry> filteredEntries = sortingList.stream().sorted().map((Function<? super Object, ?>)new Function<KeySortableByOther<ISettingEntry>, ISettingEntry>() {
                @Override
                public ISettingEntry apply(final KeySortableByOther<ISettingEntry> sortingKey) {
                    return sortingKey.getKey();
                }
            }).collect(new Supplier<ArrayList<ISettingEntry>>() {
                @Override
                public ArrayList<ISettingEntry> get() {
                    return new ArrayList<ISettingEntry>();
                }
            }, (BiConsumer<ArrayList<ISettingEntry>, ? super Object>)new BiConsumer<ArrayList<ISettingEntry>, ISettingEntry>() {
                @Override
                public void accept(final ArrayList<ISettingEntry> l, final ISettingEntry entry) {
                    l.add(entry);
                }
            }, new BiConsumer<ArrayList<ISettingEntry>, ArrayList<ISettingEntry>>() {
                @Override
                public void accept(final ArrayList<ISettingEntry> l, final ArrayList<ISettingEntry> l2) {
                    l.addAll(l2);
                }
            });
            if (!filteredEntries.isEmpty()) {
                this.foundSomething = true;
                this.maxPage = (int)Math.ceil(filteredEntries.size() / (double)this.entriesPerPage) - 1;
                if (this.page > this.maxPage) {
                    this.page = this.maxPage;
                }
                final int firstEntry = this.entriesPerPage * this.page;
                for (int entryCount = Math.min(filteredEntries.size() - firstEntry, this.entriesPerPage), j = 0; j < entryCount; ++j) {
                    final ISettingEntry entry2 = filteredEntries.get(firstEntry + j);
                    final GuiButton optionWidget = entry2.createWidget(this.field_146294_l / 2 - 205 + j % 2 * 210, this.field_146295_m / 7 + verticalOffset + 24 * (j >> 1), 200, this.modMain, this.field_146294_l, canEditIngameSettings);
                    this.func_189646_b(optionWidget);
                }
            }
            else {
                this.foundSomething = false;
                this.page = 0;
                this.maxPage = 0;
            }
        }
        this.screenTitle = this.screenTitle + " (" + (this.page + 1) + "/" + (this.maxPage + 1) + ")";
        this.nextButton = new MyTinyButton(0, this.field_146294_l / 2 + 131, this.field_146295_m / 7 + 144 + verticalOffset, I18n.func_135052_a("gui.xaero_next", new Object[0]));
        this.prevButton = new MyTinyButton(0, this.field_146294_l / 2 - 205, this.field_146295_m / 7 + 144 + verticalOffset, I18n.func_135052_a("gui.xaero_previous", new Object[0]));
        if (this.maxPage > 0) {
            this.func_189646_b((GuiButton)this.nextButton);
            this.func_189646_b((GuiButton)this.prevButton);
            this.nextButton.field_146124_l = (this.page < this.maxPage);
            this.prevButton.field_146124_l = (this.page > 0);
        }
        this.modMain.getWidgetScreenHandler().initialize(this, this.field_146294_l, this.field_146295_m);
        if (this.canSearch) {
            final boolean shouldFocusSearch = this.shouldRefocusSearch;
            this.shouldRefocusSearch = false;
            int cursorPos = 0;
            if (shouldFocusSearch) {
                cursorPos = this.searchField.func_146198_h();
            }
            (this.searchField = new GuiTextField(0, this.field_146289_q, this.field_146294_l / 2 - 100, this.field_146295_m / 7, 200, 20)).func_146180_a(this.entryFilter);
            if (shouldFocusSearch) {
                this.setFocusedField(this.searchField);
                this.searchField.func_146195_b(true);
                this.searchField.func_146190_e(cursorPos);
                this.searchField.func_146199_i(cursorPos);
            }
        }
        Keyboard.enableRepeatEvents(true);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        if (this.canSearch) {
            this.searchField.func_146178_a();
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton par1GuiButton) throws IOException {
        super.func_146284_a(par1GuiButton);
        this.buttonClicked = true;
        if (par1GuiButton.field_146124_l) {
            final int var2 = this.field_146297_k.field_71474_y.field_74335_Z;
            if (par1GuiButton == this.nextButton) {
                this.onNextButton();
                return;
            }
            if (par1GuiButton == this.prevButton) {
                this.onPrevButton();
                return;
            }
            try {
                if (par1GuiButton instanceof MySmallButton) {
                    this.modMain.getGuiHelper().openSettingsGui(((MySmallButton)par1GuiButton).returnModOptions());
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            if (par1GuiButton instanceof MySmallButton && ((MySmallButton)par1GuiButton).returnModOptions() != null) {
                try {
                    this.modMain.getSettings().setOptionValue(((MySmallButton)par1GuiButton).returnModOptions(), 1);
                }
                catch (final IOException e2) {
                    e2.printStackTrace();
                }
                par1GuiButton.field_146126_j = this.modMain.getSettings().getKeyBinding(ModOptions.getModOptions(par1GuiButton.field_146127_k));
            }
            if (par1GuiButton.field_146127_k == 200) {
                this.goBack();
            }
            if (par1GuiButton instanceof GuiWidgetButton) {
                this.modMain.getWidgetScreenHandler().handleButton(this, (GuiWidgetButton)par1GuiButton);
            }
            if (this.field_146297_k.field_71474_y.field_74335_Z != var2) {
                final ScaledResolution var3 = new ScaledResolution(this.field_146297_k);
                final int var4 = var3.func_78326_a();
                final int var5 = var3.func_78328_b();
                this.func_146280_a(this.field_146297_k, var4, var5);
            }
        }
    }
    
    public void func_73863_a(final int par1, final int par2, final float par3) {
        this.func_146276_q_();
        this.modMain.getWidgetScreenHandler().render(this, this.field_146294_l, this.field_146295_m, par1, par2, this.guiScaleFactor);
        this.func_73732_a(this.field_146289_q, this.screenTitle, this.field_146294_l / 2, 5, 16777215);
        super.func_73863_a(par1, par2, par3);
        if (this.canSearch) {
            if (!this.foundSomething) {
                this.func_73732_a(this.field_146297_k.field_71466_p, I18n.func_135052_a("gui.xaero_settings_not_found", new Object[0]), this.field_146294_l / 2, this.field_146295_m / 7 + 29, 16777215);
            }
            if (!this.searchField.func_146206_l() && this.searchField.func_146179_b().isEmpty()) {
                Misc.setFieldText(this.searchField, I18n.func_135052_a("gui.xaero_settings_search_placeholder", new Object[0]), -11184811);
                this.searchField.func_146190_e(0);
            }
            this.searchField.func_146194_f();
            if (!this.searchField.func_146206_l()) {
                Misc.setFieldText(this.searchField, this.entryFilter);
            }
        }
        this.renderTooltips(par1, par2, par3);
    }
    
    @Override
    public void addButtonVisible(final GuiButton button) {
        this.func_189646_b(button);
    }
    
    @Override
    public <S extends GuiScreen & WidgetScreen> S getScreen() {
        return (S)this;
    }
    
    @Override
    protected void onExit(final GuiScreen screen) {
        try {
            this.modMain.getSettings().saveSettings();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        super.onExit(screen);
    }
    
    public void func_73869_a(final char par1, final int par2) throws IOException {
        super.func_73869_a(par1, par2);
        if (this.focusedField == null) {
            if (Misc.inputMatchesKeyBinding(false, par2, (KeyBinding)this.modMain.getSettingsKey())) {
                this.onClose();
            }
        }
        else {
            this.focusedField.func_146201_a(par1, par2);
        }
        if (this.canSearch) {
            this.updateSearch();
        }
    }
    
    public void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        this.modMain.getWidgetScreenHandler().handleClick(this, this.field_146294_l, this.field_146295_m, mouseX, mouseY, this.guiScaleFactor);
        this.buttonClicked = false;
        super.func_73864_a(mouseX, mouseY, mouseButton);
        if (this.canSearch) {
            if (this.searchField.func_146192_a(mouseX, mouseY, mouseButton)) {
                this.setFocusedField(this.searchField);
            }
            else {
                this.setFocusedField(null);
            }
        }
        if (!this.buttonClicked && Misc.inputMatchesKeyBinding(true, mouseButton, (KeyBinding)this.modMain.getSettingsKey())) {
            this.goBack();
        }
    }
    
    public void setFocusedField(final GuiTextField focusedField) {
        if (this.focusedField != focusedField && this.focusedField != null) {
            this.focusedField.func_146195_b(false);
        }
        this.focusedField = focusedField;
    }
    
    protected void onNextButton() {
        ++this.page;
        this.func_146280_a(this.field_146297_k, this.field_146294_l, this.field_146295_m);
    }
    
    protected void onPrevButton() {
        --this.page;
        this.func_146280_a(this.field_146297_k, this.field_146294_l, this.field_146295_m);
    }
    
    protected static ISettingEntry[] entriesFromOptions(final ModOptions[] options) {
        final ISettingEntry[] result = new ISettingEntry[options.length];
        for (int i = 0; i < options.length; ++i) {
            result[i] = new ConfigSettingEntry(options[i]);
        }
        return result;
    }
    
    protected void resetConfirmResult(final boolean result, final GuiScreen parent, final GuiScreen escScreen) {
        if (result) {
            final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
            if (minimapSession != null) {
                minimapSession.getMinimapProcessor().setToResetImage(true);
            }
            try {
                this.modMain.resetSettings();
                this.modMain.getSettings().saveSettings();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
            this.modMain.getInterfaces().getMinimapInterface().getMinimapFBORenderer().resetEntityIcons();
        }
        this.modMain.getGuiHelper().onResetCancel(parent, escScreen);
    }
    
    public ISettingEntry[] getEntriesCopy() {
        if (this.entries == null) {
            return null;
        }
        final ISettingEntry[] result = new ISettingEntry[this.entries.length];
        System.arraycopy(this.entries, 0, result, 0, this.entries.length);
        return result;
    }
    
    private void updateSearch() {
        if (this.searchField.func_146206_l()) {
            final String newValue = this.searchField.func_146179_b();
            if (!Objects.equal((Object)this.entryFilter, (Object)newValue)) {
                this.entryFilter = this.searchField.func_146179_b();
                this.shouldRefocusSearch = true;
                this.page = 0;
                this.func_146280_a(this.field_146297_k, this.field_146294_l, this.field_146295_m);
            }
        }
    }
}
