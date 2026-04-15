// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import noppes.npcs.util.LRUHashMap;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.api.INbt;
import net.minecraftforge.fluids.BlockFluidBase;
import noppes.npcs.blocks.BlockScriptedDoor;
import noppes.npcs.blocks.BlockScripted;
import noppes.npcs.api.CustomNPCsException;
import noppes.npcs.api.IContainer;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import noppes.npcs.api.IPos;
import net.minecraft.world.WorldServer;
import noppes.npcs.api.NpcAPI;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import noppes.npcs.api.entity.data.IData;
import noppes.npcs.blocks.tiles.TileNpcEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import noppes.npcs.api.IWorld;
import java.util.Map;
import noppes.npcs.api.block.IBlock;

public class BlockWrapper implements IBlock
{
    private static final Map<String, BlockWrapper> blockCache;
    protected final IWorld world;
    protected final Block block;
    protected final BlockPos pos;
    protected final BlockPosWrapper bPos;
    protected TileEntity tile;
    protected TileNpcEntity storage;
    private final IData tempdata;
    private final IData storeddata;
    
    protected BlockWrapper(final World world, final Block block, final BlockPos pos) {
        this.tempdata = new IData() {
            @Override
            public void remove(final String key) {
                if (BlockWrapper.this.storage == null) {
                    return;
                }
                BlockWrapper.this.storage.tempData.remove(key);
            }
            
            @Override
            public void put(final String key, final Object value) {
                if (BlockWrapper.this.storage == null) {
                    return;
                }
                BlockWrapper.this.storage.tempData.put(key, value);
            }
            
            @Override
            public boolean has(final String key) {
                return BlockWrapper.this.storage != null && BlockWrapper.this.storage.tempData.containsKey(key);
            }
            
            @Override
            public Object get(final String key) {
                if (BlockWrapper.this.storage == null) {
                    return null;
                }
                return BlockWrapper.this.storage.tempData.get(key);
            }
            
            @Override
            public void clear() {
                if (BlockWrapper.this.storage == null) {
                    return;
                }
                BlockWrapper.this.storage.tempData.clear();
            }
            
            @Override
            public String[] getKeys() {
                return BlockWrapper.this.storage.tempData.keySet().toArray(new String[BlockWrapper.this.storage.tempData.size()]);
            }
        };
        this.storeddata = new IData() {
            @Override
            public void put(final String key, final Object value) {
                final NBTTagCompound compound = this.getNBT();
                if (compound == null) {
                    return;
                }
                if (value instanceof Number) {
                    compound.func_74780_a(key, ((Number)value).doubleValue());
                }
                else if (value instanceof String) {
                    compound.func_74778_a(key, (String)value);
                }
            }
            
            @Override
            public Object get(final String key) {
                final NBTTagCompound compound = this.getNBT();
                if (compound == null) {
                    return null;
                }
                if (!compound.func_74764_b(key)) {
                    return null;
                }
                final NBTBase base = compound.func_74781_a(key);
                if (base instanceof NBTPrimitive) {
                    return ((NBTPrimitive)base).func_150286_g();
                }
                return ((NBTTagString)base).func_150285_a_();
            }
            
            @Override
            public void remove(final String key) {
                final NBTTagCompound compound = this.getNBT();
                if (compound == null) {
                    return;
                }
                compound.func_82580_o(key);
            }
            
            @Override
            public boolean has(final String key) {
                final NBTTagCompound compound = this.getNBT();
                return compound != null && compound.func_74764_b(key);
            }
            
            @Override
            public void clear() {
                if (BlockWrapper.this.tile == null) {
                    return;
                }
                BlockWrapper.this.tile.getTileData().func_74782_a("CustomNPCsData", (NBTBase)new NBTTagCompound());
            }
            
            private NBTTagCompound getNBT() {
                if (BlockWrapper.this.tile == null) {
                    return null;
                }
                final NBTTagCompound compound = BlockWrapper.this.tile.getTileData().func_74775_l("CustomNPCsData");
                if (compound.func_82582_d() && !BlockWrapper.this.tile.getTileData().func_74764_b("CustomNPCsData")) {
                    BlockWrapper.this.tile.getTileData().func_74782_a("CustomNPCsData", (NBTBase)compound);
                }
                return compound;
            }
            
            @Override
            public String[] getKeys() {
                final NBTTagCompound compound = this.getNBT();
                if (compound == null) {
                    return new String[0];
                }
                return compound.func_150296_c().toArray(new String[compound.func_150296_c().size()]);
            }
        };
        this.world = NpcAPI.Instance().getIWorld((WorldServer)world);
        this.block = block;
        this.pos = pos;
        this.bPos = new BlockPosWrapper(pos);
        this.setTile(world.func_175625_s(pos));
    }
    
    @Override
    public int getX() {
        return this.pos.func_177958_n();
    }
    
    @Override
    public int getY() {
        return this.pos.func_177956_o();
    }
    
    @Override
    public int getZ() {
        return this.pos.func_177952_p();
    }
    
    @Override
    public IPos getPos() {
        return this.bPos;
    }
    
    @Override
    public int getMetadata() {
        return this.block.func_176201_c(this.world.getMCWorld().func_180495_p(this.pos));
    }
    
