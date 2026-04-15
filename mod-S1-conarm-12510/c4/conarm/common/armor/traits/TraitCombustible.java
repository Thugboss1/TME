// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.DamageSource;
import com.google.common.base.Predicate;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.util.EntityDamageSource;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.common.MinecraftForge;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitCombustible extends AbstractArmorTrait
{
    public TraitCombustible() {
        super("combustible", 16777215);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onLivingHurt(final LivingHurtEvent evt) {
        if (!evt.getSource().func_76347_k() && !evt.getSource().func_94541_c()) {
            return;
        }
        if (evt.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)evt.getEntityLiving();
            final int level = (int)ArmorHelper.getArmorAbilityLevel(player, this.identifier);
            if (level > 0) {
                final double radius = 1.5 * level;
                final BlockPos pos = player.func_180425_c();
                final EntityDamageSource source = new EntityDamageSource("firewood", (Entity)player);
                source.func_180138_v();
                source.func_76361_j();
                final List<Entity> entities = player.field_70170_p.func_175674_a((Entity)player, new AxisAlignedBB(pos.func_177958_n() - radius, pos.func_177956_o() - radius, pos.func_177952_p() - radius, pos.func_177958_n() + radius, pos.func_177956_o() + radius, pos.func_177952_p() + radius), (Predicate)TraitUtils.IS_LIVING);
                for (final Entity entity : entities) {
                    if (!entity.func_70045_F() && attackEntitySecondary((DamageSource)source, (float)level, entity, true, false, false)) {
                        entity.func_70015_d(1 + level);
                    }
                }
            }
        }
    }
}
