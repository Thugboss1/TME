// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.generating;

import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.MathHelper;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraftforge.fml.common.Mod;
import vazkii.botania.api.subtile.SubTileGenerating;

@Mod.EventBusSubscriber(modid = "botania")
public class SubTileNarslimmus extends SubTileGenerating
{
    public static final String TAG_WORLD_SPAWNED = "Botania:WorldSpawned";
    private static final int RANGE = 2;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.ticksExisted % 5 == 0) {
            final List<EntitySlime> slimes = this.supertile.func_145831_w().func_72872_a((Class)EntitySlime.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-2, -2, -2), this.supertile.func_174877_v().func_177982_a(3, 3, 3)));
            for (final EntitySlime slime : slimes) {
                if (slime.getEntityData().func_74767_n("Botania:WorldSpawned") && !slime.field_70128_L) {
                    final int size = slime.func_70809_q();
                    final int mul = (int)Math.pow(2.0, size);
                    final int mana = 1200 * mul;
                    if (!slime.field_70170_p.field_72995_K) {
                        slime.func_70106_y();
                        slime.func_184185_a((size > 1) ? SoundEvents.field_187886_fs : SoundEvents.field_187900_fz, 1.0f, 0.02f);
                        this.mana = Math.min(this.getMaxMana(), this.mana + mana);
                        this.sync();
                    }
                    for (int j = 0; j < mul * 8; ++j) {
                        final float f = slime.field_70170_p.field_73012_v.nextFloat() * 3.1415927f * 2.0f;
                        final float f2 = slime.field_70170_p.field_73012_v.nextFloat() * 0.5f + 0.5f;
                        final float f3 = MathHelper.func_76126_a(f) * size * 0.5f * f2;
                        final float f4 = MathHelper.func_76134_b(f) * size * 0.5f * f2;
                        final float f5 = slime.field_70170_p.field_73012_v.nextFloat() * size * 0.5f * f2;
                        slime.field_70170_p.func_175688_a(EnumParticleTypes.SLIME, slime.field_70165_t + f3, slime.func_174813_aQ().field_72338_b + f5, slime.field_70161_v + f4, 0.0, 0.0, 0.0, new int[0]);
                    }
                    break;
                }
            }
        }
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 2);
    }
    
    @Override
    public int getMaxMana() {
        return 12000;
    }
    
    @Override
    public int getColor() {
        return 7455603;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.narslimmus;
    }
    
    @SubscribeEvent
    public static void onSpawn(final LivingSpawnEvent.CheckSpawn event) {
        if (event.getEntityLiving() instanceof EntitySlime && event.getResult() != Event.Result.DENY && isSlimeChunk(event.getEntityLiving().field_70170_p, MathHelper.func_76141_d(event.getX()), MathHelper.func_76141_d(event.getZ()))) {
            event.getEntityLiving().getEntityData().func_74757_a("Botania:WorldSpawned", true);
        }
    }
    
    public static boolean isSlimeChunk(final World world, final int x, final int z) {
        final Chunk chunk = world.func_175726_f(new BlockPos(x, 0, z));
        return chunk.func_76617_a(987234911L).nextInt(10) == 0;
    }
}
