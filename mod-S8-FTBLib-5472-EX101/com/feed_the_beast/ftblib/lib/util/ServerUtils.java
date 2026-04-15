// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import java.util.UUID;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.WorldEntitySpawner;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Iterator;
import java.util.HashSet;
import net.minecraft.command.ICommand;
import java.util.Collection;
import net.minecraftforge.fml.common.FMLCommonHandler;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.DimensionType;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.DimensionManager;
import com.mojang.authlib.GameProfile;

public class ServerUtils
{
    public static final GameProfile FAKE_PLAYER_PROFILE;
    
    public static double getMovementFactor(final int dim) {
        switch (dim) {
            case 0:
            case 1: {
                return 1.0;
            }
            case -1: {
                return 8.0;
            }
            default: {
                final WorldServer w = DimensionManager.getWorld(dim);
                return (w == null) ? 1.0 : w.field_73011_w.getMovementFactor();
            }
        }
    }
    
    public static ITextComponent getDimensionName(final int dim) {
        switch (dim) {
            case 0: {
                return (ITextComponent)new TextComponentTranslation("createWorld.customize.preset.overworld", new Object[0]);
            }
            case -1: {
                return (ITextComponent)new TextComponentTranslation("advancements.nether.root.title", new Object[0]);
            }
            case 1: {
                return (ITextComponent)new TextComponentTranslation("advancements.end.root.title", new Object[0]);
            }
            default: {
                for (final DimensionType type : DimensionType.values()) {
                    if (type.func_186068_a() == dim) {
                        return (ITextComponent)new TextComponentString(type.func_186065_b());
                    }
                }
                return (ITextComponent)new TextComponentString("dim_" + dim);
            }
        }
    }
    
    public static ITextComponent getDimensionName(final DimensionType type) {
        switch (type) {
            case OVERWORLD: {
                return (ITextComponent)new TextComponentTranslation("createWorld.customize.preset.overworld", new Object[0]);
            }
            case NETHER: {
                return (ITextComponent)new TextComponentTranslation("advancements.nether.root.title", new Object[0]);
            }
            case THE_END: {
                return (ITextComponent)new TextComponentTranslation("advancements.end.root.title", new Object[0]);
            }
            default: {
                return (ITextComponent)new TextComponentString(type.func_186065_b());
            }
        }
    }
    
    public static boolean isVanillaClient(final ICommandSender sender) {
        if (sender instanceof EntityPlayerMP) {
            final NetHandlerPlayServer connection = ((EntityPlayerMP)sender).field_71135_a;
            return connection != null && !(boolean)connection.field_147371_a.channel().attr(NetworkRegistry.FML_MARKER).get();
        }
        return false;
    }
    
    public static boolean isFake(final EntityPlayerMP player) {
        return player.field_71135_a == null || player instanceof FakePlayer;
    }
    
    public static boolean isOP(@Nullable MinecraftServer server, @Nullable final GameProfile profile) {
        if (profile == null || profile.getId() == null || profile.getName() == null) {
            return false;
        }
        if (server == null) {
            server = FMLCommonHandler.instance().getMinecraftServerInstance();
            if (server == null) {
                return false;
            }
        }
        return server.func_184103_al().func_152596_g(profile);
    }
    
    public static boolean isOP(final EntityPlayerMP player) {
        return isOP(player.field_71133_b, player.func_146103_bH());
    }
    
    public static Collection<ICommand> getAllCommands(final MinecraftServer server, final ICommandSender sender) {
        final Collection<ICommand> commands = new HashSet<ICommand>();
        for (final ICommand c : server.func_71187_D().func_71555_a().values()) {
            if (c.func_184882_a(server, sender)) {
                commands.add(c);
            }
        }
        return commands;
    }
    
    public static SpawnType canMobSpawn(final World world, final BlockPos pos) {
        if (pos.func_177956_o() < 0 || pos.func_177956_o() >= 256) {
            return SpawnType.CANT_SPAWN;
        }
        final Chunk chunk = world.func_175726_f(pos);
        if (!WorldEntitySpawner.func_180267_a(EntityLiving.SpawnPlacementType.ON_GROUND, world, pos) || chunk.func_177413_a(EnumSkyBlock.BLOCK, pos) >= 8) {
            return SpawnType.CANT_SPAWN;
        }
        final AxisAlignedBB aabb = new AxisAlignedBB(pos.func_177958_n() + 0.2, pos.func_177956_o() + 0.01, pos.func_177952_p() + 0.2, pos.func_177958_n() + 0.8, pos.func_177956_o() + 1.8, pos.func_177952_p() + 0.8);
        if (!world.func_72855_b(aabb) || world.func_72953_d(aabb)) {
            return SpawnType.CANT_SPAWN;
        }
        return (chunk.func_177413_a(EnumSkyBlock.SKY, pos) >= 8) ? SpawnType.ONLY_AT_NIGHT : SpawnType.ALWAYS_SPAWNS;
    }
    
    @Nullable
    public static Entity getEntityByUUID(final World world, final UUID uuid) {
        for (final Entity e : world.field_72996_f) {
            if (e.func_110124_au().equals(uuid)) {
                return e;
            }
        }
        return null;
    }
    
    public static void notify(final MinecraftServer server, @Nullable final EntityPlayer player, final ITextComponent component) {
        if (player == null) {
            for (final EntityPlayer player2 : server.func_184103_al().func_181057_v()) {
                player2.func_146105_b(component, true);
            }
        }
        else {
            player.func_146105_b(component, true);
        }
    }
    
    public static boolean isFirstLogin(final EntityPlayer player, final String key) {
        if (!NBTUtils.getPersistedData(player, false).func_74767_n(key)) {
            NBTUtils.getPersistedData(player, true).func_74757_a(key, true);
            return true;
        }
        return false;
    }
    
    static {
        FAKE_PLAYER_PROFILE = new GameProfile(StringUtils.fromString("069be1413c1b45c3b3b160d3f9fcd236"), "FakeForgePlayer");
    }
    
    public enum SpawnType
    {
        CANT_SPAWN, 
        ALWAYS_SPAWNS, 
        ONLY_AT_NIGHT;
    }
}
