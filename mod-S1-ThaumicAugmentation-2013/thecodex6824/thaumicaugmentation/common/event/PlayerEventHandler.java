// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.event;

import java.util.Map;
import java.util.Collections;
import java.util.WeakHashMap;
import thecodex6824.thaumicaugmentation.common.integration.IntegrationEBWizardry;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.event.entity.PlaySoundAtEntityEvent;
import thecodex6824.thaumicaugmentation.common.integration.IntegrationHandler;
import thecodex6824.thaumicaugmentation.api.entity.DamageSourceImpetus;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import java.util.Iterator;
import thecodex6824.thaumicaugmentation.api.item.IArmorReduceFallDamage;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraft.util.math.Vec3d;
import thecodex6824.thaumicaugmentation.common.network.PacketBoostState;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import thecodex6824.thaumicaugmentation.common.network.PacketFlightState;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.impetus.ImpetusAPI;
import thecodex6824.thaumicaugmentation.api.impetus.CapabilityImpetusStorage;
import thecodex6824.thaumicaugmentation.api.impetus.IImpetusStorage;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import thecodex6824.thaumicaugmentation.api.augment.IAugmentableItem;
import thecodex6824.thaumicaugmentation.api.TAItems;
import baubles.api.BaubleType;
import baubles.api.cap.BaublesCapabilities;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraft.stats.StatisticsManager;
import net.minecraft.world.biome.Biome;
import net.minecraft.init.MobEffects;
import net.minecraft.stats.StatList;
import net.minecraftforge.common.BiomeDictionary;
import thecodex6824.thaumicaugmentation.api.world.TADimensions;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import thecodex6824.thaumicaugmentation.common.world.structure.MapGenEldritchSpire;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorageServer;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.ward.storage.CapabilityWardStorage;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorage;
import thecodex6824.thaumicaugmentation.common.world.ChunkGeneratorEmptiness;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import thecodex6824.thaumicaugmentation.api.entity.PlayerMovementAbilityManager;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.player.EntityPlayerMP;
import thaumcraft.api.capabilities.IPlayerKnowledge;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import thecodex6824.thaumicaugmentation.common.TAConfigHolder;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Set;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import java.util.function.Consumer;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicaugmentation")
public final class PlayerEventHandler
{
    private static final Consumer<LivingDamageEvent> CHECK_FIREBALL;
    private static final Set<EntityPlayer> CREATIVE_FLIGHT;
    private static final Set<EntityPlayer> ELYTRA_BOOSTS;
    
    private static void invoke(final Consumer<LivingDamageEvent> c, final LivingDamageEvent t) {
        c.accept(t);
    }
    
    private PlayerEventHandler() {
    }
    
    @SubscribeEvent
    public static void onJoin(final PlayerEvent.PlayerLoggedInEvent event) {
        TAConfigHolder.loadOrSyncConfig(event.player);
        if (!ThaumcraftCapabilities.knowsResearchStrict(event.player, new String[] { "THAUMIC_AUGMENTATION_BASE@1" }) && (ThaumcraftCapabilities.knowsResearch(event.player, new String[] { "FIRSTSTEPS" }) || ThaumcraftCapabilities.knowsResearch(event.player, new String[] { "~FIRSTSTEPS" }))) {
            final IPlayerKnowledge knowledge = ThaumcraftCapabilities.getKnowledge(event.player);
            knowledge.addResearch("THAUMIC_AUGMENTATION_BASE");
            knowledge.setResearchFlag("THAUMIC_AUGMENTATION_BASE", IPlayerKnowledge.EnumResearchFlag.RESEARCH);
            knowledge.setResearchStage("THAUMIC_AUGMENTATION_BASE", 2);
            knowledge.sync((EntityPlayerMP)event.player);
        }
    }
    
    @SubscribeEvent
    public static void onJump(final LivingEvent.LivingJumpEvent event) {
        if (event.getEntity() instanceof EntityPlayer && PlayerMovementAbilityManager.isValidSideForMovement((EntityPlayer)event.getEntity())) {
            PlayerMovementAbilityManager.onJump((EntityPlayer)event.getEntity());
        }
    }
    
