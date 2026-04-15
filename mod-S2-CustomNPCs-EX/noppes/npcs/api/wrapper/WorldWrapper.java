// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import java.util.HashMap;
import noppes.npcs.Server;
import noppes.npcs.constants.EnumPacketClient;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import noppes.npcs.api.IScoreboard;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import noppes.npcs.api.item.IItemStack;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.block.Block;
import noppes.npcs.api.block.IBlock;
import net.minecraft.entity.passive.EntityVillager;
import noppes.npcs.controllers.PixelmonHelper;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityThrowable;
import noppes.npcs.entity.EntityProjectile;
import net.minecraft.entity.item.EntityItem;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.api.entity.IPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.EntityList;
import noppes.npcs.api.INbt;
import noppes.npcs.api.CustomNPCsException;
import java.util.UUID;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.EntitySelectors;
import java.util.Iterator;
import java.util.List;
import noppes.npcs.api.NpcAPI;
import net.minecraft.entity.Entity;
import java.util.ArrayList;
import net.minecraft.util.math.AxisAlignedBB;
import noppes.npcs.api.IPos;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.api.entity.IEntity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.controllers.ScriptController;
import net.minecraft.world.World;
import noppes.npcs.api.entity.data.IData;
import noppes.npcs.api.IDimension;
import net.minecraft.world.WorldServer;
import java.util.Map;
import noppes.npcs.api.IWorld;

public class WorldWrapper implements IWorld
{
    public static Map<String, Object> tempData;
    public WorldServer world;
    public IDimension dimension;
    private IData tempdata;
    private IData storeddata;
    
    private WorldWrapper(final World world) {
        this.tempdata = new IData() {
            @Override
            public void put(final String key, final Object value) {
                WorldWrapper.tempData.put(key, value);
            }
            
            @Override
            public Object get(final String key) {
                return WorldWrapper.tempData.get(key);
            }
            
            @Override
            public void remove(final String key) {
                WorldWrapper.tempData.remove(key);
            }
            
            @Override
            public boolean has(final String key) {
                return WorldWrapper.tempData.containsKey(key);
            }
            
            @Override
            public void clear() {
                WorldWrapper.tempData.clear();
            }
            
            @Override
            public String[] getKeys() {
                return WorldWrapper.tempData.keySet().toArray(new String[WorldWrapper.tempData.size()]);
            }
        };
        this.storeddata = new IData() {
            @Override
            public void put(final String key, final Object value) {
                final NBTTagCompound compound = ScriptController.Instance.compound;
                if (value instanceof Number) {
                    compound.func_74780_a(key, ((Number)value).doubleValue());
                }
                else if (value instanceof String) {
                    compound.func_74778_a(key, (String)value);
                }
                ScriptController.Instance.shouldSave = true;
            }
            
            @Override
            public Object get(final String key) {
                final NBTTagCompound compound = ScriptController.Instance.compound;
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
                ScriptController.Instance.compound.func_82580_o(key);
                ScriptController.Instance.shouldSave = true;
            }
            
            @Override
            public boolean has(final String key) {
                return ScriptController.Instance.compound.func_74764_b(key);
            }
            
            @Override
            public void clear() {
                ScriptController.Instance.compound = new NBTTagCompound();
                ScriptController.Instance.shouldSave = true;
            }
            
            @Override
            public String[] getKeys() {
                return ScriptController.Instance.compound.func_150296_c().toArray(new String[ScriptController.Instance.compound.func_150296_c().size()]);
            }
        };
        this.world = (WorldServer)world;
        this.dimension = new DimensionWrapper(world.field_73011_w.getDimension(), world.field_73011_w.func_186058_p());
    }
    
    @Override
    public WorldServer getMCWorld() {
        return this.world;
    }
    
    @Override
    public IEntity[] getNearbyEntities(final int x, final int y, final int z, final int range, final int type) {
        return this.getNearbyEntities(new BlockPosWrapper(new BlockPos(x, y, z)), range, type);
    }
    