    @Override
    public void setMetadata(final int i) {
        this.world.getMCWorld().func_180501_a(this.pos, this.block.func_176203_a(i), 3);
    }
    
    @Override
    public void remove() {
        this.world.getMCWorld().func_175698_g(this.pos);
    }
    
    @Override
    public boolean isRemoved() {
        final IBlockState state = this.world.getMCWorld().func_180495_p(this.pos);
        return state == null || state.func_177230_c() != this.block;
    }
    
    @Override
    public boolean isAir() {
        return this.block.isAir(this.world.getMCWorld().func_180495_p(this.pos), (IBlockAccess)this.world.getMCWorld(), this.pos);
    }
    
    @Override
    public BlockWrapper setBlock(final String name) {
        final Block block = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation(name));
        if (block == null) {
            return this;
        }
        this.world.getMCWorld().func_175656_a(this.pos, block.func_176223_P());
        return new BlockWrapper((World)this.world.getMCWorld(), block, this.pos);
    }
    
    @Override
    public BlockWrapper setBlock(final IBlock block) {
        this.world.getMCWorld().func_175656_a(this.pos, block.getMCBlock().func_176223_P());
        return new BlockWrapper((World)this.world.getMCWorld(), block.getMCBlock(), this.pos);
    }
    
    @Override
    public boolean isContainer() {
        return this.tile != null && this.tile instanceof IInventory && ((IInventory)this.tile).func_70302_i_() > 0;
    }
    
    @Override
    public IContainer getContainer() {
        if (!this.isContainer()) {
            throw new CustomNPCsException("This block is not a container", new Object[0]);
        }
        return NpcAPI.Instance().getIContainer((IInventory)this.tile);
    }
    
    @Override
    public IData getTempdata() {
        return this.tempdata;
    }
    
    @Override
    public IData getStoreddata() {
        return this.storeddata;
    }
    
    @Override
    public String getName() {
        return Block.field_149771_c.func_177774_c((Object)this.block) + "";
    }
    
    @Override
    public String getDisplayName() {
        if (this.tile == null) {
            return this.getName();
        }
        return this.tile.func_145748_c_().func_150260_c();
    }
    
    @Override
    public IWorld getWorld() {
        return this.world;
    }
    
    @Override
    public Block getMCBlock() {
        return this.block;
    }
    
    @Deprecated
    public static IBlock createNew(final World world, final BlockPos pos, final IBlockState state) {
        final Block block = state.func_177230_c();
        final String key = state.toString() + pos.toString();
        BlockWrapper b = BlockWrapper.blockCache.get(key);
        if (b != null) {
            b.setTile(world.func_175625_s(pos));
            return b;
        }
        if (block instanceof BlockScripted) {
            b = new BlockScriptedWrapper(world, block, pos);
        }
        else if (block instanceof BlockScriptedDoor) {
            b = new BlockScriptedDoorWrapper(world, block, pos);
        }
        else if (block instanceof BlockFluidBase) {
            b = new BlockFluidContainerWrapper(world, block, pos);
        }
        else {
            b = new BlockWrapper(world, block, pos);
        }
        BlockWrapper.blockCache.put(key, b);
        return b;
    }
    
    public static void clearCache() {
        BlockWrapper.blockCache.clear();
    }
    
    @Override
    public boolean hasTileEntity() {
        return this.tile != null;
    }
    
    protected void setTile(final TileEntity tile) {
        this.tile = tile;
        if (tile instanceof TileNpcEntity) {
            this.storage = (TileNpcEntity)tile;
        }
    }
    
    @Override
    public INbt getTileEntityNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        this.tile.func_189515_b(compound);
        return NpcAPI.Instance().getINbt(compound);
    }
    
    @Override
    public void setTileEntityNBT(final INbt nbt) {
        this.tile.func_145839_a(nbt.getMCNBT());
        this.tile.func_70296_d();
        final IBlockState state = this.world.getMCWorld().func_180495_p(this.pos);
        this.world.getMCWorld().func_184138_a(this.pos, state, state, 3);
    }
    
    @Override
    public TileEntity getMCTileEntity() {
        return this.tile;
    }
    
    @Override
    public IBlockState getMCBlockState() {
        return this.world.getMCWorld().func_180495_p(this.pos);
    }
    
    @Override
    public void blockEvent(final int type, final int data) {
        this.world.getMCWorld().func_175641_c(this.pos, this.getMCBlock(), type, data);
    }
    
    @Override
    public void interact(final int side) {
        final EntityPlayer player = (EntityPlayer)EntityNPCInterface.GenericPlayer;
        final World w = (World)this.world.getMCWorld();
        player.func_70029_a(w);
        player.func_70107_b((double)this.pos.func_177958_n(), (double)this.pos.func_177956_o(), (double)this.pos.func_177952_p());
        this.block.func_180639_a(w, this.pos, w.func_180495_p(this.pos), (EntityPlayer)EntityNPCInterface.CommandPlayer, EnumHand.MAIN_HAND, EnumFacing.func_82600_a(side), 0.0f, 0.0f, 0.0f);
    }
    
    static {
        blockCache = new LRUHashMap<String, BlockWrapper>(400);
    }
}
