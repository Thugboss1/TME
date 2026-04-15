// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common;

import net.minecraft.entity.boss.EntityWither;
import java.util.Arrays;
import java.util.LinkedList;
import net.minecraftforge.event.RegistryEvent;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import blusunrize.immersiveengineering.common.blocks.BlockIEMultiblock;
import net.minecraftforge.event.world.BlockEvent;
import blusunrize.immersiveengineering.api.tool.IDrillHead;
import net.minecraftforge.event.AnvilUpdateEvent;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityRazorWire;
import net.minecraftforge.oredict.OreDictionary;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration2;
import net.minecraft.block.material.Material;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraft.entity.EnumCreatureType;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Random;
import blusunrize.immersiveengineering.common.items.ItemRevolver;
import net.minecraft.village.MerchantRecipe;
import blusunrize.immersiveengineering.common.util.IEVillagerHandler;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraftforge.event.village.MerchantTradeOffersEvent;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraft.util.EnumHand;
import blusunrize.immersiveengineering.common.items.ItemDrill;
import blusunrize.immersiveengineering.common.util.IEDamageSources;
import blusunrize.immersiveengineering.common.util.IEPotions;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.common.items.ItemIEShield;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.item.Item;
import net.minecraft.item.EnumRarity;
import net.minecraft.entity.item.EntityItem;
import blusunrize.immersiveengineering.api.Lib;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import blusunrize.immersiveengineering.common.util.network.MessageMineralListSync;
import blusunrize.immersiveengineering.api.tool.ExcavatorHandler;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraftforge.common.DimensionManager;
import java.util.Collection;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import blusunrize.immersiveengineering.api.energy.wires.IICProxy;
import java.util.Map;
import blusunrize.immersiveengineering.api.DimensionBlockPos;
import blusunrize.immersiveengineering.common.util.IELogger;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import java.util.Iterator;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraftforge.event.LootTableLoadEvent;
import org.apache.commons.lang3.tuple.Triple;
import blusunrize.immersiveengineering.api.shader.ShaderCase;
import blusunrize.immersiveengineering.api.shader.ShaderRegistry;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.event.entity.minecart.MinecartUpdateEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.entity.player.EntityPlayerMP;
import blusunrize.immersiveengineering.common.util.network.MessageMinecartShaderSync;
import blusunrize.immersiveengineering.api.shader.IShaderItem;
import net.minecraftforge.event.entity.minecart.MinecartInteractEvent;
import net.minecraftforge.fluids.FluidUtil;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraftforge.event.furnace.FurnaceFuelBurnTimeEvent;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import javax.annotation.Nonnull;
import net.minecraft.init.Items;
import blusunrize.immersiveengineering.common.crafting.MixerPotionHelper;
import net.minecraft.potion.PotionUtils;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.CapabilitySkyhookData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.IWorldEventListener;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraft.entity.EntityLiving;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityCrusher;
import java.util.UUID;
import java.util.HashMap;
import java.lang.reflect.Field;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Queue;
import blusunrize.immersiveengineering.common.util.IEExplosion;
import java.util.HashSet;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import java.util.ArrayList;

public class EventHandler
{
    public static final ArrayList<IEBlockInterfaces.ISpawnInterdiction> interdictionTiles;
    public static boolean validateConnsNextTick;
    public static HashSet<IEExplosion> currentExplosions;
    public static final Queue<Pair<Integer, BlockPos>> requestedBlockUpdates;
    public static final Set<TileEntity> REMOVE_FROM_TICKING;
    public static List<ResourceLocation> lootInjections;
    static Field f_lootEntries;
    public static HashMap<UUID, TileEntityCrusher> crusherMap;
    public static HashSet<Class<? extends EntityLiving>> listOfBoringBosses;
    
    @SubscribeEvent
    public void onLoad(final WorldEvent.Load event) {
        ImmersiveEngineering.proxy.onWorldLoad();
        if (Config.IEConfig.blocksBreakWires) {
            event.getWorld().func_72954_a((IWorldEventListener)ImmersiveNetHandler.INSTANCE.LISTENER);
        }
    }
    
