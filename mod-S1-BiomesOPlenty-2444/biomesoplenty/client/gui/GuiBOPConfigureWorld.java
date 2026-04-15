// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.client.gui;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.GuiListButton;
import java.io.IOException;
import net.minecraft.client.resources.I18n;
import com.google.common.primitives.Floats;
import biomesoplenty.common.world.BOPWorldSettings;
import com.google.common.base.Predicate;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCreateWorld;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiSlider;
import net.minecraft.client.gui.GuiScreen;

@SideOnly(Side.CLIENT)
public class GuiBOPConfigureWorld extends GuiScreen implements GuiSlider.FormatHelper, GuiBOPPageList.GuiResponder
{
    private GuiCreateWorld parentScreen;
    protected String screenTitle;
    protected String pageInfo;
    protected String page0Title;
    protected String[] pageNames;
    private GuiBOPPageManager pageManager;
    private GuiButton doneButton;
    private GuiButton defaultsButton;
    private GuiButton prevButton;
    private GuiButton nextButton;
    private GuiButton yesButton;
    private GuiButton noButton;
    private int modalAction;
    private boolean field_175340_C;
    private Predicate validFloatPredicate;
    private BOPWorldSettings settings;
    
    public GuiBOPConfigureWorld(final GuiScreen parentScreen, final String settingsStringIn) {
        this.screenTitle = "Customize World Settings";
        this.pageInfo = "Page 1 of 3";
        this.page0Title = "Basic Settings";
        this.modalAction = 0;
        this.field_175340_C = false;
        this.validFloatPredicate = (Predicate)new Predicate() {
            public boolean tryParseValidFloat(final String p_178956_1_) {
                final Float f = Floats.tryParse(p_178956_1_);
                return p_178956_1_.length() == 0 || (f != null && Floats.isFinite((float)f) && f >= 0.0f);
            }
            
            public boolean apply(final Object p_apply_1_) {
                return this.tryParseValidFloat((String)p_apply_1_);
            }
        };
        this.parentScreen = (GuiCreateWorld)parentScreen;
        if (settingsStringIn.isEmpty()) {
            this.settings = new BOPWorldSettings();
        }
        else {
            this.settings = new BOPWorldSettings(settingsStringIn);
        }
    }
    
    public void func_73866_w_() {
        this.screenTitle = I18n.func_135052_a("options.customizeTitle", new Object[0]);
        this.field_146292_n.clear();
        this.field_146292_n.add(this.prevButton = new GuiButton(Actions.PREVIOUS.getId(), 20, 5, 80, 20, I18n.func_135052_a("createWorld.customize.custom.prev", new Object[0])));
        this.field_146292_n.add(this.nextButton = new GuiButton(Actions.NEXT.getId(), this.field_146294_l - 100, 5, 80, 20, I18n.func_135052_a("createWorld.customize.custom.next", new Object[0])));
        this.field_146292_n.add(this.defaultsButton = new GuiButton(Actions.DEFAULTS.getId(), this.field_146294_l / 2 - 187, this.field_146295_m - 27, 90, 20, I18n.func_135052_a("createWorld.customize.custom.defaults", new Object[0])));
        this.field_146292_n.add(this.doneButton = new GuiButton(Actions.DONE.getId(), this.field_146294_l / 2 + 98, this.field_146295_m - 27, 90, 20, I18n.func_135052_a("gui.done", new Object[0])));
        this.yesButton = new GuiButton(Actions.YES.getId(), this.field_146294_l / 2 - 55, 160, 50, 20, I18n.func_135052_a("gui.yes", new Object[0]));
        this.yesButton.field_146125_m = false;
        this.field_146292_n.add(this.yesButton);
        this.noButton = new GuiButton(Actions.NO.getId(), this.field_146294_l / 2 + 5, 160, 50, 20, I18n.func_135052_a("gui.no", new Object[0]));
        this.noButton.field_146125_m = false;
        this.field_146292_n.add(this.noButton);
        this.setupPages();
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        this.pageManager.getActivePage().func_178039_p();
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        if (this.modalAction == 0 && !this.field_175340_C) {
            this.pageManager.getActivePage().mouseClicked(mouseX, mouseY, mouseButton);
        }
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int state) {
        super.func_146286_b(mouseX, mouseY, state);
        if (this.field_175340_C) {
            this.field_175340_C = false;
        }
        else if (this.modalAction == 0) {
            this.pageManager.getActivePage().mouseReleased(mouseX, mouseY, state);
        }
    }
    
