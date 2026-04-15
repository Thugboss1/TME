// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.util.handler;

import java.util.Iterator;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.item.types.ComponentTypes;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.event.entity.EntityStruckByLightningEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import arcaratus.bloodarsenal.item.tool.ItemBoundStick;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.EntityLightningBolt;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.util.DamageSource;
import arcaratus.bloodarsenal.util.DamageSourceBleeding;
import arcaratus.bloodarsenal.util.DamageSourceGlass;
import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.Block;
import arcaratus.bloodarsenal.item.types.EnumBaseTypes;
import net.minecraft.util.math.MathHelper;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import arcaratus.bloodarsenal.ConfigHandler;
import net.minecraftforge.event.world.BlockEvent;

public class EventHandler
{
    @SubscribeEvent
    public void onDrops(final BlockEvent.HarvestDropsEvent event) {
        if (ConfigHandler.misc.doGlassShardsDrop) {
            final Block block = event.getState().func_177230_c();
            if (block == Blocks.field_150359_w && event.getHarvester() != null && event.getDrops() != null && event.getDrops().isEmpty() && event.getHarvester().func_184614_ca().func_77973_b() == Items.field_151145_ak) {
                final int quantity = MathHelper.func_76125_a(1 + event.getWorld().field_73012_v.nextInt(2) + event.getWorld().field_73012_v.nextInt(event.getFortuneLevel() + 1), 0, 3);
                event.getDrops().add(EnumBaseTypes.GLASS_SHARD.getStack(quantity));
            }
        }
    }
    
    @SubscribeEvent
    public void onLivingDrops(final LivingDropsEvent event) {
        if (ConfigHandler.misc.glassDeathLessDrops && !(event.getEntityLiving() instanceof EntityPlayer)) {
            final DamageSource source = event.getSource();
            final Random random = new Random();
            if (source instanceof DamageSourceGlass || source instanceof DamageSourceBleeding) {
                if (random.nextBoolean()) {
                    event.getDrops().clear();
                }
                else if (event.getDrops().size() > 0) {
                    event.getDrops().remove(random.nextInt(event.getDrops().size()));
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onHurt(final LivingHurtEvent event) {
        if (event.getEntity().func_130014_f_().field_72995_K || event.getSource().func_76364_f() == event.getEntity()) {
            return;
        }
        if (event.getSource().func_76364_f() instanceof EntityPlayer && !PlayerHelper.isFakePlayer((EntityPlayer)event.getSource().func_76364_f())) {
            final EntityPlayer player = (EntityPlayer)event.getSource().func_76364_f();
            if (player.func_70005_c_().equals("Arcaratus") && player.func_184614_ca().func_77973_b() == EnumBaseTypes.BLOOD_INFUSED_STICK.getStack().func_77973_b() && player.func_184614_ca().func_77942_o() && player.func_184614_ca().func_77978_p().func_74764_b("living")) {
                event.getEntity().func_130014_f_().func_72942_c((Entity)new EntityLightningBolt(event.getEntity().func_130014_f_(), event.getEntity().field_70165_t, event.getEntity().field_70163_u, event.getEntity().field_70161_v, false));
                event.getEntityLiving().func_70606_j(0.0f);
            }
            if (player.func_184614_ca().func_77973_b() instanceof ItemBoundStick) {
                final float wouldBeHealth = event.getEntityLiving().func_110143_aJ() - event.getAmount();
                if (wouldBeHealth <= 0.0f) {
                    event.getEntityLiving().func_70606_j(1.0f);
                    event.setCanceled(true);
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onLightningStrike(final EntityStruckByLightningEvent event) {
        final World world = event.getLightning().func_130014_f_();
        if (world.field_72995_K) {
            return;
        }
        if (event.getEntity() instanceof EntityItem) {
            final EntityItem entityItem = (EntityItem)event.getEntity();
            final ItemStack itemStack = entityItem.func_92059_d();
            if (itemStack.func_77973_b() == ComponentTypes.REAGENT_BINDING.getStack().func_77973_b()) {
                ItemStack gold;
                ItemStack iron;
                ItemStack gunpowder;
                ItemStack glowstone;
                ItemStack redstone = glowstone = (gunpowder = (iron = (gold = ItemStack.field_190927_a)));
                for (final EntityItem item : world.func_72872_a((Class)EntityItem.class, entityItem.func_174813_aQ().func_186662_g(1.0))) {
                    if (!item.func_92059_d().func_190926_b() && item.func_92059_d().func_77973_b() == Item.func_150898_a(Blocks.field_150426_aN)) {
                        glowstone = item.func_92059_d();
                    }
                    else if (!item.func_92059_d().func_190926_b() && item.func_92059_d().func_77973_b() == Item.func_150898_a(Blocks.field_150451_bX)) {
                        redstone = item.func_92059_d();
                    }
                    else if (!item.func_92059_d().func_190926_b() && item.func_92059_d().func_77973_b() == Items.field_151016_H) {
                        gunpowder = item.func_92059_d();
                    }
                    else if (!item.func_92059_d().func_190926_b() && item.func_92059_d().func_77973_b() == Item.func_150898_a(Blocks.field_150339_S)) {
                        iron = item.func_92059_d();
                    }
                    else {
                        if (item.func_92059_d().func_190926_b() || item.func_92059_d().func_77973_b() != Item.func_150898_a(Blocks.field_150340_R)) {
                            continue;
                        }
                        gold = item.func_92059_d();
                    }
                }
                if (!glowstone.func_190926_b() && !redstone.func_190926_b() && !gunpowder.func_190926_b() && !iron.func_190926_b() && !gold.func_190926_b()) {
                    final EntityItem entItem = new EntityItem(world, entityItem.field_70165_t + 0.5, entityItem.field_70163_u + 0.5, entityItem.field_70161_v + 0.5, EnumBaseTypes.REAGENT_LIGHTNING.getStack());
                    entItem.func_174869_p();
                    entItem.func_174873_u();
                    world.func_72838_d((Entity)entItem);
                }
            }
            else if (itemStack.func_77973_b() == EnumBaseTypes.REAGENT_LIGHTNING.getStack().func_77973_b()) {
                event.setCanceled(true);
            }
        }
    }
}
