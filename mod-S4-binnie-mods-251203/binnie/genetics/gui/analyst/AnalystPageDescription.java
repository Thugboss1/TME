// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.analyst;

import forestry.api.genetics.IAlleleSpecies;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.controls.ControlText;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.CraftGUI;
import binnie.core.util.I18N;
import binnie.core.gui.controls.ControlTextCentered;
import java.util.Objects;
import net.minecraft.util.text.TextFormatting;
import forestry.api.genetics.IIndividual;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.ITitledWidget;
import binnie.core.gui.controls.core.Control;

@SideOnly(Side.CLIENT)
public class AnalystPageDescription extends Control implements ITitledWidget
{
    public AnalystPageDescription(final IWidget parent, final IArea area, final IIndividual ind) {
        super(parent, area);
        this.setColor(3355443);
        int y = 4;
        final IAlleleSpecies species = ind.getGenome().getPrimary();
        final String branchBinomial = species.getBranch().getScientific();
        final String branchName = species.getBranch().getName();
        final String desc = species.getDescription();
        final StringBuilder descBody = new StringBuilder(TextFormatting.ITALIC.toString());
        String descSig = "";
        if (!Objects.equals(desc, "") && !desc.contains("for.description")) {
            if (!desc.contains(".desc")) {
                final String[] descStrings = desc.split("\\|");
                descBody.append(descStrings[0]);
                for (int i = 1; i < descStrings.length - 1; ++i) {
                    descBody.append(' ').append(descStrings[i]);
                }
                if (descStrings.length > 1) {
                    descSig += descStrings[descStrings.length - 1];
                }
            }
        }
        String authority = species.getAuthority();
        if (authority.contains("Binnie")) {
            authority = TextFormatting.DARK_BLUE.toString() + TextFormatting.BOLD + authority;
        }
        if (authority.contains("Sengir")) {
            authority = TextFormatting.DARK_GREEN.toString() + TextFormatting.BOLD + authority;
        }
        if (authority.contains("MysteriousAges")) {
            authority = TextFormatting.DARK_PURPLE.toString() + TextFormatting.BOLD + authority;
        }
        new ControlTextCentered(this, y, TextFormatting.UNDERLINE + this.getTitle()).setColor(this.getColor());
        y += 16;
        new ControlTextCentered(this, y, species.getAlleleName() + TextFormatting.RESET).setColor(this.getColor());
        y += 10;
        new ControlTextCentered(this, y, TextFormatting.ITALIC + branchBinomial + ' ' + species.getBinomial() + TextFormatting.RESET).setColor(this.getColor());
        y += 20;
        final String discovered = I18N.localise("genetics.gui.analyst.description.discovered") + ' ' + TextFormatting.BOLD + authority + TextFormatting.RESET;
        new ControlTextCentered(this, y, discovered).setColor(this.getColor());
        y += (int)(3.0f + CraftGUI.RENDER.textHeight(discovered, this.getWidth()));
        new ControlTextCentered(this, y, I18N.localise("genetics.gui.analyst.description.complexity") + ": " + species.getComplexity()).setColor(this.getColor());
        y += 26;
        final ControlText descText = new ControlText(this, new Area(8, y, this.getWidth() - 16, 0), (Object)descBody + "§r", TextJustification.TOP_CENTER);
        final IWidget signatureText = new ControlText(this, new Area(8, y, this.getWidth() - 16, 0), descSig + "§r", TextJustification.BOTTOM_RIGHT);
        descText.setColor(this.getColor());
        signatureText.setColor(this.getColor());
        final int descHeight = CraftGUI.RENDER.textHeight(descText.getValue(), descText.getSize().xPos());
        signatureText.setPosition(new Point(signatureText.getPosition().xPos(), descText.getPosition().yPos() + descHeight + 10));
        this.setSize(new Point(this.getWidth(), 20 + signatureText.getYPos()));
    }
    
    @Override
    public String getTitle() {
        return I18N.localise("genetics.gui.analyst.description.title");
    }
}
