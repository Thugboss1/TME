// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.init;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraft.world.World;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.entity.item.EntityItem;
import java.util.Collection;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.WorldServer;
import thaumcraft.api.entities.ITaintedMob;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootTableList;
import thecodex6824.thaumicaugmentation.api.TALootTables;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicaugmentation")
public class LootHandler
{
    public static void preInit() {
        for (final ResourceLocation table : TALootTables.getAllLootTables()) {
            LootTableList.func_186375_a(table);
        }
    }
    
    @SubscribeEvent
    public static void onDrops(final LivingDropsEvent event) {
        final World world = event.getEntity().func_130014_f_();
        if (!world.field_72995_K && event.getEntity() instanceof ITaintedMob) {
            final LootTable table = event.getEntity().func_130014_f_().func_184146_ak().func_186521_a(TALootTables.TAINT_MOB);
            final LootContext context = new LootContext.Builder((WorldServer)event.getEntity().func_130014_f_()).func_186473_a(event.getSource()).func_186472_a(event.getEntity()).func_186471_a();
            event.getDrops().addAll((Collection)table.func_186462_a(world.field_73012_v, context).stream().map(stack -> {
                EntityItem e = (EntityItem)stack.func_77973_b().createEntity(world, event.getEntity(), stack);
                if (e == null) {
                    e = new EntityItem(world, event.getEntity().field_70165_t, event.getEntity().field_70163_u, event.getEntity().field_70161_v, stack);
                }
                return e;
            }).collect(Collectors.toList()));
        }
    }
}
