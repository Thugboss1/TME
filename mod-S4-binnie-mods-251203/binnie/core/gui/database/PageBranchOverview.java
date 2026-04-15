// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.database;

import java.util.Iterator;
import binnie.core.gui.renderer.RenderUtil;
import java.util.Objects;
import binnie.core.util.I18N;
import net.minecraft.util.text.TextFormatting;
import forestry.api.genetics.IClassification;
import binnie.core.gui.controls.ControlTextCentered;
import java.util.ArrayList;
import binnie.core.api.gui.IWidget;
import java.util.List;
import binnie.core.gui.controls.ControlText;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class PageBranchOverview extends PageBranch
{
    private final ControlText branchName;
    private final ControlText branchScientific;
    private final ControlText branchAuthority;
    private final List<ControlText> branchDescription;
    
    public PageBranchOverview(final IWidget parent, final DatabaseTab tab) {
        super(parent, tab);
        this.branchDescription = new ArrayList<ControlText>();
        this.branchName = new ControlTextCentered(this, 8, "");
        this.branchScientific = new ControlTextCentered(this, 32, "");
        this.branchAuthority = new ControlTextCentered(this, 44, "");
    }
    
    @Override
    public void onValueChanged(final IClassification branch) {
        this.branchName.setValue(TextFormatting.UNDERLINE + I18N.localise("binniecore.gui.database.branch.name", branch.getName()));
        this.branchScientific.setValue(TextFormatting.ITALIC + I18N.localise("binniecore.gui.database.branch.apidae", branch.getScientific()));
        this.branchAuthority.setValue(I18N.localise("binniecore.gui.database.branch.discoveredBy", TextFormatting.BOLD + branch.getMemberSpecies()[0].getAuthority()));
        for (final IWidget widget : this.branchDescription) {
            this.deleteChild(widget);
        }
        this.branchDescription.clear();
        String desc = branch.getDescription();
        if (desc == null || Objects.equals(desc, "") || desc.contains("for.")) {
            desc = I18N.localise("binniecore.gui.database.branch.noDesc");
        }
        StringBuilder line = new StringBuilder();
        final List<String> descLines = new ArrayList<String>();
        for (final String str : desc.split(" ")) {
            if (RenderUtil.getTextWidth((Object)line + " " + str) > 134) {
                descLines.add(TextFormatting.ITALIC + line.toString() + TextFormatting.RESET);
                line = new StringBuilder();
            }
            line.append(' ').append(str);
        }
        descLines.add(line.toString());
        int i = 0;
        for (final String dLine : descLines) {
            this.branchDescription.add(new ControlTextCentered(this, 84 + 12 * i++, dLine));
        }
    }
}
