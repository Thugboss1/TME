// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.proxy;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemArmor;
import cofh.core.enchantment.EnchantmentSoulbound;
import net.minecraftforge.event.entity.player.PlayerEvent;
import java.util.ListIterator;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.event.entity.player.PlayerDropsEvent;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.monster.EntityWitherSkeleton;
import net.minecraft.entity.monster.EntitySkeleton;
import cofh.core.util.helpers.NBTHelper;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import cofh.core.enchantment.EnchantmentSmelting;
import cofh.core.enchantment.EnchantmentSmashing;
import cofh.core.util.helpers.ItemHelper;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.IProjectile;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.server.management.PlayerList;
import cofh.CoFHCore;
import net.minecraft.entity.EntityLiving;
import cofh.core.init.CoreProps;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraft.util.DamageSource;
import cofh.core.item.tool.ItemShieldCore;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraftforge.event.entity.player.ArrowNockEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.World;
import net.minecraft.stats.StatList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.Entity;
import cofh.api.item.IToolQuiver;
import cofh.core.util.helpers.MathHelper;
import cofh.core.init.CoreEnchantments;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemStack;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.item.ItemArrow;
import cofh.api.item.IToolBow;
import net.minecraft.init.Items;
import net.minecraftforge.event.entity.player.ArrowLooseEvent;

