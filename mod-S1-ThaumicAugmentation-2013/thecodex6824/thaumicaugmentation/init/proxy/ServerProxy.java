// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.init.proxy;

import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketEntityVelocity;
import java.util.concurrent.ExecutionException;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import thecodex6824.thaumicaugmentation.common.network.PacketBoostState;
import thecodex6824.thaumicaugmentation.common.event.PlayerEventHandler;
import thecodex6824.thaumicaugmentation.common.network.PacketInteractGUI;
import thecodex6824.thaumicaugmentation.common.network.PacketElytraBoost;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.util.ISoundHandle;
import net.minecraft.util.math.Vec3d;
import java.util.function.Function;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import thaumcraft.common.golems.client.gui.SealBaseContainer;
import thaumcraft.api.golems.seals.ISealEntity;
import net.minecraft.util.EnumFacing;
import thecodex6824.thaumicaugmentation.common.container.ContainerAutocaster;
import thecodex6824.thaumicaugmentation.common.entity.EntityAutocaster;
import thecodex6824.thaumicaugmentation.common.container.ContainerArcaneTerraformer;
import thecodex6824.thaumicaugmentation.common.tile.TileArcaneTerraformer;
import thecodex6824.thaumicaugmentation.common.container.ContainerWardedChest;
import net.minecraft.util.math.BlockPos;
import thecodex6824.thaumicaugmentation.common.tile.TileWardedChest;
import thecodex6824.thaumicaugmentation.init.GUIHandler;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.FMLCommonHandler;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import thecodex6824.thaumicaugmentation.api.ward.storage.WardStorageServer;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorage;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.common.util.TARenderHelperServer;
import net.minecraftforge.common.model.animation.IAnimationStateMachine;
import net.minecraftforge.common.animation.ITimeValue;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.ResourceLocation;
import java.util.UUID;
import com.google.common.cache.Cache;
import thecodex6824.thaumicaugmentation.common.util.ITARenderHelper;

public class ServerProxy implements ISidedProxy
{
    protected static ITARenderHelper renderHelper;
    protected static Cache<UUID, Integer> invalidBoosts;
    
    @Override
    public IAnimationStateMachine loadASM(final ResourceLocation loc, final ImmutableMap<String, ITimeValue> params) {
        return null;
    }
    
    @Override
    public ITARenderHelper getRenderHelper() {
        if (ServerProxy.renderHelper == null) {
            ServerProxy.renderHelper = new TARenderHelperServer();
        }
        return ServerProxy.renderHelper;
    }
    
    @Override
    public IWardStorage createWardStorageInstance(final World world) {
        return new WardStorageServer();
    }
    
    @Override
    public void registerRenderableImpetusNode(final IImpetusNode node) {
    }
    
    @Override
    public boolean deregisterRenderableImpetusNode(final IImpetusNode node) {
        return false;
    }
    
    @Override
    public boolean isOpenToLAN() {
        return false;
    }
    
    @Override
    public boolean isSingleplayer() {
        return false;
    }
    
    @Override
    public boolean isElytraBoostKeyDown() {
        return false;
    }
    
    @Override
    public boolean isPvPEnabled() {
        return FMLCommonHandler.instance().getMinecraftServerInstance().func_71219_W();
    }
    
    @Override
    public boolean isEntityClientPlayer(final Entity e) {
        return false;
    }
    
    @Override
    public boolean isEntityRenderView(final Entity e) {
        return false;
    }
    
    @Override
    public float getPartialTicks() {
        return 1.0f;
    }
    