    private void setupPages() {
        (this.pageNames = new String[3])[0] = "World Settings";
        final GuiBOPPageList.GuiFieldEntry[] page0Fields = { new GuiBOPPageList.GuiEnumButtonEntry<Object>(GuiEntries.BIOME_SIZE.getId(), "Biome Size: %s", true, this.settings.biomeSize), new GuiBOPPageList.GuiEnumButtonEntry<Object>(GuiEntries.LAND_SCHEME.getId(), "Land Mass: %s", true, this.settings.landScheme), new GuiBOPPageList.GuiEnumButtonEntry<Object>(GuiEntries.TEMP_SCHEME.getId(), "Temperature: %s", true, this.settings.tempScheme), new GuiBOPPageList.GuiEnumButtonEntry<Object>(GuiEntries.RAIN_SCHEME.getId(), "Rainfall: %s", true, this.settings.rainScheme), new GuiBOPPageList.GuiSlideEntry(GuiEntries.AMPLITUDE.getId(), "Amplitude", true, (GuiSlider.FormatHelper)this, 0.2f, 3.0f, this.settings.amplitude), new GuiBOPPageList.GuiSlideEntry(GuiEntries.MAIN_NOISE_SCALE_X.getId(), "Main Noise Scale X", true, (GuiSlider.FormatHelper)this, 1.0f, 5000.0f, this.settings.mainNoiseScaleX), new GuiBOPPageList.GuiSlideEntry(GuiEntries.MAIN_NOISE_SCALE_Y.getId(), "Main Noise Scale Y", true, (GuiSlider.FormatHelper)this, 1.0f, 5000.0f, this.settings.mainNoiseScaleY), new GuiBOPPageList.GuiSlideEntry(GuiEntries.MAIN_NOISE_SCALE_Z.getId(), "Main Noise Scale Z", true, (GuiSlider.FormatHelper)this, 1.0f, 5000.0f, this.settings.mainNoiseScaleZ), new GuiBOPPageList.GuiSlideEntry(GuiEntries.COORDINATE_SCALE.getId(), "Coordinate Scale", true, (GuiSlider.FormatHelper)this, 1.0f, 6000.0f, this.settings.coordinateScale), new GuiBOPPageList.GuiSlideEntry(GuiEntries.HEIGHT_SCALE.getId(), "Height Scale", true, (GuiSlider.FormatHelper)this, 1.0f, 6000.0f, this.settings.heightScale), new GuiBOPPageList.GuiSlideEntry(GuiEntries.UPPER_LIMIT_SCALE.getId(), "Upper Limit Scale", true, (GuiSlider.FormatHelper)this, 1.0f, 5000.0f, this.settings.upperLimitScale), new GuiBOPPageList.GuiSlideEntry(GuiEntries.LOWER_LIMIT_SCALE.getId(), "Lower Limit Scale", true, (GuiSlider.FormatHelper)this, 1.0f, 5000.0f, this.settings.lowerLimitScale) };
        this.pageNames[1] = "Biome Settings";
        final GuiBOPPageList.GuiFieldEntry[] page1Fields = new GuiBOPPageList.GuiFieldEntry[0];
        this.pageNames[2] = "Feature Generation Settings";
        final GuiBOPPageList.GuiFieldEntry[] page2Fields = { new GuiBOPPageList.GuiButtonEntry(GuiEntries.GENERATE_BOP_GEMS.getId(), "BOP Gems", true, this.settings.generateBopGems), new GuiBOPPageList.GuiButtonEntry(GuiEntries.GENERATE_POISON_IVY.getId(), "Poison Ivy", true, this.settings.generatePoisonIvy), new GuiBOPPageList.GuiButtonEntry(GuiEntries.GENERATE_BERRY_BUSHES.getId(), "Berry Bushes", true, this.settings.generateBerryBushes), new GuiBOPPageList.GuiButtonEntry(GuiEntries.GENERATE_THORNS.getId(), "Thorns", true, this.settings.generateThorns), new GuiBOPPageList.GuiButtonEntry(GuiEntries.GENERATE_QUICKSAND.getId(), "Quicksand", true, this.settings.generateQuicksand), new GuiBOPPageList.GuiButtonEntry(GuiEntries.GENERATE_LIQUID_POISON.getId(), "Liquid Poison Pools", true, this.settings.generateLiquidPoison), new GuiBOPPageList.GuiButtonEntry(GuiEntries.GENERATE_HOT_SPRINGS.getId(), "Hot Spring Pools", true, this.settings.generateHotSprings), new GuiBOPPageList.GuiButtonEntry(GuiEntries.GENERATE_NETHER_HIVES.getId(), "Nether Hives", true, this.settings.generateNetherHives), new GuiBOPPageList.GuiButtonEntry(GuiEntries.GENERATE_END_FEATURES.getId(), "End Features", true, this.settings.generateEndFeatures) };
        (this.pageManager = new GuiBOPPageManager((GuiBOPPageDelegate[])this.createTableForFields(new GuiBOPPageList.GuiFieldEntry[][] { page0Fields, page1Fields, page2Fields }))).setup();
        this.showNewPage();
    }
    