    protected static void checkFrequent(final EntityPlayer player) {
        final WorldServer w = (WorldServer)player.func_130014_f_();
        if (w.func_72863_F().func_193413_a((World)w, "EldritchSpire", player.func_180425_c())) {
            if (!ThaumcraftCapabilities.knowsResearchStrict(player, new String[] { "m_ENTERSPIRE" })) {
                final IPlayerKnowledge knowledge = ThaumcraftCapabilities.getKnowledge(player);
                if (knowledge.addResearch("m_ENTERSPIRE")) {
                    knowledge.sync((EntityPlayerMP)player);
                    player.func_146105_b(new TextComponentTranslation("thaumicaugmentation.text.entered_spire", new Object[] { new TextComponentString("Spire").func_150255_a(new Style().func_150237_e(Boolean.valueOf(true))) }).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)), true);
                }
            }
            if ((player.field_71075_bZ.field_75100_b || player.func_184613_cA()) && !player.func_184812_l_() && !player.func_175149_v()) {
                final MapGenEldritchSpire.Start start = ((ChunkGeneratorEmptiness)w.func_72863_F().field_186029_c).getSpireStart(player.func_180425_c());
                if (start != null) {
                    final IWardStorage storage = (IWardStorage)w.func_175726_f(player.func_180425_c()).getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
                    if (storage instanceof IWardStorageServer && ((IWardStorageServer)storage).isWardOwner(start.getWard())) {
                        player.func_70052_a(7, player.field_71075_bZ.field_75100_b = false);
                        player.func_71016_p();
                        player.func_146105_b(new TextComponentTranslation("tc.break.fly", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)), true);
                    }
                }
            }
        }
    }
    
    protected static void checkResearch(final EntityPlayer player) {
        if (!TAConfig.disableEmptiness.getValue() && player.func_130014_f_().field_73011_w.getDimension() == TADimensions.EMPTINESS.func_186068_a() && !ThaumcraftCapabilities.knowsResearchStrict(player, new String[] { "m_ENTERVOID" })) {
            final IPlayerKnowledge knowledge = ThaumcraftCapabilities.getKnowledge(player);
            if (knowledge.addResearch("m_ENTERVOID")) {
                knowledge.sync((EntityPlayerMP)player);
                player.func_146105_b(new TextComponentTranslation("thaumicaugmentation.text.entered_void", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)), true);
            }
        }
        final Biome biome = player.func_130014_f_().func_180494_b(player.func_180425_c());
        if (BiomeDictionary.hasType(biome, BiomeDictionary.Type.OCEAN) && !ThaumcraftCapabilities.knowsResearchStrict(player, new String[] { "m_OCEAN" })) {
            final IPlayerKnowledge knowledge2 = ThaumcraftCapabilities.getKnowledge(player);
            if (knowledge2.addResearch("m_OCEAN")) {
                knowledge2.sync((EntityPlayerMP)player);
                player.func_146105_b(new TextComponentTranslation("thaumicaugmentation.text.ocean", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)), true);
            }
        }
        if (BiomeDictionary.hasType(biome, BiomeDictionary.Type.MOUNTAIN) && !ThaumcraftCapabilities.knowsResearchStrict(player, new String[] { "m_MOUNTAIN" })) {
            final IPlayerKnowledge knowledge2 = ThaumcraftCapabilities.getKnowledge(player);
            if (knowledge2.addResearch("m_MOUNTAIN")) {
                knowledge2.sync((EntityPlayerMP)player);
                player.func_146105_b(new TextComponentTranslation("thaumicaugmentation.text.mountain", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)), true);
            }
        }
        if (BiomeDictionary.hasType(biome, BiomeDictionary.Type.SANDY) && BiomeDictionary.hasType(biome, BiomeDictionary.Type.HOT) && !ThaumcraftCapabilities.knowsResearchStrict(player, new String[] { "m_DESERT" })) {
            final IPlayerKnowledge knowledge2 = ThaumcraftCapabilities.getKnowledge(player);
            if (knowledge2.addResearch("m_DESERT")) {
                knowledge2.sync((EntityPlayerMP)player);
                player.func_146105_b(new TextComponentTranslation("thaumicaugmentation.text.desert", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)), true);
            }
        }
        if (BiomeDictionary.hasType(biome, BiomeDictionary.Type.FOREST) && !ThaumcraftCapabilities.knowsResearchStrict(player, new String[] { "m_FOREST" })) {
            final IPlayerKnowledge knowledge2 = ThaumcraftCapabilities.getKnowledge(player);
            if (knowledge2.addResearch("m_FOREST")) {
                knowledge2.sync((EntityPlayerMP)player);
                player.func_146105_b(new TextComponentTranslation("thaumicaugmentation.text.forest", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)), true);
            }
        }
        final StatisticsManager stats = (StatisticsManager)player.func_184102_h().func_184103_al().func_152602_a(player);
        if (stats.func_77444_a(StatList.field_188110_v) > 199999 && !ThaumcraftCapabilities.knowsResearchStrict(player, new String[] { "m_ELYTRAFLY" })) {
            final IPlayerKnowledge knowledge3 = ThaumcraftCapabilities.getKnowledge(player);
            if (knowledge3.addResearch("m_ELYTRAFLY")) {
                knowledge3.sync((EntityPlayerMP)player);
                player.func_146105_b(new TextComponentTranslation("thaumicaugmentation.text.elytra_fly", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)), true);
            }
        }
        if (stats.func_77444_a(StatList.field_188105_q) > 14999 && !ThaumcraftCapabilities.knowsResearchStrict(player, new String[] { "m_LONGTIMEINWATER" })) {
            final IPlayerKnowledge knowledge3 = ThaumcraftCapabilities.getKnowledge(player);
            if (knowledge3.addResearch("m_LONGTIMEINWATER")) {
                knowledge3.sync((EntityPlayerMP)player);
                player.func_146105_b(new TextComponentTranslation("thaumicaugmentation.text.long_time_in_water", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)), true);
            }
        }
        if (player.func_70660_b(MobEffects.field_188424_y) != null && !ThaumcraftCapabilities.knowsResearchStrict(player, new String[] { "m_LEVITATE" })) {
            final IPlayerKnowledge knowledge3 = ThaumcraftCapabilities.getKnowledge(player);
            if (knowledge3.addResearch("m_LEVITATE")) {
                knowledge3.sync((EntityPlayerMP)player);
                player.func_146105_b(new TextComponentTranslation("thaumicaugmentation.text.levitate", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)), true);
            }
        }
    }
    
    public static boolean getBoostState(final EntityPlayer player) {
        return PlayerEventHandler.ELYTRA_BOOSTS.contains(player);
    }
    
    public static void updateBoostState(final EntityPlayer player, final boolean boost) {
        if (boost) {
            PlayerEventHandler.ELYTRA_BOOSTS.add(player);
        }
        else {
            PlayerEventHandler.ELYTRA_BOOSTS.remove(player);
        }
    }
    
    public static boolean playerCanBoost(final EntityPlayer player) {
        boolean canKeepFlying = false;
        final IBaublesItemHandler baubles = (IBaublesItemHandler)player.getCapability(BaublesCapabilities.CAPABILITY_BAUBLES, (EnumFacing)null);
        if (baubles != null) {
            for (final int slot : BaubleType.BODY.getValidSlots()) {
                final ItemStack body = baubles.getStackInSlot(slot);
                if (body.func_77973_b() == TAItems.ELYTRA_HARNESS) {
                    final IAugmentableItem augmentable = (IAugmentableItem)body.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                    if (augmentable != null) {
                        for (final ItemStack aug : augmentable.getAllAugments()) {
                            if (aug.func_77973_b() == TAItems.ELYTRA_HARNESS_AUGMENT && aug.func_77960_j() == 0) {
                                final IImpetusStorage impetus = (IImpetusStorage)aug.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                                if (impetus != null && ImpetusAPI.tryExtractFully(impetus, 1L, (Entity)player)) {
                                    canKeepFlying = true;
                                    break;
                                }
                            }
                        }
                    }
                }
                if (canKeepFlying) {
                    break;
                }
            }
        }
        return canKeepFlying;
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onTick(final TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            final EntityPlayer player = event.player;
            if (PlayerMovementAbilityManager.isValidSideForMovement(player)) {
                PlayerMovementAbilityManager.tick(player);
            }
            if (!player.func_130014_f_().field_72995_K) {
                if (player.field_70173_aa % 2 == 0) {
                    checkFrequent(player);
                    if (player.field_70173_aa % 40 == 0) {
                        checkResearch(player);
                    }
                }
                final Boolean fly = player.field_71075_bZ.field_75100_b;
                if (PlayerEventHandler.CREATIVE_FLIGHT.contains(player) != fly) {
                    final PacketFlightState packet = new PacketFlightState(player.func_145782_y(), fly);
                    if (player instanceof EntityPlayerMP) {
                        TANetwork.INSTANCE.sendTo((IMessage)packet, (EntityPlayerMP)player);
                    }
                    TANetwork.INSTANCE.sendToAllTracking((IMessage)packet, (Entity)player);
                    if (fly) {
                        PlayerEventHandler.CREATIVE_FLIGHT.add(player);
                    }
                    else {
                        PlayerEventHandler.CREATIVE_FLIGHT.remove(player);
                    }
                }
                if (PlayerEventHandler.ELYTRA_BOOSTS.contains(player)) {
                    if (!playerCanBoost(player)) {
                        PlayerEventHandler.ELYTRA_BOOSTS.remove(player);
                        final PacketBoostState packet2 = new PacketBoostState(player.func_145782_y(), false);
                        if (player instanceof EntityPlayerMP) {
                            TANetwork.INSTANCE.sendTo((IMessage)packet2, (EntityPlayerMP)player);
                        }
                        TANetwork.INSTANCE.sendToAllTracking((IMessage)packet2, (Entity)player);
                    }
                    else {
                        final Vec3d vec3d = player.func_70040_Z();
                        final EntityPlayer entityPlayer = player;
                        entityPlayer.field_70159_w += vec3d.field_72450_a * 0.1 + (vec3d.field_72450_a * 1.5 - player.field_70159_w) * 0.5;
                        final EntityPlayer entityPlayer2 = player;
                        entityPlayer2.field_70181_x += vec3d.field_72448_b * 0.1 + (vec3d.field_72448_b * 1.5 - player.field_70181_x) * 0.5;
                        final EntityPlayer entityPlayer3 = player;
                        entityPlayer3.field_70179_y += vec3d.field_72449_c * 0.1 + (vec3d.field_72449_c * 1.5 - player.field_70179_y) * 0.5;
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onFallFirst(final LivingAttackEvent event) {
        if (event.getSource() == DamageSource.field_76379_h) {
            float damage = event.getAmount();
            for (final ItemStack stack : event.getEntityLiving().func_184193_aE()) {
                if (stack.func_77973_b() instanceof IArmorReduceFallDamage) {
                    damage = ((IArmorReduceFallDamage)stack.func_77973_b()).getNewFallDamage(stack, damage, event.getEntityLiving().field_70143_R);
                }
            }
            damage = Math.max(0.0f, damage);
            if (damage < 1.0f) {
                event.setCanceled(true);
            }
        }
    }
    
    @SubscribeEvent
    public static void onFallHurt(final LivingHurtEvent event) {
        if (event.getSource() == DamageSource.field_76379_h) {
            float damage = event.getAmount();
            for (final ItemStack stack : event.getEntityLiving().func_184193_aE()) {
                if (stack.func_77973_b() instanceof IArmorReduceFallDamage) {
                    damage = ((IArmorReduceFallDamage)stack.func_77973_b()).getNewFallDamage(stack, damage, event.getEntityLiving().field_70143_R);
                }
            }
            damage = Math.max(0.0f, damage);
            if (damage < 1.0f) {
                event.setAmount(0.0f);
                event.setCanceled(true);
            }
            else {
                event.setAmount(damage);
            }
        }
    }
    
    @SubscribeEvent
    public static void onDamage(final LivingDamageEvent event) {
        if (event.getEntity() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntity();
            if (event.getSource() instanceof DamageSourceImpetus && !ThaumcraftCapabilities.knowsResearchStrict(player, new String[] { "f_IMPETUSDAMAGE" })) {
                final IPlayerKnowledge knowledge = ThaumcraftCapabilities.getKnowledge(player);
                if (knowledge.addResearch("f_IMPETUSDAMAGE")) {
                    knowledge.sync((EntityPlayerMP)player);
                    player.func_146105_b(new TextComponentTranslation("thaumicaugmentation.text.impetus_damage", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)), true);
                }
            }
            else if (IntegrationHandler.isIntegrationPresent("ebwizardry")) {
                PlayerEventHandler.CHECK_FIREBALL.accept(event);
            }
        }
    }
    
    @SubscribeEvent
    public static void onFallSound(final PlaySoundAtEntityEvent event) {
        if (event.getEntity() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntity();
            if (event.getSound() == SoundEvents.field_187736_dY || event.getSound() == SoundEvents.field_187804_ed) {
                boolean shouldSilenceFall = false;
                for (final ItemStack stack : player.func_184193_aE()) {
                    if (stack.func_77973_b() instanceof IArmorReduceFallDamage) {
                        shouldSilenceFall = true;
                        break;
                    }
                }
                if (shouldSilenceFall) {
                    event.setCanceled(true);
                }
            }
        }
    }
    
    static {
        CHECK_FIREBALL = (event -> invoke(e -> ((IntegrationEBWizardry)IntegrationHandler.getIntegration("ebwizardry")).onDamage(e), event));
        CREATIVE_FLIGHT = Collections.newSetFromMap(new WeakHashMap<EntityPlayer, Boolean>());
        ELYTRA_BOOSTS = Collections.newSetFromMap(new WeakHashMap<EntityPlayer, Boolean>());
    }
}
