// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.analyst;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.genetics.Genetics;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.gui.geometry.Point;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import binnie.core.util.I18N;
import binnie.core.api.genetics.IBreedingSystem;
import forestry.api.genetics.IMutation;
import binnie.core.api.gui.IWidget;
import forestry.api.genetics.IAlleleSpecies;

public class ControlFurtherMutation extends ControlMutation
{
    private final IAlleleSpecies resolute;
    
    public ControlFurtherMutation(final IWidget parent, final int x, final int y, final IMutation mutation, final float specificChance, final IBreedingSystem system, final IAlleleSpecies firstSpecies, final IAlleleSpecies secondSpecies, final IAlleleSpecies resolute) {
        super(parent, x, y, mutation, specificChance, system, firstSpecies, secondSpecies);
        this.resolute = resolute;
        this.addTooltip(resolute.getAlleleName());
        final String comb = firstSpecies.getAlleleName() + " + " + secondSpecies.getAlleleName();
        this.addTooltip(comb);
        String chance = this.getMutationColour(mutation.getBaseChance()).getCode() + (int)mutation.getBaseChance() + "% " + I18N.localise("genetics.gui.analyst.mutations.chance");
        if (specificChance != mutation.getBaseChance()) {
            chance = chance + this.getMutationColour(specificChance).getCode() + " (" + (int)specificChance + "% " + I18N.localise("genetics.gui.analyst.mutations.currently") + ')';
        }
        this.addTooltip(chance);
        for (final String condition : mutation.getSpecialConditions()) {
            this.addTooltip(condition);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        GlStateManager.func_179147_l();
        RenderUtil.drawItem(Point.ZERO, this.system.getDefaultMember(this.secondSpecies.getUID()));
        RenderUtil.drawItem(new Point(28, 0), this.system.getDefaultMember(this.resolute.getUID()));
        GlStateManager.func_179084_k();
        RenderUtil.setColour(this.getMutationColour(this.mutation.getBaseChance()).getColor());
        if (this.specificChance != this.mutation.getBaseChance()) {
            RenderUtil.setColour(this.getMutationColour(this.mutation.getBaseChance()).getColor());
            this.drawSprite(Genetics.getIcons().getIconArrow0());
            RenderUtil.setColour(this.getMutationColour(this.specificChance).getColor());
            this.drawSprite(Genetics.getIcons().getIconArrow1());
        }
        else {
            RenderUtil.setColour(this.getMutationColour(this.mutation.getBaseChance()).getColor());
            this.drawSprite(Genetics.getIcons().getIconArrow());
        }
    }
}
