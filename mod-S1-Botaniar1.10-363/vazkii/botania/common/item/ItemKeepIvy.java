// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.List;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Collection;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.entity.item.EntityItem;
import java.util.ArrayList;
import net.minecraftforge.event.entity.player.PlayerDropsEvent;
import net.minecraftforge.common.MinecraftForge;

public class ItemKeepIvy extends ItemMod
{
    public static final String TAG_KEEP = "Botania_keepIvy";
    private static final String TAG_PLAYER_KEPT_DROPS = "Botania_playerKeptDrops";
    private static final String TAG_DROP_COUNT = "dropCount";
    private static final String TAG_DROP_PREFIX = "dropPrefix";
    
    public ItemKeepIvy() {
        super("keepIvy");
        MinecraftForge.EVENT_BUS.register((Object)ItemKeepIvy.class);
    }
    
    @SubscribeEvent
    public static void onPlayerDrops(final PlayerDropsEvent event) {
        final List<EntityItem> keeps = new ArrayList<EntityItem>();
        for (final EntityItem item : event.getDrops()) {
            final ItemStack stack = item.func_92059_d();
            if (!stack.func_190926_b() && stack.func_77942_o() && ItemNBTHelper.getBoolean(stack, "Botania_keepIvy", false)) {
                keeps.add(item);
            }
        }
        if (keeps.size() > 0) {
            event.getDrops().removeAll(keeps);
            final NBTTagCompound cmp = new NBTTagCompound();
            cmp.func_74768_a("dropCount", keeps.size());
            int i = 0;
            for (final EntityItem keep : keeps) {
                final ItemStack stack2 = keep.func_92059_d();
                final NBTTagCompound cmp2 = stack2.func_77955_b(new NBTTagCompound());
                cmp.func_74782_a("dropPrefix" + i, (NBTBase)cmp2);
                ++i;
            }
            final NBTTagCompound data = event.getEntityPlayer().getEntityData();
            if (!data.func_74764_b("PlayerPersisted")) {
                data.func_74782_a("PlayerPersisted", (NBTBase)new NBTTagCompound());
            }
            final NBTTagCompound persist = data.func_74775_l("PlayerPersisted");
            persist.func_74782_a("Botania_playerKeptDrops", (NBTBase)cmp);
        }
    }
    
    @SubscribeEvent
    public static void onPlayerRespawn(final PlayerEvent.PlayerRespawnEvent event) {
        final NBTTagCompound data = event.player.getEntityData();
        if (data.func_74764_b("PlayerPersisted")) {
            final NBTTagCompound cmp = data.func_74775_l("PlayerPersisted");
            final NBTTagCompound cmp2 = cmp.func_74775_l("Botania_playerKeptDrops");
            for (int count = cmp2.func_74762_e("dropCount"), i = 0; i < count; ++i) {
                final NBTTagCompound cmp3 = cmp2.func_74775_l("dropPrefix" + i);
                final ItemStack stack = new ItemStack(cmp3);
                if (!stack.func_190926_b()) {
                    final ItemStack copy = stack.func_77946_l();
                    ItemNBTHelper.setBoolean(copy, "Botania_keepIvy", false);
                    event.player.field_71071_by.func_70441_a(copy);
                }
            }
            cmp.func_74782_a("Botania_playerKeptDrops", (NBTBase)new NBTTagCompound());
        }
    }
}
