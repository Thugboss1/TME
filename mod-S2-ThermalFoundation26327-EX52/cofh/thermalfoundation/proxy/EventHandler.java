// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.proxy;

import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalfoundation.item.tome.ItemTomeExperience;
import net.minecraftforge.event.entity.player.PlayerPickupXpEvent;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalfoundation.util.LexiconManager;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import cofh.thermalfoundation.item.ItemMaterial;
import net.minecraft.entity.monster.EntitySlime;
import cofh.thermalfoundation.init.TFProps;
import net.minecraftforge.event.entity.living.LivingDropsEvent;

public class EventHandler
{
    public static final EventHandler INSTANCE;
    
    @SubscribeEvent(priority = EventPriority.NORMAL)
    public void handleLivingDropsEvent(final LivingDropsEvent event) {
        final Entity entity = event.getEntity();
        if (entity.func_70045_F() && TFProps.dropSulfurFireImmuneMobs && event.getEntityLiving().field_70170_p.func_82736_K().func_82766_b("doMobLoot")) {
            final boolean s = entity instanceof EntitySlime;
            if (event.getEntityLiving().func_70681_au().nextInt(6 + (s ? 16 : 0)) != 0) {
                return;
            }
            event.getDrops().add(new EntityItem(entity.field_70170_p, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, ItemMaterial.dustSulfur.func_77946_l()));
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void handleEntityItemPickupEvent(final EntityItemPickupEvent event) {
        final EntityItem item = event.getItem();
        final ItemStack stack = item.func_92059_d();
        if (stack.func_190926_b() || !LexiconManager.validOre(stack)) {
            return;
        }
        final EntityPlayer player = event.getEntityPlayer();
        final NBTTagCompound tag = player.getEntityData();
        if (player.field_70170_p.func_82737_E() - tag.func_74763_f("thermalfoundation.lexicon_timer") > 20L) {
            return;
        }
        final ItemStack lexiconStack = LexiconManager.getPreferredStack(player, stack);
        if (ItemHelper.itemsIdentical(stack, lexiconStack)) {
            return;
        }
        item.func_92058_a(lexiconStack.func_77946_l());
        event.setCanceled(true);
        item.func_70100_b_(player);
    }
    
    @SubscribeEvent(priority = EventPriority.NORMAL)
    public void handlePlayerCloneEvent(final PlayerEvent.Clone event) {
        final NBTTagCompound newTag = event.getEntityPlayer().getEntityData();
        final NBTTagCompound oldTag = event.getOriginal().getEntityData();
        if (oldTag.func_74764_b("thermalfoundation.lexicon_data")) {
            newTag.func_74782_a("thermalfoundation.lexicon_data", (NBTBase)oldTag.func_74775_l("thermalfoundation.lexicon_data"));
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void handlePlayerPickupXpEvent(final PlayerPickupXpEvent event) {
        final EntityPlayer player = event.getEntityPlayer();
        final NBTTagCompound tag = player.getEntityData();
        if (player.field_70170_p.func_82737_E() - tag.func_74763_f("thermalfoundation.experience_timer") > 20L) {
            return;
        }
        final InventoryPlayer inventory = player.field_71071_by;
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            if (stack.func_77973_b() instanceof ItemTomeExperience && ItemTomeExperience.onXPPickup(event, stack)) {
                event.setCanceled(true);
                return;
            }
        }
    }
    
    static {
        INSTANCE = new EventHandler();
    }
}
