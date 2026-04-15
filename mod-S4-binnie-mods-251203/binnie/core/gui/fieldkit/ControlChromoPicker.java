// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.fieldkit;

import javax.annotation.Nullable;
import binnie.core.Binnie;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.IPoint;
import binnie.core.api.gui.ITexture;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.CraftGUI;
import binnie.core.api.gui.events.Event;
import binnie.core.gui.events.EventValueChanged;
import binnie.core.gui.events.EventWidget;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.resource.IBinnieTexture;
import binnie.core.gui.resource.textures.StandardTexture;
import binnie.core.texture.BinnieCoreTexture;
import binnie.core.api.gui.IWidget;
import forestry.api.genetics.IChromosomeType;
import binnie.core.gui.resource.textures.Texture;
import binnie.core.gui.ITooltip;
import binnie.core.gui.controls.core.Control;

public class ControlChromoPicker extends Control implements ITooltip
{
    private final Texture selected;
    private final Texture texture;
    private final IChromosomeType type;
    private final ControlChromosome parent;
    
    public ControlChromoPicker(final ControlChromosome parent, final int x, final int y, final IChromosomeType chromo) {
        super(parent, x, y, 16, 16);
        this.selected = new StandardTexture(160, 18, 16, 16, BinnieCoreTexture.GUI_PUNNETT);
        this.texture = new StandardTexture(160, 34, 16, 16, BinnieCoreTexture.GUI_PUNNETT);
        this.type = chromo;
        this.addAttribute(Attribute.MOUSE_OVER);
        this.parent = parent;
        this.addSelfEventHandler(EventWidget.StartMouseOver.class, event -> this.callEvent(new EventValueChanged<Object>(this.getWidget(), this.type)));
        this.addSelfEventHandler(EventWidget.EndMouseOver.class, event -> this.callEvent(new EventValueChanged<Object>(this.getWidget(), null)));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        super.onRenderBackground(guiWidth, guiHeight);
        final boolean selected = this.isMouseOver();
        final Texture text = selected ? this.selected : this.texture;
        CraftGUI.RENDER.texture(text, Point.ZERO);
    }
    
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        tooltip.add(Binnie.GENETICS.getSystem(this.parent.getRoot()).getChromosomeName(this.type));
    }
    
    @Nullable
    @Override
    public ControlChromosome getParent() {
        return this.parent;
    }
}
