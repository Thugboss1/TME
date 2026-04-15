// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraft.nbt.NBTBase;
import java.util.Collection;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.storage.WorldSavedData;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockPistonMoving;
import net.minecraft.block.BlockPistonExtension;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.block.SoundType;
import java.util.HashSet;
import java.util.HashMap;
import net.minecraft.block.material.Material;
import gnu.trove.map.hash.TObjectIntHashMap;
import java.util.Set;
import java.util.UUID;
import java.util.Map;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.wand.IWandable;

public class BlockPistonRelay extends BlockMod implements IWandable, ILexiconable
{
    public final Map<UUID, DimWithPos> playerPositions;
    public final Map<DimWithPos, DimWithPos> mappedPositions;
    private final Set<DimWithPos> removeQueue;
    private final Set<DimWithPos> checkedCoords;
    private final TObjectIntHashMap<DimWithPos> coordsToCheck;
    
    public BlockPistonRelay() {
        super(Material.field_151572_C, "pistonRelay");
        this.playerPositions = new HashMap<UUID, DimWithPos>();
        this.mappedPositions = new HashMap<DimWithPos, DimWithPos>();
        this.removeQueue = new HashSet<DimWithPos>();
        this.checkedCoords = new HashSet<DimWithPos>();
        this.coordsToCheck = (TObjectIntHashMap<DimWithPos>)new TObjectIntHashMap(10, 0.5f, -1);
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185852_e);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public int quantityDropped(final IBlockState state, final int fortune, @Nonnull final Random random) {
        return 0;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public void func_180663_b(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        if (!world.field_72995_K) {
            this.mapCoords(world.field_73011_w.getDimension(), pos, 2);
        }
    }
    
    private void mapCoords(final int world, final BlockPos pos, final int time) {
        this.coordsToCheck.put((Object)new DimWithPos(world, pos), time);
    }
    
    private void decrCoords(final DimWithPos key) {
        final int time = this.getTimeInCoords(key);
        if (time <= 0) {
            this.removeQueue.add(key);
        }
        else {
            this.coordsToCheck.adjustValue((Object)key, -1);
        }
    }
    
    private int getTimeInCoords(final DimWithPos key) {
        return this.coordsToCheck.get((Object)key);
    }
    
    private Block getBlockAt(final DimWithPos key) {
        return this.getStateAt(key).func_177230_c();
    }
    
    private IBlockState getStateAt(final DimWithPos key) {
        final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null) {
            return Blocks.field_150350_a.func_176223_P();
        }
        return server.func_71218_a(key.dim).func_180495_p(key.blockPos);
    }
    
    @Override
    public boolean onUsedByWand(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side) {
        if (player == null || world.field_72995_K) {
            return false;
        }
        if (!player.func_70093_af()) {
            this.playerPositions.put(player.func_110124_au(), new DimWithPos(world.field_73011_w.getDimension(), pos));
            world.func_184133_a((EntityPlayer)null, pos, ModSounds.ding, SoundCategory.BLOCKS, 0.5f, 1.0f);
        }
        else {
            func_180635_a(world, pos, new ItemStack((Block)this));
            world.func_175698_g(pos);
            world.func_175718_b(2001, pos, Block.func_176210_f(this.func_176223_P()));
        }
        return true;
    }
    
    @SubscribeEvent
    public void onWorldLoad(final WorldEvent.Load event) {
        if (!event.getWorld().field_72995_K) {
            WorldData.get(event.getWorld());
        }
    }
    
    @SubscribeEvent
    public void onWorldUnload(final WorldEvent.Unload event) {
        if (!event.getWorld().field_72995_K) {
            WorldData.get(event.getWorld()).func_76185_a();
        }
    }
    
