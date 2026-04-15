// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.craftgui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.genetics.core.GeneticsTexture;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.renderer.RenderUtil;
import net.minecraft.item.ItemStack;
import binnie.core.api.genetics.IBreedingSystem;
import binnie.genetics.genetics.Engineering;
import binnie.core.Binnie;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.gui.minecraft.Window;
import binnie.core.gui.events.EventMouse;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.ITooltip;
import binnie.core.api.genetics.IGene;
import binnie.core.gui.controls.core.IControlValue;
import binnie.core.gui.controls.core.Control;

public class ControlGene extends Control implements IControlValue<IGene>, ITooltip
{
    private IGene gene;
    
    protected ControlGene(final IWidget parent, final int x, final int y, final IGene gene) {
        super(parent, x, y, 16, 16);
        this.gene = gene;
        this.addAttribute(Attribute.MOUSE_OVER);
        this.addSelfEventHandler(EventMouse.Down.class, event -> {
            if (this.canFill(Window.get(this.getWidget()).getHeldItemStack())) {
                final NBTTagCompound action = new NBTTagCompound();
                final NBTTagCompound geneNBT = new NBTTagCompound();
                this.getValue().writeToNBT(geneNBT);
                action.func_74782_a("gene", (NBTBase)geneNBT);
                Window.get(this.getWidget()).sendClientAction("gene-select", action);
            }
        });
    }
    
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        final IBreedingSystem system = Binnie.GENETICS.getSystem(this.gene.getSpeciesRoot());
        final String cName = system.getChromosomeName(this.gene.getChromosome());
        tooltip.add(cName + ": " + this.gene.getName());
        if (this.isMouseOver() && this.canFill(Window.get(this).getHeldItemStack())) {
            tooltip.add("Left click to assign gene");
            final IGene existingGene = Engineering.getGene(Window.get(this).getHeldItemStack(), this.gene.getChromosome().ordinal());
            if (existingGene == null) {
                return;
            }
            final String dName = system.getChromosomeName(this.gene.getChromosome());
            tooltip.add("Will replace " + dName + ": " + existingGene.getName());
        }
    }
    
    private boolean canFill(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_190916_E() == 1 && Engineering.isGeneAcceptor(stack) && Engineering.canAcceptGene(stack, this.getValue());
    }
    
    @Override
    public IGene getValue() {
        return this.gene;
    }
    
    @Override
    public void setValue(final IGene value) {
        this.gene = value;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        if (this.isMouseOver() && this.canFill(Window.get(this).getHeldItemStack())) {
            RenderUtil.drawSolidRect(this.getArea(), -1);
            RenderUtil.drawSolidRect(this.getArea().inset(1), -12303292);
        }
        RenderUtil.setColour(-1);
        RenderUtil.drawSprite(Point.ZERO, GeneticsTexture.dnaIcon.getSprite());
    }
}
