// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology.gui;

import forestry.core.gui.elements.ButtonElement;
import java.util.Collection;
import forestry.core.network.packets.PacketGuiSelectRequest;
import forestry.api.core.IErrorLogicSource;
import forestry.core.tiles.IClimatised;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketServer;
import forestry.core.utils.NetworkUtil;
import forestry.climatology.network.packets.PacketSelectClimateTargeted;
import forestry.api.climate.IClimateState;
import net.minecraft.util.math.MathHelper;
import forestry.api.gui.events.ElementEvent;
import forestry.climatology.gui.elements.HabitatSelectionElement;
import forestry.api.gui.GuiElementAlignment;
import forestry.climatology.gui.elements.SpeciesSelectionElement;
import net.minecraft.util.text.TextFormatting;
import forestry.core.utils.Translator;
import forestry.api.gui.IGuiElement;
import forestry.climatology.gui.elements.ClimateBarElement;
import forestry.api.climate.ClimateType;
import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.TankWidget;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.gui.elements.TextEditElement;
import forestry.core.gui.elements.ScrollBarElement;
import forestry.core.gui.elements.layouts.ElementGroup;
import forestry.api.climate.IClimateTransformer;
import forestry.climatology.tiles.TileHabitatFormer;
import forestry.core.gui.Drawable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.widgets.IScrollable;
import forestry.core.gui.GuiForestryTitled;

@SideOnly(Side.CLIENT)
public class GuiHabitatFormer extends GuiForestryTitled<ContainerHabitatFormer> implements IScrollable
{
    public static final ResourceLocation TEXTURE;
    private static final Drawable TEMPERATURE_FIELD;
    private static final Drawable HUMIDITY_FIELD;
    private static final Drawable SCROLLBAR_SLIDER;
    private static final Drawable CIRCLE_ENABLED_BUTTON;
    private static final Drawable CIRCLE_DISABLED_BUTTON;
    private final TileHabitatFormer tile;
    private final IClimateTransformer transformer;
    private final ElementGroup selectionPage;
    private final ScrollBarElement rangeBar;
    private TextEditElement temperatureEdit;
    private TextEditElement humidityEdit;
    
    public GuiHabitatFormer(final EntityPlayer player, final TileHabitatFormer tile) {
        super("textures/gui/habitat_former.png", new ContainerHabitatFormer(player.field_71071_by, tile), tile);
        this.transformer = tile.getTransformer();
        this.tile = tile;
        this.field_147000_g = 233;
        this.widgetManager.add(new TankWidget(this.widgetManager, 152, 17, 0));
        this.window.add(new ClimateBarElement(61, 33, this.transformer, ClimateType.TEMPERATURE));
        this.window.add(new ClimateBarElement(61, 57, this.transformer, ClimateType.HUMIDITY));
        (this.rangeBar = ((ScrollBarElement)this.window.add(new ScrollBarElement(10, 17, 12, 58, GuiHabitatFormer.SCROLLBAR_SLIDER))).setParameters(this, 1, 16, 1)).addTooltip((tooltip, element, mouseX, mouseY) -> {
            tooltip.add(Translator.translateToLocal("for.gui.habitat_former.climate.range"));
            tooltip.add(TextFormatting.GRAY + Translator.translateToLocalFormatted("for.gui.habitat_former.climate.range.blocks", this.rangeBar.getValue()));
            return;
        });
        this.window.add(new CircleButton(30, 37));
        (this.selectionPage = this.window.pane(8, 86, 164, 56)).add(new SpeciesSelectionElement(135, 22, this.transformer));
        this.selectionPage.label(Translator.translateToLocal("for.gui.habitat_former.climate.habitats"), GuiElementAlignment.TOP_CENTER).setLocation(17, 3);
        this.selectionPage.add(new HabitatSelectionElement(67, 12, this.transformer));
        this.selectionPage.label(Translator.translateToLocal("for.gui.habitat_former.climate.temperature"), GuiElementAlignment.TOP_CENTER).setLocation(-49, 5);
        this.selectionPage.drawable(7, 15, GuiHabitatFormer.TEMPERATURE_FIELD);
        (this.temperatureEdit = this.selectionPage.add(new TextEditElement(9, 17, 50, 10).setMaxLength(3))).addSelfEventHandler(ElementEvent.LoseFocus.class, event -> this.setClimate(ClimateType.TEMPERATURE, this.temperatureEdit.getValue()));
        this.selectionPage.drawable(7, 39, GuiHabitatFormer.HUMIDITY_FIELD);
        this.selectionPage.label(Translator.translateToLocal("for.gui.habitat_former.climate.humidity"), GuiElementAlignment.TOP_CENTER).setLocation(-49, 30);
        (this.humidityEdit = this.selectionPage.add(new TextEditElement(9, 41, 50, 10).setMaxLength(3))).addSelfEventHandler(ElementEvent.LoseFocus.class, event -> this.setClimate(ClimateType.HUMIDITY, this.humidityEdit.getValue()));
    }
    
