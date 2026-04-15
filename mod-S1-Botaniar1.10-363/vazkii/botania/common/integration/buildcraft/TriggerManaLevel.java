// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.integration.buildcraft;

import buildcraft.api.statements.IStatement;
import vazkii.botania.api.mana.IManaReceiver;
import vazkii.botania.api.mana.IManaBlock;
import buildcraft.api.statements.IStatementParameter;
import buildcraft.api.statements.IStatementContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.resources.I18n;
import org.apache.commons.lang3.text.WordUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import buildcraft.api.core.render.ISprite;
import java.util.Locale;
import buildcraft.api.statements.ITriggerExternal;

public class TriggerManaLevel extends StatementBase implements ITriggerExternal
{
    private final State state;
    
    public TriggerManaLevel(final State state) {
        this.state = state;
    }
    
    public String getUniqueTag() {
        return "botania:mana_" + this.state.name().toLowerCase(Locale.ROOT);
    }
    
    @SideOnly(Side.CLIENT)
    public ISprite getSprite() {
        return (ISprite)new TASprite(MiscellaneousIcons.INSTANCE.manaLevelTriggerIcons.get(this.state));
    }
    
    @SideOnly(Side.CLIENT)
    public String getDescription() {
        return I18n.func_135052_a("botania.triggers.mana" + WordUtils.capitalizeFully(this.state.name()), new Object[0]);
    }
    
    public boolean isTriggerActive(final TileEntity target, final EnumFacing side, final IStatementContainer source, final IStatementParameter[] parameters) {
        if (target instanceof IManaBlock) {
            if (this.state == State.EMPTY) {
                return ((IManaBlock)target).getCurrentMana() == 0;
            }
            if (this.state == State.CONTAINS) {
                return ((IManaBlock)target).getCurrentMana() > 0;
            }
            if (target instanceof IManaReceiver) {
                if (this.state == State.SPACE) {
                    return !((IManaReceiver)target).isFull();
                }
                if (this.state == State.FULL) {
                    return ((IManaReceiver)target).isFull();
                }
            }
        }
        return false;
    }
    
    @Override
    public IStatement[] getPossible() {
        return new IStatement[] { (IStatement)StatementAPIPlugin.triggerManaEmpty, (IStatement)StatementAPIPlugin.triggerManaContains, (IStatement)StatementAPIPlugin.triggerManaSpace, (IStatement)StatementAPIPlugin.triggerManaFull };
    }
    
    public enum State
    {
        EMPTY, 
        CONTAINS, 
        SPACE, 
        FULL;
    }
}
