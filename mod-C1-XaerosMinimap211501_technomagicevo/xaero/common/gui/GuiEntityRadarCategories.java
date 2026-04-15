// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import net.minecraft.client.gui.FontRenderer;
import java.util.List;
import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.ScaledResolution;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import java.util.Iterator;
import net.minecraft.client.resources.I18n;
import xaero.common.settings.ModSettings;
import xaero.common.settings.ModOptions;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;
import xaero.common.graphics.CursorBox;
import java.util.ArrayList;

public class GuiEntityRadarCategories extends ScreenBase implements IDropDownCallback
{
    private final int ROW_HEIGHT = 25;
    protected String screenTitle;
    private ArrayList<RadarCategory> categories;
    private boolean dropped;
    private String[] colorOptions;
    public CursorBox nameTooltip;
    public CursorBox iconTooltip;
    
    public GuiEntityRadarCategories(final IXaeroMinimap modMain, final GuiScreen par1GuiScreen, final GuiScreen escape) {
        super(modMain, par1GuiScreen, escape);
        this.nameTooltip = new CursorBox("gui.xaero_box_entity_radar_names");
        this.iconTooltip = new CursorBox("gui.xaero_box_entity_radar_icons");
        this.categories = new ArrayList<RadarCategory>();
        this.colorOptions = this.createColorOptions();
        final String[] playerOptions = new String[this.colorOptions.length + 1];
        final String[] teamOptions = new String[this.colorOptions.length + 1];
        final String[] tamedOptions = new String[this.colorOptions.length + 1];
        for (int i = 0; i < this.colorOptions.length; ++i) {
            playerOptions[i] = this.colorOptions[i];
            teamOptions[i + 1] = this.colorOptions[i];
            tamedOptions[i + 1] = this.colorOptions[i];
        }
        playerOptions[this.colorOptions.length] = "gui.xaero_team_colours";
        teamOptions[0] = "gui.xaero_players";
        tamedOptions[0] = "gui.xaero_untamed_color";
        final ModSettings settings = modMain.getSettings();
        this.categories.add(new RadarCategory("gui.xaero_players", (settings.playersColor != -1) ? settings.playersColor : this.colorOptions.length, settings.playerNames, settings.playerIcons, 3, this.categories.size(), playerOptions, ModOptions.PLAYERS) {
            @Override
            public void onConfirm(final ModSettings settings) {
                settings.playersColor = ((this.color < GuiEntityRadarCategories.this.colorOptions.length) ? this.color : -1);
                settings.playerNames = this.names;
                settings.playerIcons = this.icons;
            }
        });
        this.categories.add(new RadarCategory("gui.xaero_other_teams", settings.otherTeamColor + 1, settings.otherTeamsNames, -4, 4, this.categories.size(), teamOptions, ModOptions.DISPLAY_OTHER_TEAM) {
            @Override
            public void onConfirm(final ModSettings settings) {
                settings.otherTeamColor = this.color - 1;
                settings.otherTeamsNames = this.names;
            }
        });
        this.categories.add(new RadarCategory("gui.xaero_mobs", settings.mobsColor, settings.friendlyMobNames, settings.mobIcons, 3, this.categories.size(), this.colorOptions, ModOptions.MOBS) {
            @Override
            public void onConfirm(final ModSettings settings) {
                settings.mobsColor = this.color;
                settings.friendlyMobNames = this.names;
                settings.mobIcons = this.icons;
            }
        });
        this.categories.add(new RadarCategory("gui.xaero_hostile", settings.hostileColor, settings.hostileMobNames, settings.hostileIcons, 3, this.categories.size(), this.colorOptions, ModOptions.HOSTILE) {
            @Override
            public void onConfirm(final ModSettings settings) {
                settings.hostileColor = this.color;
                settings.hostileMobNames = this.names;
                settings.hostileIcons = this.icons;
            }
        });
        this.categories.add(new RadarCategory("gui.xaero_tamed", settings.tamedMobsColor + 1, settings.tamedMobNames, settings.tamedIcons, 4, this.categories.size(), tamedOptions, ModOptions.TAMED) {
            @Override
            public void onConfirm(final ModSettings settings) {
                settings.tamedMobsColor = this.color - 1;
                settings.tamedMobNames = this.names;
                settings.tamedIcons = this.icons;
            }
        });
        this.categories.add(new RadarCategory("gui.xaero_items", settings.itemsColor, settings.itemNames, -1, 3, this.categories.size(), this.colorOptions, ModOptions.ITEMS) {
            @Override
            public void onConfirm(final ModSettings settings) {
                settings.itemsColor = this.color;
                settings.itemNames = this.names;
            }
        });
        this.categories.add(new RadarCategory("gui.xaero_other", settings.otherColor, settings.otherNames, -1, 3, this.categories.size(), this.colorOptions, ModOptions.ENTITIES) {
            @Override
            public void onConfirm(final ModSettings settings) {
                settings.otherColor = this.color;
                settings.otherNames = this.names;
            }
        });
    }
    
