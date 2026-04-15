// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.integration.buildcraft;

import net.minecraft.world.World;
import vazkii.botania.common.Botania;
import com.google.common.base.Predicates;
import vazkii.botania.api.internal.IManaBurst;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import buildcraft.api.statements.IStatementParameter;
import buildcraft.api.statements.IStatementContainer;
import net.minecraft.client.resources.I18n;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import buildcraft.api.core.render.ISprite;
import buildcraft.api.statements.ITriggerInternal;

public class TriggerManaDetector extends StatementBase implements ITriggerInternal
{
    @SideOnly(Side.CLIENT)
    public ISprite getSprite() {
        return (ISprite)new TASprite(MiscellaneousIcons.INSTANCE.manaDetectorIcon);
    }
    
    public String getUniqueTag() {
        return "botania:mana_detector";
    }
    
    @SideOnly(Side.CLIENT)
    public String getDescription() {
        return I18n.func_135052_a("botania.triggers.manaDetector", new Object[0]);
    }
    
    public boolean isTriggerActive(final IStatementContainer source, final IStatementParameter[] parameters) {
        final World world = source.getTile().func_145831_w();
        final int x = source.getTile().func_174877_v().func_177958_n();
        final int y = source.getTile().func_174877_v().func_177956_o();
        final int z = source.getTile().func_174877_v().func_177952_p();
        final boolean output = world.func_175647_a((Class)Entity.class, new AxisAlignedBB((double)x, (double)y, (double)z, (double)(x + 1), (double)(y + 1), (double)(z + 1)), Predicates.instanceOf((Class)IManaBurst.class)).size() != 0;
        if (output) {
            for (int i = 0; i < 4; ++i) {
                Botania.proxy.sparkleFX(x + Math.random(), y + Math.random(), z + Math.random(), 1.0f, 0.2f, 0.2f, 0.7f + 0.5f * (float)Math.random(), 5);
            }
        }
        return output;
    }
}