    private GuiBOPPageTable[] createTableForFields(final GuiBOPPageList.GuiFieldEntry[]... fieldGroup) {
        final GuiBOPPageTable[] output = new GuiBOPPageTable[fieldGroup.length];
        for (int i = 0; i < fieldGroup.length; ++i) {
            final GuiBOPPageList.GuiFieldEntry[] fields = fieldGroup[i];
            output[i] = new GuiBOPPageTable(this.field_146294_l, this.field_146295_m, 32, this.field_146295_m - 32, 25, i, this, fields);
        }
        return output;
    }
    
    public String serialize() {
        return this.settings.toString().replace("\n", "");
    }
    
    public String func_175318_a(final int id, final String name, final float value) {
        return name + ": " + this.stringFormatFloat(id, value);
    }
    
    private String stringFormatFloat(final int fieldId, final float value) {
        final GuiEntries entry = GuiEntries.fromId(fieldId);
        if (entry == null) {
            return "";
        }
        switch (entry) {
            case AMPLITUDE:
            case MAIN_NOISE_SCALE_X:
            case MAIN_NOISE_SCALE_Y:
            case MAIN_NOISE_SCALE_Z:
            case COORDINATE_SCALE:
            case HEIGHT_SCALE:
            case UPPER_LIMIT_SCALE:
            case LOWER_LIMIT_SCALE: {
                return String.format("%5.3f", value);
            }
            default: {
                return "";
            }
        }
    }
    
    public void handleEnumSelection(final int fieldId, final int ordinal) {
        final GuiEntries entry = GuiEntries.fromId(fieldId);
        if (entry == null) {
            return;
        }
        switch (entry) {
            case LAND_SCHEME: {
                final BOPWorldSettings.LandMassScheme[] land_values = BOPWorldSettings.LandMassScheme.values();
                this.settings.landScheme = land_values[ordinal % land_values.length];
                break;
            }
            case TEMP_SCHEME: {
                final BOPWorldSettings.TemperatureVariationScheme[] temp_values = BOPWorldSettings.TemperatureVariationScheme.values();
                this.settings.tempScheme = temp_values[ordinal % temp_values.length];
                break;
            }
            case RAIN_SCHEME: {
                final BOPWorldSettings.RainfallVariationScheme[] rain_values = BOPWorldSettings.RainfallVariationScheme.values();
                this.settings.rainScheme = rain_values[ordinal % rain_values.length];
                break;
            }
            case BIOME_SIZE: {
                final BOPWorldSettings.BiomeSize[] size_values = BOPWorldSettings.BiomeSize.values();
                this.settings.biomeSize = size_values[ordinal % size_values.length];
                break;
            }
        }
        System.out.println("settings currently: " + this.settings.toJson());
    }
    