    private String[] createColorOptions() {
        final String[] options = new String[ModSettings.ENCHANT_COLOR_NAMES.length];
        for (int i = 0; i < options.length; ++i) {
            if (i == 0) {
                options[i] = I18n.func_135052_a(ModSettings.ENCHANT_COLOR_NAMES[i], new Object[0]);
            }
            else {
                options[i] = "§" + ModSettings.ENCHANT_COLORS[i] + I18n.func_135052_a(ModSettings.ENCHANT_COLOR_NAMES[i], new Object[0]);
            }
        }
        return options;
    }
    
    @Override
    public void func_73866_w_() {
        this.screenTitle = I18n.func_135052_a("gui.xaero_entity_radar_categories", new Object[0]);
        this.field_146292_n.clear();
        this.field_146292_n.add(new MySmallButton(200, this.field_146294_l / 2 - 155, this.field_146295_m / 6 + 168, I18n.func_135052_a("gui.xaero_confirm", new Object[0])));
        this.field_146292_n.add(new MySmallButton(201, this.field_146294_l / 2 + 5, this.field_146295_m / 6 + 168, I18n.func_135052_a("gui.xaero_cancel", new Object[0])));
        for (final RadarCategory c : this.categories) {
            c.init();
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton par1GuiButton) {
        if (par1GuiButton.field_146124_l) {
            final int var2 = this.field_146297_k.field_71474_y.field_74335_Z;
            if (par1GuiButton instanceof RadarCategoryButton) {
                final RadarCategory cat = ((RadarCategoryButton)par1GuiButton).getCategory();
                if (par1GuiButton.field_146127_k == 0) {
                    cat.onSettingClicked(par1GuiButton);
                }
                else if (par1GuiButton.field_146127_k == 1) {
                    cat.names = (cat.names + 1) % cat.totalNames;
                    par1GuiButton.field_146126_j = I18n.func_135052_a(ModSettings.ENTITY_NAMES_OPTIONS[cat.names], new Object[0]);
                }
                else if (par1GuiButton.field_146127_k == 2) {
                    cat.icons = (cat.icons + 1) % cat.totalNames;
                    par1GuiButton.field_146126_j = I18n.func_135052_a(ModSettings.ENTITY_ICONS_OPTIONS[cat.icons], new Object[0]);
                }
            }
            if (par1GuiButton.field_146127_k == 200) {
                final ModSettings settings = this.modMain.getSettings();
                for (final RadarCategory c : this.categories) {
                    c.onConfirm(settings);
                    c.onDisplayOptionConfirm(settings);
                }
                try {
                    settings.saveSettings();
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
                this.goBack();
            }
            if (par1GuiButton.field_146127_k == 201) {
                this.goBack();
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
        this.func_73732_a(this.field_146289_q, this.screenTitle, this.field_146294_l / 2, 5, 16777215);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.xaero_entity_radar_category", new Object[0]), this.field_146294_l / 2 - 176, this.field_146295_m / 12, -1);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.xaero_entity_radar_color", new Object[0]), this.field_146294_l / 2 - 76, this.field_146295_m / 12, -1);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.xaero_entity_radar_visiblity", new Object[0]), this.field_146294_l / 2 + 24, this.field_146295_m / 12, -1);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.xaero_entity_radar_names", new Object[0]), this.field_146294_l / 2 + 100, this.field_146295_m / 12, -1);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.xaero_entity_radar_icons", new Object[0]), this.field_146294_l / 2 + 176, this.field_146295_m / 12, -1);
        for (final RadarCategory c : this.categories) {
            c.render(par1, par2, par3);
        }
        if (this.dropped) {
            super.func_73863_a(0, 0, par3);
        }
        else {
            super.func_73863_a(par1, par2, par3);
        }
        this.dropped = false;
        for (final RadarCategory c : this.categories) {
            if (c.onDropdownRender(par1, par2, par3, true)) {
                this.dropped = true;
            }
        }
        for (final RadarCategory c : this.categories) {
            c.onDropdownRender(par1, par2, par3, false);
        }
        for (int k = 0; k < this.field_146292_n.size(); ++k) {
            final GuiButton b = this.field_146292_n.get(k);
            if (b instanceof MyTinyButton) {
                final MyTinyButton optionWidget = (MyTinyButton)b;
                if (optionWidget.field_146124_l && optionWidget.getTooltip() != null && par1 >= b.field_146128_h && par2 >= b.field_146129_i && par1 < b.field_146128_h + b.field_146120_f && par2 < b.field_146129_i + b.field_146121_g) {
                    optionWidget.getTooltip().drawBox(par1, par2, this.field_146294_l, this.field_146295_m);
                }
            }
        }
    }
    
