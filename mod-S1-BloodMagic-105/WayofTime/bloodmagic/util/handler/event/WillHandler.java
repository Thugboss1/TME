// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util.handler.event;

import WayofTime.bloodmagic.soul.DemonWillHolder;
import WayofTime.bloodmagic.demonAura.WillChunk;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import WayofTime.bloodmagic.demonAura.PosXY;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.Iterator;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.soul.IDemonWillWeapon;
import net.minecraft.entity.item.EntityItem;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.monster.EntityMob;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.entity.projectile.EntitySentientArrow;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.Event;
import WayofTime.bloodmagic.soul.PlayerDemonWillHandler;
import WayofTime.bloodmagic.soul.IDemonWill;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import java.util.HashMap;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "bloodmagic")
public class WillHandler
{
    private static final HashMap<Integer, Integer> SERVER_TICKS;
    
    @SubscribeEvent
    public static void onItemPickup(final EntityItemPickupEvent event) {
        final ItemStack stack = event.getItem().func_92059_d();
        if (stack.func_77973_b() instanceof IDemonWill) {
            final EntityPlayer player = event.getEntityPlayer();
            final EnumDemonWillType pickupType = ((IDemonWill)stack.func_77973_b()).getType(stack);
            final ItemStack remainder = PlayerDemonWillHandler.addDemonWill(player, stack);
            if (remainder == null || ((IDemonWill)stack.func_77973_b()).getWill(pickupType, stack) < 1.0E-4 || PlayerDemonWillHandler.isDemonWillFull(pickupType, player)) {
                stack.func_190920_e(0);
                event.setResult(Event.Result.ALLOW);
            }
        }
    }
    
    @SubscribeEvent
    public static void onEntityAttacked(final LivingDeathEvent event) {
        if (event.getSource() instanceof EntityDamageSourceIndirect) {
            final Entity sourceEntity = event.getSource().func_76364_f();
            if (sourceEntity instanceof EntitySentientArrow) {
                ((EntitySentientArrow)sourceEntity).reimbursePlayer(event.getEntityLiving(), event.getEntityLiving().func_110138_aP());
            }
        }
    }
    
    @SubscribeEvent
    public static void onLivingDrops(final LivingDropsEvent event) {
        final EntityLivingBase attackedEntity = event.getEntityLiving();
        final DamageSource source = event.getSource();
        final Entity entity = source.func_76346_g();
        if (attackedEntity.func_70644_a(RegistrarBloodMagic.SOUL_SNARE) && (attackedEntity instanceof EntityMob || attackedEntity.func_130014_f_().func_175659_aa() == EnumDifficulty.PEACEFUL)) {
            final PotionEffect eff = attackedEntity.func_70660_b(RegistrarBloodMagic.SOUL_SNARE);
            final int lvl = eff.func_76458_c();
            final double amountOfSouls = attackedEntity.func_130014_f_().field_73012_v.nextDouble() * (lvl + 1) * (lvl + 1) * 5.0;
            final ItemStack soulStack = ((IDemonWill)RegistrarBloodMagicItems.MONSTER_SOUL).createWill(0, amountOfSouls);
            event.getDrops().add(new EntityItem(attackedEntity.func_130014_f_(), attackedEntity.field_70165_t, attackedEntity.field_70163_u, attackedEntity.field_70161_v, soulStack));
        }
        if (entity != null && entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            final ItemStack heldStack = player.func_184614_ca();
            if (heldStack.func_77973_b() instanceof IDemonWillWeapon && !player.func_130014_f_().field_72995_K) {
                final IDemonWillWeapon demonWillWeapon = (IDemonWillWeapon)heldStack.func_77973_b();
                final List<ItemStack> droppedSouls = demonWillWeapon.getRandomDemonWillDrop(attackedEntity, (EntityLivingBase)player, heldStack, event.getLootingLevel());
                if (!droppedSouls.isEmpty()) {
                    for (final ItemStack willStack : droppedSouls) {
                        final ItemStack remainder = PlayerDemonWillHandler.addDemonWill(player, willStack);
                        if (!remainder.func_190926_b()) {
                            final EnumDemonWillType pickupType = ((IDemonWill)remainder.func_77973_b()).getType(remainder);
                            if (((IDemonWill)remainder.func_77973_b()).getWill(pickupType, remainder) < 1.0E-4) {
                                continue;
                            }
                            event.getDrops().add(new EntityItem(attackedEntity.func_130014_f_(), attackedEntity.field_70165_t, attackedEntity.field_70163_u, attackedEntity.field_70161_v, remainder));
                        }
                    }
                    player.field_71069_bz.func_75142_b();
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onServerWorldTick(final TickEvent.WorldTickEvent event) {
        if (event.world.field_72995_K) {
            return;
        }
        final int dim = event.world.field_73011_w.getDimension();
        if (event.phase == TickEvent.Phase.END) {
            if (!WillHandler.SERVER_TICKS.containsKey(dim)) {
                WillHandler.SERVER_TICKS.put(dim, 0);
            }
            final int ticks = WillHandler.SERVER_TICKS.get(dim);
            if (ticks % 20 == 0) {
                final CopyOnWriteArrayList<PosXY> dirtyChunks = WorldDemonWillHandler.dirtyChunks.get(dim);
                if (dirtyChunks != null && dirtyChunks.size() > 0) {
                    for (final PosXY pos : dirtyChunks) {
                        event.world.func_175646_b(new BlockPos(pos.x * 16, 5, pos.y * 16), (TileEntity)null);
                    }
                    dirtyChunks.clear();
                }
            }
            WillHandler.SERVER_TICKS.put(dim, ticks + 1);
        }
    }
    
    @SubscribeEvent
    public static void chunkSave(final ChunkDataEvent.Save event) {
        final int dim = event.getWorld().field_73011_w.getDimension();
        final ChunkPos loc = event.getChunk().func_76632_l();
        final NBTTagCompound nbt = new NBTTagCompound();
        event.getData().func_74782_a("BloodMagic", (NBTBase)nbt);
        final WillChunk ac = WorldDemonWillHandler.getWillChunk(dim, loc.field_77276_a, loc.field_77275_b);
        if (ac != null) {
            nbt.func_74777_a("base", ac.getBase());
            ac.getCurrentWill().writeToNBT(nbt, "current");
            if (!event.getChunk().func_177410_o()) {
                WorldDemonWillHandler.removeWillChunk(dim, loc.field_77276_a, loc.field_77275_b);
            }
        }
    }
    
    @SubscribeEvent
    public static void chunkLoad(final ChunkDataEvent.Load event) {
        final int dim = event.getWorld().field_73011_w.getDimension();
        if (event.getData().func_74775_l("BloodMagic").func_74764_b("base")) {
            final NBTTagCompound nbt = event.getData().func_74775_l("BloodMagic");
            final short base = nbt.func_74765_d("base");
            final DemonWillHolder current = new DemonWillHolder();
            current.readFromNBT(nbt, "current");
            WorldDemonWillHandler.addWillChunk(dim, event.getChunk(), base, current);
        }
        else {
            WorldDemonWillHandler.generateWill(event.getChunk());
        }
    }
    
    static {
        SERVER_TICKS = new HashMap<Integer, Integer>();
    }
}
