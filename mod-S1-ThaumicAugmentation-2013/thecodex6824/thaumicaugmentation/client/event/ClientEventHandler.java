// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.event;

import java.util.Collections;
import net.minecraft.util.math.Vec3d;
import java.util.function.BiFunction;
import thecodex6824.thaumicaugmentation.common.event.AugmentEventHandler;
import thecodex6824.thaumicaugmentation.common.TAConfigHolder;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import thecodex6824.thaumicaugmentation.api.TASounds;
import thecodex6824.thaumicaugmentation.common.util.ISoundHandle;
import net.minecraft.client.audio.ISound;
import thecodex6824.thaumicaugmentation.client.sound.SoundHandleSpecialSound;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import thaumcraft.api.items.RechargeHelper;
import java.util.Map;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import thecodex6824.thaumicaugmentation.common.network.PacketElytraBoost;
import thecodex6824.thaumicaugmentation.api.impetus.CapabilityImpetusStorage;
import thecodex6824.thaumicaugmentation.api.impetus.IImpetusStorage;
import thecodex6824.thaumicaugmentation.api.TAItems;
import baubles.api.BaubleType;
import baubles.api.cap.BaublesCapabilities;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.util.EnumHand;
import thaumcraft.api.casters.ICaster;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockAccess;
import thecodex6824.thaumicaugmentation.api.ward.storage.ClientWardStorageValue;
import thecodex6824.thaumicaugmentation.api.ward.storage.CapabilityWardStorage;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorageClient;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.util.math.RayTraceResult;
import thaumcraft.api.casters.FocusPackage;
import thaumcraft.api.casters.IFocusElement;
import thaumcraft.common.items.casters.ItemFocus;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import thecodex6824.thaumicaugmentation.common.util.MorphicArmorHelper;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;
import java.util.LinkedList;
import thecodex6824.thaumicaugmentation.api.augment.IAugmentableItem;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraft.entity.EntityLivingBase;
import java.util.WeakHashMap;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Set;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicaugmentation", value = { Side.CLIENT })
public final class ClientEventHandler
{
    private static final Set<EntityPlayer> CREATIVE_FLIGHT;
    private static final Set<EntityPlayer> ELYTRA_BOOSTS;
    private static final WeakHashMap<EntityLivingBase, RecoilEntry> RECOIL;
    
    private ClientEventHandler() {
    }
    
