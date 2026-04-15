// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.generating;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.EntityLivingBase;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.monster.IMob;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.monster.EntityShulker;
import vazkii.botania.api.subtile.SubTileGenerating;

public class SubTileShulkMeNot extends SubTileGenerating
{
    private static final int RADIUS = 8;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        final int generate = this.getMaxMana();
        final World world = this.getWorld();
        final BlockPos pos = this.getPos();
        final List<EntityShulker> shulkers = world.func_72872_a((Class)EntityShulker.class, new AxisAlignedBB(pos).func_186662_g(8.0));
        if (!world.field_72995_K) {
            for (final EntityShulker shulker : shulkers) {
                if (this.getMaxMana() - this.mana < generate) {
                    break;
                }
                if (shulker.field_70128_L || shulker.func_174818_b(pos) >= 64.0) {
                    continue;
                }
                final EntityLivingBase target = shulker.func_70638_az();
                if (target == null || !(target instanceof IMob) || target.field_70128_L || target.func_174818_b(pos) >= 64.0 || target.func_70660_b(MobEffects.field_188424_y) == null) {
                    continue;
                }
                target.func_70106_y();
                shulker.func_70106_y();
                for (int i = 0; i < 10; ++i) {
                    world.func_184148_a((EntityPlayer)null, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundEvents.field_187781_eS, SoundCategory.BLOCKS, 10.0f, 0.1f);
                }
                this.particles(world, pos, (Entity)target);
                this.particles(world, pos, (Entity)shulker);
                this.mana += generate;
                this.sync();
            }
        }
    }
    
    private void particles(final World world, final BlockPos pos, final Entity entity) {
        if (world instanceof WorldServer) {
            final WorldServer ws = (WorldServer)world;
            ws.func_175739_a(EnumParticleTypes.EXPLOSION_NORMAL, entity.field_70165_t + entity.field_70130_N / 2.0f, entity.field_70163_u + entity.field_70131_O / 2.0f, entity.field_70161_v + entity.field_70130_N / 2.0f, 100, (double)entity.field_70130_N, (double)entity.field_70131_O, (double)entity.field_70130_N, 0.05, new int[0]);
            ws.func_175739_a(EnumParticleTypes.PORTAL, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, 40, 0.0, 0.0, 0.0, 0.6, new int[0]);
        }
    }
    
    @Override
    public int getColor() {
        return 8476056;
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Circle(this.getPos(), 8.0);
    }
    
    @Override
    public int getMaxMana() {
        return 75000;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.shulkMeNot;
    }
}
