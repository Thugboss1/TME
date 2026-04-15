// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import vazkii.botania.common.network.PacketHandler;
import vazkii.botania.common.network.PacketBotaniaEffect;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.EnumFacing;
import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;

public class LensPaint extends Lens
{
    @Override
    public boolean collideBurst(final IManaBurst burst, final EntityThrowable entity, final RayTraceResult pos, final boolean isManaBlock, boolean dead, final ItemStack stack) {
        final int storedColor = ItemLens.getStoredColor(stack);
        if (!entity.field_70170_p.field_72995_K && !burst.isFake() && storedColor > -1 && storedColor < 17) {
            if (pos.field_72308_g != null && pos.field_72308_g instanceof EntitySheep) {
                final int r = 20;
                final EnumDyeColor sheepColor = ((EntitySheep)pos.field_72308_g).func_175509_cj();
                final List<EntitySheep> sheepList = entity.field_70170_p.func_72872_a((Class)EntitySheep.class, new AxisAlignedBB(pos.field_72308_g.field_70165_t - r, pos.field_72308_g.field_70163_u - r, pos.field_72308_g.field_70161_v - r, pos.field_72308_g.field_70165_t + r, pos.field_72308_g.field_70163_u + r, pos.field_72308_g.field_70161_v + r));
                for (final EntitySheep sheep : sheepList) {
                    if (sheep.func_175509_cj() == sheepColor) {
                        sheep.func_175512_b(EnumDyeColor.func_176764_b((storedColor == 16) ? sheep.field_70170_p.field_73012_v.nextInt(16) : storedColor));
                    }
                }
                dead = true;
            }
            else if (pos.func_178782_a() != null) {
                final Block block = entity.field_70170_p.func_180495_p(pos.func_178782_a()).func_177230_c();
                if (BotaniaAPI.paintableBlocks.containsKey(block)) {
                    final IBlockState state = entity.field_70170_p.func_180495_p(pos.func_178782_a());
                    final List<BlockPos> coordsToPaint = new ArrayList<BlockPos>();
                    final List<BlockPos> coordsFound = new ArrayList<BlockPos>();
                    final BlockPos theseCoords = pos.func_178782_a();
                    coordsFound.add(theseCoords);
                    do {
                        final List<BlockPos> iterCoords = new ArrayList<BlockPos>(coordsFound);
                        for (final BlockPos coords : iterCoords) {
                            coordsFound.remove(coords);
                            coordsToPaint.add(coords);
                            for (final EnumFacing dir : EnumFacing.field_82609_l) {
                                final IBlockState state_ = entity.field_70170_p.func_180495_p(coords.func_177972_a(dir));
                                final BlockPos coords_ = new BlockPos((Vec3i)coords.func_177972_a(dir));
                                if (state_ == state && !coordsFound.contains(coords_) && !coordsToPaint.contains(coords_)) {
                                    coordsFound.add(coords_);
                                }
                            }
                        }
                    } while (!coordsFound.isEmpty() && coordsToPaint.size() < 1000);
                    for (final BlockPos coords2 : coordsToPaint) {
                        final EnumDyeColor placeColor = EnumDyeColor.func_176764_b((storedColor == 16) ? entity.field_70170_p.field_73012_v.nextInt(16) : storedColor);
                        final IBlockState stateThere = entity.field_70170_p.func_180495_p(coords2);
                        if (stateThere.func_177229_b((IProperty)BotaniaAPI.paintableBlocks.get(block)) != placeColor && BotaniaAPI.paintableBlocks.get(block).func_177700_c().contains(placeColor)) {
                            entity.field_70170_p.func_180501_a(coords2, stateThere.func_177226_a((IProperty)BotaniaAPI.paintableBlocks.get(block), (Comparable)placeColor), 2);
                            PacketHandler.sendToNearby(entity.field_70170_p, coords2, (IMessage)new PacketBotaniaEffect(PacketBotaniaEffect.EffectType.PAINT_LENS, coords2.func_177958_n(), coords2.func_177956_o(), coords2.func_177952_p(), new int[] { placeColor.func_176765_a() }));
                        }
                    }
                }
            }
        }
        return dead;
    }
}
