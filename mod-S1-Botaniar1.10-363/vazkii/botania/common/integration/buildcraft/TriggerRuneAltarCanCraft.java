// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.integration.buildcraft;

import vazkii.botania.common.block.tile.TileRuneAltar;
import buildcraft.api.statements.IStatementParameter;
import buildcraft.api.statements.IStatementContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.resources.I18n;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import buildcraft.api.core.render.ISprite;
import buildcraft.api.statements.ITriggerExternal;

public class TriggerRuneAltarCanCraft extends StatementBase implements ITriggerExternal
{
    public String getUniqueTag() {
        return "botania:rune_altar_can_craft";
    }
    
    @SideOnly(Side.CLIENT)
    public ISprite getSprite() {
        return (ISprite)new TASprite(MiscellaneousIcons.INSTANCE.runeAltarTriggerIcon);
    }
    
    @SideOnly(Side.CLIENT)
    public String getDescription() {
        return I18n.func_135052_a("botania.triggers.runeAltarCanCraft", new Object[0]);
    }
    
    public boolean isTriggerActive(final TileEntity target, final EnumFacing side, final IStatementContainer source, final IStatementParameter[] parameters) {
        return target instanceof TileRuneAltar && ((TileRuneAltar)target).hasValidRecipe();
    }
}