    @Override
    public IEntity[] getNearbyEntities(final IPos pos, final int range, final int type) {
        final AxisAlignedBB bb = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0).func_186670_a(pos.getMCBlockPos()).func_72314_b((double)range, (double)range, (double)range);
        final List<Entity> entities = this.world.func_72872_a(this.getClassForType(type), bb);
        final List<IEntity> list = new ArrayList<IEntity>();
        for (final Entity living : entities) {
            list.add(NpcAPI.Instance().getIEntity(living));
        }
        return list.toArray(new IEntity[list.size()]);
    }
    
    @Override
    public IEntity[] getAllEntities(final int type) {
        final List<Entity> entities = this.world.func_175644_a(this.getClassForType(type), EntitySelectors.field_180132_d);
        final List<IEntity> list = new ArrayList<IEntity>();
        for (final Entity living : entities) {
            list.add(NpcAPI.Instance().getIEntity(living));
        }
        return list.toArray(new IEntity[list.size()]);
    }
    
    @Override
    public IEntity getClosestEntity(final int x, final int y, final int z, final int range, final int type) {
        return this.getClosestEntity(new BlockPosWrapper(new BlockPos(x, y, z)), range, type);
    }
    
    @Override
    public IEntity getClosestEntity(final IPos pos, final int range, final int type) {
        final AxisAlignedBB bb = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0).func_186670_a(pos.getMCBlockPos()).func_72314_b((double)range, (double)range, (double)range);
        final List<Entity> entities = this.world.func_72872_a(this.getClassForType(type), bb);
        double distance = range * range * range;
        Entity entity = null;
        for (final Entity e : entities) {
            final double r = pos.getMCBlockPos().func_177951_i((Vec3i)e.func_180425_c());
            if (entity == null) {
                distance = r;
                entity = e;
            }
            else {
                if (r >= distance) {
                    continue;
                }
                distance = r;
                entity = e;
            }
        }
        return NpcAPI.Instance().getIEntity(entity);
    }
    
    @Override
    public IEntity getEntity(final String uuid) {
        try {
            final UUID id = UUID.fromString(uuid);
            Entity e = this.world.func_175733_a(id);
            if (e == null) {
                e = (Entity)this.world.func_152378_a(id);
            }
            if (e == null) {
                return null;
            }
            return NpcAPI.Instance().getIEntity(e);
        }
        catch (final Exception e2) {
            throw new CustomNPCsException("Given uuid was invalid " + uuid, new Object[0]);
        }
    }
    
    @Override
    public IEntity createEntityFromNBT(final INbt nbt) {
        final Entity entity = EntityList.func_75615_a(nbt.getMCNBT(), (World)this.world);
        if (entity == null) {
            throw new CustomNPCsException("Failed to create an entity from given NBT", new Object[0]);
        }
        return NpcAPI.Instance().getIEntity(entity);
    }
    
    @Override
    public IEntity createEntity(final String id) {
        final ResourceLocation resource = new ResourceLocation(id);
        final Entity entity = EntityList.func_188429_b(resource, (World)this.world);
        if (entity == null) {
            throw new CustomNPCsException("Failed to create an entity from given id: " + id, new Object[0]);
        }
        return NpcAPI.Instance().getIEntity(entity);
    }
    
    @Override
    public IPlayer getPlayer(final String name) {
        final EntityPlayer player = this.world.func_72924_a(name);
        if (player == null) {
            return null;
        }
        return (IPlayer)NpcAPI.Instance().getIEntity((Entity)player);
    }
    
    private Class getClassForType(final int type) {
        if (type == -1) {
            return Entity.class;
        }
        if (type == 5) {
            return EntityLivingBase.class;
        }
        if (type == 1) {
            return EntityPlayer.class;
        }
        if (type == 4) {
            return EntityAnimal.class;
        }
        if (type == 3) {
            return EntityMob.class;
        }
        if (type == 2) {
            return EntityNPCInterface.class;
        }
        if (type == 6) {
            return EntityItem.class;
        }
        if (type == 7) {
            return EntityProjectile.class;
        }
        if (type == 11) {
            return EntityThrowable.class;
        }
        if (type == 10) {
            return EntityArrow.class;
        }
        if (type == 3) {
            return EntityMob.class;
        }
        if (type == 8) {
            return PixelmonHelper.getPixelmonClass();
        }
        if (type == 9) {
            return EntityVillager.class;
        }
        return Entity.class;
    }
    
    @Override
    public long getTime() {
        return this.world.func_72820_D();
    }
    
    @Override
    public void setTime(final long time) {
        this.world.func_72877_b(time);
    }
    
    @Override
    public long getTotalTime() {
        return this.world.func_82737_E();
    }
    
    @Override
    public IBlock getBlock(final int x, final int y, final int z) {
        return NpcAPI.Instance().getIBlock((World)this.world, new BlockPos(x, y, z));
    }
    
    public boolean isChunkLoaded(final int x, final int z) {
        return this.world.func_72863_F().func_73149_a(x >> 4, z >> 4);
    }
    
    @Override
    public void setBlock(final int x, final int y, final int z, final String name, final int meta) {
        final Block block = Block.func_149684_b(name);
        if (block == null) {
            throw new CustomNPCsException("There is no such block: %s", new Object[0]);
        }
        this.world.func_175656_a(new BlockPos(x, y, z), block.func_176203_a(meta));
    }
    
    @Override
    public void removeBlock(final int x, final int y, final int z) {
        this.world.func_175698_g(new BlockPos(x, y, z));
    }
    
    @Override
    public float getLightValue(final int x, final int y, final int z) {
        return this.world.func_175699_k(new BlockPos(x, y, z)) / 16.0f;
    }
    
    @Override
    public IBlock getSpawnPoint() {
        BlockPos pos = this.world.func_180504_m();
        if (pos == null) {
            pos = this.world.func_175694_M();
        }
        return NpcAPI.Instance().getIBlock((World)this.world, pos);
    }
    
    @Override
    public void setSpawnPoint(final IBlock block) {
        this.world.func_175652_B(new BlockPos(block.getX(), block.getY(), block.getZ()));
    }
    
    @Override
    public boolean isDay() {
        return this.world.func_72820_D() % 24000L < 12000L;
    }
    
    @Override
    public boolean isRaining() {
        return this.world.func_72912_H().func_76059_o();
    }
    
    @Override
    public void setRaining(final boolean bo) {
        this.world.func_72912_H().func_76084_b(bo);
    }
    
    @Override
    public void thunderStrike(final double x, final double y, final double z) {
        this.world.func_72942_c((Entity)new EntityLightningBolt((World)this.world, x, y, z, false));
    }
    
    @Override
    public void spawnParticle(final String particle, final double x, final double y, final double z, final double dx, final double dy, final double dz, final double speed, final int count) {
        EnumParticleTypes particleType = null;
        for (final EnumParticleTypes enumParticle : EnumParticleTypes.values()) {
            if (enumParticle.func_179345_d() > 0) {
                if (particle.startsWith(enumParticle.func_179346_b())) {
                    particleType = enumParticle;
                    break;
                }
            }
            else if (particle.equals(enumParticle.func_179346_b())) {
                particleType = enumParticle;
                break;
            }
        }
        if (particleType != null) {
            this.world.func_175739_a(particleType, x, y, z, count, dx, dy, dz, speed, new int[0]);
        }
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
    public IItemStack createItem(final String name, final int damage, final int size) {
        final Item item = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation(name));
        if (item == null) {
            throw new CustomNPCsException("Unknown item id: " + name, new Object[0]);
        }
        return NpcAPI.Instance().getIItemStack(new ItemStack(item, size, damage));
    }
    
    @Override
    public IItemStack createItemFromNbt(final INbt nbt) {
        final ItemStack item = new ItemStack(nbt.getMCNBT());
        if (item.func_190926_b()) {
            throw new CustomNPCsException("Failed to create an item from given NBT", new Object[0]);
        }
        return NpcAPI.Instance().getIItemStack(item);
    }
    
    @Override
    public void explode(final double x, final double y, final double z, final float range, final boolean fire, final boolean grief) {
        this.world.func_72885_a((Entity)null, x, y, z, range, fire, grief);
    }
    
    @Override
    public IPlayer[] getAllPlayers() {
        final List<EntityPlayerMP> list = this.world.func_73046_m().func_184103_al().func_181057_v();
        final IPlayer[] arr = new IPlayer[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            arr[i] = (IPlayer)NpcAPI.Instance().getIEntity((Entity)list.get(i));
        }
        return arr;
    }
    
    @Override
    public String getBiomeName(final int x, final int z) {
        return this.world.getBiomeForCoordsBody(new BlockPos(x, 0, z)).field_76791_y;
    }
    
    @Override
    public IEntity spawnClone(final double x, final double y, final double z, final int tab, final String name) {
        return NpcAPI.Instance().getClones().spawn(x, y, z, tab, name, this);
    }
    
    @Override
    public void spawnEntity(final IEntity entity) {
        final Entity e = entity.getMCEntity();
        if (this.world.func_175733_a(e.func_110124_au()) != null) {
            throw new CustomNPCsException("Entity with this UUID already exists", new Object[0]);
        }
        e.func_70107_b(e.field_70165_t, e.field_70163_u, e.field_70161_v);
        this.world.func_72838_d(e);
    }
    
    @Override
    public IEntity getClone(final int tab, final String name) {
        return NpcAPI.Instance().getClones().get(tab, name, this);
    }
    
    @Override
    public IScoreboard getScoreboard() {
        return new ScoreboardWrapper(this.world.func_73046_m());
    }
    
    @Override
    public void broadcast(final String message) {
        this.world.func_73046_m().func_184103_al().func_148539_a((ITextComponent)new TextComponentString(message));
    }
    
    @Override
    public int getRedstonePower(final int x, final int y, final int z) {
        return this.world.func_175676_y(new BlockPos(x, y, z));
    }
    
    @Deprecated
    public static WorldWrapper createNew(final WorldServer world) {
        return new WorldWrapper((World)world);
    }
    
    @Override
    public IDimension getDimension() {
        return this.dimension;
    }
    
    @Override
    public String getName() {
        return this.world.func_72912_H().func_76065_j();
    }
    
    @Override
    public BlockPos getMCBlockPos(final int x, final int y, final int z) {
        return new BlockPos(x, y, z);
    }
    
    @Override
    public void playSoundAt(final IPos pos, final String sound, final float volume, final float pitch) {
        Server.sendRangedData((World)this.world, pos.getMCBlockPos(), 16, EnumPacketClient.PLAY_SOUND, sound, pos.getX(), pos.getY(), pos.getZ(), volume, pitch);
    }
    
    static {
        WorldWrapper.tempData = new HashMap<String, Object>();
    }
}