    @Override
    public boolean onSelected(final GuiDropDown menu, final int selected) {
        for (final RadarCategory c : this.categories) {
            if (c.onDropdownSelect(menu, selected)) {
                return true;
            }
        }
        return false;
    }
    
    public void func_73864_a(final int par1, final int par2, final int par3) throws IOException {
        for (final RadarCategory c : this.categories) {
            if (c.onClick(par1, par2, par3, false)) {
                return;
            }
        }
        for (final RadarCategory c : this.categories) {
            if (c.onClick(par1, par2, par3, true)) {
                return;
            }
        }
        super.func_73864_a(par1, par2, par3);
    }
    
    public void func_146286_b(final int par1, final int par2, final int par3) {
        for (final RadarCategory c : this.categories) {
            c.onRelease(par1, par2, par3);
        }
        super.func_146286_b(par1, par2, par3);
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        final int wheel = Mouse.getEventDWheel() / 120;
        if (wheel != 0) {
            final ScaledResolution var3 = new ScaledResolution(this.field_146297_k);
            final int mouseXScaled = Mouse.getX() / var3.func_78325_e();
            final int mouseYScaled = var3.func_78328_b() - 1 - Mouse.getY() / var3.func_78325_e();
            for (final RadarCategory c : this.categories) {
                if (c.onScroll(mouseXScaled, mouseYScaled, wheel)) {
                    return;
                }
            }
        }
    }
    
    static /* synthetic */ GuiButton access$400(final GuiEntityRadarCategories x0, final GuiButton x1) {
        return x0.func_189646_b(x1);
    }
    
    public abstract class RadarCategory
    {
        String name;
        int index;
        GuiDropDown dropdown;
        int color;
        int names;
        int icons;
        boolean display;
        boolean initialDisplay;
        int totalNames;
        String[] dropdownOptions;
        ModOptions displayOption;
        
        public RadarCategory(final String name, final int color, final int names, final int icons, final int totalNames, final int index, final String[] dropdownOptions, final ModOptions displayOption) {
            this.name = name;
            this.color = color;
            this.names = names;
            this.icons = icons;
            final boolean clientBooleanValue = GuiEntityRadarCategories.this.modMain.getSettings().getClientBooleanValue(displayOption);
            this.initialDisplay = clientBooleanValue;
            this.display = clientBooleanValue;
            this.index = index;
            this.dropdownOptions = dropdownOptions;
            this.displayOption = displayOption;
            this.totalNames = totalNames;
        }
        