public class EventHandler
{
    public static final EventHandler INSTANCE;
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void handleArrowLooseEvent(final ArrowLooseEvent event) {
        if (event.getBow().func_77973_b() != Items.field_151031_f && !(event.getBow().func_77973_b() instanceof IToolBow)) {
            return;
        }
        final ItemStack bowStack = event.getBow();
        IToolBow bow = null;
        final EntityPlayer player = event.getEntityPlayer();
        ItemStack arrowStack = this.findAmmo(player);
        final World world = event.getWorld();
        boolean customArrow = false;
        if (bowStack.func_77973_b() instanceof IToolBow) {
            bow = (IToolBow)bowStack.func_77973_b();
        }
        boolean flag = player.field_71075_bZ.field_75098_d || (arrowStack.func_77973_b() instanceof ItemArrow && ((ItemArrow)arrowStack.func_77973_b()).isInfinite(arrowStack, bowStack, player));
        if (arrowStack.func_190926_b() && EnchantmentHelper.func_77506_a(Enchantments.field_185312_x, bowStack) > 0) {
            flag = true;
        }
        if (!arrowStack.func_190926_b() || flag) {
            if (arrowStack.func_190926_b()) {
                arrowStack = new ItemStack(Items.field_151032_g);
            }
            final float f = ItemBow.func_185059_b(event.getCharge());
            float speedMod = 1.0f;
            if (bow != null) {
                speedMod += bow.getArrowSpeedMultiplier(bowStack);
            }
            if (f >= 0.1) {
                if (!world.field_72995_K) {
                    final int encMultishot = MathHelper.clamp(EnchantmentHelper.func_77506_a(CoreEnchantments.multishot, bowStack), 0, CoreEnchantments.multishot.func_77325_b() * 2);
                    final int encPunch = EnchantmentHelper.func_77506_a(Enchantments.field_185310_v, bowStack);
                    final int encPower = EnchantmentHelper.func_77506_a(Enchantments.field_185309_u, bowStack);
                    final int encFlame = EnchantmentHelper.func_77506_a(Enchantments.field_185311_w, bowStack);
                    if (bow != null) {
                        bow.onBowFired(player, bowStack);
                        customArrow = ((!this.isQuiver(arrowStack) || ((IToolQuiver)arrowStack.func_77973_b()).allowCustomArrowOverride(arrowStack)) && bow.hasCustomArrow(bowStack));
                    }
                    for (int shot = 0; shot <= encMultishot; ++shot) {
                        final EntityArrow arrow = this.createArrow(world, arrowStack, bowStack, customArrow, player);
                        arrow.func_184547_a((Entity)player, player.field_70125_A, player.field_70177_z, 0.0f, f * 3.0f * speedMod, 1.0f + (1.5f - f) * (shot * 2));
                        if (bow != null) {
                            arrow.func_70239_b(arrow.func_70242_d() * (1.0f + bow.getArrowDamageMultiplier(bowStack)));
                        }
                        if (f >= 1.0f) {
                            arrow.func_70243_d(true);
                        }
                        if (encPower > 0) {
                            arrow.func_70239_b(arrow.func_70242_d() + encPower * 0.5 + 0.5);
                        }
                        if (encPunch > 0) {
                            arrow.func_70240_a(encPunch);
                        }
                        if (encFlame > 0) {
                            arrow.func_70015_d(100);
                        }
                        if (flag || shot > 0) {
                            arrow.field_70251_a = EntityArrow.PickupStatus.CREATIVE_ONLY;
                        }
                        world.func_72838_d((Entity)arrow);
                    }
                    bowStack.func_77972_a(1, (EntityLivingBase)player);
                }
                world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187737_v, SoundCategory.PLAYERS, 1.0f, 1.0f / (world.field_73012_v.nextFloat() * 0.4f + 1.2f) + f * 0.5f);
                if (!flag && !player.field_71075_bZ.field_75098_d) {
                    if (this.isQuiver(arrowStack)) {
                        ((IToolQuiver)arrowStack.func_77973_b()).onArrowFired(arrowStack, (EntityLivingBase)player);
                    }
                    else {
                        arrowStack.func_190918_g(1);
                        if (arrowStack.func_190926_b()) {
                            player.field_71071_by.func_184437_d(arrowStack);
                        }
                    }
                }
                player.func_71029_a(StatList.func_188057_b(bowStack.func_77973_b()));
            }
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void handleArrowNockEvent(final ArrowNockEvent event) {
        if (event.getBow().func_77973_b() != Items.field_151031_f && !(event.getBow().func_77973_b() instanceof IToolBow)) {
            return;
        }
        final ItemStack stack = event.getBow();
        final EntityPlayer player = event.getEntityPlayer();
        ItemStack arrowStack = this.findAmmo(player);
        if (arrowStack.func_190926_b() && EnchantmentHelper.func_77506_a(Enchantments.field_185312_x, stack) > 0) {
            arrowStack = new ItemStack(Items.field_151032_g);
        }
        if (!arrowStack.func_190926_b()) {
            player.func_184598_c(event.getHand());
            event.setAction(new ActionResult(EnumActionResult.SUCCESS, (Object)stack));
        }
        else if (!player.field_71075_bZ.field_75098_d) {
            event.setAction(new ActionResult(EnumActionResult.FAIL, (Object)stack));
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void handleLivingAttackEvent(final LivingAttackEvent event) {
        final Entity entity = event.getEntity();
        if (!(entity instanceof EntityPlayer)) {
            return;
        }
        final DamageSource source = event.getSource();
        if (source instanceof EntityDamageSourceIndirect || source.func_76363_c() || source.func_76352_a()) {
            return;
        }
        if (source instanceof EntityDamageSource && ((EntityDamageSource)source).func_180139_w()) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
        final ItemStack stack = player.func_184607_cu();
        if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemShieldCore) {
            ((ItemShieldCore)stack.func_77973_b()).onHit(stack, player, source.func_76346_g());
        }
    }
    
    @SubscribeEvent
    public void handleLivingDeathEvent(final LivingDeathEvent event) {
        final Entity entity = event.getEntity();
        final Entity attacker = event.getSource().func_76346_g();
        if (attacker instanceof EntityPlayer) {
            final int encLeech = this.getHeldEnchantmentLevel((EntityLivingBase)attacker, CoreEnchantments.leech);
            final int encInsight = this.getHeldEnchantmentLevel((EntityLivingBase)attacker, CoreEnchantments.insight);
            if (encLeech > 0) {
                ((EntityPlayer)attacker).func_70691_i((float)encLeech);
            }
            if (encInsight > 0) {
                entity.field_70170_p.func_72838_d((Entity)new EntityXPOrb(entity.field_70170_p, entity.field_70165_t, entity.field_70163_u + 0.5, entity.field_70161_v, encInsight + entity.field_70170_p.field_73012_v.nextInt(1 + encInsight * 3)));
            }
        }
        if (!CoreProps.enableLivingEntityDeathMessages || entity.field_70170_p.field_72995_K || !(entity instanceof EntityLiving) || !event.getEntityLiving().func_145818_k_() || !entity.field_70170_p.func_82736_K().func_82766_b("showDeathMessages")) {
            return;
        }
        final PlayerList playerList = entity.field_70170_p.func_73046_m().func_184103_al();
        final ITextComponent deathMessage = event.getEntityLiving().func_110142_aN().func_151521_b();
        if (playerList == null) {
            CoFHCore.LOG.error("Null Player List! That's not good.", (Object)event);
        }
        if (deathMessage == null) {
            CoFHCore.LOG.error("Null Death Message! Please report to the mod responsible.", (Object)event.getSource().getClass());
        }
        entity.field_70170_p.func_73046_m().func_184103_al().func_148539_a(event.getEntityLiving().func_110142_aN().func_151521_b());
    }
    
    @SubscribeEvent
    public void handleLivingHurtEvent(final LivingHurtEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof IProjectile) {
            return;
        }
        final DamageSource source = event.getSource();
        final Entity attacker = event.getSource().func_76346_g();
        if (!(attacker instanceof EntityLivingBase)) {
            return;
        }
        if (source.field_76373_n.equals("arrow")) {
            final int encMultishot = MathHelper.clamp(this.getHeldEnchantmentLevel((EntityLivingBase)attacker, CoreEnchantments.multishot), 0, CoreEnchantments.multishot.func_77325_b() * 2);
            if (encMultishot > 0) {
                entity.field_70172_ad = 0;
            }
        }
        else if (source.field_76373_n.equals("player")) {
            final int encVorpal = this.getHeldEnchantmentLevel((EntityLivingBase)attacker, CoreEnchantments.vorpal);
            if (encVorpal > 0 && entity.field_70170_p.field_73012_v.nextInt(100) < 5 * encVorpal) {
                event.setAmount(event.getAmount() * 10.0f);
                attacker.field_70170_p.func_184133_a((EntityPlayer)null, attacker.func_180425_c(), SoundEvents.field_187721_dT, SoundCategory.PLAYERS, 1.0f, 1.0f);
                for (int i = 0; i < encVorpal * 2; ++i) {
                    ((WorldServer)entity.field_70170_p).func_175739_a(EnumParticleTypes.CRIT, entity.field_70165_t + entity.field_70170_p.field_73012_v.nextDouble(), entity.field_70163_u + 1.5, entity.field_70161_v + entity.field_70170_p.field_73012_v.nextDouble(), 1, 0.0, 0.0, 0.0, 0.0, new int[] { 0 });
                    ((WorldServer)entity.field_70170_p).func_175739_a(EnumParticleTypes.CRIT_MAGIC, entity.field_70165_t + entity.field_70170_p.field_73012_v.nextDouble(), entity.field_70163_u + 1.5, entity.field_70161_v + entity.field_70170_p.field_73012_v.nextDouble(), 1, 0.0, 0.0, 0.0, 0.0, new int[] { 0 });
                }
            }
        }
    }
    
    @SubscribeEvent
    public void handleBlockBreakEvent(final BlockEvent.BreakEvent event) {
        final EntityPlayer player = event.getPlayer();
        if (player == null) {
            return;
        }
        if (event.getExpToDrop() > 0) {
            final int encInsight = MathHelper.clamp(EnchantmentHelper.func_77506_a(CoreEnchantments.insight, player.func_184614_ca()), 0, CoreEnchantments.insight.func_77325_b() * 2);
            if (encInsight > 0) {
                event.setExpToDrop(event.getExpToDrop() + encInsight + player.field_70170_p.field_73012_v.nextInt(1 + encInsight * 3));
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void handleHarvestDropsEvent(final BlockEvent.HarvestDropsEvent event) {
        final EntityPlayer player = event.getHarvester();
        if (player == null || event.isSilkTouching()) {
            return;
        }
        final ItemStack tool = ItemHelper.getMainhandStack(player);
        final int encSmashing = EnchantmentHelper.func_77506_a(CoreEnchantments.smashing, tool);
        final int encSmelting = EnchantmentHelper.func_77506_a(CoreEnchantments.smelting, tool);
        try {
            event.getDrops().replaceAll(stack -> {
                if (stack.func_190926_b()) {
                    return stack;
                }
                else {
                    ItemStack result = stack;
                    if (encSmashing > 0) {
                        final ItemStack smashed = EnchantmentSmashing.getItemStack(result);
                        if (!smashed.func_190926_b()) {
                            result = smashed;
                        }
                    }
                    if (encSmelting > 0) {
                        final ItemStack smelted = EnchantmentSmelting.getItemStack(result);
                        if (!smelted.func_190926_b()) {
                            result = smelted;
                        }
                    }
                    return result;
                }
            });
        }
        catch (final Throwable t) {}
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = false)
    public void handleLivingDropsEvent(final LivingDropsEvent event) {
        final Entity source = event.getSource().func_76346_g();
        if (!(source instanceof EntityPlayer) || !event.isRecentlyHit()) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)source;
        final int encVorpal = MathHelper.clamp(EnchantmentHelper.func_77506_a(CoreEnchantments.vorpal, player.func_184614_ca()), 0, CoreEnchantments.vorpal.func_77325_b() * 2);
        if (encVorpal > 0) {
            final Entity entity = event.getEntity();
            ItemStack itemSkull = ItemStack.field_190927_a;
            if (entity.field_70170_p.field_73012_v.nextInt(100) < 20 * encVorpal) {
                if (entity instanceof EntityPlayerMP) {
                    final EntityPlayer target = (EntityPlayer)event.getEntity();
                    itemSkull = new ItemStack(Items.field_151144_bL, 1, 3);
                    NBTHelper.setString(itemSkull, "SkullOwner", target.func_70005_c_());
                }
                else if (entity instanceof EntitySkeleton) {
                    itemSkull = new ItemStack(Items.field_151144_bL, 1, 0);
                }
                else if (entity instanceof EntityWitherSkeleton) {
                    itemSkull = new ItemStack(Items.field_151144_bL, 1, 1);
                }
                else if (entity instanceof EntityZombie) {
                    itemSkull = new ItemStack(Items.field_151144_bL, 1, 2);
                }
                else if (entity instanceof EntityCreeper) {
                    itemSkull = new ItemStack(Items.field_151144_bL, 1, 4);
                }
            }
            if (itemSkull.func_190926_b()) {
                return;
            }
            final EntityItem drop = new EntityItem(entity.field_70170_p, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, itemSkull);
            drop.func_174867_a(10);
            event.getDrops().add(drop);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void handlePlayerDropsEvent(final PlayerDropsEvent event) {
        final EntityPlayer player = event.getEntityPlayer();
        if (player instanceof FakePlayer) {
            return;
        }
        if (player.field_70170_p.func_82736_K().func_82766_b("keepInventory")) {
            return;
        }
        final ListIterator<EntityItem> iter = event.getDrops().listIterator();
        while (iter.hasNext()) {
            final EntityItem drop = iter.next();
            final ItemStack stack = drop.func_92059_d();
            if (this.isSoulbound(stack) && addToPlayerInventory(player, stack)) {
                iter.remove();
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void handlePlayerCloneEvent(final PlayerEvent.Clone event) {
        if (!event.isWasDeath()) {
            return;
        }
        final EntityPlayer player = event.getEntityPlayer();
        final EntityPlayer oldPlayer = event.getOriginal();
        if (player instanceof FakePlayer) {
            return;
        }
        if (player.field_70170_p.func_82736_K().func_82766_b("keepInventory")) {
            return;
        }
        for (int i = 0; i < oldPlayer.field_71071_by.field_70460_b.size(); ++i) {
            final ItemStack stack = (ItemStack)oldPlayer.field_71071_by.field_70460_b.get(i);
            final int encSoulbound = EnchantmentHelper.func_77506_a(CoreEnchantments.soulbound, stack);
            if (encSoulbound > 0) {
                if (EnchantmentSoulbound.permanent) {
                    if (encSoulbound > 1) {
                        ItemHelper.removeEnchantment(stack, CoreEnchantments.soulbound);
                        ItemHelper.addEnchantment(stack, CoreEnchantments.soulbound, 1);
                    }
                }
                else if (MathHelper.RANDOM.nextInt(1 + encSoulbound) == 0) {
                    ItemHelper.removeEnchantment(stack, CoreEnchantments.soulbound);
                    if (encSoulbound > 1) {
                        ItemHelper.addEnchantment(stack, CoreEnchantments.soulbound, encSoulbound - 1);
                    }
                }
                if (addToPlayerInventory(player, stack)) {
                    oldPlayer.field_71071_by.field_70460_b.set(i, (Object)ItemStack.field_190927_a);
                }
            }
        }
        for (int i = 0; i < oldPlayer.field_71071_by.field_70462_a.size(); ++i) {
            final ItemStack stack = (ItemStack)oldPlayer.field_71071_by.field_70462_a.get(i);
            final int encSoulbound = MathHelper.clamp(EnchantmentHelper.func_77506_a(CoreEnchantments.soulbound, stack), 0, CoreEnchantments.soulbound.func_77325_b() * 2);
            if (encSoulbound > 0) {
                if (EnchantmentSoulbound.permanent) {
                    if (encSoulbound > 1) {
                        ItemHelper.removeEnchantment(stack, CoreEnchantments.soulbound);
                        ItemHelper.addEnchantment(stack, CoreEnchantments.soulbound, 1);
                    }
                }
                else if (MathHelper.RANDOM.nextInt(1 + encSoulbound) == 0) {
                    ItemHelper.removeEnchantment(stack, CoreEnchantments.soulbound);
                    if (encSoulbound > 1) {
                        ItemHelper.addEnchantment(stack, CoreEnchantments.soulbound, encSoulbound - 1);
                    }
                }
                if (addToPlayerInventory(player, stack)) {
                    oldPlayer.field_71071_by.field_70462_a.set(i, (Object)ItemStack.field_190927_a);
                }
            }
        }
    }
    
    public boolean isArrow(final ItemStack stack) {
        return stack.func_77973_b() instanceof ItemArrow;
    }
    
    public boolean isQuiver(final ItemStack stack) {
        return stack.func_77973_b() instanceof IToolQuiver;
    }
    
    public boolean isSoulbound(final ItemStack stack) {
        return this.getEnchantmentLevel(stack, CoreEnchantments.soulbound) > 0;
    }
    
    public static boolean addToPlayerInventory(final EntityPlayer player, final ItemStack stack) {
        if (stack.func_190926_b() || player == null) {
            return false;
        }
        if (stack.func_77973_b() instanceof ItemArmor) {
            final ItemArmor arm = (ItemArmor)stack.func_77973_b();
            final int index = arm.field_77881_a.func_188454_b();
            if (((ItemStack)player.field_71071_by.field_70460_b.get(index)).func_190926_b()) {
                player.field_71071_by.field_70460_b.set(index, (Object)stack);
                return true;
            }
        }
        final InventoryPlayer inv = player.field_71071_by;
        for (int i = 0; i < inv.field_70462_a.size(); ++i) {
            if (((ItemStack)inv.field_70462_a.get(i)).func_190926_b()) {
                inv.field_70462_a.set(i, (Object)stack.func_77946_l());
                return true;
            }
        }
        return false;
    }
    
    public EntityArrow createArrow(final World world, final ItemStack arrowStack, final ItemStack bowStack, final boolean customArrow, final EntityPlayer player) {
        if (customArrow) {
            return ((IToolBow)bowStack.func_77973_b()).createEntityArrow(world, bowStack, (EntityLivingBase)player);
        }
        if (this.isArrow(arrowStack)) {
            return ((ItemArrow)arrowStack.func_77973_b()).func_185052_a(world, arrowStack, (EntityLivingBase)player);
        }
        if (this.isQuiver(arrowStack)) {
            return ((IToolQuiver)arrowStack.func_77973_b()).createEntityArrow(world, arrowStack, (EntityLivingBase)player);
        }
        return ((ItemArrow)Items.field_151032_g).func_185052_a(world, arrowStack, (EntityLivingBase)player);
    }
    
    public ItemStack findAmmo(final EntityPlayer player) {
        final ItemStack offHand = player.func_184592_cb();
        final ItemStack mainHand = player.func_184614_ca();
        if ((this.isQuiver(offHand) && !((IToolQuiver)offHand.func_77973_b()).isEmpty(offHand, (EntityLivingBase)player)) || this.isArrow(offHand)) {
            return offHand;
        }
        if ((this.isQuiver(mainHand) && !((IToolQuiver)mainHand.func_77973_b()).isEmpty(mainHand, (EntityLivingBase)player)) || this.isArrow(mainHand)) {
            return mainHand;
        }
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stack = player.field_71071_by.func_70301_a(i);
            if ((this.isQuiver(stack) && !((IToolQuiver)stack.func_77973_b()).isEmpty(stack, (EntityLivingBase)player)) || this.isArrow(stack)) {
                return stack;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public int getHeldEnchantmentLevel(final EntityLivingBase player, final Enchantment enc) {
        return Math.max(EnchantmentHelper.func_77506_a(enc, player.func_184614_ca()), EnchantmentHelper.func_77506_a(enc, player.func_184592_cb()));
    }
    
    public int getEnchantmentLevel(final ItemStack item, final Enchantment enc) {
        return EnchantmentHelper.func_77506_a(enc, item);
    }
    
    static {
        INSTANCE = new EventHandler();
    }
}