    @SubscribeEvent
    public void onSave(final WorldEvent.Save event) {
        IESaveData.setDirty(0);
    }
    
    @SubscribeEvent
    public void onUnload(final WorldEvent.Unload event) {
        IESaveData.setDirty(0);
    }
    
    @SubscribeEvent
    public void onCapabilitiesAttachEntity(final AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof EntityMinecart) {
            event.addCapability(new ResourceLocation("immersiveengineering:shader"), (ICapabilityProvider)new CapabilityShader.ShaderWrapper_Direct("immersiveengineering:minecart"));
        }
        if (event.getObject() instanceof EntityPlayer) {
            event.addCapability(new ResourceLocation("immersiveengineering", "skyhook_data"), (ICapabilityProvider)new CapabilitySkyhookData.SimpleSkyhookProvider());
        }
    }
    
    @SubscribeEvent
    public void onCapabilitiesAttachItem(final AttachCapabilitiesEvent<ItemStack> event) {
        if (((ItemStack)event.getObject()).func_77973_b() instanceof ItemPotion) {
            final IFluidHandlerItem potionHandler = (IFluidHandlerItem)new IFluidHandlerItem() {
                boolean isEmpty = false;
                FluidStack potion = null;
                
                void ensurePotionAvailable() {
                    if (this.potion == null) {
                        this.potion = MixerPotionHelper.getFluidStackForType(PotionUtils.func_185191_c((ItemStack)event.getObject()), 250);
                    }
                }
                
                @Nonnull
                public ItemStack getContainer() {
                    if (this.isEmpty) {
                        return new ItemStack(Items.field_151069_bo);
                    }
                    return (ItemStack)event.getObject();
                }
                
                public IFluidTankProperties[] getTankProperties() {
                    this.ensurePotionAvailable();
                    if (this.isEmpty) {
                        return new IFluidTankProperties[0];
                    }
                    return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(this.potion, 250, false, true) };
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    return 0;
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    this.ensurePotionAvailable();
                    if (this.isEmpty) {
                        return null;
                    }
                    if (!resource.isFluidEqual(this.potion)) {
                        return null;
                    }
                    return this.drain(resource.amount, doDrain);
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    this.ensurePotionAvailable();
                    if (maxDrain < 250) {
                        return null;
                    }
                    if (doDrain) {
                        this.isEmpty = true;
                    }
                    return new FluidStack(this.potion, 250);
                }
            };
            event.addCapability(new ResourceLocation("immersiveengineering", "potions"), (ICapabilityProvider)new ICapabilityProvider() {
                public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
                    return capability == CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY;
                }
                
                @Nullable
                public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
                    if (capability == CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY) {
                        return (T)CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY.cast((Object)potionHandler);
                    }
                    return null;
                }
            });
        }
    }
    
    @SubscribeEvent
    public void onFurnaceBurnTime(final FurnaceFuelBurnTimeEvent event) {
        if (Utils.isFluidRelatedItemStack(event.getItemStack())) {
            final FluidStack fs = FluidUtil.getFluidContained(event.getItemStack());
            if (fs != null && fs.getFluid() == IEContent.fluidCreosote) {
                event.setBurnTime((int)(0.8 * fs.amount));
            }
        }
    }
    
    @SubscribeEvent
    public void onMinecartInteraction(final MinecartInteractEvent event) {
        if (!event.getPlayer().field_70170_p.field_72995_K && !event.getItem().func_190926_b() && event.getItem().func_77973_b() instanceof IShaderItem && event.getMinecart().hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null)) {
            final CapabilityShader.ShaderWrapper wrapper = (CapabilityShader.ShaderWrapper)event.getMinecart().getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
            if (wrapper != null) {
                wrapper.setShaderItem(Utils.copyStackWithAmount(event.getItem(), 1));
                ImmersiveEngineering.packetHandler.sendTo((IMessage)new MessageMinecartShaderSync((Entity)event.getMinecart(), wrapper), (EntityPlayerMP)event.getPlayer());
                event.setCanceled(true);
            }
        }
    }
    
    @SubscribeEvent
    public void onMinecartUpdate(final MinecartUpdateEvent event) {
        if (event.getMinecart().field_70173_aa % 3 == 0 && event.getMinecart().hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null)) {
            final CapabilityShader.ShaderWrapper wrapper = (CapabilityShader.ShaderWrapper)event.getMinecart().getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
            if (wrapper != null) {
                final Vec3d prevPosVec = new Vec3d(event.getMinecart().field_70169_q, event.getMinecart().field_70167_r, event.getMinecart().field_70166_s);
                Vec3d movVec = prevPosVec.func_178786_a(event.getMinecart().field_70165_t, event.getMinecart().field_70163_u, event.getMinecart().field_70161_v);
                if (movVec.func_189985_c() > 1.0E-4) {
                    movVec = movVec.func_72432_b();
                    final Triple<ItemStack, ShaderRegistry.ShaderRegistryEntry, ShaderCase> shader = ShaderRegistry.getStoredShaderAndCase(wrapper);
                    if (shader != null) {
                        ((ShaderRegistry.ShaderRegistryEntry)shader.getMiddle()).getEffectFunction().execute(event.getMinecart().field_70170_p, (ItemStack)shader.getLeft(), null, ((ShaderCase)shader.getRight()).getShaderType(), prevPosVec.func_72441_c(0.0, 0.25, 0.0).func_178787_e(movVec), movVec.func_186678_a(1.5), 0.25f);
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void lootLoad(final LootTableLoadEvent event) {
        if (event.getName().func_110624_b().equals("minecraft")) {
            for (final ResourceLocation inject : EventHandler.lootInjections) {
                if (event.getName().func_110623_a().equals(inject.func_110623_a())) {
                    final LootPool injectPool = Utils.loadBuiltinLootTable(inject, event.getLootTableManager()).getPool("immersiveengineering_loot_inject");
                    final LootPool mainPool = event.getTable().getPool("main");
                    if (injectPool == null || mainPool == null) {
                        continue;
                    }
                    try {
                        if (EventHandler.f_lootEntries == null) {
                            (EventHandler.f_lootEntries = LootPool.class.getDeclaredField(ObfuscationReflectionHelper.remapFieldNames(LootPool.class.getName(), new String[] { "field_186453_a" })[0])).setAccessible(true);
                        }
                        if (EventHandler.f_lootEntries == null) {
                            continue;
                        }
                        final List<LootEntry> entryList = (List<LootEntry>)EventHandler.f_lootEntries.get(injectPool);
                        for (final LootEntry entry : entryList) {
                            mainPool.addEntry(entry);
                        }
                    }
                    catch (final Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onEntityJoiningWorld(final EntityJoinWorldEvent event) {
        if (event.getEntity().field_70170_p.field_72995_K && event.getEntity() instanceof EntityMinecart && event.getEntity().hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null)) {
            ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageMinecartShaderSync(event.getEntity(), null));
        }
    }
    
    @SubscribeEvent
    public void onWorldTick(final TickEvent.WorldTickEvent event) {
        int dim = 0;
        if (event.phase == TickEvent.Phase.START && EventHandler.validateConnsNextTick && FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
            final boolean validateConnections = Config.IEConfig.validateConnections;
            int invalidConnectionsDropped = 0;
            final Iterator<Integer> iterator = ImmersiveNetHandler.INSTANCE.getRelevantDimensions().iterator();
            while (iterator.hasNext()) {
                dim = iterator.next();
                if (!validateConnections) {
                    continue;
                }
                final World world = (World)FMLCommonHandler.instance().getMinecraftServerInstance().func_71218_a(dim);
                if (world == null) {
                    ImmersiveNetHandler.INSTANCE.directConnections.remove(dim);
                }
                else {
                    for (final ImmersiveNetHandler.Connection con : ImmersiveNetHandler.INSTANCE.getAllConnections(world)) {
                        if (!(world.func_175625_s(con.start) instanceof IImmersiveConnectable) || !(world.func_175625_s(con.end) instanceof IImmersiveConnectable)) {
                            ImmersiveNetHandler.INSTANCE.removeConnection(world, con);
                            ++invalidConnectionsDropped;
                        }
                    }
                    IELogger.info((Object)("removed " + invalidConnectionsDropped + " invalid connections from world"));
                }
            }
            int invalidProxies = 0;
            final Set<DimensionBlockPos> toRemove = new HashSet<DimensionBlockPos>();
            for (final Map.Entry<DimensionBlockPos, IICProxy> e : ImmersiveNetHandler.INSTANCE.proxies.entrySet()) {
                if (!validateConnections) {
                    continue;
                }
                final DimensionBlockPos p = e.getKey();
                final World w = (World)FMLCommonHandler.instance().getMinecraftServerInstance().func_71218_a(p.dimension);
                if (w != null && w.func_175667_e((BlockPos)p)) {
                    toRemove.add(p);
                }
                if (validateConnections && w == null) {
                    ++invalidProxies;
                    toRemove.add(p);
                }
                else {
                    if (!validateConnections || w.func_175625_s((BlockPos)p) instanceof IImmersiveConnectable) {
                        continue;
                    }
                    ++invalidProxies;
                    toRemove.add(p);
                }
            }
            if (invalidProxies > 0) {
                IELogger.info((Object)("Removed " + invalidProxies + " invalid connector proxies (used to transfer power through unloaded chunks)"));
            }
            EventHandler.validateConnsNextTick = false;
        }
        if (event.phase == TickEvent.Phase.END && FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
            final int dim2 = event.world.field_73011_w.getDimension();
            for (final Map.Entry<ImmersiveNetHandler.Connection, Integer> e2 : ImmersiveNetHandler.INSTANCE.getTransferedRates(dim2).entrySet()) {
                if (e2.getValue() > e2.getKey().cableType.getTransferRate()) {
                    if (event.world instanceof WorldServer) {
                        final BlockPos start = e2.getKey().start;
                        for (final Vec3d vec : e2.getKey().getSubVertices(event.world)) {
                            ((WorldServer)event.world).func_175739_a(EnumParticleTypes.FLAME, vec.field_72450_a + start.func_177958_n(), vec.field_72448_b + start.func_177956_o(), vec.field_72449_c + start.func_177952_p(), 0, 0.0, 0.02, 0.0, 1.0, new int[0]);
                        }
                    }
                    ImmersiveNetHandler.INSTANCE.removeConnection(event.world, e2.getKey());
                }
            }
            ImmersiveNetHandler.INSTANCE.getTransferedRates(dim2).clear();
            if (!EventHandler.REMOVE_FROM_TICKING.isEmpty()) {
                event.world.field_175730_i.removeAll(EventHandler.REMOVE_FROM_TICKING);
                EventHandler.REMOVE_FROM_TICKING.removeIf(te -> te.func_145831_w().field_73011_w.getDimension() == dim);
            }
        }
        if (event.phase == TickEvent.Phase.START) {
            if (!EventHandler.currentExplosions.isEmpty()) {
                final Iterator<IEExplosion> itExplosion = EventHandler.currentExplosions.iterator();
                while (itExplosion.hasNext()) {
                    final IEExplosion ex = itExplosion.next();
                    ex.doExplosionTick();
                    if (ex.isExplosionFinished) {
                        itExplosion.remove();
                    }
                }
            }
            while (!EventHandler.requestedBlockUpdates.isEmpty()) {
                final Pair<Integer, BlockPos> curr = EventHandler.requestedBlockUpdates.poll();
                final World w2 = (World)DimensionManager.getWorld((int)curr.getLeft());
                if (w2 != null) {
                    final IBlockState state = w2.func_180495_p((BlockPos)curr.getRight());
                    w2.func_184138_a((BlockPos)curr.getRight(), state, state, 3);
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onLogin(final PlayerEvent.PlayerLoggedInEvent event) {
        ExcavatorHandler.allowPackets = true;
        if (!event.player.field_70170_p.field_72995_K) {
            final HashMap<ExcavatorHandler.MineralMix, Integer> packetMap = new HashMap<ExcavatorHandler.MineralMix, Integer>();
            for (final Map.Entry<ExcavatorHandler.MineralMix, Integer> e : ExcavatorHandler.mineralList.entrySet()) {
                if (e.getKey() != null && e.getValue() != null) {
                    packetMap.put(e.getKey(), e.getValue());
                }
            }
            ImmersiveEngineering.packetHandler.sendToAll((IMessage)new MessageMineralListSync(packetMap));
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onLogout(final PlayerEvent.PlayerLoggedOutEvent event) {
        ExcavatorHandler.allowPackets = false;
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onLivingDropsLowest(final LivingDropsEvent event) {
        if (!event.isCanceled() && Lib.DMG_Crusher.equals(event.getSource().func_76355_l())) {
            final TileEntityCrusher crusher = EventHandler.crusherMap.get(event.getEntityLiving().func_110124_au());
            if (crusher != null) {
                for (final EntityItem item : event.getDrops()) {
                    if (item != null && !item.func_92059_d().func_190926_b()) {
                        crusher.doProcessOutput(item.func_92059_d());
                    }
                }
                EventHandler.crusherMap.remove(event.getEntityLiving().func_110124_au());
                event.setCanceled(true);
            }
        }
    }
    
    @SubscribeEvent
    public void onLivingDrops(final LivingDropsEvent event) {
        if (!event.isCanceled() && !event.getEntityLiving().func_184222_aU()) {
            final EnumRarity r = EnumRarity.EPIC;
            for (final Class<? extends EntityLiving> boring : EventHandler.listOfBoringBosses) {
                if (boring.isAssignableFrom(event.getEntityLiving().getClass())) {
                    return;
                }
            }
            final ItemStack bag = new ItemStack((Item)IEContent.itemShaderBag);
            ItemNBTHelper.setString(bag, "rarity", r.toString());
            event.getDrops().add(new EntityItem(event.getEntityLiving().field_70170_p, event.getEntityLiving().field_70165_t, event.getEntityLiving().field_70163_u, event.getEntityLiving().field_70161_v, bag));
        }
    }
    
    @SubscribeEvent
    public void onLivingAttacked(final LivingAttackEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
            final ItemStack activeStack = player.func_184607_cu();
            if (!activeStack.func_190926_b() && activeStack.func_77973_b() instanceof ItemIEShield && event.getAmount() >= 3.0f && Utils.canBlockDamageSource((EntityLivingBase)player, event.getSource())) {
                final float amount = event.getAmount();
                ((ItemIEShield)activeStack.func_77973_b()).hitShield(activeStack, player, event.getSource(), amount, event);
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onLivingHurt(final LivingHurtEvent event) {
        if (event.getSource().func_76347_k() && event.getEntityLiving().func_70660_b(IEPotions.flammable) != null) {
            final int amp = event.getEntityLiving().func_70660_b(IEPotions.flammable).func_76458_c();
            final float mod = 1.5f + amp * amp * 0.5f;
            event.setAmount(event.getAmount() * mod);
        }
        if (("flux".equals(event.getSource().func_76355_l()) || IEDamageSources.razorShock.equals(event.getSource()) || event.getSource() instanceof IEDamageSources.ElectricDamageSource) && event.getEntityLiving().func_70660_b(IEPotions.conductive) != null) {
            final int amp = event.getEntityLiving().func_70660_b(IEPotions.conductive).func_76458_c();
            final float mod = 1.5f + amp * amp * 0.5f;
            event.setAmount(event.getAmount() * mod);
        }
        if (!event.isCanceled() && !event.getEntityLiving().func_184222_aU() && event.getAmount() >= event.getEntityLiving().func_110143_aJ() && event.getSource().func_76346_g() instanceof EntityPlayer && ((EntityPlayer)event.getSource().func_76346_g()).func_184586_b(EnumHand.MAIN_HAND).func_77973_b() instanceof ItemDrill) {
            Utils.unlockIEAdvancement((EntityPlayer)event.getSource().func_76346_g(), "main/secret_drillbreak");
        }
    }
    
    @SubscribeEvent
    public void onLivingJump(final LivingEvent.LivingJumpEvent event) {
        if (event.getEntityLiving().func_70660_b(IEPotions.sticky) != null) {
            final EntityLivingBase entityLiving = event.getEntityLiving();
            entityLiving.field_70181_x -= (event.getEntityLiving().func_70660_b(IEPotions.sticky).func_76458_c() + 1) * 0.3f;
        }
        else if (event.getEntityLiving().func_70660_b(IEPotions.concreteFeet) != null) {
            event.getEntityLiving().field_70159_w = 0.0;
            event.getEntityLiving().field_70181_x = 0.0;
            event.getEntityLiving().field_70179_y = 0.0;
        }
    }
    
    @SubscribeEvent
    public void onLivingUpdate(final LivingEvent.LivingUpdateEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer && !event.getEntityLiving().func_184582_a(EntityEquipmentSlot.CHEST).func_190926_b() && ItemNBTHelper.hasKey(event.getEntityLiving().func_184582_a(EntityEquipmentSlot.CHEST), "IE:Powerpack")) {
            final ItemStack powerpack = ItemNBTHelper.getItemStack(event.getEntityLiving().func_184582_a(EntityEquipmentSlot.CHEST), "IE:Powerpack");
            if (!powerpack.func_190926_b()) {
                powerpack.func_77973_b().onArmorTick(event.getEntityLiving().func_130014_f_(), (EntityPlayer)event.getEntityLiving(), powerpack);
            }
        }
    }
    
    @SubscribeEvent
    public void onMerchantTrade(final MerchantTradeOffersEvent event) {
        if (event.getMerchant() instanceof EntityVillager && ((EntityVillager)event.getMerchant()).getProfessionForge() == IEVillagerHandler.PROF_ENGINEER && event.getList() != null) {
            for (final MerchantRecipe recipe : event.getList()) {
                final ItemStack output = recipe.func_77397_d();
                if (output.func_77973_b() == IEContent.itemMaterial && ItemNBTHelper.hasKey(output, "generatePerks")) {
                    final EntityPlayer player = event.getPlayer();
                    final Random random = player.func_70681_au();
                    ItemNBTHelper.remove(output, "generatePerks");
                    final NBTTagCompound perksTag = ItemRevolver.RevolverPerk.generatePerkSet(random, player.func_184817_da());
                    ItemNBTHelper.setTagCompound(output, "perks", perksTag);
                    final int tier = Math.max(1, ItemRevolver.RevolverPerk.calculateTier(perksTag));
                    recipe.func_77394_a().func_190920_e(5 * tier + random.nextInt(5));
                }
                else {
                    if (output.func_77973_b() != IEContent.itemMaterial || !ItemNBTHelper.hasKey(output, "perks") || recipe.func_180321_e() < 1 || recipe.func_180320_f() <= 0) {
                        continue;
                    }
                    recipe.func_82783_a(Integer.MIN_VALUE);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onEnderTeleport(final EnderTeleportEvent event) {
        if (event.getEntityLiving().isCreatureType(EnumCreatureType.MONSTER, false)) {
            synchronized (EventHandler.interdictionTiles) {
                final Iterator<IEBlockInterfaces.ISpawnInterdiction> it = EventHandler.interdictionTiles.iterator();
                while (it.hasNext()) {
                    final IEBlockInterfaces.ISpawnInterdiction interdictor = it.next();
                    if (interdictor instanceof TileEntity) {
                        if (((TileEntity)interdictor).func_145837_r() || ((TileEntity)interdictor).func_145831_w() == null) {
                            it.remove();
                        }
                        else {
                            if (((TileEntity)interdictor).func_145831_w().field_73011_w.getDimension() != event.getEntity().field_70170_p.field_73011_w.getDimension() || ((TileEntity)interdictor).func_145835_a(event.getEntity().field_70165_t, event.getEntity().field_70163_u, event.getEntity().field_70161_v) > interdictor.getInterdictionRangeSquared()) {
                                continue;
                            }
                            event.setCanceled(true);
                        }
                    }
                    else {
                        if (!(interdictor instanceof Entity)) {
                            continue;
                        }
                        if (((Entity)interdictor).field_70128_L || ((Entity)interdictor).field_70170_p == null) {
                            it.remove();
                        }
                        else {
                            if (((Entity)interdictor).field_70170_p.field_73011_w.getDimension() != event.getEntity().field_70170_p.field_73011_w.getDimension() || ((Entity)interdictor).func_70068_e(event.getEntity()) > interdictor.getInterdictionRangeSquared()) {
                                continue;
                            }
                            event.setCanceled(true);
                        }
                    }
                }
            }
        }
        if (event.getEntityLiving().func_70660_b(IEPotions.stunned) != null) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public void onEntitySpawnCheck(final LivingSpawnEvent.CheckSpawn event) {
        if (event.getResult() == Event.Result.ALLOW || event.getResult() == Event.Result.DENY || event.isSpawner()) {
            return;
        }
        if (event.getEntityLiving().isCreatureType(EnumCreatureType.MONSTER, false)) {
            synchronized (EventHandler.interdictionTiles) {
                final Iterator<IEBlockInterfaces.ISpawnInterdiction> it = EventHandler.interdictionTiles.iterator();
                while (it.hasNext()) {
                    final IEBlockInterfaces.ISpawnInterdiction interdictor = it.next();
                    if (interdictor instanceof TileEntity) {
                        if (((TileEntity)interdictor).func_145837_r() || ((TileEntity)interdictor).func_145831_w() == null) {
                            it.remove();
                        }
                        else {
                            if (((TileEntity)interdictor).func_145831_w().field_73011_w.getDimension() != event.getEntity().field_70170_p.field_73011_w.getDimension() || ((TileEntity)interdictor).func_145835_a(event.getEntity().field_70165_t, event.getEntity().field_70163_u, event.getEntity().field_70161_v) > interdictor.getInterdictionRangeSquared()) {
                                continue;
                            }
                            event.setResult(Event.Result.DENY);
                        }
                    }
                    else {
                        if (!(interdictor instanceof Entity)) {
                            continue;
                        }
                        if (((Entity)interdictor).field_70128_L || ((Entity)interdictor).field_70170_p == null) {
                            it.remove();
                        }
                        else {
                            if (((Entity)interdictor).field_70170_p.field_73011_w.getDimension() != event.getEntity().field_70170_p.field_73011_w.getDimension() || ((Entity)interdictor).func_70068_e(event.getEntity()) > interdictor.getInterdictionRangeSquared()) {
                                continue;
                            }
                            event.setResult(Event.Result.DENY);
                        }
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void digSpeedEvent(final net.minecraftforge.event.entity.player.PlayerEvent.BreakSpeed event) {
        final ItemStack current = event.getEntityPlayer().func_184586_b(EnumHand.MAIN_HAND);
        if (!current.func_190926_b() && current.func_77973_b().equals(IEContent.itemDrill) && current.func_77952_i() == 0 && event.getEntityPlayer().func_70055_a(Material.field_151586_h)) {
            if (((ItemDrill)IEContent.itemDrill).getUpgrades(current).func_74767_n("waterproof")) {
                event.setNewSpeed(event.getOriginalSpeed() * 5.0f);
            }
            else {
                event.setCanceled(true);
            }
        }
        if (event.getState().func_177230_c() == IEContent.blockMetalDecoration2 && IEContent.blockMetalDecoration2.func_176201_c(event.getState()) == BlockTypes_MetalDecoration2.RAZOR_WIRE.getMeta() && !OreDictionary.itemMatches(new ItemStack((Item)IEContent.itemTool, 1, 1), current, false)) {
            event.setCanceled(true);
            TileEntityRazorWire.applyDamage(event.getEntityLiving());
        }
        final TileEntity te = event.getEntityPlayer().func_130014_f_().func_175625_s(event.getPos());
        if (te instanceof IEBlockInterfaces.IEntityProof && !((IEBlockInterfaces.IEntityProof)te).canEntityDestroy((Entity)event.getEntityPlayer())) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public void onAnvilChange(final AnvilUpdateEvent event) {
        if (!event.getLeft().func_190926_b() && event.getLeft().func_77973_b() instanceof IDrillHead && ((IDrillHead)event.getLeft().func_77973_b()).getHeadDamage(event.getLeft()) > 0 && !event.getRight().func_190926_b() && event.getLeft().func_77973_b().func_82789_a(event.getLeft(), event.getRight())) {
            event.setOutput(event.getLeft().func_77946_l());
            int repair;
            int cost;
            for (repair = Math.min(((IDrillHead)event.getOutput().func_77973_b()).getHeadDamage(event.getOutput()), ((IDrillHead)event.getOutput().func_77973_b()).getMaximumHeadDamage(event.getOutput()) / 4), cost = 0; repair > 0 && cost < event.getRight().func_190916_E(); repair = Math.min(((IDrillHead)event.getOutput().func_77973_b()).getHeadDamage(event.getOutput()), ((IDrillHead)event.getOutput().func_77973_b()).getMaximumHeadDamage(event.getOutput()) / 4), ++cost) {
                ((IDrillHead)event.getOutput().func_77973_b()).damageHead(event.getOutput(), -repair);
                event.setCost(Math.max(1, repair / 200));
            }
            event.setMaterialCost(cost);
            if (event.getName() == null || event.getName().isEmpty()) {
                if (event.getLeft().func_82837_s()) {
                    event.setCost(event.getCost() + 5);
                    event.getOutput().func_135074_t();
                }
            }
            else if (!event.getName().equals(event.getLeft().func_82833_r())) {
                event.setCost(event.getCost() + 5);
                if (event.getLeft().func_82837_s()) {
                    event.setCost(event.getCost() + 2);
                }
                event.getOutput().func_151001_c(event.getName());
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void breakLast(final BlockEvent.BreakEvent event) {
        if (event.getState().func_177230_c() instanceof BlockIEMultiblock) {
            final TileEntity te = event.getWorld().func_175625_s(event.getPos());
            if (te instanceof TileEntityMultiblockPart) {
                ((TileEntityMultiblockPart)te).onlyLocalDissassembly = event.getWorld().func_82737_E();
            }
        }
    }
    
    @SubscribeEvent
    public void remap(final RegistryEvent.MissingMappings<?> ev) {
        NameRemapper.remap(ev);
    }
    
    static {
        interdictionTiles = new ArrayList<IEBlockInterfaces.ISpawnInterdiction>();
        EventHandler.validateConnsNextTick = false;
        EventHandler.currentExplosions = new HashSet<IEExplosion>();
        requestedBlockUpdates = new LinkedList<Pair<Integer, BlockPos>>();
        REMOVE_FROM_TICKING = new HashSet<TileEntity>();
        EventHandler.lootInjections = Arrays.asList(new ResourceLocation("immersiveengineering", "chests/stronghold_library"), new ResourceLocation("immersiveengineering", "chests/village_blacksmith"));
        EventHandler.crusherMap = new HashMap<UUID, TileEntityCrusher>();
        (EventHandler.listOfBoringBosses = new HashSet<Class<? extends EntityLiving>>()).add((Class<? extends EntityLiving>)EntityWither.class);
    }
}
