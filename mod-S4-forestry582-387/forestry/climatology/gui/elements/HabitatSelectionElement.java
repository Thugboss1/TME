// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology.gui.elements;

import forestry.api.gui.IGuiElement;
import java.util.Collection;
import forestry.core.render.TextureManagerForestry;
import net.minecraft.client.renderer.GlStateManager;
import forestry.core.utils.StringUtil;
import forestry.api.gui.events.GuiElementEvent;
import forestry.climatology.gui.GuiHabitatFormer;
import forestry.api.gui.events.GuiEvent;
import forestry.core.gui.elements.GuiElement;
import net.minecraft.init.Biomes;
import forestry.api.core.ForestryAPI;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.core.climate.ClimateStateHelper;
import net.minecraft.world.biome.Biome;
import forestry.api.climate.IClimateState;
import java.util.Optional;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import forestry.api.climate.IClimateTransformer;
import java.util.List;
import java.util.Comparator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.elements.layouts.ElementGroup;

@SideOnly(Side.CLIENT)
public class HabitatSelectionElement extends ElementGroup
{
    private static final Comparator<ClimateButton> BUTTON_COMPARATOR;
    private final List<ClimateButton> buttons;
    private final IClimateTransformer transformer;
    
    public HabitatSelectionElement(final int xPos, final int yPos, final IClimateTransformer transformer) {
        super(xPos, yPos, 60, 40);
        this.buttons = new ArrayList<ClimateButton>();
        this.transformer = transformer;
        int x = 0;
        int y = 0;
        for (final EnumClimate climate : EnumClimate.values()) {
            final ClimateButton button = new ClimateButton(climate, x * 20, y * 20);
            this.buttons.add(button);
            this.add(button);
            if (++x >= 3) {
                ++y;
                x = 0;
            }
        }
    }
    
    @Override
    public void drawElement(final int mouseX, final int mouseY) {
        super.drawElement(mouseX, mouseY);
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        textureManager.func_110577_a(new ResourceLocation("forestry", "textures/gui/habitat_former.png"));
        final Optional<ClimateButton> optional = this.buttons.stream().min(HabitatSelectionElement.BUTTON_COMPARATOR);
        if (!optional.isPresent()) {
            return;
        }
        final ClimateButton button = optional.get();
        this.func_73729_b(button.getX() - 1, button.getY() - 1, 0, 233, 22, 22);
    }
    
    static {
        BUTTON_COMPARATOR = Comparator.comparingDouble(rec$ -> ((ClimateButton)rec$).getComparingCode());
    }
    
    private enum EnumClimate
    {
        ICY("habitats/snow", Biomes.field_76774_n), 
        COLD("habitats/taiga", Biomes.field_76768_g), 
        HILLS("habitats/hills", Biomes.field_76780_h), 
        NORMAL("habitats/plains", Biomes.field_76772_c), 
        WARM("habitats/jungle", Biomes.field_76782_w), 
        HOT("habitats/desert", Biomes.field_76769_d);
        
        private IClimateState climateState;
        private String spriteName;
        
        private EnumClimate(final String spriteName, final Biome biome) {
            this.climateState = ClimateStateHelper.of(biome.func_185353_n(), biome.func_76727_i());
            this.spriteName = spriteName;
        }
        
        @SideOnly(Side.CLIENT)
        public TextureAtlasSprite getSprite() {
            return ForestryAPI.textureManager.getDefault(this.spriteName);
        }
    }
    
    private class ClimateButton extends GuiElement
    {
        final EnumClimate climate;
        
        private ClimateButton(final EnumClimate climate, final int xPos, final int yPos) {
            super(xPos, yPos, 20, 20);
            this.climate = climate;
            this.addSelfEventHandler((Class<? super GuiElementEvent>)GuiEvent.DownEvent.class, event -> {
                final IClimateState climateState = climate.climateState;
                final GuiHabitatFormer former = (GuiHabitatFormer)this.getWindow().getGui();
                former.setClimate(climateState);
                former.sendClimateUpdate();
                return;
            });
            this.addTooltip((tooltip, element, mouseX, mouseY) -> {
                tooltip.add("T: " + StringUtil.floatAsPercent(climate.climateState.getTemperature()));
                tooltip.add("H: " + StringUtil.floatAsPercent(climate.climateState.getHumidity()));
            });
        }
        
        @Override
        public void drawElement(final int mouseX, final int mouseY) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
            textureManager.func_110577_a(new ResourceLocation("forestry", "textures/gui/habitat_former.png"));
            this.func_73729_b(0, 0, 204, 46, 20, 20);
            TextureManagerForestry.getInstance().bindGuiTextureMap();
            this.func_175175_a(2, 2, this.climate.getSprite(), 16, 16);
        }
        
        private double getComparingCode() {
            final IClimateState target = HabitatSelectionElement.this.transformer.getTarget();
            final IClimateState state = this.climate.climateState;
            final double temp = target.getTemperature() - state.getTemperature();
            final double hem = target.getHumidity() - state.getHumidity();
            return Math.abs(temp + hem);
        }
    }
}
