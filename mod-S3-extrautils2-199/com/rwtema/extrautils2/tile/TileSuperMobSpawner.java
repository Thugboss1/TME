// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.StringUtils;
import net.minecraft.util.WeightedRandom;
import net.minecraft.nbt.NBTTagList;
import java.util.Random;
import com.rwtema.extrautils2.blocks.BlockCursedEarth;
import net.minecraft.entity.IEntityLivingData;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.chunk.storage.AnvilChunkLoader;
import com.google.common.collect.Lists;
import net.minecraft.entity.Entity;
import net.minecraft.util.WeightedSpawnerEntity;
import java.util.List;
import net.minecraftforge.common.util.INBTSerializable;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.WidgetTextData;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntityMobSpawner;
import java.util.Optional;
import net.minecraft.util.math.RayTraceResult;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.backend.XUBlock;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import com.rwtema.extrautils2.tile.tesr.ITESRHook;

public class TileSuperMobSpawner extends TileAdvInteractor implements ITESRHook
{
    MyMobSpawnerBaseLogic logic;
    
    public TileSuperMobSpawner() {
        this.logic = this.registerNBT("spawner", new MyMobSpawnerBaseLogic() {
            @Override
            public void broadcastEvent(final int id) {
                TileSuperMobSpawner.this.func_145831_w().func_175641_c(TileSuperMobSpawner.this.func_174877_v(), Blocks.field_150474_ac, id, 0);
            }
            
            @Override
            public World getSpawnerWorld() {
                return TileSuperMobSpawner.this.func_145831_w();
            }
            
            @Override
            public BlockPos getSpawnerPosition() {
                return TileSuperMobSpawner.this.func_174877_v();
            }
        });
    }
    
