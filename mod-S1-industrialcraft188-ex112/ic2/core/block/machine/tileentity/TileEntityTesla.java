// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block.machine.tileentity;

import java.util.Random;
import java.util.Iterator;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import net.minecraft.util.DamageSource;
import ic2.core.IC2DamageSource;
import ic2.core.item.armor.ItemArmorHazmat;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import ic2.core.IC2;
import ic2.core.block.comp.Energy;
import ic2.core.block.comp.Redstone;
import ic2.core.block.TileEntityBlock;

public class TileEntityTesla extends TileEntityBlock
{
    protected final Redstone redstone;
    protected final Energy energy;
    private int ticker;
    
    public TileEntityTesla() {
        this.ticker = IC2.random.nextInt(32);
        this.redstone = this.addComponent(new Redstone(this));
        this.energy = this.addComponent(Energy.asBasicSink(this, 10000.0, 2));
    }
    
    @Override
    protected void updateEntityServer() {
        super.updateEntityServer();
        if (!this.redstone.hasRedstoneInput()) {
            return;
        }
        if (this.energy.useEnergy(1.0) && ++this.ticker % 32 == 0) {
            final int damage = (int)this.energy.getEnergy() / 400;
            if (damage > 0 && this.shock(damage)) {
                this.energy.useEnergy(damage * 400);
            }
        }
    }
    
    protected boolean shock(final int damage) {
        final int r = 4;
        final World world = this.func_145831_w();
        final List<EntityLivingBase> entities = world.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB((double)(this.field_174879_c.func_177958_n() - 4), (double)(this.field_174879_c.func_177956_o() - 4), (double)(this.field_174879_c.func_177952_p() - 4), (double)(this.field_174879_c.func_177958_n() + 4 + 1), (double)(this.field_174879_c.func_177956_o() + 4 + 1), (double)(this.field_174879_c.func_177952_p() + 4 + 1)));
        for (final EntityLivingBase entity : entities) {
            if (ItemArmorHazmat.hasCompleteHazmat(entity)) {
                continue;
            }
            if (entity.func_70097_a((DamageSource)IC2DamageSource.electricity, (float)damage)) {
                if (world instanceof WorldServer) {
                    final WorldServer worldServer = (WorldServer)world;
                    final Random rnd = world.field_73012_v;
                    for (int i = 0; i < damage; ++i) {
                        worldServer.func_180505_a(EnumParticleTypes.REDSTONE, true, entity.field_70165_t + rnd.nextFloat() - 0.5, entity.field_70163_u + rnd.nextFloat() * 2.0f - 1.0, entity.field_70161_v + rnd.nextFloat() - 0.5, 0, 0.1, 0.1, 1.0, 1.0, new int[0]);
                    }
                }
                return true;
            }
        }
        return false;
    }
}
