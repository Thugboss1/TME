// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.analyst;

import binnie.core.resource.IBinnieTexture;
import binnie.core.gui.resource.textures.StandardTexture;
import binnie.core.texture.BinnieCoreTexture;
import binnie.core.api.genetics.IBreedingSystem;
import binnie.core.Binnie;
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
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.IAllele;
import binnie.core.gui.resource.textures.Texture;
import binnie.core.gui.ITooltip;
import binnie.core.gui.controls.core.Control;

public class ControlAnalystChromosome extends Control implements ITooltip
{
    private static final Texture HOMOZYGOUS;
    private static final Texture HETEROZYGOUS;
    private final IAllele allele0;
    private final IAllele allele1;
    private final IChromosomeType chromosomeType;
    private final ISpeciesRoot root;
    
    public ControlAnalystChromosome(final IWidget parent, final int x, final int y, final ISpeciesRoot root, final IChromosomeType type, final IAllele allele0, final IAllele allele1) {
        super(parent, x, y, 16, 22);
        this.addAttribute(Attribute.MOUSE_OVER);
        this.root = root;
        this.chromosomeType = type;
        this.allele0 = allele0;
        this.allele1 = allele1;
    }
    
    public boolean isHomozygous() {
        return this.allele0.getUID().equals(this.allele1.getUID());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        super.onRenderBackground(guiWidth, guiHeight);
        CraftGUI.RENDER.texture(this.isHomozygous() ? ControlAnalystChromosome.HOMOZYGOUS : ControlAnalystChromosome.HETEROZYGOUS, Point.ZERO);
    }
    
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        final IBreedingSystem system = Binnie.GENETICS.getSystem(this.root);
        tooltip.add(system.getChromosomeName(this.chromosomeType));
        if (this.isHomozygous()) {
            tooltip.add(system.getAlleleName(this.chromosomeType, this.allele0));
        }
        else {
            tooltip.add("Active: " + system.getAlleleName(this.chromosomeType, this.allele0));
            tooltip.add("Inactive: " + system.getAlleleName(this.chromosomeType, this.allele1));
        }
    }
    
    static {
        HOMOZYGOUS = new StandardTexture(0, 0, 16, 22, BinnieCoreTexture.GUI_ANALYST);
        HETEROZYGOUS = new StandardTexture(16, 0, 16, 22, BinnieCoreTexture.GUI_ANALYST);
    }
}
