// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology.gui.elements;

import forestry.api.gui.IGuiElement;
import java.util.Collection;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import forestry.api.climate.IClimateState;
import forestry.core.utils.Translator;
import forestry.core.utils.StringUtil;
import forestry.api.gui.events.GuiElementEvent;
import forestry.climatology.gui.GuiHabitatFormer;
import net.minecraft.client.gui.GuiScreen;
import forestry.api.gui.events.GuiEvent;
import forestry.api.climate.ClimateType;
import forestry.api.climate.IClimateTransformer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.elements.GuiElement;

@SideOnly(Side.CLIENT)
public class ClimateBarElement extends GuiElement
{
    public static final float MAX_VALUE = 2.0f;
    private final IClimateTransformer transformer;
    private final ClimateType type;
    private boolean dragging;
    
    public ClimateBarElement(final int xPos, final int yPos, final IClimateTransformer transformer, final ClimateType type) {
        super(xPos, yPos, 52, 12);
        this.transformer = transformer;
        this.type = type;
        this.addSelfEventHandler((Class<? super GuiElementEvent>)GuiEvent.DownEvent.class, event -> {
            if (GuiScreen.func_146271_m()) {
                final GuiHabitatFormer former = (GuiHabitatFormer)this.getWindow().getGui();
                final IClimateState climateState = former.getClimate();
                final IClimateState newState = climateState.toImmutable().setClimate(type, transformer.getDefault().getTemperature());
                former.setClimate(newState);
                former.sendClimateUpdate();
                return;
            }
            else {
                this.dragging = true;
                this.handleMouse(event.getRelativeX(), event.getRelativeY());
                return;
            }
        });
        this.addSelfEventHandler(GuiEvent.UpEvent.class, event -> {
            if (this.dragging) {
                this.dragging = false;
                final GuiHabitatFormer former2 = (GuiHabitatFormer)this.getWindow().getGui();
                former2.sendClimateUpdate();
            }
            return;
        });
        this.addTooltip((tooltip, element, mouseX, mouseY) -> {
            final IClimateState targetedState = transformer.getTarget();
            final IClimateState state = transformer.getCurrent();
            final IClimateState defaultState = transformer.getDefault();
            tooltip.add(Translator.translateToLocalFormatted("for.gui.habitat_former.climate.target", StringUtil.floatAsPercent(targetedState.getClimate(type))));
            tooltip.add(Translator.translateToLocalFormatted("for.gui.habitat_former.climate.value", StringUtil.floatAsPercent(state.getClimate(type))));
            tooltip.add(Translator.translateToLocalFormatted("for.gui.habitat_former.climate.default", StringUtil.floatAsPercent(defaultState.getClimate(type))));
        });
    }
    
    @Override
    public void drawElement(final int mouseX, final int mouseY) {
        this.handleMouse(mouseX - this.getX(), mouseY - this.getY());
        GlStateManager.func_179141_d();
        final GuiHabitatFormer gui = (GuiHabitatFormer)this.getWindow().getGui();
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        textureManager.func_110577_a(gui.textureFile);
        setGLColorFromInt((this.type == ClimateType.TEMPERATURE) ? 16766720 : 8385780);
        final int progressScaled = this.getProgressScaled();
        this.func_73729_b(1, 1, 177, 69, progressScaled, 10);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_73729_b(1 + this.getDefaultPosition(), 1, 232 + ((this.type == ClimateType.TEMPERATURE) ? 3 : 0), 69, 1, 10);
        this.func_73729_b(1 + this.getPointerPosition(), 1, 229, 69, 1, 10);
        this.func_73729_b(1, 1, 177, 80, 50, 10);
        GlStateManager.func_179118_c();
    }
    
    private int getProgressScaled() {
        final float value = this.transformer.getCurrent().getClimate(this.type);
        return (int)(value * (this.width - 2) / 2.0f);
    }
    
    private int getPointerPosition() {
        final float targetedValue = this.transformer.getTarget().getClimate(this.type);
        return (int)(targetedValue * 49.0f / 2.0f);
    }
    
    private int getDefaultPosition() {
        final float value = this.transformer.getDefault().getClimate(this.type);
        return (int)(value * 49.0f / 2.0f);
    }
    
    private static void setGLColorFromInt(final int color) {
        final float red = (color >> 16 & 0xFF) / 255.0f;
        final float green = (color >> 8 & 0xFF) / 255.0f;
        final float blue = (color & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(red, green, blue, 1.0f);
    }
    
    private void handleMouse(final int mouseX, final int mouseY) {
        if (!this.dragging) {
            return;
        }
        if (mouseX < 1 || mouseY < 1 || mouseX > this.width - 1 || mouseY > this.height - 1) {
            return;
        }
        final float quotient = MathHelper.func_76131_a((mouseX - 1) / (float)(this.width - 3), 0.0f, 1.0f);
        final float value = 2.0f * quotient;
        final GuiHabitatFormer former = (GuiHabitatFormer)this.getWindow().getGui();
        final IClimateState climateState = former.getClimate();
        final IClimateState newState = climateState.toImmutable().setClimate(this.type, value);
        former.setClimate(newState);
    }
}