        public void init() {
            this.dropdown = new GuiDropDown(this.dropdownOptions, GuiEntityRadarCategories.this.field_146294_l / 2 - 136, GuiEntityRadarCategories.this.field_146295_m / 12 + 20 + 25 * this.index, 120, this.color, GuiEntityRadarCategories.this);
            GuiEntityRadarCategories.this.field_146292_n.add(new RadarCategoryButton(this, null, 0, GuiEntityRadarCategories.this.field_146294_l / 2 - 13, GuiEntityRadarCategories.this.field_146295_m / 12 + 16 + 25 * this.index, ModOptions.MOBS, this.getDisplayButtonText()));
            GuiEntityRadarCategories.this.field_146292_n.add(new RadarCategoryButton(this, GuiEntityRadarCategories.this.nameTooltip, 1, GuiEntityRadarCategories.this.field_146294_l / 2 + 63, GuiEntityRadarCategories.this.field_146295_m / 12 + 16 + 25 * this.index, I18n.func_135052_a(ModSettings.ENTITY_NAMES_OPTIONS[this.names], new Object[0])));
            int icons = this.icons;
            if (icons < 0) {
                icons = -icons - 1;
            }
            final MyTinyButton iconsButton = new RadarCategoryButton(this, GuiEntityRadarCategories.this.iconTooltip, 2, GuiEntityRadarCategories.this.field_146294_l / 2 + 139, GuiEntityRadarCategories.this.field_146295_m / 12 + 16 + 25 * this.index, I18n.func_135052_a(ModSettings.ENTITY_ICONS_OPTIONS[icons], new Object[0]));
            if (this.icons < 0) {
                iconsButton.field_146124_l = false;
            }
            GuiEntityRadarCategories.access$400(GuiEntityRadarCategories.this, iconsButton);
        }
        
        public void render(final int par1, final int par2, final float par3) {
            GuiEntityRadarCategories.this.func_73732_a(GuiEntityRadarCategories.this.field_146289_q, I18n.func_135052_a(this.name, new Object[0]), GuiEntityRadarCategories.this.field_146294_l / 2 - 176, GuiEntityRadarCategories.this.field_146295_m / 12 + 22 + 25 * this.index, -5592406);
        }
        
        public boolean onDropdownRender(final int par1, final int par2, final float par3, final boolean closed) {
            if (closed == this.dropdown.isClosed()) {
                this.dropdown.drawButton(par1, par2, GuiEntityRadarCategories.this.field_146295_m);
                return false;
            }
            return true;
        }
        
        public boolean onDropdownSelect(final GuiDropDown menu, final int selected) {
            if (menu == this.dropdown) {
                this.color = selected;
                return true;
            }
            return false;
        }
        
        public boolean onClick(final double par1, final double par2, final int par3, final boolean closed) {
            if (closed == this.dropdown.isClosed() && this.dropdown.onDropDown((int)par1, (int)par2, GuiEntityRadarCategories.this.field_146295_m)) {
                this.dropdown.mouseClicked((int)par1, (int)par2, par3, GuiEntityRadarCategories.this.field_146295_m);
                return true;
            }
            this.dropdown.setClosed(true);
            return false;
        }
        
        public boolean onRelease(final double par1, final double par2, final int par3) {
            this.dropdown.mouseReleased((int)par1, (int)par2, par3, GuiEntityRadarCategories.this.field_146295_m);
            return true;
        }
        
        public boolean onScroll(final int mouseXScaled, final int mouseYScaled, final double wheel) {
            if (!this.dropdown.isClosed() && this.dropdown.onDropDown(mouseXScaled, mouseYScaled, GuiEntityRadarCategories.this.field_146295_m)) {
                this.dropdown.mouseScrolled((int)wheel, mouseXScaled, mouseYScaled, GuiEntityRadarCategories.this.field_146295_m);
                return true;
            }
            return false;
        }
        
        private void onSettingClicked(final GuiButton b) {
            this.display = !this.display;
            b.field_146126_j = this.getDisplayButtonText();
        }
        
        private String getDisplayButtonText() {
            String s = "";
            final boolean serverSetting = GuiEntityRadarCategories.this.modMain.getSettings().getBooleanValue(this.displayOption);
            s = s + ModSettings.getTranslation(this.display) + ((serverSetting != this.initialDisplay) ? ("§e (" + ModSettings.getTranslation(serverSetting) + ")") : "");
            return s;
        }
        
        public void onDisplayOptionConfirm(final ModSettings settings) {
            if (this.display != this.initialDisplay) {
                try {
                    settings.setOptionValue(this.displayOption, 1);
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
        }
        
        public abstract void onConfirm(final ModSettings p0);
    }
}
