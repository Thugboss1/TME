// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.dimensions;

import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.event.world.GetCollisionBoxesEvent;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.init.Items;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.FlatLayerInfo;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.Biome;
import net.minecraft.init.Biomes;
import net.minecraft.world.gen.FlatGeneratorInfo;
import com.rwtema.extrautils2.compatibility.ChunkProviderFlatCompat;
import net.minecraft.world.World;
import net.minecraft.server.MinecraftServer;
import javax.annotation.Nonnull;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.WorldType;

public class WorldWall extends WorldType
{
    public static final String TAG_SPAWN_ITEMS = "xu_wall_spawned";
    public static boolean giveSpawnItems;
    private final AxisAlignedBB BOUNDS;
    
    public WorldWall() {
        super("xu_wall");
        this.BOUNDS = new AxisAlignedBB(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, 0.0, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public int getSpawnFuzz(@Nonnull final WorldServer world, final MinecraftServer server) {
        return 0;
    }
    
    @Nonnull
    public ChunkProviderFlatCompat getChunkGenerator(@Nonnull final World world, final String generatorOptions) {
        final FlatGeneratorInfo voidGenerator = new FlatGeneratorInfo();
        voidGenerator.func_82647_a(Biome.func_185362_a(Biomes.field_76772_c));
        voidGenerator.func_82650_c().add(new FlatLayerInfo(1, Blocks.field_150350_a));
        voidGenerator.func_82645_d();
        final FlatGeneratorInfo altflatgeneratorinfo = new FlatGeneratorInfo();
        altflatgeneratorinfo.func_82647_a(Biome.func_185362_a(Biomes.field_76772_c));
        altflatgeneratorinfo.func_82650_c().add(new FlatLayerInfo(3, 256, Blocks.field_150357_h, 0));
        altflatgeneratorinfo.func_82645_d();
        final ChunkProviderFlatCompat wallGenerator = new ChunkProviderFlatCompat(world, world.func_72905_C(), false, altflatgeneratorinfo.toString());
        return new ChunkProviderFlatCompat(world, world.func_72905_C(), false, voidGenerator.toString()) {
            @Nonnull
            public Chunk func_185932_a(final int x, final int z) {
                Chunk chunk;
                if (x == -1 || x == -2) {
                    chunk = wallGenerator.func_185932_a(x, z);
                    chunk.func_177446_d(true);
                }
                else {
                    chunk = super.func_185932_a(x, z);
                    if (x <= 0) {
                        chunk.func_177446_d(true);
                    }
                }
                return chunk;
            }
        };
    }
    
    @SubscribeEvent
    public void onSpawn(final WorldEvent.CreateSpawnPosition event) {
        final World world = event.getWorld();
        if (world.func_175624_G() != this) {
            return;
        }
        final BlockPos spawnPoint = new BlockPos(0, 64, 0);
        world.func_175656_a(spawnPoint, Blocks.field_150357_h.func_176223_P());
        for (int i = 1; i <= 3; ++i) {
            world.func_175656_a(spawnPoint.func_177981_b(i), Blocks.field_150350_a.func_176223_P());
        }
        world.func_72912_H().func_176143_a(spawnPoint);
        event.setCanceled(true);
    }
    
    @SubscribeEvent
    public void onPlayerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        final World world = event.player.func_130014_f_();
        if (WorldWall.giveSpawnItems && world.func_175624_G() == this) {
            final NBTTagCompound data = NBTHelper.getOrCreatePersistentTag(event.player);
            if (!data.func_74767_n("xu_wall_spawned")) {
                ItemHandlerHelper.giveItemToPlayer(event.player, new ItemStack((Block)Blocks.field_150349_c, 16));
                ItemHandlerHelper.giveItemToPlayer(event.player, new ItemStack(Blocks.field_150345_g, 1, 0));
                ItemHandlerHelper.giveItemToPlayer(event.player, new ItemStack(Items.field_151100_aR, 64, EnumDyeColor.WHITE.func_176767_b()));
                ItemHandlerHelper.giveItemToPlayer(event.player, new ItemStack(Items.field_151129_at));
                ItemHandlerHelper.giveItemToPlayer(event.player, new ItemStack(Blocks.field_150432_aD));
                data.func_74757_a("xu_wall_spawned", true);
            }
        }
    }
    
    @SubscribeEvent
    public void onPlayerTeleport(final EnderTeleportEvent event) {
        if (event.getTargetX() < 0.0) {
            final EntityLivingBase entityLiving = event.getEntityLiving();
            if (entityLiving.field_70170_p.func_175624_G() == this && entityLiving.field_70165_t >= event.getTargetX()) {
                event.setCanceled(true);
            }
        }
    }
    
    @SubscribeEvent
    public void onPlayerTransport(final PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.toDim != 0) {
            return;
        }
        final World world = event.player.field_70170_p;
        if (world.func_175624_G() != this) {
            return;
        }
        if (event.player.field_70165_t >= 0.0) {
            return;
        }
        if (event.player instanceof EntityPlayerMP) {
            final EntityPlayerMP player = (EntityPlayerMP)event.player;
            player.field_71135_a.func_147364_a(0.5, player.field_70163_u, player.field_70161_v, player.field_70177_z, player.field_70125_A);
        }
    }
    
    @SubscribeEvent
    public void onCollision(final GetCollisionBoxesEvent event) {
        if (event.getWorld().func_175624_G() != this) {
            return;
        }
        if (event.getWorld().field_73011_w.getDimension() != 0) {
            return;
        }
        final AxisAlignedBB aabb = event.getAabb();
        if (this.BOUNDS.func_72326_a(aabb)) {
            event.getCollisionBoxesList().add(this.BOUNDS);
            for (int i = -1; i <= 2; ++i) {
                final int x2 = (int)Math.ceil(aabb.field_72340_a) - i;
                if (x2 < 0) {
                    final AxisAlignedBB bb = new AxisAlignedBB(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, (double)x2, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY);
                    if (bb.func_72326_a(aabb)) {
                        event.getCollisionBoxesList().add(bb);
                    }
                }
            }
        }
    }
}
