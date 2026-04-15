// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.generating;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.util.EnumParticleTypes;
import vazkii.botania.common.Botania;
import java.util.Iterator;
import java.util.List;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityTNTPrimed;
import vazkii.botania.api.subtile.SubTileGenerating;

public class SubTileEntropinnyum extends SubTileGenerating
{
    private static final int RANGE = 12;
    private static final int EXPLODE_EFFECT_EVENT = 0;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.supertile.func_145831_w().field_72995_K && this.mana == 0) {
            final List<EntityTNTPrimed> tnts = this.supertile.func_145831_w().func_72872_a((Class)EntityTNTPrimed.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-12, -12, -12), this.supertile.func_174877_v().func_177982_a(13, 13, 13)));
            for (final EntityTNTPrimed tnt : tnts) {
                if (tnt.func_184536_l() == 1 && !tnt.field_70128_L && !this.supertile.func_145831_w().func_180495_p(new BlockPos((Entity)tnt)).func_185904_a().func_76224_d()) {
                    tnt.func_184185_a(SoundEvents.field_187539_bB, 0.2f, (1.0f + (this.supertile.func_145831_w().field_73012_v.nextFloat() - this.supertile.func_145831_w().field_73012_v.nextFloat()) * 0.2f) * 0.7f);
                    tnt.func_70106_y();
                    this.mana += this.getMaxMana();
                    this.sync();
                    this.getWorld().func_175641_c(this.getPos(), this.supertile.func_145838_q(), 0, tnt.func_145782_y());
                    break;
                }
            }
        }
    }
    
    @Override
    public boolean receiveClientEvent(final int event, final int param) {
        if (event == 0) {
            if (this.getWorld().field_72995_K && this.getWorld().func_73045_a(param) instanceof EntityTNTPrimed) {
                final Entity e = this.getWorld().func_73045_a(param);
                for (int i = 0; i < 50; ++i) {
                    Botania.proxy.sparkleFX(e.field_70165_t + Math.random() * 4.0 - 2.0, e.field_70163_u + Math.random() * 4.0 - 2.0, e.field_70161_v + Math.random() * 4.0 - 2.0, 1.0f, (float)Math.random() * 0.25f, (float)Math.random() * 0.25f, (float)(Math.random() * 0.6499999761581421 + 1.25), 12);
                }
                this.getWorld().func_175688_a(EnumParticleTypes.EXPLOSION_HUGE, e.field_70165_t, e.field_70163_u, e.field_70161_v, 1.0, 0.0, 0.0, new int[0]);
            }
            return true;
        }
        return super.receiveClientEvent(event, param);
    }
    
    @Override
    public int getColor() {
        return 13303808;
    }
    
    @Override
    public int getMaxMana() {
        return 6500;
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 12);
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.entropinnyum;
    }
}
