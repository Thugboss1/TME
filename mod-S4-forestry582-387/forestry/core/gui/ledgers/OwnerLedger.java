// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.ledgers;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.core.utils.PlayerUtil;
import forestry.core.utils.Translator;
import forestry.core.render.TextureManagerForestry;
import forestry.core.owner.IOwnedTile;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;

public class OwnerLedger extends Ledger
{
    @Nullable
    private final GameProfile owner;
    
    public OwnerLedger(final LedgerManager manager, final IOwnedTile tile) {
        super(manager, "owner");
        this.owner = tile.getOwnerHandler().getOwner();
        this.maxHeight = 40;
    }
    
    @Override
    public boolean isVisible() {
        return this.owner != null;
    }
    
    @Override
    public void draw(final int x, final int y) {
        this.drawBackground(x, y);
        final TextureAtlasSprite accessIcon = TextureManagerForestry.getInstance().getDefault("misc/access.shared");
        this.drawSprite(accessIcon, x + 3, y + 4);
        if (this.isFullyOpened()) {
            this.drawHeader(Translator.translateToLocal("for.gui.owner"), x + 22, y + 8);
            this.drawText(PlayerUtil.getOwnerName(this.owner), x + 22, y + 20);
        }
    }
    
    @Override
    public String getTooltip() {
        return Translator.translateToLocal("for.gui.owner") + ": " + PlayerUtil.getOwnerName(this.owner);
    }
}