    @SubscribeEvent
    public void tickEnd(final TickEvent event) {
        if (event.type == TickEvent.Type.SERVER && event.phase == TickEvent.Phase.END) {
            for (final DimWithPos s : this.coordsToCheck.keySet()) {
                this.decrCoords(s);
                if (this.checkedCoords.contains(s)) {
                    continue;
                }
                final Block block = this.getBlockAt(s);
                if (block != Blocks.field_180384_M) {
                    continue;
                }
                final IBlockState state = this.getStateAt(s);
                final boolean sticky = BlockPistonExtension.EnumPistonType.STICKY == state.func_177229_b((IProperty)BlockPistonMoving.field_176425_b);
                final EnumFacing dir = (EnumFacing)state.func_177229_b((IProperty)BlockPistonMoving.field_176426_a);
                final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
                if (server == null || this.getTimeInCoords(s) != 0) {
                    continue;
                }
                final int worldId = s.dim;
                final int x = s.blockPos.func_177958_n();
                final int y = s.blockPos.func_177956_o();
                final int z = s.blockPos.func_177952_p();
                final BlockPos pos = s.blockPos;
                final World world = (World)server.func_71218_a(worldId);
                if (world.func_175623_d(pos.func_177972_a(dir))) {
                    world.func_175656_a(pos.func_177972_a(dir), ModBlocks.pistonRelay.func_176223_P());
                }
                else if (!world.field_72995_K) {
                    final ItemStack stack = new ItemStack(ModBlocks.pistonRelay);
                    world.func_72838_d((Entity)new EntityItem(world, (double)(x + dir.func_82601_c()), (double)(y + dir.func_96559_d()), (double)(z + dir.func_82599_e()), stack));
                }
                this.checkedCoords.add(s);
                final DimWithPos newPos = new DimWithPos(world.field_73011_w.getDimension(), pos.func_177972_a(dir));
                if (!this.mappedPositions.containsKey(s)) {
                    continue;
                }
                DimWithPos pos2 = this.mappedPositions.get(s);
                final int worldId2 = pos2.dim;
                final BlockPos pos3 = pos2.blockPos;
                final World world2 = (World)server.func_71218_a(worldId2);
                final IBlockState srcState = world2.func_180495_p(pos3);
                final TileEntity tile = world2.func_175625_s(pos3);
                final Material mat = srcState.func_185904_a();
                if (!sticky && tile == null && mat.func_186274_m() == EnumPushReaction.NORMAL && srcState.func_185887_b(world2, pos3) != -1.0f && !srcState.func_177230_c().isAir(srcState, (IBlockAccess)world2, pos3)) {
                    final Material destMat = world2.func_180495_p(pos3.func_177972_a(dir)).func_185904_a();
                    if (world2.func_175623_d(pos3.func_177972_a(dir)) || destMat.func_76222_j()) {
                        world2.func_175656_a(pos3, Blocks.field_150350_a.func_176223_P());
                        world2.func_180501_a(pos3.func_177972_a(dir), srcState, 3);
                        this.mappedPositions.put(s, new DimWithPos(world2.field_73011_w.getDimension(), pos3.func_177972_a(dir)));
                    }
                }
                pos2 = this.mappedPositions.get(s);
                this.mappedPositions.remove(s);
                this.mappedPositions.put(newPos, pos2);
                this.save(world2);
            }
        }
        for (final DimWithPos s : this.removeQueue) {
            this.coordsToCheck.remove((Object)s);
            this.checkedCoords.remove(s);
        }
        this.removeQueue.clear();
    }
    
    public void save(final World world) {
        final WorldData data = WorldData.get(world);
        if (data != null) {
            data.func_76185_a();
        }
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.pistonRelay;
    }
    
    public static class WorldData extends WorldSavedData
    {
        private static final String ID = "PistonRelayPairs";
        
        public WorldData(final String id) {
            super(id);
        }
        
        public void func_76184_a(@Nonnull final NBTTagCompound nbttagcompound) {
            ((BlockPistonRelay)ModBlocks.pistonRelay).mappedPositions.clear();
            final Collection<String> tags = nbttagcompound.func_150296_c();
            for (final String key : tags) {
                final NBTBase tag = nbttagcompound.func_74781_a(key);
                if (tag instanceof NBTTagString) {
                    final String value = ((NBTTagString)tag).func_150285_a_();
                    ((BlockPistonRelay)ModBlocks.pistonRelay).mappedPositions.put(DimWithPos.fromString(key), DimWithPos.fromString(value));
                }
            }
        }
        
        @Nonnull
        public NBTTagCompound func_189551_b(@Nonnull final NBTTagCompound nbttagcompound) {
            for (final DimWithPos s : ((BlockPistonRelay)ModBlocks.pistonRelay).mappedPositions.keySet()) {
                nbttagcompound.func_74778_a(s.toString(), ((BlockPistonRelay)ModBlocks.pistonRelay).mappedPositions.get(s).toString());
            }
            return nbttagcompound;
        }
        
        public static WorldData get(final World world) {
            if (world.func_175693_T() == null) {
                return null;
            }
            WorldData data = (WorldData)world.func_175693_T().func_75742_a((Class)WorldData.class, "PistonRelayPairs");
            if (data == null) {
                data = new WorldData("PistonRelayPairs");
                data.func_76185_a();
                world.func_175693_T().func_75745_a("PistonRelayPairs", (WorldSavedData)data);
            }
            return data;
        }
    }
    
    public static class DimWithPos
    {
        public final int dim;
        public final BlockPos blockPos;
        
        public DimWithPos(final int dim, final BlockPos pos) {
            this.dim = dim;
            this.blockPos = pos;
        }
        
        @Override
        public int hashCode() {
            return 31 * this.dim ^ this.blockPos.hashCode();
        }
        
        @Override
        public boolean equals(final Object o) {
            return o instanceof DimWithPos && this.dim == ((DimWithPos)o).dim && this.blockPos.equals((Object)((DimWithPos)o).blockPos);
        }
        
        @Override
        public String toString() {
            return this.dim + ":" + this.blockPos.func_177958_n() + ":" + this.blockPos.func_177956_o() + ":" + this.blockPos.func_177952_p();
        }
        
        public static DimWithPos fromString(final String s) {
            final String[] split = s.split(":");
            return new DimWithPos(Integer.parseInt(split[0]), new BlockPos(Integer.parseInt(split[1]), Integer.parseInt(split[2]), Integer.parseInt(split[3])));
        }
    }
}
