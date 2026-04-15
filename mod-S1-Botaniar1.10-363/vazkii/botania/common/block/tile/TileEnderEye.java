// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.Entity;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.util.ITickable;

public class TileEnderEye extends TileMod implements ITickable
{
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final boolean wasLooking = (boolean)this.field_145850_b.func_180495_p(this.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.POWERED);
        final int range = 80;
        final List<EntityPlayer> players = this.field_145850_b.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(this.field_174879_c.func_177982_a(-range, -range, -range), this.field_174879_c.func_177982_a(range, range, range)));
        boolean looking = false;
        for (final EntityPlayer player : players) {
            final ItemStack helm = player.func_184582_a(EntityEquipmentSlot.HEAD);
            if (!helm.func_190926_b() && helm.func_77973_b() == Item.func_150898_a(Blocks.field_150423_aK)) {
                continue;
            }
            final RayTraceResult pos = ToolCommons.raytraceFromEntity(this.field_145850_b, (Entity)player, true, 64.0);
            if (pos != null && pos.func_178782_a() != null && pos.func_178782_a().equals((Object)this.func_174877_v())) {
                looking = true;
                break;
            }
        }
        if (looking != wasLooking && !this.field_145850_b.field_72995_K) {
            this.field_145850_b.func_180501_a(this.func_174877_v(), this.field_145850_b.func_180495_p(this.func_174877_v()).func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)looking), 3);
        }
        if (looking) {
            final double x = this.func_174877_v().func_177958_n() - 0.1 + Math.random() * 1.2;
            final double y = this.func_174877_v().func_177956_o() - 0.1 + Math.random() * 1.2;
            final double z = this.func_174877_v().func_177952_p() - 0.1 + Math.random() * 1.2;
            ((WorldServer)this.field_145850_b).func_180505_a(EnumParticleTypes.REDSTONE, false, x, y, z, 0, 1.0, 0.0, 0.0, 1.0, new int[0]);
        }
    }
}