    @Override
    public Container getServerGUIElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (GUIHandler.TAInventory.values()[ID]) {
            case WARDED_CHEST: {
                return new ContainerWardedChest(player.field_71071_by, (TileWardedChest)world.func_175625_s(new BlockPos(x, y, z)));
            }
            case ARCANE_TERRAFORMER: {
                return new ContainerArcaneTerraformer(player.field_71071_by, (TileArcaneTerraformer)world.func_175625_s(new BlockPos(x, y, z)));
            }
            case AUTOCASTER: {
                return new ContainerAutocaster(player.field_71071_by, (EntityAutocaster)world.func_73045_a(x));
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public Object getClientGUIElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        throw new UnsupportedOperationException("Cannot get client GUI element on the server side!");
    }
    
    @Override
    public Object getSealContainer(final World world, final EntityPlayer player, final BlockPos pos, final EnumFacing face, final ISealEntity seal) {
        return new SealBaseContainer(player.field_71071_by, world, seal);
    }
    
    @Override
    public Object getSealGUI(final World world, final EntityPlayer player, final BlockPos pos, final EnumFacing face, final ISealEntity seal) {
        throw new UnsupportedOperationException("Cannot get client GUI element on the server side!");
    }
    
    @Override
    public ISoundHandle playSpecialSound(final SoundEvent sound, final SoundCategory category, final Function<Vec3d, Vec3d> tick, final float x, final float y, final float z, final float vol, final float pitch, final boolean repeat, final int repeatDelay) {
        return new ISoundHandle.Noop();
    }
    
    @Override
    public void handlePacketClient(final IMessage message, final MessageContext context) {
        ThaumicAugmentation.getLogger().warn("A packet was received on the wrong side: " + message.getClass().toString());
        if (!this.isSingleplayer()) {
            final EntityPlayerMP player = context.getServerHandler().field_147369_b;
            ThaumicAugmentation.getLogger().info("Player {} ({}) kicked for protocol violation: sent invalid client packet", (Object)player.func_70005_c_(), (Object)player.func_146103_bH().getId());
            context.getServerHandler().func_194028_b((ITextComponent)new TextComponentTranslation("thaumicaugmentation.text.network_kick", new Object[0]));
        }
    }
    
    @Override
    public void handlePacketServer(final IMessage message, final MessageContext context) {
        if (message instanceof PacketElytraBoost) {
            this.handleElytraBoostPacket((PacketElytraBoost)message, context);
        }
        else if (message instanceof PacketInteractGUI) {
            this.handleInteractGUIPacket((PacketInteractGUI)message, context);
        }
        else {
            ThaumicAugmentation.getLogger().warn("An unknown packet was received and will be dropped: " + message.getClass().toString());
            if (!this.isSingleplayer()) {
                final EntityPlayerMP player = context.getServerHandler().field_147369_b;
                ThaumicAugmentation.getLogger().info("Player {} ({}) kicked for protocol violation: sent unknown packet", (Object)player.func_70005_c_(), (Object)player.func_146103_bH().getId());
                context.getServerHandler().func_194028_b((ITextComponent)new TextComponentTranslation("thaumicaugmentation.text.network_kick", new Object[0]));
            }
        }
    }
    
    protected void handleElytraBoostPacket(final PacketElytraBoost message, final MessageContext context) {
        final EntityPlayerMP entity = context.getServerHandler().field_147369_b;
        if (!message.isStarting()) {
            if (PlayerEventHandler.getBoostState((EntityPlayer)entity)) {
                PlayerEventHandler.updateBoostState((EntityPlayer)entity, false);
                final PacketBoostState packet = new PacketBoostState(entity.func_145782_y(), false);
                if (entity instanceof EntityPlayerMP) {
                    TANetwork.INSTANCE.sendTo((IMessage)packet, entity);
                }
                TANetwork.INSTANCE.sendToAllTracking((IMessage)packet, (Entity)entity);
            }
        }
        else if (PlayerEventHandler.playerCanBoost((EntityPlayer)entity)) {
            PlayerEventHandler.updateBoostState((EntityPlayer)entity, true);
            final PacketBoostState packet = new PacketBoostState(entity.func_145782_y(), true);
            if (entity instanceof EntityPlayerMP) {
                TANetwork.INSTANCE.sendTo((IMessage)packet, entity);
            }
            TANetwork.INSTANCE.sendToAllTracking((IMessage)packet, (Entity)entity);
        }
        else if (!this.isSingleplayer()) {
            int fails = 5;
            try {
                fails = (int)ServerProxy.invalidBoosts.get((Object)entity.func_146103_bH().getId(), () -> 0);
            }
            catch (final ExecutionException ex) {}
            if (fails >= 5) {
                ThaumicAugmentation.getLogger().info("Player {} ({}) kicked for protocol violation: exceeded maximum acceptable incorrect elytra boost requests", (Object)entity.func_70005_c_(), (Object)entity.func_146103_bH().getId());
                context.getServerHandler().func_194028_b((ITextComponent)new TextComponentTranslation("thaumicaugmentation.text.network_kick", new Object[0]));
            }
            else {
                ServerProxy.invalidBoosts.put((Object)entity.func_146103_bH().getId(), (Object)(fails + 1));
                entity.field_71135_a.func_147359_a((Packet)new SPacketEntityVelocity((Entity)entity));
            }
        }
        else {
            entity.field_71135_a.func_147359_a((Packet)new SPacketEntityVelocity((Entity)entity));
        }
    }
    
    protected void handleInteractGUIPacket(final PacketInteractGUI message, final MessageContext context) {
        final EntityPlayerMP sender = context.getServerHandler().field_147369_b;
        if (sender != null && sender.field_71070_bA instanceof ContainerArcaneTerraformer) {
            final ContainerArcaneTerraformer terraformer = (ContainerArcaneTerraformer)sender.field_71070_bA;
            if (!terraformer.getTile().isRunning()) {
                if (message.getComponentID() == 0) {
                    terraformer.getTile().setRadius(Math.max(Math.min(message.getSelectionValue(), 32), 1));
                }
                else if (message.getComponentID() == 1) {
                    terraformer.getTile().setCircle(message.getSelectionValue() != 0);
                }
                else if (!this.isSingleplayer()) {
                    ThaumicAugmentation.getLogger().info("Player {} ({}) kicked for protocol violation: invalid component ID", (Object)sender.func_70005_c_(), (Object)sender.func_146103_bH().getId());
                    context.getServerHandler().func_194028_b((ITextComponent)new TextComponentTranslation("thaumicaugmentation.text.network_kick", new Object[0]));
                }
            }
        }
        else if (sender != null && sender.field_71070_bA instanceof ContainerAutocaster) {
            final EntityAutocaster autocaster = ((ContainerAutocaster)sender.field_71070_bA).getEntity();
            switch (message.getComponentID()) {
                case 0: {
                    autocaster.setTargetAnimals(message.getSelectionValue() > 0);
                    break;
                }
                case 1: {
                    autocaster.setTargetMobs(message.getSelectionValue() > 0);
                    break;
                }
                case 2: {
                    autocaster.setTargetPlayers(message.getSelectionValue() > 0);
                    break;
                }
                case 3: {
                    autocaster.setTargetFriendly(message.getSelectionValue() > 0);
                    break;
                }
                case 4: {
                    autocaster.setRedstoneControl(message.getSelectionValue() > 0);
                    break;
                }
                default: {
                    if (!this.isSingleplayer()) {
                        ThaumicAugmentation.getLogger().info("Player {} ({}) kicked for protocol violation: invalid component ID", (Object)sender.func_70005_c_(), (Object)sender.func_146103_bH().getId());
                        context.getServerHandler().func_194028_b((ITextComponent)new TextComponentTranslation("thaumicaugmentation.text.network_kick", new Object[0]));
                        break;
                    }
                    break;
                }
            }
        }
        else if (!this.isSingleplayer()) {
            ThaumicAugmentation.getLogger().info("Player {} ({}) kicked for protocol violation: invalid container", (Object)sender.func_70005_c_(), (Object)sender.func_146103_bH().getId());
            context.getServerHandler().func_194028_b((ITextComponent)new TextComponentTranslation("thaumicaugmentation.text.network_kick", new Object[0]));
        }
    }
    
    @Override
    public void preInit() {
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
    }
    
    static {
        ServerProxy.invalidBoosts = (Cache<UUID, Integer>)CacheBuilder.newBuilder().concurrencyLevel(1).expireAfterAccess(5L, TimeUnit.MINUTES).build();
    }
}
