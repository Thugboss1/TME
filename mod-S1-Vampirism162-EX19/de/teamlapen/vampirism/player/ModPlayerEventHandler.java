// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player;

import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.vampirism.api.items.IFactionLevelItem;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.core.ModPotions;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.common.eventhandler.Event;
import de.teamlapen.vampirism.blocks.BlockBloodContainer;
import de.teamlapen.vampirism.blocks.BlockAltarInspiration;
import net.minecraftforge.fluids.FluidStack;
import de.teamlapen.vampirism.core.ModFluids;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.block.ITileEntityProvider;
import de.teamlapen.vampirism.config.Configs;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.init.Items;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.google.common.base.Throwables;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.player.hunter.HunterPlayer;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import de.teamlapen.vampirism.util.REFERENCE;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.AttachCapabilitiesEvent;

public class ModPlayerEventHandler
{
    @SubscribeEvent
    public void onAttachCapability(final AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof EntityPlayer) {
            try {
                event.addCapability(REFERENCE.FACTION_PLAYER_HANDLER_KEY, FactionPlayerHandler.createNewCapability((EntityPlayer)event.getObject()));
                event.addCapability(REFERENCE.VAMPIRE_PLAYER_KEY, VampirePlayer.createNewCapability((EntityPlayer)event.getObject()));
                event.addCapability(REFERENCE.HUNTER_PLAYER_KEY, HunterPlayer.createNewCapability((EntityPlayer)event.getObject()));
            }
            catch (final Exception e) {
                VampirismMod.log.e("ModPlayerEventHandler", "Failed to attach capabilities to player. Player: %s", event.getObject());
                Throwables.propagate((Throwable)e);
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onAttackEntity(final AttackEntityEvent event) {
        if (VampirePlayer.get(event.getEntityPlayer()).getSpecialAttributes().bat || HunterPlayer.get(event.getEntityPlayer()).getSpecialAttributes().isDisguised()) {
            event.setCanceled(true);
        }
        if (!this.checkItemUsePerm(event.getEntityPlayer().func_184614_ca(), event.getEntityPlayer())) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public void onBlockPlaced(final BlockEvent.PlaceEvent event) {
        try {
            if (VampirePlayer.get(event.getPlayer()).getSpecialAttributes().bat || HunterPlayer.get(event.getPlayer()).getSpecialAttributes().isDisguised()) {
                event.setCanceled(true);
            }
        }
        catch (final Exception ex) {}
    }
    
    @SubscribeEvent
    public void onBreakSpeed(final PlayerEvent.BreakSpeed event) {
        final VampirePlayer vampire = VampirePlayer.get(event.getEntityPlayer());
        final HunterPlayer hunter = HunterPlayer.get(event.getEntityPlayer());
        if (vampire.getSpecialAttributes().bat || hunter.getSpecialAttributes().isDisguised()) {
            event.setCanceled(true);
        }
        else if (ModBlocks.garlic_beacon.equals(event.getState().func_177230_c()) && vampire.getLevel() > 0) {
            event.setNewSpeed(event.getOriginalSpeed() * 0.1f);
        }
    }
    
    @SubscribeEvent
    public void onItemRightClick(final PlayerInteractEvent.RightClickItem event) {
        if (!this.checkItemUsePerm(event.getItemStack(), event.getEntityPlayer())) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onItemUse(final LivingEntityUseItemEvent.Start event) {
        if (event.getEntity() instanceof EntityPlayer && (VampirePlayer.get((EntityPlayer)event.getEntityLiving()).getSpecialAttributes().bat || HunterPlayer.get((EntityPlayer)event.getEntityLiving()).getSpecialAttributes().isDisguised())) {
            event.setCanceled(true);
        }
        if (event.getEntity() instanceof EntityPlayer && !this.checkItemUsePerm(event.getItem(), (EntityPlayer)event.getEntityLiving())) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onLivingAttack(final LivingAttackEvent event) {
        if (event.getEntity() instanceof EntityPlayer && !FactionPlayerHandler.get((EntityPlayer)event.getEntity()).onEntityAttacked(event.getSource(), event.getAmount())) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public void onLivingFall(final LivingFallEvent event) {
        if (event.getEntity() instanceof EntityPlayer) {
            event.setDistance(event.getDistance() - VampirePlayer.get((EntityPlayer)event.getEntity()).getSpecialAttributes().getJumpBoost());
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onLivingHeal(final LivingHealEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer && VampirePlayer.get((EntityPlayer)event.getEntityLiving()).getSpecialAttributes().bat) {
            event.setAmount(event.getAmount() * 0.1f);
        }
    }
    
    @SubscribeEvent
    public void onLivingJump(final LivingEvent.LivingJumpEvent event) {
        if (event.getEntity() instanceof EntityPlayer) {
            final Entity entity = event.getEntity();
            entity.field_70181_x += VampirePlayer.get((EntityPlayer)event.getEntity()).getSpecialAttributes().getJumpBoost() * 0.1f;
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onPlayerClone(final PlayerEvent.Clone event) {
        if (!event.getEntityPlayer().func_130014_f_().field_72995_K) {
            FactionPlayerHandler.get(event.getEntityPlayer()).copyFrom(event.getOriginal());
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onPlayerInteract(final PlayerInteractEvent.RightClickBlock event) {
        if (event.getWorld().func_175723_af().func_177746_a(event.getPos())) {
            ItemStack heldStack = event.getItemStack();
            if (!heldStack.func_190926_b() && heldStack.func_190916_E() == 1) {
                final boolean glasBottle = Items.field_151069_bo.equals(heldStack.func_77973_b());
                final boolean bloodBottle = ModItems.blood_bottle.equals(heldStack.func_77973_b());
                if (bloodBottle || (glasBottle && Configs.autoConvertGlasBottles)) {
                    final Block block = event.getWorld().func_180495_p(event.getPos()).func_177230_c();
                    boolean convert = false;
                    if (glasBottle && block instanceof ITileEntityProvider) {
                        final TileEntity entity = event.getWorld().func_175625_s(event.getPos());
                        if (entity != null && entity.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, event.getFace())) {
                            final IFluidHandler fluidHandler = (IFluidHandler)entity.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, event.getFace());
                            final FluidStack drain = fluidHandler.drain(new FluidStack(ModFluids.blood, 1000), false);
                            if (drain != null && drain.amount >= 100) {
                                convert = true;
                            }
                            if (convert && block instanceof BlockAltarInspiration) {
                                convert = false;
                            }
                            if (convert && block instanceof BlockBloodContainer) {
                                convert = event.getEntityPlayer().func_70093_af();
                            }
                        }
                    }
                    if ((bloodBottle || convert) && block instanceof BlockBloodContainer) {
                        event.setUseBlock(Event.Result.ALLOW);
                    }
                    if (convert) {
                        final EnumHand hand = heldStack.equals(event.getEntityPlayer().func_184614_ca()) ? EnumHand.MAIN_HAND : (heldStack.equals(event.getEntityPlayer().func_184592_cb()) ? EnumHand.OFF_HAND : EnumHand.MAIN_HAND);
                        heldStack = new ItemStack((Item)ModItems.blood_bottle);
                        event.getEntityPlayer().func_184611_a(hand, heldStack);
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onPlayerLeftLickedBlock(final PlayerInteractEvent.LeftClickBlock event) {
        assert event.getFace() != null;
        final BlockPos pos = event.getPos().func_177972_a(event.getFace());
        final World world = event.getWorld();
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() == ModBlocks.alchemical_fire) {
            world.func_180498_a((EntityPlayer)null, 1009, pos, 0);
            world.func_175698_g(pos);
            event.setCanceled(true);
        }
        else if (ModBlocks.garlic_beacon.equals(state.func_177230_c()) && Helper.isVampire((Entity)event.getEntityPlayer())) {
            event.getEntityPlayer().func_70690_d(new PotionEffect(ModPotions.garlic));
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void onPlayerName(final PlayerEvent.NameFormat event) {
        if (event.getEntityPlayer() != null && !Configs.disable_factionDisplayChat) {
            final IFactionPlayer fp = FactionPlayerHandler.get(event.getEntityPlayer()).getCurrentFactionPlayer();
            final IFaction f = (fp == null) ? null : fp.getDisguisedAs();
            if (f != null) {
                event.setDisplayname(f.getChatColor() + event.getDisplayname() + TextFormatting.RESET);
                if (fp instanceof IVampirePlayer && !fp.isDisguised() && ((IVampirePlayer)fp).isVampireLord()) {
                    event.setDisplayname(TextFormatting.RED + "[" + UtilLib.translate("text.vampirism.lord") + "] " + TextFormatting.RESET + event.getDisplayname());
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onPlayerVisibilityCheck(final PlayerEvent.Visibility event) {
        if (HunterPlayer.get(event.getEntityPlayer()).getSpecialAttributes().isDisguised()) {
            event.modifyVisibility(Balance.hpa.DISGUISE_VISIBILITY_MOD);
        }
    }
    
    private boolean checkItemUsePerm(final ItemStack stack, final EntityPlayer player) {
        final boolean message = !player.func_130014_f_().field_72995_K;
        if (!stack.func_190926_b() && stack.func_77973_b() instanceof IFactionLevelItem) {
            final IFactionLevelItem item = (IFactionLevelItem)stack.func_77973_b();
            final FactionPlayerHandler handler = FactionPlayerHandler.get(player);
            final IPlayableFaction usingFaction = item.getUsingFaction(stack);
            final ISkill requiredSkill = item.getRequiredSkill(stack);
            if (usingFaction != null && !handler.isInFaction(usingFaction)) {
                if (message) {
                    player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.can_only_be_used_by", new Object[] { new TextComponentTranslation(usingFaction.getUnlocalizedNamePlural(), new Object[0]) }));
                }
                return false;
            }
            if (handler.getCurrentLevel() < item.getMinLevel(stack)) {
                if (message) {
                    player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.can_only_be_used_by_level", new Object[] { new TextComponentTranslation((usingFaction == null) ? "text.vampirism.all" : usingFaction.getUnlocalizedNamePlural(), new Object[0]), item.getMinLevel(stack) }));
                }
                return false;
            }
            if (requiredSkill != null) {
                final IFactionPlayer factionPlayer = handler.getCurrentFactionPlayer();
                if (factionPlayer == null || !factionPlayer.getSkillHandler().isSkillEnabled(requiredSkill)) {
                    if (message) {
                        player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.can_only_be_used_with_skill", new Object[] { new TextComponentTranslation(requiredSkill.getUnlocalizedName(), new Object[0]) }));
                    }
                    return false;
                }
            }
        }
        return true;
    }
}