    @Override
    public void render(final IBlockAccess world, final BlockPos pos, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final IVertexBuffer renderer, final BlockRendererDispatcher blockRenderer) {
    }
    
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new ContainerSpawner(this, player);
    }
    
    @Override
    protected Iterable<ItemStack> getDropHandler() {
        return InventoryHelper.getItemHandlerIterator((IItemHandler)this.upgrades);
    }
    
    @Override
    protected boolean operate() {
        this.logic.updateSpawner();
        return true;
    }
    
    @Override
    public void onBlockPlacedBy(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack, final XUBlock xuBlock) {
        super.onBlockPlacedBy(worldIn, pos, state, placer, stack, xuBlock);
        if (StackHelper.isNull(stack) || !stack.func_77942_o()) {
            return;
        }
        this.logic.readFromNBT(stack.func_77978_p());
    }
    
    public ItemStack createDropStack() {
        final ItemStack stack = new ItemStack((Block)XU2Entries.mobSpawner.value);
        stack.func_77982_d(this.logic.serializeNBT());
        return stack;
    }
    
    public boolean harvestBlock(final World worldIn, final EntityPlayer player, final BlockPos pos, final XUBlock xuBlock, final IBlockState state) {
        final ItemStack itemStack = this.createDropStack();
        Block.func_180635_a(worldIn, pos, itemStack);
        return true;
    }
    
    public Optional<ItemStack> getPickBlock(final EntityPlayer player, final RayTraceResult target) {
        return Optional.of(this.createDropStack());
    }
    
    public void loadFromVanillaSpawner(final TileEntityMobSpawner spawner) {
        final NBTTagCompound nbt = spawner.func_189515_b(new NBTTagCompound());
        this.logic.readFromNBT(nbt);
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        final NBTTagCompound tag = this.logic.serializeNBT();
        tag.func_82580_o("SpawnPotentials");
        packet.writeNBT(tag);
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        this.logic.readFromNBT(packet.readNBT());
    }
    
    @Override
    public float getPower() {
        return super.getPower();
    }
    
    public static class ContainerSpawner extends DynamicContainerTile
    {
        public ContainerSpawner(final TileSuperMobSpawner spawner, final EntityPlayer player) {
            super(spawner);
            this.addTitle("Resturbed Spawner");
            this.crop();
            IWidget widget;
            this.addWidget(widget = TileAdvInteractor.getRSWidget(4, this.height + 4, spawner.redstone_state, spawner.pulses));
            this.addWidget(widget = spawner.upgrades.getSpeedUpgradeSlot(4 + widget.getX() + widget.getW(), widget.getY()));
            this.addWidget(new WidgetTextData(4 + widget.getX() + widget.getW(), widget.getY(), 64) {
                @Override
                public void addToDescription(final XUPacketBuffer packet) {
                }
                
                @Override
                protected String constructText(final XUPacketBuffer packet) {
                    return spawner.logic.getCachedEntity().func_70005_c_();
                }
            });
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
    }
    
    public abstract static class MyMobSpawnerBaseLogic implements INBTSerializable<NBTTagCompound>
    {
        private final List<WeightedSpawnerEntity> toSpawnList;
        private int spawnDelay;
        private WeightedSpawnerEntity randomEntity;
        private int minSpawnDelay;
        private int maxSpawnDelay;
        private int spawnCount;
        private Entity cachedEntity;
        private int maxNearbyEntities;
        private int spawnRange;
        
        public MyMobSpawnerBaseLogic() {
            this.toSpawnList = Lists.newArrayList();
            this.spawnDelay = 20;
            this.randomEntity = new WeightedSpawnerEntity();
            this.minSpawnDelay = 200;
            this.maxSpawnDelay = 800;
            this.spawnCount = 4;
            this.maxNearbyEntities = 6;
            this.spawnRange = 4;
        }
        
        private String getEntityNameToSpawn() {
            return this.randomEntity.func_185277_b().func_74779_i("id");
        }
        
        public void updateSpawner() {
            if (this.spawnDelay > 0) {
                this.spawnDelay -= 20;
                return;
            }
            final BlockPos blockpos = this.getSpawnerPosition();
            boolean flag = false;
            int i = 0;
            final World world = this.getSpawnerWorld();
            final Random rand = world.field_73012_v;
            while (i < this.spawnCount) {
                final NBTTagCompound nbttagcompound = this.randomEntity.func_185277_b();
                final NBTTagList nbttaglist = nbttagcompound.func_150295_c("Pos", 6);
                final int j = nbttaglist.func_74745_c();
                final double d0 = (j >= 1) ? nbttaglist.func_150309_d(0) : (blockpos.func_177958_n() + (rand.nextDouble() - rand.nextDouble()) * this.spawnRange + 0.5);
                final double d2 = (j >= 2) ? nbttaglist.func_150309_d(1) : (blockpos.func_177956_o() + rand.nextInt(3) - 1);
                final double d3 = (j >= 3) ? nbttaglist.func_150309_d(2) : (blockpos.func_177952_p() + (rand.nextDouble() - rand.nextDouble()) * this.spawnRange + 0.5);
                final Entity entity = AnvilChunkLoader.func_186054_a(nbttagcompound, world, d0, d2, d3, false);
                if (entity == null) {
                    return;
                }
                final int k = world.func_72872_a((Class)entity.getClass(), new AxisAlignedBB((double)blockpos.func_177958_n(), (double)blockpos.func_177956_o(), (double)blockpos.func_177952_p(), (double)(blockpos.func_177958_n() + 1), (double)(blockpos.func_177956_o() + 1), (double)(blockpos.func_177952_p() + 1)).func_186662_g((double)this.spawnRange)).size();
                if (k >= this.maxNearbyEntities) {
                    this.resetTimer();
                    return;
                }
                final EntityLiving entityliving = (entity instanceof EntityLiving) ? entity : null;
                if (entityliving == null) {
                    continue;
                }
                entity.func_70012_b(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, rand.nextFloat() * 360.0f, 0.0f);
                if (!ForgeEventFactory.canEntitySpawnSpawner(entityliving, world, (float)entity.field_70165_t, (float)entity.field_70163_u, (float)entity.field_70161_v)) {
                    ++i;
                }
                else {
                    if (this.randomEntity.func_185277_b().func_186856_d() == 1 && this.randomEntity.func_185277_b().func_150297_b("id", 8) && !ForgeEventFactory.doSpecialSpawn(entityliving, world, (float)entity.field_70165_t, (float)entity.field_70163_u, (float)entity.field_70161_v)) {
                        entityliving.func_180482_a(world.func_175649_E(new BlockPos(entity)), (IEntityLivingData)null);
                    }
                    BlockCursedEarth.spawnMobAsCursed(entity);
                    world.func_175718_b(2004, blockpos, 0);
                    entityliving.func_70656_aK();
                    flag = true;
                    ++i;
                }
            }
            if (flag) {
                this.resetTimer();
            }
            this.resetTimer();
        }
        
        private void resetTimer() {
            if (this.maxSpawnDelay <= this.minSpawnDelay) {
                this.spawnDelay = this.minSpawnDelay;
            }
            else {
                final int i = this.maxSpawnDelay - this.minSpawnDelay;
                this.spawnDelay = this.minSpawnDelay + this.getSpawnerWorld().field_73012_v.nextInt(i);
            }
            if (!this.toSpawnList.isEmpty()) {
                this.setNextSpawnData((WeightedSpawnerEntity)WeightedRandom.func_76271_a(this.getSpawnerWorld().field_73012_v, (List)this.toSpawnList));
            }
            this.broadcastEvent(1);
        }
        
        public void readFromNBT(final NBTTagCompound nbt) {
            this.spawnDelay = nbt.func_74765_d("Delay");
            this.toSpawnList.clear();
            if (nbt.func_150297_b("SpawnPotentials", 9)) {
                final NBTTagList nbttagcompound = nbt.func_150295_c("SpawnPotentials", 10);
                for (int i = 0; i < nbttagcompound.func_74745_c(); ++i) {
                    this.toSpawnList.add(new WeightedSpawnerEntity(nbttagcompound.func_150305_b(i)));
                }
            }
            final NBTTagCompound var4 = nbt.func_74775_l("SpawnData");
            if (!var4.func_150297_b("id", 8)) {
                var4.func_74778_a("id", "Pig");
            }
            this.loadSpawnData(new WeightedSpawnerEntity(1, var4));
            if (nbt.func_150297_b("MinSpawnDelay", 99)) {
                this.minSpawnDelay = nbt.func_74765_d("MinSpawnDelay");
                this.maxSpawnDelay = nbt.func_74765_d("MaxSpawnDelay");
                this.spawnCount = nbt.func_74765_d("SpawnCount");
            }
            if (nbt.func_150297_b("MaxNearbyEntities", 99)) {
                this.maxNearbyEntities = nbt.func_74765_d("MaxNearbyEntities");
            }
            if (nbt.func_150297_b("SpawnRange", 99)) {
                this.spawnRange = nbt.func_74765_d("SpawnRange");
            }
            if (this.getSpawnerWorld() != null) {
                this.cachedEntity = null;
            }
        }
        
        protected void loadSpawnData(final WeightedSpawnerEntity entry) {
            this.randomEntity = entry;
        }
        
        public NBTTagCompound writeToNBT(final NBTTagCompound p_189530_1_) {
            final String s = this.getEntityNameToSpawn();
            if (StringUtils.func_151246_b(s)) {
                return p_189530_1_;
            }
            p_189530_1_.func_74777_a("Delay", (short)this.spawnDelay);
            p_189530_1_.func_74777_a("MinSpawnDelay", (short)this.minSpawnDelay);
            p_189530_1_.func_74777_a("MaxSpawnDelay", (short)this.maxSpawnDelay);
            p_189530_1_.func_74777_a("SpawnCount", (short)this.spawnCount);
            p_189530_1_.func_74777_a("MaxNearbyEntities", (short)this.maxNearbyEntities);
            p_189530_1_.func_74777_a("SpawnRange", (short)this.spawnRange);
            p_189530_1_.func_74782_a("SpawnData", (NBTBase)this.randomEntity.func_185277_b().func_74737_b());
            final NBTTagList nbttaglist = new NBTTagList();
            if (this.toSpawnList.isEmpty()) {
                nbttaglist.func_74742_a((NBTBase)this.randomEntity.func_185278_a());
            }
            else {
                for (final WeightedSpawnerEntity weightedspawnerentity : this.toSpawnList) {
                    nbttaglist.func_74742_a((NBTBase)weightedspawnerentity.func_185278_a());
                }
            }
            p_189530_1_.func_74782_a("SpawnPotentials", (NBTBase)nbttaglist);
            return p_189530_1_;
        }
        
        public Entity getCachedEntity() {
            if (this.cachedEntity == null) {
                this.cachedEntity = AnvilChunkLoader.func_186051_a(this.randomEntity.func_185277_b(), this.getSpawnerWorld(), false);
                if (this.randomEntity.func_185277_b().func_186856_d() == 1 && this.randomEntity.func_185277_b().func_150297_b("id", 8) && this.cachedEntity instanceof EntityLiving) {
                    ((EntityLiving)this.cachedEntity).func_180482_a(this.getSpawnerWorld().func_175649_E(new BlockPos(this.cachedEntity)), (IEntityLivingData)null);
                }
            }
            return this.cachedEntity;
        }
        
        public void setNextSpawnData(final WeightedSpawnerEntity p_184993_1_) {
            this.randomEntity = p_184993_1_;
        }
        
        public abstract void broadcastEvent(final int p0);
        
        public abstract World getSpawnerWorld();
        
        public abstract BlockPos getSpawnerPosition();
        
        public NBTTagCompound serializeNBT() {
            return this.writeToNBT(new NBTTagCompound());
        }
        
        public void deserializeNBT(final NBTTagCompound nbt) {
            this.readFromNBT(nbt);
        }
    }
}
