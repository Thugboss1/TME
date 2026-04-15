// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity;

import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import de.teamlapen.vampirism.util.Helper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import de.teamlapen.vampirism.items.VampirismVampireSword;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import de.teamlapen.vampirism.inventory.BloodPotionTableContainer;
import net.minecraftforge.event.entity.living.LivingEvent;
import java.util.Iterator;
import de.teamlapen.vampirism.world.villages.VampirismVillage;
import de.teamlapen.vampirism.api.difficulty.Difficulty;
import de.teamlapen.vampirism.api.entity.minions.IMinionLordWithSaveable;
import de.teamlapen.vampirism.entity.ai.GolemAITargetVampire;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityZombie;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.monster.EntityCreeper;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.world.villages.VampirismVillageHelper;
import net.minecraft.entity.passive.EntityVillager;
import de.teamlapen.vampirism.util.DifficultyCalculator;
import de.teamlapen.vampirism.api.difficulty.IAdjustableLevel;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraft.block.state.IBlockState;
import de.teamlapen.vampirism.blocks.BlockCastleStairs;
import net.minecraftforge.fml.common.eventhandler.Event;
import de.teamlapen.vampirism.api.VReference;
import net.minecraft.block.properties.IProperty;
import de.teamlapen.vampirism.blocks.BlockCastleBlock;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.api.items.IFactionSlayerItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import de.teamlapen.vampirism.util.REFERENCE;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.AttachCapabilitiesEvent;

public class ModEntityEventHandler
{
    private boolean skipAttackDamageOnceClient;
    private boolean skipAttackDamageOnceServer;
    private boolean warnAboutCreeper;
    private boolean warnAboutZombie;
    
    public ModEntityEventHandler() {
        this.skipAttackDamageOnceClient = false;
        this.skipAttackDamageOnceServer = false;
        this.warnAboutCreeper = true;
        this.warnAboutZombie = true;
    }
    