    public void handleBooleanSelection(final int fieldId, final boolean value) {
        final GuiEntries entry = GuiEntries.fromId(fieldId);
        if (entry == null) {
            return;
        }
        switch (entry) {
            case GENERATE_BOP_GEMS: {
                this.settings.generateBopGems = value;
                break;
            }
            case GENERATE_POISON_IVY: {
                this.settings.generatePoisonIvy = value;
                break;
            }
            case GENERATE_BERRY_BUSHES: {
                this.settings.generateBerryBushes = value;
                break;
            }
            case GENERATE_THORNS: {
                this.settings.generateThorns = value;
                break;
            }
            case GENERATE_QUICKSAND: {
                this.settings.generateQuicksand = value;
                break;
            }
            case GENERATE_LIQUID_POISON: {
                this.settings.generateLiquidPoison = value;
                break;
            }
            case GENERATE_HOT_SPRINGS: {
                this.settings.generateHotSprings = value;
                break;
            }
            case GENERATE_NETHER_HIVES: {
                this.settings.generateNetherHives = value;
                break;
            }
            case GENERATE_END_FEATURES: {
                this.settings.generateEndFeatures = value;
                break;
            }
        }
        System.out.println("settings currently: " + this.settings.toJson());
    }
    
    public void handleFloatSelection(final int fieldId, final float value) {
        final GuiEntries entry = GuiEntries.fromId(fieldId);
        if (entry == null) {
            return;
        }
        switch (entry) {
            case AMPLITUDE: {
                this.settings.amplitude = value;
                break;
            }
            case MAIN_NOISE_SCALE_X: {
                this.settings.mainNoiseScaleX = value;
                break;
            }
            case MAIN_NOISE_SCALE_Y: {
                this.settings.mainNoiseScaleY = value;
                break;
            }
            case MAIN_NOISE_SCALE_Z: {
                this.settings.mainNoiseScaleZ = value;
                break;
            }
            case COORDINATE_SCALE: {
                this.settings.coordinateScale = value;
                break;
            }
            case HEIGHT_SCALE: {
                this.settings.heightScale = value;
                break;
            }
            case UPPER_LIMIT_SCALE: {
                this.settings.upperLimitScale = value;
                break;
            }
            case LOWER_LIMIT_SCALE: {
                this.settings.lowerLimitScale = value;
                break;
            }
        }
        System.out.println("settings currently: " + this.settings.toJson());
    }
    
    public void handleStringSelection(final int fieldId, final String value) {
    }
    
    public void handleIntSelection(final int fieldId, final int value) {
    }
    
    public void func_175319_a(final int fieldId, final String value) {
        this.handleStringSelection(fieldId, value);
    }
    
    public void func_175320_a(final int fieldId, final float value) {
        this.handleFloatSelection(fieldId, value);
    }
    
