// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.gui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.core.utils.Translator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import forestry.core.utils.StringUtil;
import forestry.core.gui.ledgers.LedgerManager;
import forestry.core.gui.ledgers.Ledger;

public class FarmLedger extends Ledger
{
    private final IFarmLedgerDelegate delegate;
    
    public FarmLedger(final LedgerManager ledgerManager, final IFarmLedgerDelegate delegate) {
        super(ledgerManager, "farm");
        this.delegate = delegate;
        final int titleHeight = StringUtil.getLineHeight(this.maxTextWidth, this.getTooltip());
        this.maxHeight = titleHeight + 110;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final int x, int y) {
        this.drawBackground(x, y);
        y += 4;
        final int xIcon = x + 3;
        final int xBody = x + 10;
        final int xHeader = x + 22;
        final Minecraft minecraft = Minecraft.func_71410_x();
        final TextureMap textureMapBlocks = minecraft.func_147117_R();
        final TextureAtlasSprite textureAtlasSprite = textureMapBlocks.func_110572_b("minecraft:items/bucket_water");
        this.drawSprite(TextureMap.field_110575_b, textureAtlasSprite, xIcon, y);
        y += 4;
        if (!this.isFullyOpened()) {
            return;
        }
        y += this.drawHeader(Translator.translateToLocal("for.gui.hydration"), xHeader, y);
        y += 4;
        y += this.drawSubheader(Translator.translateToLocal("for.gui.hydr.heat") + ':', xBody, y);
        y += 3;
        y += this.drawText(StringUtil.floatAsPercent(this.delegate.getHydrationTempModifier()), xBody, y);
        y += 3;
        y += this.drawSubheader(Translator.translateToLocal("for.gui.hydr.humid") + ':', xBody, y);
        y += 3;
        y += this.drawText(StringUtil.floatAsPercent(this.delegate.getHydrationHumidModifier()), xBody, y);
        y += 3;
        y += this.drawSubheader(Translator.translateToLocal("for.gui.hydr.rainfall") + ':', xBody, y);
        y += 3;
        y += this.drawText(StringUtil.floatAsPercent(this.delegate.getHydrationRainfallModifier()) + " (" + this.delegate.getDrought() + " d)", xBody, y);
        y += 3;
        y += this.drawSubheader(Translator.translateToLocal("for.gui.hydr.overall") + ':', xBody, y);
        y += 3;
        this.drawText(StringUtil.floatAsPercent(this.delegate.getHydrationModifier()), xBody, y);
    }
    
    @Override
    public String getTooltip() {
        final float hydrationModifier = this.delegate.getHydrationModifier();
        return StringUtil.floatAsPercent(hydrationModifier) + ' ' + Translator.translateToLocal("for.gui.hydration");
    }
}