    @SubscribeEvent
    public void onAttachCapabilityEntity(final AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof EntityCreature) {
            event.addCapability(REFERENCE.EXTENDED_CREATURE_KEY, ExtendedCreature.createNewCapability(event.getObject()));
        }
    }
    
    @SubscribeEvent
    public void onEntityAttacked(final LivingAttackEvent event) {
        final boolean client = FMLCommonHandler.instance().getEffectiveSide().isClient();
        if (client) {
            if (this.skipAttackDamageOnceClient) {
                return;
            }
        }
        else if (this.skipAttackDamageOnceServer) {
            return;
        }
        if ("player".equals(event.getSource().func_76355_l()) && event.getSource().func_76346_g() instanceof EntityPlayer) {
            final ItemStack stack = ((EntityPlayer)event.getSource().func_76346_g()).func_184614_ca();
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof IFactionSlayerItem) {
                final IFactionSlayerItem item = (IFactionSlayerItem)stack.func_77973_b();
                final IFaction faction = VampirismAPI.factionRegistry().getFaction(event.getEntity());
                if (faction != null && faction.equals(item.getSlayedFaction())) {
                    final float amt = event.getAmount() * item.getDamageMultiplierForFaction(stack);
                    if (client) {
                        this.skipAttackDamageOnceClient = true;
                    }
                    else {
                        this.skipAttackDamageOnceServer = true;
                    }
                    final boolean result = event.getEntityLiving().func_70097_a(event.getSource(), amt);
                    if (client) {
                        this.skipAttackDamageOnceClient = false;
                    }
                    else {
                        this.skipAttackDamageOnceServer = false;
                    }
                    event.setCanceled(!result);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onEntityCheckSpawn(final LivingSpawnEvent.CheckSpawn event) {
        final IBlockState blockState = event.getWorld().func_180495_p(new BlockPos((double)(event.getX() - 0.4f), (double)event.getY(), (double)(event.getZ() - 0.4f)).func_177977_b());
        if (blockState.func_177230_c().equals(ModBlocks.castle_block)) {
            if (BlockCastleBlock.EnumType.DARK_STONE.equals(blockState.func_177229_b((IProperty)BlockCastleBlock.VARIANT)) || !event.getEntity().isCreatureType(VReference.VAMPIRE_CREATURE_TYPE, false)) {
                event.setResult(Event.Result.DENY);
            }
        }
        else if (blockState.func_177230_c() instanceof BlockCastleStairs && (ModBlocks.castle_stairs_dark_stone.equals(blockState.func_177230_c()) || !event.getEntity().isCreatureType(VReference.VAMPIRE_CREATURE_TYPE, false))) {
            event.setResult(Event.Result.DENY);
        }
    }
    
    @SubscribeEvent
    public void onEntityJoinWorld(final EntityJoinWorldEvent event) {
        if (!event.getWorld().field_72995_K && event.getEntity() instanceof IAdjustableLevel) {
            final IAdjustableLevel entity = (IAdjustableLevel)event.getEntity();
            if (entity.getLevel() == -1) {
                final Difficulty d = DifficultyCalculator.findDifficultyForPos(event.getWorld(), event.getEntity().func_180425_c(), 30);
                int l = entity.suggestLevel(d);
                if (l > entity.getMaxLevel()) {
                    l = entity.getMaxLevel();
                }
                else if (l < 0) {
                    event.setCanceled(true);
                }
                entity.setLevel(l);
                if (entity instanceof EntityCreature) {
                    ((EntityCreature)entity).func_70606_j(((EntityCreature)entity).func_110138_aP());
                }
            }
        }
        if (event.getEntity() instanceof EntityVillager && !event.getWorld().field_72995_K) {
            final VampirismVillage village = VampirismVillageHelper.getNearestVillage(event.getWorld(), event.getEntity().func_180425_c(), 5);
            if (village != null && village.getControllingFaction() != null && village.getControllingFaction().equals(VReference.HUNTER_FACTION)) {
                ExtendedCreature.get((EntityCreature)event.getEntity()).setPoisonousBlood(true);
            }
        }
        if (!event.getWorld().field_72995_K && !Balance.vps.DISABLE_AVOIDED_BY_CREEPERS && event.getEntity() instanceof EntityCreeper) {
            ((EntityCreeper)event.getEntity()).field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAIAvoidEntity((EntityCreature)event.getEntity(), (Class)EntityPlayer.class, input -> input != null && VampirePlayer.get(input).getSpecialAttributes().avoided_by_creepers, 20.0f, 1.1, 1.3));
            EntityAIBase target = null;
            for (final EntityAITasks.EntityAITaskEntry t : ((EntityCreeper)event.getEntity()).field_70715_bh.field_75782_a) {
                if (t.field_75733_a instanceof EntityAINearestAttackableTarget && t.field_75731_b == 1) {
                    target = t.field_75733_a;
                }
            }
            if (target != null) {
                ((EntityCreeper)event.getEntity()).field_70715_bh.func_85156_a(target);
                ((EntityCreeper)event.getEntity()).field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)event.getEntity(), (Class)EntityPlayer.class, 10, true, false, input -> input != null && !VampirePlayer.get(input).getSpecialAttributes().avoided_by_creepers));
            }
            else if (this.warnAboutCreeper) {
                VampirismMod.log.w("EntityEventHandler", "Could not replace creeper target task", new Object[0]);
                this.warnAboutCreeper = false;
            }
        }
        if (!event.getWorld().field_72995_K && Balance.general.ZOMBIE_IGNORE_VAMPIRE && event.getEntity() instanceof EntityZombie) {
            EntityAIBase target = null;
            for (final EntityAITasks.EntityAITaskEntry t : ((EntityZombie)event.getEntity()).field_70715_bh.field_75782_a) {
                if (t.field_75733_a instanceof EntityAINearestAttackableTarget && t.field_75731_b == 2 && EntityAINearestAttackableTarget.class.equals(t.field_75733_a.getClass()) && EntityPlayer.class.equals(((EntityAINearestAttackableTarget)t.field_75733_a).field_75307_b)) {
                    target = t.field_75733_a;
                }
            }
            if (target != null) {
                ((EntityZombie)event.getEntity()).field_70715_bh.func_85156_a(target);
                ((EntityZombie)event.getEntity()).field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)event.getEntity(), (Class)EntityPlayer.class, 10, true, false, entity -> !Helper.isVampire((Entity)entity)));
            }
            else if (this.warnAboutZombie) {
                VampirismMod.log.w("EntityEventHandler", "Could not replace zombie target task", new Object[0]);
                this.warnAboutZombie = false;
            }
        }
        if (!event.getWorld().field_72995_K && Balance.general.GOLEM_ATTACK_VAMPIRE && event.getEntity() instanceof EntityIronGolem) {
            ((EntityIronGolem)event.getEntity()).field_70715_bh.func_75776_a(4, (EntityAIBase)new GolemAITargetVampire((EntityIronGolem)event.getEntity()));
        }
        if (event.getEntity() instanceof IMinionLordWithSaveable) {
            ((IMinionLordWithSaveable)event.getEntity()).getSaveableMinionHandler().addLoadedMinions();
        }
    }
    
    @SubscribeEvent
    public void onEntityUpdate(final LivingEvent.LivingUpdateEvent event) {
        if (event.getEntity() instanceof EntityCreature) {
            event.getEntity().func_130014_f_().field_72984_F.func_76320_a("vampirism_extended_creature");
            ExtendedCreature.get((EntityCreature)event.getEntity()).onUpdate();
            event.getEntity().func_130014_f_().field_72984_F.func_76319_b();
        }
        else if (!event.getEntity().func_130014_f_().field_72995_K && event.getEntity() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntity();
            if (player.field_71070_bA instanceof BloodPotionTableContainer) {
                ((BloodPotionTableContainer)player.field_71070_bA).tick();
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void onLivingEquipmentChange(final LivingEquipmentChangeEvent event) {
        if (event.getTo().func_77973_b() instanceof VampirismVampireSword) {
            ((VampirismVampireSword)event.getTo().func_77973_b()).updateTrainedCached(event.getTo(), event.getEntityLiving());
        }
    }
}
