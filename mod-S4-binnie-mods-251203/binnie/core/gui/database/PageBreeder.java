// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.database;

import binnie.core.api.genetics.IBreedingSystem;
import binnie.core.util.I18N;
import net.minecraft.util.text.TextFormatting;
import binnie.core.gui.controls.ControlTextCentered;
import binnie.core.gui.minecraft.Window;
import binnie.core.api.gui.IWidget;
import com.mojang.authlib.GameProfile;
import binnie.core.gui.controls.page.ControlPage;

public class PageBreeder extends ControlPage<DatabaseTab>
{
    private final GameProfile player;
    
    public PageBreeder(final IWidget parent, final GameProfile player, final DatabaseTab tab) {
        super(parent, 0, 0, parent.getSize().xPos(), parent.getSize().yPos(), tab);
        this.player = player;
        this.onPageRefresh();
    }
    
    public void onPageRefresh() {
        this.deleteAllChildren();
        final IBreedingSystem system = Window.get(this).getBreedingSystem();
        new ControlTextCentered(this, 8, TextFormatting.UNDERLINE + system.getDescriptor() + ' ' + I18N.localise("binniecore.gui.database.breeder.profile"));
        new ControlTextCentered(this, 75, system.getDiscoveredSpeciesCount() + 47 + system.getTotalSpeciesCount() + 32 + I18N.localise("binniecore.gui.database.breeder.species"));
        new ControlBreedingProgress(this, 20, 87, 102, 14, system, system.getDiscoveredSpeciesPercentage());
        new ControlTextCentered(this, 115, system.getDiscoveredBranchCount() + 47 + system.getTotalBranchCount() + 32 + I18N.localise("binniecore.gui.database.breeder.branches"));
        new ControlBreedingProgress(this, 20, 127, 102, 14, system, system.getDiscoveredBranchPercentage());
        if (system.getDiscoveredSecretCount() > 0) {
            new ControlTextCentered(this, 155, system.getDiscoveredSecretCount() + 47 + system.getTotalSecretCount() + 32 + I18N.localise("binniecore.gui.database.breeder.species.secret"));
        }
        new ControlTextCentered(this, 32, this.player.getName());
        new ControlTextCentered(this, 44, TextFormatting.ITALIC + system.getEpitome());
    }
}
