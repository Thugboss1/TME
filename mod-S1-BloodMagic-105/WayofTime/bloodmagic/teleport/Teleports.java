// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.teleport;

import java.util.Iterator;
import net.minecraft.server.management.PlayerList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.entity.EntityList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketEntityEffect;
import net.minecraft.potion.PotionEffect;
import net.minecraft.network.play.server.SPacketPlayerAbilities;
import net.minecraft.network.play.server.SPacketRespawn;
import net.minecraftforge.common.ForgeChunkManager;
import net.minecraft.util.math.ChunkPos;
import net.minecraftforge.fml.common.FMLCommonHandler;
import WayofTime.bloodmagic.core.data.SoulNetwork;
import net.minecraft.world.WorldServer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketUpdateHealth;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.eventhandler.Event;
import WayofTime.bloodmagic.event.TeleposeEvent;
import net.minecraftforge.common.MinecraftForge;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import java.util.UUID;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import WayofTime.bloodmagic.core.data.SoulTicket;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class Teleports
{
    public static SoulTicket ticket(final World world, final Entity entity, final int amount) {
        return new SoulTicket((ITextComponent)new TextComponentString("teleport|" + world.field_73011_w.getDimension() + "|" + entity.func_70005_c_() + "|" + entity.func_180425_c().func_177986_g()), amount);
    }
    
    public static class TeleportSameDim extends Teleport
    {
        private final boolean teleposer;
        
        public TeleportSameDim(final int x, final int y, final int z, final Entity entity, final UUID networkOwner, final boolean teleposer) {
            this(new BlockPos(x, y, z), entity, networkOwner, teleposer);
        }
        
        public TeleportSameDim(final BlockPos blockPos, final Entity entity, final UUID networkOwner, final boolean teleposer) {
            super(blockPos, entity, networkOwner);
            this.teleposer = teleposer;
        }
        
        @Override
        public void teleport() {
            if (this.entity != null) {
                final BlockPos targetTeleposer = new BlockPos(this.x, this.y, this.z);
                if (this.entity.field_71088_bW <= 0) {
                    this.entity.field_71088_bW = 10;
                    if (this.entity instanceof EntityPlayer) {
                        final SoulNetwork network = NetworkHelper.getSoulNetwork(this.networkOwner);
                        if (network.getCurrentEssence() < this.getTeleportCost()) {
                            return;
                        }
                        if (this.teleposer && MinecraftForge.EVENT_BUS.post((Event)new TeleposeEvent.Ent(this.entity, this.entity.func_130014_f_(), this.entity.func_180425_c(), this.entity.func_130014_f_(), targetTeleposer))) {
                            return;
                        }
                        final EntityPlayerMP player = (EntityPlayerMP)this.entity;
                        network.syphon(Teleports.ticket(this.entity.field_70170_p, (Entity)player, this.getTeleportCost()));
                        player.func_70634_a(this.x + 0.5, this.y + 0.5, this.z + 0.5);
                        player.func_130014_f_().func_72866_a((Entity)player, false);
                        player.field_71135_a.func_147359_a((Packet)new SPacketUpdateHealth(player.func_110143_aJ(), player.func_71024_bL().func_75116_a(), player.func_71024_bL().func_75115_e()));
                        player.func_130014_f_().func_184134_a((double)this.x, (double)this.y, (double)this.z, SoundEvents.field_187534_aX, SoundCategory.AMBIENT, 1.0f, 1.0f, false);
                        if (this.teleposer) {
                            MinecraftForge.EVENT_BUS.post((Event)new TeleposeEvent.Ent.Post(this.entity, this.entity.func_130014_f_(), this.entity.func_180425_c(), this.entity.func_130014_f_(), targetTeleposer));
                        }
                    }
                    else {
                        final SoulNetwork network = NetworkHelper.getSoulNetwork(this.networkOwner);
                        if (network.getCurrentEssence() < this.getTeleportCost() / 10) {
                            return;
                        }
                        if (this.teleposer && MinecraftForge.EVENT_BUS.post((Event)new TeleposeEvent.Ent(this.entity, this.entity.func_130014_f_(), this.entity.func_180425_c(), this.entity.func_130014_f_(), targetTeleposer))) {
                            return;
                        }
                        final WorldServer world = (WorldServer)this.entity.func_130014_f_();
                        network.syphon(Teleports.ticket((World)world, this.entity, this.getTeleportCost() / 10));
                        this.entity.func_70107_b(this.x + 0.5, this.y + 0.5, this.z + 0.5);
                        world.func_82742_i();
                        this.entity.func_130014_f_().func_184134_a((double)this.x, (double)this.y, (double)this.z, SoundEvents.field_187534_aX, SoundCategory.AMBIENT, 1.0f, 1.0f, false);
                        if (this.teleposer) {
                            MinecraftForge.EVENT_BUS.post((Event)new TeleposeEvent.Ent.Post(this.entity, this.entity.func_130014_f_(), this.entity.func_180425_c(), this.entity.func_130014_f_(), targetTeleposer));
                        }
                    }
                }
                else {
                    this.entity.field_71088_bW = 10;
                }
            }
        }
        
        @Override
        public int getTeleportCost() {
            return 1000;
        }
    }
    
    public static class TeleportToDim extends Teleport
    {
        private World oldWorld;
        private int newWorldID;
        private boolean teleposer;
        
        public TeleportToDim(final int x, final int y, final int z, final Entity entity, final UUID networkOwner, final World oldWorld, final int newWorld, final boolean teleposer) {
            this(new BlockPos(x, y, z), entity, networkOwner, oldWorld, newWorld, teleposer);
        }
        
        public TeleportToDim(final BlockPos blockPos, final Entity entity, final UUID networkOwner, final World oldWorld, final int newWorldID, final boolean teleposer) {
            super(blockPos, entity, networkOwner);
            this.oldWorld = oldWorld;
            this.newWorldID = newWorldID;
            this.teleposer = teleposer;
        }
        
        @Override
        public void teleport() {
            if (this.entity != null) {
                if (this.entity.field_71088_bW <= 0) {
                    this.entity.field_71088_bW = 10;
                    final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
                    final WorldServer oldWorldServer = server.func_71218_a(this.entity.field_71093_bK);
                    final WorldServer newWorldServer = server.func_71218_a(this.newWorldID);
                    final BlockPos targetTeleposer = new BlockPos(this.x, this.y, this.z);
                    final ChunkPos teleposerChunk = new ChunkPos(targetTeleposer);
                    final ForgeChunkManager.Ticket chunkTicket = ForgeChunkManager.requestTicket((Object)"bloodmagic", (World)newWorldServer, ForgeChunkManager.Type.NORMAL);
                    ForgeChunkManager.forceChunk(chunkTicket, teleposerChunk);
                    if (this.entity instanceof EntityPlayer) {
                        final EntityPlayerMP player = (EntityPlayerMP)this.entity;
                        if (!player.func_130014_f_().field_72995_K) {
                            final SoulNetwork network = NetworkHelper.getSoulNetwork(this.networkOwner);
                            if (network.getCurrentEssence() < this.getTeleportCost()) {
                                ForgeChunkManager.releaseTicket(chunkTicket);
                                return;
                            }
                            if (this.teleposer && MinecraftForge.EVENT_BUS.post((Event)new TeleposeEvent.Ent(this.entity, this.entity.func_130014_f_(), this.entity.func_180425_c(), (World)newWorldServer, targetTeleposer))) {
                                ForgeChunkManager.releaseTicket(chunkTicket);
                                return;
                            }
                            network.syphon(Teleports.ticket(this.oldWorld, (Entity)player, this.getTeleportCost()));
                            final PlayerList playerList = server.func_184103_al();
                            player.field_71093_bK = this.newWorldID;
                            player.field_71135_a.func_147359_a((Packet)new SPacketRespawn(player.field_71093_bK, newWorldServer.func_175659_aa(), newWorldServer.func_72912_H().func_76067_t(), player.field_71134_c.func_73081_b()));
                            playerList.func_187243_f(player);
                            oldWorldServer.func_72973_f((Entity)player);
                            player.field_70128_L = false;
                            player.func_70012_b(this.x + 0.5, this.y + 0.5, this.z + 0.5, player.field_70177_z, player.field_70125_A);
                            player.field_71135_a.func_147364_a(this.x + 0.5, this.y + 0.5, this.z + 0.5, player.field_70177_z, player.field_70125_A);
                            newWorldServer.func_72838_d((Entity)player);
                            newWorldServer.func_72866_a((Entity)player, false);
                            player.func_70029_a((World)newWorldServer);
                            playerList.func_72375_a(player, oldWorldServer);
                            player.field_71135_a.func_147364_a(this.x + 0.5, this.y + 0.5, this.z + 0.5, player.field_70177_z, player.field_70125_A);
                            player.field_71134_c.func_73080_a(newWorldServer);
                            player.field_71135_a.func_147359_a((Packet)new SPacketPlayerAbilities(player.field_71075_bZ));
                            playerList.func_72354_b(player, newWorldServer);
                            playerList.func_72385_f(player);
                            for (final PotionEffect potioneffect : player.func_70651_bq()) {
                                player.field_71135_a.func_147359_a((Packet)new SPacketEntityEffect(player.func_145782_y(), potioneffect));
                            }
                            FMLCommonHandler.instance().firePlayerChangedDimensionEvent((EntityPlayer)player, this.entity.field_71093_bK, this.newWorldID);
                            player.func_70012_b(this.x + 0.5, this.y + 0.5, this.z + 0.5, player.field_70177_z, player.field_70125_A);
                            if (this.teleposer) {
                                MinecraftForge.EVENT_BUS.post((Event)new TeleposeEvent.Ent.Post(this.entity, this.entity.func_130014_f_(), this.entity.func_180425_c(), (World)newWorldServer, targetTeleposer));
                            }
                        }
                    }
                    else if (!this.entity.func_130014_f_().field_72995_K) {
                        final SoulNetwork network2 = NetworkHelper.getSoulNetwork(this.networkOwner);
                        if (network2.getCurrentEssence() < this.getTeleportCost() / 10) {
                            return;
                        }
                        if (this.teleposer && MinecraftForge.EVENT_BUS.post((Event)new TeleposeEvent.Ent(this.entity, this.entity.func_130014_f_(), this.entity.func_180425_c(), (World)newWorldServer, targetTeleposer))) {
                            return;
                        }
                        network2.syphon(Teleports.ticket(this.oldWorld, this.entity, this.getTeleportCost() / 10));
                        final NBTTagCompound tag = new NBTTagCompound();
                        this.entity.func_70039_c(tag);
                        this.entity.func_70106_y();
                        this.oldWorld.func_184134_a(this.entity.field_70165_t, this.entity.field_70163_u, this.entity.field_70161_v, SoundEvents.field_187534_aX, SoundCategory.AMBIENT, 1.0f, 1.0f, false);
                        final Entity teleportedEntity = EntityList.func_75615_a(tag, (World)newWorldServer);
                        if (teleportedEntity != null) {
                            teleportedEntity.func_70012_b(this.x + 0.5, this.y + 0.5, this.z + 0.5, this.entity.field_70177_z, this.entity.field_70125_A);
                            teleportedEntity.field_98038_p = true;
                            newWorldServer.func_72838_d(teleportedEntity);
                            teleportedEntity.func_70029_a((World)newWorldServer);
                        }
                        oldWorldServer.func_82742_i();
                        newWorldServer.func_82742_i();
                        if (this.teleposer) {
                            MinecraftForge.EVENT_BUS.post((Event)new TeleposeEvent.Ent.Post(this.entity, this.entity.func_130014_f_(), this.entity.func_180425_c(), (World)newWorldServer, targetTeleposer));
                        }
                    }
                    newWorldServer.func_184134_a((double)this.x, (double)this.y, (double)this.z, SoundEvents.field_187534_aX, SoundCategory.AMBIENT, 1.0f, 1.0f, false);
                    ForgeChunkManager.releaseTicket(chunkTicket);
                }
                else {
                    this.entity.field_71088_bW = 10;
                }
            }
        }
        
        @Override
        public int getTeleportCost() {
            return 10000;
        }
        
        public World getOldWorld() {
            return this.oldWorld;
        }
        
        public int getNewWorldID() {
            return this.newWorldID;
        }
        
        public boolean isTeleposer() {
            return this.teleposer;
        }
    }
}
