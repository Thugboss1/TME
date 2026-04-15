// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import javax.annotation.Nonnull;
import java.util.List;
import vazkii.botania.common.Botania;
import net.minecraft.block.properties.IProperty;
import net.minecraft.item.EnumDyeColor;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModBlocks;
import java.util.ArrayList;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public class ItemFertilizer extends ItemMod
{
    public ItemFertilizer() {
        super("fertilizer");
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float par8, final float par9, final float par10) {
        final int range = 3;
        if (!world.field_72995_K) {
            final List<BlockPos> validCoords = new ArrayList<BlockPos>();
            for (int i = -4; i < 3; ++i) {
                for (int j = -4; j < 3; ++j) {
                    for (int k = 2; k >= -2; --k) {
                        final BlockPos pos_ = pos.func_177982_a(i + 1, k + 1, j + 1);
                        if (world.func_175623_d(pos_) && (!world.field_73011_w.func_177495_o() || pos_.func_177956_o() < 255) && ModBlocks.flower.func_176196_c(world, pos_)) {
                            validCoords.add(pos_);
                        }
                    }
                }
            }
            for (int flowerCount = Math.min(validCoords.size(), world.field_73012_v.nextBoolean() ? 3 : 4), l = 0; l < flowerCount; ++l) {
                final BlockPos coords = validCoords.get(world.field_73012_v.nextInt(validCoords.size()));
                validCoords.remove(coords);
                world.func_180501_a(coords, ModBlocks.flower.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.COLOR, (Comparable)EnumDyeColor.func_176764_b(world.field_73012_v.nextInt(16))), 3);
            }
            player.func_184586_b(hand).func_190918_g(1);
        }
        else {
            for (int m = 0; m < 15; ++m) {
                final double x = pos.func_177958_n() - 3 + world.field_73012_v.nextInt(7) + Math.random();
                final double y = pos.func_177956_o() + 1;
                final double z = pos.func_177952_p() - 3 + world.field_73012_v.nextInt(7) + Math.random();
                final float red = (float)Math.random();
                final float green = (float)Math.random();
                final float blue = (float)Math.random();
                Botania.proxy.wispFX(x, y, z, red, green, blue, 0.15f + (float)Math.random() * 0.25f, -(float)Math.random() * 0.1f - 0.05f);
            }
        }
        return EnumActionResult.SUCCESS;
    }
}