    private static void handleAugmentTooltips(final ItemTooltipEvent event, final IAugmentableItem cap) {
        final LinkedList<LinkedList<String>> tooltip = new LinkedList<LinkedList<String>>();
        for (final ItemStack augment : cap.getAllAugments()) {
            final IAugment aug = (IAugment)augment.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug != null) {
                final LinkedList<String> thisTooltip = new LinkedList<String>();
                thisTooltip.add(augment.func_82833_r());
                if (aug.hasAdditionalAugmentTooltip()) {
                    aug.appendAdditionalAugmentTooltip(thisTooltip);
                }
                tooltip.add(thisTooltip);
            }
        }
        int num = 1;
        for (final LinkedList<String> list : tooltip) {
            event.getToolTip().add(" " + num + ". " + list.remove(0));
            for (final String str : list) {
                event.getToolTip().add("   " + str);
            }
            ++num;
        }
    }
    
    @SubscribeEvent
    public static void onTooltip(final ItemTooltipEvent event) {
        final ItemStack disp = MorphicArmorHelper.getMorphicArmor(event.getItemStack());
        if (!disp.func_190926_b()) {
            final List<String> newTooltip = disp.func_82840_a(event.getEntityPlayer(), event.getFlags());
            if (!newTooltip.isEmpty()) {
                event.getToolTip().remove(0);
                event.getToolTip().add(0, newTooltip.get(0));
            }
        }
        final IAugmentableItem cap = (IAugmentableItem)event.getItemStack().getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
        if (cap != null && cap.isAugmented()) {
            event.getToolTip().add(TextFormatting.RED + new TextComponentTranslation("thaumicaugmentation.text.augmented", new Object[] { TextFormatting.RESET, cap.getUsedAugmentSlots(), cap.getTotalAugmentSlots() }).func_150254_d());
            handleAugmentTooltips(event, cap);
        }
    }
    
    private static boolean focusContainsWardFocus(final ItemStack focus) {
        final FocusPackage f = ItemFocus.getPackage(focus);
        for (final IFocusElement element : f.nodes) {
            if (element.getKey().equals("focus.thaumicaugmentation.ward")) {
                return true;
            }
        }
        return false;
    }
    
    private static void handleWardOverlay(final RayTraceResult result) {
        final Minecraft mc = FMLClientHandler.instance().getClient();
        final World world = (World)mc.field_71441_e;
        if (result != null && result.field_72313_a == RayTraceResult.Type.BLOCK) {
            final BlockPos p = result.func_178782_a();
            for (int offsetX = -2; offsetX <= 2; ++offsetX) {
                for (int offsetY = -2; offsetY <= 2; ++offsetY) {
                    for (int offsetZ = -2; offsetZ <= 2; ++offsetZ) {
                        final BlockPos pos = p.func_177982_a(offsetX, offsetY, offsetZ);
                        final ClientWardStorageValue value = ((IWardStorageClient)world.func_175726_f(pos).getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null)).getWard(pos);
                        if (value != ClientWardStorageValue.EMPTY) {
                            float red = 1.0f;
                            float green = 0.0f;
                            if (value == ClientWardStorageValue.OWNED_SELF) {
                                red = 0.0f;
                                green = 1.0f;
                            }
                            final AxisAlignedBB box = world.func_180495_p(pos).func_185900_c((IBlockAccess)world, pos);
                            for (final EnumFacing dir : EnumFacing.values()) {
                                float x = pos.func_177958_n() + 0.5f + dir.func_82601_c() * 0.5f;
                                float y = pos.func_177956_o() + 0.5f + dir.func_96559_d() * 0.5f;
                                float z = pos.func_177952_p() + 0.5f + dir.func_82599_e() * 0.5f;
                                if (dir.func_82601_c() == 0) {
                                    x += (float)(world.field_73012_v.nextGaussian() * 0.5);
                                }
                                if (dir.func_96559_d() == 0) {
                                    y += (float)(world.field_73012_v.nextGaussian() * 0.5);
                                }
                                if (dir.func_82599_e() == 0) {
                                    z += (float)(world.field_73012_v.nextGaussian() * 0.5);
                                }
                                x = MathHelper.func_76131_a(x, pos.func_177958_n() + (float)box.field_72340_a, pos.func_177958_n() + (float)box.field_72336_d);
                                y = MathHelper.func_76131_a(y, pos.func_177956_o() + (float)box.field_72338_b, pos.func_177956_o() + (float)box.field_72337_e);
                                z = MathHelper.func_76131_a(z, pos.func_177952_p() + (float)box.field_72339_c, pos.func_177952_p() + (float)box.field_72334_f);
                                if ((mc.field_71474_y.field_74362_aa == 0 && world.func_82737_E() % 2L == 0L) || world.func_82737_E() % 4L == 0L) {
                                    FXDispatcher.INSTANCE.drawSimpleSparkle(world.field_73012_v, (double)x, (double)y, (double)z, 0.0, 0.0, 0.0, 0.5f + (float)world.field_73012_v.nextGaussian() / 8.0f, red, green, 0.0f, 0, 1.0f, 1.0E-4f, 8);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onClientTick(final TickEvent.ClientTickEvent event) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (event.phase == TickEvent.Phase.END && mc.field_71441_e != null) {
            final EntityPlayer player = (EntityPlayer)mc.field_71439_g;
            if (!TAConfig.disableWardFocus.getValue() && player != null && mc.field_71441_e != null && mc.field_71441_e.func_82737_E() % 2L == 0L && mc.func_175606_aa() == player) {
                if (player.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() instanceof ICaster) {
                    final ItemStack stack = player.func_184586_b(EnumHand.MAIN_HAND);
                    if (((ICaster)stack.func_77973_b()).getFocus(stack) instanceof ItemFocus && focusContainsWardFocus(((ICaster)stack.func_77973_b()).getFocusStack(stack))) {
                        handleWardOverlay(player.func_174822_a(Math.min(player.func_110148_a(EntityPlayer.REACH_DISTANCE).func_111126_e() * 2.0, 32.0), mc.func_184121_ak()));
                        return;
                    }
                }
                if (player.func_184586_b(EnumHand.OFF_HAND).func_77973_b() instanceof ICaster) {
                    final ItemStack stack = player.func_184586_b(EnumHand.OFF_HAND);
                    if (((ICaster)stack.func_77973_b()).getFocus(stack) instanceof ItemFocus && focusContainsWardFocus(((ICaster)stack.func_77973_b()).getFocusStack(stack))) {
                        handleWardOverlay(player.func_174822_a(Math.min(player.func_110148_a(EntityPlayer.REACH_DISTANCE).func_111126_e() * 2.0, 32.0), mc.func_184121_ak()));
                    }
                }
            }
            final Boolean boost = ClientEventHandler.ELYTRA_BOOSTS.contains(player);
            if (!boost && ThaumicAugmentation.proxy.isEntityRenderView((Entity)player) && ThaumicAugmentation.proxy.isElytraBoostKeyDown() && player.func_184613_cA() && player.func_184599_cB() >= 2) {
                final IBaublesItemHandler baubles = (IBaublesItemHandler)player.getCapability(BaublesCapabilities.CAPABILITY_BAUBLES, (EnumFacing)null);
                boolean done = false;
                if (baubles != null) {
                    for (final int slot : BaubleType.BODY.getValidSlots()) {
                        final ItemStack body = baubles.getStackInSlot(slot);
                        if (body.func_77973_b() == TAItems.ELYTRA_HARNESS) {
                            final IAugmentableItem augmentable = (IAugmentableItem)body.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                            if (augmentable != null) {
                                for (final ItemStack aug : augmentable.getAllAugments()) {
                                    if (aug.func_77973_b() == TAItems.ELYTRA_HARNESS_AUGMENT && aug.func_77960_j() == 0) {
                                        final IImpetusStorage impetus = (IImpetusStorage)aug.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                                        if (impetus != null && (player.func_184812_l_() || impetus.extractEnergy(1L, true) == 1L)) {
                                            onBoostChange(player, true);
                                            final PacketElytraBoost boostPacket = new PacketElytraBoost(true);
                                            TANetwork.INSTANCE.sendToServer((IMessage)boostPacket);
                                            done = true;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        if (done) {
                            break;
                        }
                    }
                }
            }
            else if (boost && ThaumicAugmentation.proxy.isEntityRenderView((Entity)player)) {
                boolean stopping = !ThaumicAugmentation.proxy.isElytraBoostKeyDown() || !player.func_184613_cA() || player.func_184599_cB() < 2;
                if (!stopping) {
                    final IBaublesItemHandler baubles2 = (IBaublesItemHandler)player.getCapability(BaublesCapabilities.CAPABILITY_BAUBLES, (EnumFacing)null);
                    stopping = true;
                    if (baubles2 != null) {
                        for (final int slot : BaubleType.BODY.getValidSlots()) {
                            final ItemStack body = baubles2.getStackInSlot(slot);
                            if (body.func_77973_b() == TAItems.ELYTRA_HARNESS) {
                                final IAugmentableItem augmentable = (IAugmentableItem)body.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                                if (augmentable != null) {
                                    for (final ItemStack aug : augmentable.getAllAugments()) {
                                        if (aug.func_77973_b() == TAItems.ELYTRA_HARNESS_AUGMENT && aug.func_77960_j() == 0) {
                                            final IImpetusStorage impetus = (IImpetusStorage)aug.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                                            if (impetus != null && (player.func_184812_l_() || impetus.extractEnergy(1L, true) == 1L)) {
                                                stopping = false;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            if (!stopping) {
                                break;
                            }
                        }
                    }
                }
                if (stopping) {
                    onBoostChange(player, false);
                    final PacketElytraBoost boostPacket2 = new PacketElytraBoost(false);
                    TANetwork.INSTANCE.sendToServer((IMessage)boostPacket2);
                }
            }
            if (!ThaumicAugmentation.proxy.isSingleplayer() || !mc.func_147113_T()) {
                final long now = mc.field_71441_e.func_82737_E();
                final Iterator<Map.Entry<EntityLivingBase, RecoilEntry>> i = ClientEventHandler.RECOIL.entrySet().iterator();
                while (i.hasNext()) {
                    final Map.Entry<EntityLivingBase, RecoilEntry> entry = i.next();
                    final RecoilEntry recoil = entry.getValue();
                    if (now >= recoil.start + recoil.duration) {
                        i.remove();
                    }
                    else {
                        final EntityLivingBase entity = entry.getKey();
                        entity.field_70127_C = entity.field_70125_A;
                        final EntityLivingBase entityLivingBase = entity;
                        entityLivingBase.field_70125_A += recoil.recoilFunc.apply(entity, now - recoil.start);
                    }
                }
            }
        }
    }
    
    public static void onFlightChange(final EntityPlayer player, final boolean flying) {
        if (flying != ClientEventHandler.CREATIVE_FLIGHT.contains(player)) {
            final IBaublesItemHandler baubles = (IBaublesItemHandler)player.getCapability(BaublesCapabilities.CAPABILITY_BAUBLES, (EnumFacing)null);
            if (baubles != null) {
                final int[] validSlots = BaubleType.BODY.getValidSlots();
                final int length = validSlots.length;
                int i = 0;
                while (i < length) {
                    final int slot = validSlots[i];
                    final ItemStack body = baubles.getStackInSlot(slot);
                    if (body.func_77973_b() == TAItems.THAUMOSTATIC_HARNESS && RechargeHelper.getCharge(body) > 0) {
                        final int id = player.func_145782_y();
                        if (flying) {
                            ISoundHandle handle = ThaumicAugmentation.proxy.playSpecialSound(SoundsTC.hhon, SoundCategory.PLAYERS, old -> {
                                final Entity entity = Minecraft.func_71410_x().field_71441_e.func_73045_a(id);
                                if (entity instanceof EntityPlayer && !entity.field_70128_L) {
                                    return entity.func_174791_d();
                                }
                                else {
                                    return null;
                                }
                            }, (float)player.field_70165_t, (float)player.field_70163_u, (float)player.field_70161_v, 1.0f, 1.0f, false, 0);
                            if (ThaumicAugmentation.proxy.isEntityRenderView((Entity)player) && handle instanceof SoundHandleSpecialSound) {
                                ((SoundHandleSpecialSound)handle).setAttenuationType(ISound.AttenuationType.NONE);
                            }
                            handle = ThaumicAugmentation.proxy.playSpecialSound(SoundsTC.jacobs, SoundCategory.PLAYERS, old -> {
                                final Entity entity2 = Minecraft.func_71410_x().field_71441_e.func_73045_a(id);
                                if (entity2 instanceof EntityPlayer && !entity2.field_70128_L && ClientEventHandler.CREATIVE_FLIGHT.contains(entity2)) {
                                    return entity2.func_174791_d();
                                }
                                else {
                                    return null;
                                }
                            }, (float)player.field_70165_t, (float)player.field_70163_u, (float)player.field_70161_v, 0.05f, 1.0f, true, 0);
                            if (ThaumicAugmentation.proxy.isEntityRenderView((Entity)player) && handle instanceof SoundHandleSpecialSound) {
                                ((SoundHandleSpecialSound)handle).setAttenuationType(ISound.AttenuationType.NONE);
                            }
                            break;
                        }
                        ISoundHandle handle = ThaumicAugmentation.proxy.playSpecialSound(SoundsTC.hhoff, SoundCategory.PLAYERS, old -> {
                            final Entity entity3 = Minecraft.func_71410_x().field_71441_e.func_73045_a(id);
                            if (entity3 instanceof EntityPlayer && !entity3.field_70128_L) {
                                return entity3.func_174791_d();
                            }
                            else {
                                return null;
                            }
                        }, (float)player.field_70165_t, (float)player.field_70163_u, (float)player.field_70161_v, 1.0f, 1.0f, false, 0);
                        if (ThaumicAugmentation.proxy.isEntityRenderView((Entity)player) && handle instanceof SoundHandleSpecialSound) {
                            ((SoundHandleSpecialSound)handle).setAttenuationType(ISound.AttenuationType.NONE);
                        }
                        break;
                    }
                    else {
                        ++i;
                    }
                }
            }
            if (flying) {
                ClientEventHandler.CREATIVE_FLIGHT.add(player);
            }
            else {
                ClientEventHandler.CREATIVE_FLIGHT.remove(player);
            }
        }
    }
    
    public static void onBoostChange(final EntityPlayer player, final boolean boost) {
        final int id = player.func_145782_y();
        if (boost && !ClientEventHandler.ELYTRA_BOOSTS.contains(player)) {
            ClientEventHandler.ELYTRA_BOOSTS.add(player);
            ISoundHandle handle = ThaumicAugmentation.proxy.playSpecialSound(TASounds.ELYTRA_BOOST_START, SoundCategory.PLAYERS, old -> {
                final Entity entity = Minecraft.func_71410_x().field_71441_e.func_73045_a(id);
                if (entity instanceof EntityPlayer && !entity.field_70128_L) {
                    return entity.func_174791_d();
                }
                else {
                    return null;
                }
            }, (float)player.field_70165_t, (float)player.field_70163_u, (float)player.field_70161_v, 1.0f, 1.0f, false, 0);
            if (ThaumicAugmentation.proxy.isEntityRenderView((Entity)player) && handle instanceof SoundHandleSpecialSound) {
                ((SoundHandleSpecialSound)handle).setAttenuationType(ISound.AttenuationType.NONE);
            }
            handle = ThaumicAugmentation.proxy.playSpecialSound(TASounds.ELYTRA_BOOST_LOOP, SoundCategory.PLAYERS, old -> {
                final Entity entity2 = Minecraft.func_71410_x().field_71441_e.func_73045_a(id);
                if (entity2 instanceof EntityPlayer && !entity2.field_70128_L && ClientEventHandler.ELYTRA_BOOSTS.contains(entity2)) {
                    return entity2.func_174791_d();
                }
                else {
                    return null;
                }
            }, (float)player.field_70165_t, (float)player.field_70163_u, (float)player.field_70161_v, 0.6f, 1.0f, true, 0);
            if (ThaumicAugmentation.proxy.isEntityRenderView((Entity)player) && handle instanceof SoundHandleSpecialSound) {
                ((SoundHandleSpecialSound)handle).setAttenuationType(ISound.AttenuationType.NONE);
            }
        }
        else if (!boost && ClientEventHandler.ELYTRA_BOOSTS.contains(player)) {
            ClientEventHandler.ELYTRA_BOOSTS.remove(player);
            final ISoundHandle handle = ThaumicAugmentation.proxy.playSpecialSound(TASounds.ELYTRA_BOOST_END, SoundCategory.PLAYERS, old -> {
                final Entity entity3 = Minecraft.func_71410_x().field_71441_e.func_73045_a(id);
                if (entity3 instanceof EntityPlayer && !entity3.field_70128_L) {
                    return entity3.func_174791_d();
                }
                else {
                    return null;
                }
            }, (float)player.field_70165_t, (float)player.field_70163_u, (float)player.field_70161_v, 1.0f, 1.0f, false, 0);
            if (ThaumicAugmentation.proxy.isEntityRenderView((Entity)player) && handle instanceof SoundHandleSpecialSound) {
                ((SoundHandleSpecialSound)handle).setAttenuationType(ISound.AttenuationType.NONE);
            }
        }
    }
    
    @SubscribeEvent
    public static void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals("thaumicaugmentation")) {
            TAConfigHolder.syncLocally();
            if (ThaumicAugmentation.proxy.isSingleplayer()) {
                TAConfigHolder.loadConfigValues(Side.SERVER);
            }
            else {
                TAConfigHolder.loadConfigValues(Side.CLIENT);
            }
            for (final Runnable r : TAConfigHolder.getListeners()) {
                r.run();
            }
        }
    }
    
    public static void onClientEquipmentChange(final ClientLivingEquipmentChangeEvent event) {
        if (!ThaumicAugmentation.proxy.isSingleplayer()) {
            AugmentEventHandler.onEquipmentChange(event.getEntityLiving());
        }
    }
    
    public static boolean isBoosting(final EntityPlayer player) {
        return ClientEventHandler.ELYTRA_BOOSTS.contains(player);
    }
    
    public static void onRecoil(final EntityLivingBase living, final BiFunction<EntityLivingBase, Long, Float> func, final long duration) {
        ClientEventHandler.RECOIL.put(living, new RecoilEntry(Minecraft.func_71410_x().field_71441_e.func_82737_E() + 1L, duration, func));
    }
    
    static {
        CREATIVE_FLIGHT = Collections.newSetFromMap(new WeakHashMap<EntityPlayer, Boolean>());
        ELYTRA_BOOSTS = Collections.newSetFromMap(new WeakHashMap<EntityPlayer, Boolean>());
        RECOIL = new WeakHashMap<EntityLivingBase, RecoilEntry>();
    }
    
    private static class RecoilEntry
    {
        public final long start;
        public final long duration;
        public final BiFunction<EntityLivingBase, Long, Float> recoilFunc;
        
        public RecoilEntry(final long startTime, final long totalTime, final BiFunction<EntityLivingBase, Long, Float> recoilPattern) {
            this.start = startTime;
            this.duration = totalTime;
            this.recoilFunc = recoilPattern;
        }
    }
}
