// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.string;

import java.util.HashSet;
import net.minecraft.block.Block;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import java.util.Collection;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import java.util.ArrayList;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import java.util.Set;

public class TileRedStringInterceptor extends TileRedString
{
    private static final Set<TileRedStringInterceptor> interceptors;
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        if (!this.field_145850_b.field_72995_K) {
            TileRedStringInterceptor.interceptors.add(this);
        }
    }
    
    @Override
    public boolean acceptBlock(final BlockPos pos) {
        return this.field_145850_b.func_175625_s(pos) != null;
    }
    
    private boolean saneState() {
        return !this.func_145837_r() && this.field_145850_b.func_175625_s(this.field_174879_c) == this;
    }
    
    public static void onInteract(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand) {
        if (world.field_72995_K) {
            return;
        }
        final List<TileRedStringInterceptor> remove = new ArrayList<TileRedStringInterceptor>();
        boolean did = false;
        for (final TileRedStringInterceptor inter : TileRedStringInterceptor.interceptors) {
            if (!inter.saneState()) {
                remove.add(inter);
            }
            else {
                if (inter.field_145850_b != world) {
                    continue;
                }
                final BlockPos coords = inter.getBinding();
                if (coords == null || !coords.equals((Object)pos)) {
                    continue;
                }
                final Block block = inter.func_145838_q();
                world.func_180501_a(inter.func_174877_v(), world.func_180495_p(inter.func_174877_v()).func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)true), 3);
                world.func_175684_a(inter.func_174877_v(), block, block.func_149738_a(world));
                did = true;
            }
        }
        TileRedStringInterceptor.interceptors.removeAll(remove);
        if (did) {
            player.func_184609_a(hand);
            world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187574_as, SoundCategory.BLOCKS, 0.3f, 0.6f);
        }
    }
    
    static {
        interceptors = new HashSet<TileRedStringInterceptor>();
    }
}