    public void func_175321_a(final int fieldId, final boolean value) {
        this.handleBooleanSelection(fieldId, value);
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button.field_146124_l) {
            final Actions action = Actions.fromId(button.field_146127_k);
            if (action == null) {
                return;
            }
            switch (action) {
                case DONE: {
                    this.parentScreen.field_146334_a = this.settings.toJson();
                    System.out.println("settings sent to world screen " + this.parentScreen.field_146334_a);
                    this.field_146297_k.func_147108_a((GuiScreen)this.parentScreen);
                    break;
                }
                case PREVIOUS: {
                    this.pageManager.gotToPrevPage();
                    this.showNewPage();
                    break;
                }
                case NEXT: {
                    this.pageManager.goToNextPage();
                    this.showNewPage();
                    break;
                }
                case DEFAULTS: {
                    this.confirmSetDefaults(button.field_146127_k);
                    break;
                }
                case YES: {
                    this.handleModalClose();
                    break;
                }
                case NO: {
                    this.modalAction = 0;
                    this.handleModalClose();
                    break;
                }
            }
        }
    }
    
    private void doSetDefaults() {
        this.settings.setDefault();
        this.setupPages();
    }
    
    private void confirmSetDefaults(final int actionId) {
        this.modalAction = actionId;
        this.showModal(true);
    }
    
    private void handleModalClose() throws IOException {
        final Actions action = Actions.fromId(this.modalAction);
        if (action != null) {
            switch (action) {
                case DONE: {
                    this.func_146284_a((GuiButton)this.pageManager.getActivePage().getGui(300));
                    break;
                }
                case DEFAULTS: {
                    this.doSetDefaults();
                    break;
                }
            }
        }
        this.modalAction = 0;
        this.field_175340_C = true;
        this.showModal(false);
    }
    
    private void showModal(final boolean flag) {
        this.yesButton.field_146125_m = flag;
        this.noButton.field_146125_m = flag;
        this.doneButton.field_146124_l = !flag;
        this.prevButton.field_146124_l = !flag;
        this.nextButton.field_146124_l = !flag;
        this.defaultsButton.field_146124_l = !flag;
    }
    
    private void showNewPage() {
        this.prevButton.field_146124_l = (this.pageManager.getActivePage().pageNumber != 0);
        this.nextButton.field_146124_l = (this.pageManager.getActivePage().pageNumber != this.pageManager.getNumPages() - 1);
        this.pageInfo = I18n.func_135052_a("book.pageIndicator", new Object[] { this.pageManager.getActivePage().pageNumber + 1, this.pageManager.getNumPages() });
        this.page0Title = this.pageNames[this.pageManager.getActivePage().pageNumber];
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        super.func_73869_a(typedChar, keyCode);
        if (this.modalAction == 0) {
            switch (keyCode) {
                case 200: {
                    this.func_175327_a(1.0f);
                    break;
                }
                case 208: {
                    this.func_175327_a(-1.0f);
                    break;
                }
                default: {
                    this.pageManager.getActivePage().keyTyped(typedChar, keyCode);
                    break;
                }
            }
        }
    }
    
    private void func_175327_a(final float p_175327_1_) {
        final Gui gui = this.pageManager.getActivePage().getFocusedGuiElement();
        if (gui instanceof GuiTextField) {
            float f1 = p_175327_1_;
            if (GuiScreen.func_146272_n()) {
                f1 = p_175327_1_ * 0.1f;
                if (GuiScreen.func_146271_m()) {
                    f1 *= 0.1f;
                }
            }
            else if (GuiScreen.func_146271_m()) {
                f1 = p_175327_1_ * 10.0f;
                if (GuiScreen.func_175283_s()) {
                    f1 *= 10.0f;
                }
            }
            final GuiTextField guitextfield = (GuiTextField)gui;
            Float f2 = Floats.tryParse(guitextfield.func_146179_b());
            if (f2 != null) {
                f2 += f1;
                final int i = guitextfield.func_175206_d();
                final String s = this.stringFormatFloat(guitextfield.func_175206_d(), f2);
                guitextfield.func_146180_a(s);
                this.func_175319_a(i, s);
            }
        }
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        this.pageManager.getActivePage().func_148128_a(mouseX, mouseY, partialTicks);
        this.func_73732_a(this.field_146289_q, this.screenTitle, this.field_146294_l / 2, 2, 16777215);
        this.func_73732_a(this.field_146289_q, this.pageInfo, this.field_146294_l / 2, 12, 16777215);
        this.func_73732_a(this.field_146289_q, this.page0Title, this.field_146294_l / 2, 22, 16777215);
        super.func_73863_a(mouseX, mouseY, partialTicks);
        if (this.modalAction != 0) {
            func_73734_a(0, 0, this.field_146294_l, this.field_146295_m, Integer.MIN_VALUE);
            this.func_73730_a(this.field_146294_l / 2 - 91, this.field_146294_l / 2 + 90, 99, -2039584);
            this.func_73730_a(this.field_146294_l / 2 - 91, this.field_146294_l / 2 + 90, 185, -6250336);
            this.func_73728_b(this.field_146294_l / 2 - 91, 99, 185, -2039584);
            this.func_73728_b(this.field_146294_l / 2 + 90, 99, 185, -6250336);
            GlStateManager.func_179140_f();
            GlStateManager.func_179106_n();
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder bufferBuilder = tessellator.func_178180_c();
            this.field_146297_k.func_110434_K().func_110577_a(GuiBOPConfigureWorld.field_110325_k);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
            bufferBuilder.func_181662_b((double)(this.field_146294_l / 2 - 90), 185.0, 0.0).func_187315_a(0.0, 2.65625).func_181669_b(64, 64, 64, 64).func_181675_d();
            bufferBuilder.func_181662_b((double)(this.field_146294_l / 2 + 90), 185.0, 0.0).func_187315_a(5.625, 2.65625).func_181669_b(64, 64, 64, 64).func_181675_d();
            bufferBuilder.func_181662_b((double)(this.field_146294_l / 2 + 90), 100.0, 0.0).func_187315_a(5.625, 0.0).func_181669_b(64, 64, 64, 64).func_181675_d();
            bufferBuilder.func_181662_b((double)(this.field_146294_l / 2 - 90), 100.0, 0.0).func_187315_a(0.0, 0.0).func_181669_b(64, 64, 64, 64).func_181675_d();
            tessellator.func_78381_a();
            this.func_73732_a(this.field_146289_q, I18n.func_135052_a("createWorld.customize.custom.confirmTitle", new Object[0]), this.field_146294_l / 2, 105, 16777215);
            this.func_73732_a(this.field_146289_q, I18n.func_135052_a("createWorld.customize.custom.confirm1", new Object[0]), this.field_146294_l / 2, 125, 16777215);
            this.func_73732_a(this.field_146289_q, I18n.func_135052_a("createWorld.customize.custom.confirm2", new Object[0]), this.field_146294_l / 2, 135, 16777215);
            this.yesButton.func_191745_a(this.field_146297_k, mouseX, mouseY, partialTicks);
            this.noButton.func_191745_a(this.field_146297_k, mouseX, mouseY, partialTicks);
        }
    }
    
    private enum Actions
    {
        PREVIOUS(301), 
        NEXT(302), 
        DEFAULTS(303), 
        DONE(304), 
        YES(305), 
        NO(306);
        
        private int id;
        
        private Actions(final int id) {
            this.id = id;
        }
        
        public int getId() {
            return this.id;
        }
        
        public static Actions fromId(final int id) {
            for (final Actions action : values()) {
                if (action.id == id) {
                    return action;
                }
            }
            return null;
        }
    }
    
    private enum GuiEntries
    {
        TEMP_SCHEME(101), 
        GENERATE_BOP_GEMS(102), 
        AMPLITUDE(104), 
        BIOME_SIZE(105), 
        LAND_SCHEME(106), 
        RAIN_SCHEME(107), 
        GENERATE_POISON_IVY(117), 
        GENERATE_BERRY_BUSHES(119), 
        GENERATE_THORNS(120), 
        GENERATE_QUICKSAND(121), 
        GENERATE_LIQUID_POISON(122), 
        GENERATE_HOT_SPRINGS(123), 
        GENERATE_NETHER_HIVES(124), 
        GENERATE_END_FEATURES(126), 
        MAIN_NOISE_SCALE_X(127), 
        MAIN_NOISE_SCALE_Y(128), 
        MAIN_NOISE_SCALE_Z(129), 
        COORDINATE_SCALE(130), 
        HEIGHT_SCALE(131), 
        UPPER_LIMIT_SCALE(132), 
        LOWER_LIMIT_SCALE(133);
        
        private int id;
        
        private GuiEntries(final int id) {
            this.id = id;
        }
        
        public int getId() {
            return this.id;
        }
        
        public static GuiEntries fromId(final int id) {
            for (final GuiEntries entry : values()) {
                if (entry.id == id) {
                    return entry;
                }
            }
            return null;
        }
    }
}
