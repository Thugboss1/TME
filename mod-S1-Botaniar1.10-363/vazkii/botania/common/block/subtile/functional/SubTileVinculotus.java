// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import java.util.WeakHashMap;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.lang3.tuple.ImmutablePair;
import vazkii.botania.common.core.helper.MathHelper;
import org.apache.commons.lang3.tuple.Pair;
import java.util.ArrayList;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import net.minecraftforge.fml.common.Mod;
import vazkii.botania.api.subtile.SubTileFunctional;

@Mod.EventBusSubscriber(modid = "botania")
public class SubTileVinculotus extends SubTileFunctional
{
    public static final Map<SubTileVinculotus, BlockPos> existingFlowers;
    private static final int RANGE = 64;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.supertile.func_145831_w().field_72995_K) {
            final BlockPos pos = SubTileVinculotus.existingFlowers.get(this);
            if (pos == null || !pos.equals((Object)this.getPos())) {
                SubTileVinculotus.existingFlowers.put(this, this.getPos());
            }
        }
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Circle(this.toBlockPos(), 64.0);
    }
    
    @Override
    public boolean acceptsRedstone() {
        return true;
    }
    
    @Override
    public int getColor() {
        return 680017;
    }
    
    @Override
    public int getMaxMana() {
        return 500;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.vinculotus;
    }
    
    @SubscribeEvent
    public static void onEndermanTeleport(final EnderTeleportEvent event) {
        final int cost = 50;
        if (event.getEntityLiving() instanceof EntityEnderman) {
            final List<Pair<SubTileVinculotus, BlockPos>> possibleFlowers = new ArrayList<Pair<SubTileVinculotus, BlockPos>>();
            for (final Map.Entry<SubTileVinculotus, BlockPos> e : SubTileVinculotus.existingFlowers.entrySet()) {
                final SubTileVinculotus flower = e.getKey();
                final BlockPos activePos = e.getValue();
                if (flower != null && flower.redstoneSignal <= 0 && flower.mana > cost && flower.supertile.func_145831_w() == event.getEntityLiving().field_70170_p) {
                    if (flower.supertile.func_145831_w().func_175625_s(flower.supertile.func_174877_v()) != flower.supertile) {
                        continue;
                    }
                    final double x = activePos.func_177958_n() + 0.5;
                    final double y = activePos.func_177956_o() + 1.5;
                    final double z = activePos.func_177952_p() + 0.5;
                    if (MathHelper.pointDistanceSpace(x, y, z, event.getTargetX(), event.getTargetY(), event.getTargetZ()) >= 64.0f) {
                        continue;
                    }
                    possibleFlowers.add((Pair<SubTileVinculotus, BlockPos>)ImmutablePair.of((Object)flower, (Object)activePos));
                }
            }
            if (!possibleFlowers.isEmpty()) {
                final Pair<SubTileVinculotus, BlockPos> p = possibleFlowers.get(event.getEntityLiving().field_70170_p.field_73012_v.nextInt(possibleFlowers.size()));
                final SubTileVinculotus flower2 = (SubTileVinculotus)p.getLeft();
                final BlockPos activePos2 = (BlockPos)p.getRight();
                final double x2 = activePos2.func_177958_n() + 0.5;
                final double y2 = activePos2.func_177956_o() + 1.5;
                final double z2 = activePos2.func_177952_p() + 0.5;
                event.setTargetX(x2 + Math.random() * 3.0 - 1.0);
                event.setTargetY(y2);
                event.setTargetZ(z2 + Math.random() * 3.0 - 1.0);
                final SubTileVinculotus subTileVinculotus = flower2;
                subTileVinculotus.mana -= cost;
                flower2.sync();
            }
        }
    }
    
    static {
        existingFlowers = new WeakHashMap<SubTileVinculotus, BlockPos>();
    }
}