    @Override
    public void func_73876_c() {
        super.func_73876_c();
        final IClimateState target = this.transformer.getTarget();
        if (this.humidityEdit != null && !this.window.isFocused(this.humidityEdit)) {
            this.humidityEdit.setValue(Integer.toString((int)(MathHelper.func_76131_a(target.getHumidity(), 0.0f, 2.0f) * 100.0f)));
        }
        if (this.temperatureEdit != null && !this.window.isFocused(this.temperatureEdit)) {
            this.temperatureEdit.setValue(Integer.toString((int)(MathHelper.func_76131_a(target.getTemperature(), 0.0f, 2.0f) * 100.0f)));
        }
        if (this.rangeBar.getValue() != this.transformer.getRange()) {
            this.updateRange();
        }
    }
    
    private void updateRange() {
        this.rangeBar.setValue(this.transformer.getRange());
    }
    
    @Override
    protected void func_146976_a(final float f, final int mouseX, final int mouseY) {
        super.func_146976_a(f, mouseX, mouseY);
        this.drawCenteredString(Translator.translateToLocal("for.gui.habitat_former.climate.temperature"), this.field_146999_f / 2, 23);
        this.drawCenteredString(Translator.translateToLocal("for.gui.habitat_former.climate.humidity"), this.field_146999_f / 2, 47);
    }
    
    private void drawCenteredString(final String text, final int x, final int y) {
        this.field_146289_q.func_175063_a(text, this.field_147003_i + (float)(x - this.field_146289_q.func_78256_a(text) / 2.0), this.field_147009_r + (float)y, 16777215);
    }
    
    public void setClimate(final ClimateType type, final String text) {
        int value;
        try {
            value = Integer.parseInt(text);
        }
        catch (final NumberFormatException exception) {
            value = 0;
        }
        final float climateValue = MathHelper.func_76131_a(value / 100.0f, 0.0f, 2.0f);
        final IClimateState target = this.transformer.getTarget();
        this.setClimate(target.setClimate(type, climateValue));
        this.sendClimateUpdate();
    }
    
    public void setClimate(final IClimateState state) {
        this.transformer.setTarget(state.copy());
    }
    
    public void sendClimateUpdate() {
        final IClimateState targetedState = this.transformer.getTarget();
        if (targetedState.isPresent()) {
            final BlockPos pos = this.tile.func_174877_v();
            NetworkUtil.sendToServer(new PacketSelectClimateTargeted(pos, targetedState));
        }
    }
    
    public IClimateState getClimate() {
        return this.transformer.getTarget();
    }
    
    @Override
    protected void addLedgers() {
        this.addClimateLedger(this.tile);
        this.addErrorLedger(this.tile);
        this.addPowerLedger(this.tile.getEnergyManager());
        this.addHintLedger("habitat_former");
    }
    
    @Override
    public void onScroll(final int value) {
        NetworkUtil.sendToServer(new PacketGuiSelectRequest(1, value));
        this.transformer.setRange(value);
    }
    
    @Override
    public boolean isFocused(final int mouseX, final int mouseY) {
        return this.rangeBar.isMouseOver();
    }
    
    static {
        TEXTURE = new ResourceLocation("forestry", "textures/gui/habitat_former.png");
        TEMPERATURE_FIELD = new Drawable(GuiHabitatFormer.TEXTURE, 204, 22, 52, 12);
        HUMIDITY_FIELD = new Drawable(GuiHabitatFormer.TEXTURE, 204, 34, 52, 12);
        SCROLLBAR_SLIDER = new Drawable(GuiHabitatFormer.TEXTURE, 176, 92, 12, 15);
        CIRCLE_ENABLED_BUTTON = new Drawable(GuiHabitatFormer.TEXTURE, 238, 110, 18, 18);
        CIRCLE_DISABLED_BUTTON = new Drawable(GuiHabitatFormer.TEXTURE, 220, 110, 18, 18);
    }
    
    private class CircleButton extends ButtonElement
    {
        private CircleButton(final int xPos, final int yPos) {
            super(xPos, yPos, 18, 18, GuiHabitatFormer.CIRCLE_DISABLED_BUTTON, GuiHabitatFormer.CIRCLE_ENABLED_BUTTON, button -> ((CircleButton)button).onButtonPressed());
            this.addTooltip((tooltip, element, mouseX, mouseY) -> tooltip.add(Translator.translateToLocal("for.gui.habitat_former.climate.circle." + (GuiHabitatFormer.this.transformer.isCircular() ? "enabled" : "disabled"))));
        }
        
        private void onButtonPressed() {
            GuiHabitatFormer.this.transformer.setCircular(!GuiHabitatFormer.this.transformer.isCircular());
            NetworkUtil.sendToServer(new PacketGuiSelectRequest(0, (int)(GuiHabitatFormer.this.transformer.isCircular() ? 1 : 0)));
        }
        
        @Override
        protected int getHoverState(final boolean mouseOver) {
            return GuiHabitatFormer.this.transformer.isCircular() ? 1 : 0;
        }
    }
}
