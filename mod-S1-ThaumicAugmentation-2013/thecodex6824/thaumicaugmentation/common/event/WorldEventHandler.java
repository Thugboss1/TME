// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.event;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.IEntityLivingData;
import thecodex6824.thaumicaugmentation.common.entity.EntityPrimalWisp;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.TAItems;
import thecodex6824.thaumicaugmentation.api.event.RiftJarVoidItemEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicaugmentation")
public class WorldEventHandler
{
    @SubscribeEvent
    public static void onItemVoid(final RiftJarVoidItemEvent event) {
        if (event.getItemStack().func_77973_b() == TAItems.ELDRITCH_LOCK_KEY || event.getItemStack().func_77973_b() == TAItems.RESEARCH_NOTES) {
            final BlockPos pos = event.getPosition();
            event.getWorld().func_175655_b(pos, false);
            event.getWorld().func_72876_a((Entity)null, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), 3.0f, false);
            event.setCanceled(true);
        }
        else if (event.getItemStack().func_77973_b() == TAItems.RIFT_JAR) {
            final NBTTagCompound tag = event.getItemStack().func_77978_p();
            if (tag != null && tag.func_150297_b("seed", 3) && tag.func_74762_e("size") > 0) {
                final BlockPos pos2 = event.getPosition();
                event.getWorld().func_175655_b(pos2, false);
                event.getWorld().func_72876_a((Entity)null, (double)pos2.func_177958_n(), (double)pos2.func_177956_o(), (double)pos2.func_177952_p(), 3.0f, false);
                final EntityPrimalWisp wisp = new EntityPrimalWisp(event.getWorld());
                wisp.func_70080_a(pos2.func_177958_n() + 0.5, pos2.func_177956_o() + 1.5, pos2.func_177952_p() + 0.5, (float)(event.getWorld().field_73012_v.nextInt(360) - 180), 0.0f);
                wisp.field_70759_as = wisp.field_70177_z;
                wisp.field_70761_aq = wisp.field_70177_z;
                wisp.func_180482_a(event.getWorld().func_175649_E(pos2), null);
                event.getWorld().func_72838_d((Entity)wisp);
            }
        }
    }
}
