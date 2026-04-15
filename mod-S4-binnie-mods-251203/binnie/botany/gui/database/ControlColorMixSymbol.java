// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.gui.database;

import binnie.core.resource.IBinnieTexture;
import binnie.core.gui.resource.textures.StandardTexture;
import binnie.core.gui.resource.textures.CraftGUITextureSheet;
import binnie.core.util.I18N;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.IPoint;
import binnie.core.api.gui.ITexture;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.CraftGUI;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import binnie.botany.api.genetics.IColorMix;
import binnie.core.gui.resource.textures.Texture;
import binnie.core.gui.ITooltip;
import binnie.core.gui.controls.core.Control;

public class ControlColorMixSymbol extends Control implements ITooltip
{
    private static final Texture MUTATION_PLUS;
    private static final Texture MUTATION_ARROW;
    private final IColorMix value;
    private final int type;
    
    protected ControlColorMixSymbol(final IWidget parent, final int x, final int y, final int type, final IColorMix value) {
        super(parent, x, y, 16 + type * 16, 16);
        this.value = value;
        this.type = type;
        this.addAttribute(Attribute.MOUSE_OVER);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        super.onRenderBackground(guiWidth, guiHeight);
        if (this.type == 0) {
            CraftGUI.RENDER.texture(ControlColorMixSymbol.MUTATION_PLUS, Point.ZERO);
        }
        else {
            CraftGUI.RENDER.texture(ControlColorMixSymbol.MUTATION_ARROW, Point.ZERO);
        }
    }
    
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        if (this.type == 1) {
            final float chance = (float)this.value.getChance();
            tooltip.add(I18N.localise("botany.gui.database.control.color_mix_symbol.chance", chance));
        }
    }
    
    static {
        MUTATION_PLUS = new StandardTexture(2, 94, 16, 16, CraftGUITextureSheet.CONTROLS);
        MUTATION_ARROW = new StandardTexture(20, 94, 32, 16, CraftGUITextureSheet.CONTROLS);
    }
}
