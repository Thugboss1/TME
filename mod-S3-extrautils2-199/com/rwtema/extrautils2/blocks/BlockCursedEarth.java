// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.utils.LogHelper;
import com.rwtema.extrautils2.network.XUPacketServerToClient;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import com.rwtema.extrautils2.network.XUPacketBase;
import com.rwtema.extrautils2.network.NetworkHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.init.Items;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.living.ZombieEvent;
import java.util.HashSet;
import net.minecraft.block.state.BlockStateContainer;
import com.rwtema.extrautils2.textures.SimpleWorldTexture;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.MathHelper;
import com.rwtema.extrautils2.textures.ConnectedTexture;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.world.biome.Biome;
import com.rwtema.extrautils2.compatibility.CompatHelper112;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.block.BlockDirt;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.ArrayList;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import java.util.Collections;
import com.google.common.collect.Lists;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.block.properties.IProperty;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import java.util.function.Consumer;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.entity.EntityLiving;
import net.minecraft.world.WorldServer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.textures.ISolidWorldTexture;
import java.util.Set;
import java.util.UUID;
import net.minecraft.entity.Entity;
import com.rwtema.extrautils2.utils.datastructures.WeakLinkedSet;
import net.minecraft.block.properties.PropertyInteger;
import com.rwtema.extrautils2.backend.XUBlockConnectedTextureBase;

public class BlockCursedEarth extends XUBlockConnectedTextureBase
{
    public static final int MAX_DECAY = 15;
    public static final PropertyInteger DECAY;
    public static final WeakLinkedSet<Entity> cursedClient;
    static final UUID uuid;
    public static Set<String> entity_blacklist;
    ISolidWorldTexture tex;
    ISolidWorldTexture side;
    ISolidWorldTexture bottom;
    
    public BlockCursedEarth() {
        super(Material.field_151578_c);
        MinecraftForge.EVENT_BUS.register((Object)new EventHandler());
        this.func_149675_a(true);
    }
    
    public static void startFastSpread(final World worldIn, final BlockPos pos) {
        final BlockCursedEarth earth = XU2Entries.cursedEarth.value;
        final IBlockState cursedEarthState = earth.func_176223_P();
        worldIn.func_175656_a(pos, cursedEarthState);
        worldIn.func_175684_a(pos.func_185334_h(), (Block)earth, 1);
        worldIn.func_175718_b(1027, pos, 0);
    }
    
    private static void trySpawnMob(final WorldServer world, final BlockPos pos, final EntityLiving mob) {
        if (mob == null) {
            return;
        }
        final boolean shouldCenter = world.field_73012_v.nextBoolean();
        final float x = pos.func_177958_n() + (shouldCenter ? 0.5f : world.field_73012_v.nextFloat());
        final float y = (float)(pos.func_177956_o() + 1);
        final float z = pos.func_177952_p() + (shouldCenter ? 0.5f : world.field_73012_v.nextFloat());
        mob.func_70012_b((double)x, (double)y, (double)z, world.field_73012_v.nextFloat() * 360.0f, 0.0f);
        if (!ForgeEventFactory.doSpecialSpawn(mob, (World)world, x, y, z)) {
            mob.func_180482_a(world.func_175649_E(new BlockPos((Entity)mob)), (IEntityLivingData)null);
        }
        if (!mob.func_70058_J() || !mob.func_70601_bi()) {
            mob.func_70106_y();
            return;
        }
        if (spawnMobAsCursed((Entity)mob)) {
            mob.func_70642_aH();
        }
    }
    
    public static boolean spawnMobAsCursed(final Entity mob) {
        mob.field_98038_p = true;
        if (mob instanceof EntityLivingBase) {
            mob.getEntityData().func_74768_a("CursedEarth", 60);
            final EntityLivingBase living = (EntityLivingBase)mob;
            applyAttribute(living, SharedMonsterAttributes.field_111264_e, new AttributeModifier(BlockCursedEarth.uuid, "CursedEarth", 1.5, 1));
            applyAttribute(living, SharedMonsterAttributes.field_111263_d, new AttributeModifier(BlockCursedEarth.uuid, "CursedEarth", 1.2, 1));
            final IAttributeInstance attributeInstanceByName = living.func_110140_aT().func_111152_a("zombie.spawnReinforcements");
            if (attributeInstanceByName != null) {
                attributeInstanceByName.func_111128_a(0.0);
            }
        }
        if (!mob.field_70170_p.func_72838_d(mob)) {
            return false;
        }
        if (mob.func_184207_aI()) {
            mob.func_184188_bt().forEach(BlockCursedEarth::spawnMobAsCursed);
        }
        return true;
    }
    
    private static void applyAttribute(final EntityLivingBase mob, final IAttribute attackDamage, final AttributeModifier modifier) {
        final IAttributeInstance instance = mob.func_110148_a(attackDamage);
        if (instance != null) {
            instance.func_111121_a(modifier);
        }
    }
    
    @Override
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Item.func_150898_a(Blocks.field_150346_d);
    }
    
    @Override
    public int func_180651_a(final IBlockState state) {
        return 0;
    }
    
    public boolean canSilkHarvest(final World world, final BlockPos pos, @Nonnull final IBlockState state, final EntityPlayer player) {
        return (int)state.func_177229_b((IProperty)BlockCursedEarth.DECAY) == 0;
    }
    
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        for (int numParticles = 15 - (int)stateIn.func_177229_b((IProperty)BlockCursedEarth.DECAY), i = 0; i < numParticles; ++i) {
            worldIn.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, pos.func_177958_n() + rand.nextDouble(), pos.func_177956_o() + 1.01, pos.func_177952_p() + rand.nextDouble(), 0.0, 0.0, 0.0, new int[0]);
        }
    }
    
    public boolean isFireSource(@Nonnull final World world, final BlockPos pos, final EnumFacing side) {
        return side == EnumFacing.UP;
    }
    
    public void func_180645_a(@Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, @Nonnull final Random random) {
        if (worldIn.field_72995_K) {
            return;
        }
        this.performTick(worldIn, pos, random, false);
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        if (worldIn == null || worldIn.field_72995_K) {
            return;
        }
        this.performTick(worldIn, pos, rand, true);
    }
    
    protected void performTick(final World worldIn, final BlockPos pos, final Random rand, final boolean fastSpreading) {
        final WorldServer world = (WorldServer)worldIn;
        final int light = world.func_175671_l(pos.func_177984_a());
        if (light >= 9) {
            final IBlockState blockState = world.func_180495_p(pos.func_177984_a());
            boolean nearbyFire = blockState.func_185904_a() == Material.field_151581_o;
            if (nearbyFire && rand.nextInt(5) == 0) {
                world.func_175656_a(pos, Blocks.field_150346_d.func_176223_P());
            }
            if (!nearbyFire) {
                for (int i = 0; i < 10; ++i) {
                    final BlockPos add = pos.func_177982_a(rand.nextInt(9) - 4, rand.nextInt(5) - 3, rand.nextInt(9) - 4);
                    if (add.func_177956_o() < 0 || add.func_177956_o() >= 256 || worldIn.func_175667_e(add)) {
                        if (world.func_180495_p(add).func_185904_a() == Material.field_151581_o) {
                            nearbyFire = true;
                            break;
                        }
                    }
                }
            }
            if (nearbyFire) {
                for (int i = 0; i < 40; ++i) {
                    final BlockPos add = pos.func_177982_a(rand.nextInt(9) - 4, rand.nextInt(5) - 3, rand.nextInt(9) - 4);
                    if (add.func_177956_o() < 0 || add.func_177956_o() >= 256 || worldIn.func_175667_e(add)) {
                        if (world.func_180495_p(add).func_177230_c() == this) {
                            final IBlockState s = world.func_180495_p(add.func_177984_a());
                            if (s.func_177230_c().func_176200_f((IBlockAccess)worldIn, add.func_177984_a())) {
                                world.func_175656_a(add.func_177984_a(), Blocks.field_150480_ab.func_176223_P());
                            }
                            else {
                                world.func_175656_a(add, Blocks.field_150346_d.func_176223_P());
                            }
                        }
                    }
                }
                return;
            }
        }
        boolean spread = false;
        if (fastSpreading) {
            final ArrayList<BlockPos> list = Lists.newArrayList(BlockPos.func_177980_a(pos.func_177982_a(-1, -2, -1), pos.func_177982_a(1, 2, 1)));
            Collections.shuffle(list);
            for (final BlockPos blockPos : list) {
                this.trySpread(worldIn, pos, rand, true, world, false, blockPos);
            }
        }
        else {
            for (int j = 0; j < 4; ++j) {
                final BlockPos blockpos = pos.func_177982_a(rand.nextInt(3) - 1, rand.nextInt(5) - 3, rand.nextInt(3) - 1);
                spread = this.trySpread(worldIn, pos, rand, false, world, spread, blockpos);
            }
            if (light >= 9 || (spread && rand.nextInt(8) != 0)) {
                return;
            }
            final AxisAlignedBB bb = new AxisAlignedBB(pos).func_72314_b(-7.0, 4.0, 7.0);
            final int numCreaturesNearby = world.func_175647_a((Class)EntityLiving.class, bb, input -> input != null && input.isCreatureType(EnumCreatureType.MONSTER, false)).size();
            if (numCreaturesNearby < 8) {
                this.trySpawnMob(world, pos);
            }
        }
    }
    
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        tooltip.add(Lang.translate("Aggressively spawns mobs when in darkness."));
        tooltip.add(Lang.translate("Only fire can stop its spread."));
    }
    
    private boolean trySpread(final World worldIn, final BlockPos pos, final Random rand, final boolean fastSpreading, final WorldServer world, final boolean spread, final BlockPos blockpos) {
        if (blockpos.func_177956_o() >= 0 && blockpos.func_177956_o() < 256 && !worldIn.func_175667_e(blockpos)) {
            return spread;
        }
        final IBlockState otherBlock = worldIn.func_180495_p(blockpos);
        if (otherBlock.func_177230_c() != Blocks.field_150349_c && (otherBlock.func_177230_c() != Blocks.field_150346_d || otherBlock.func_177229_b((IProperty)BlockDirt.field_176386_a) != BlockDirt.DirtType.DIRT)) {
            return spread;
        }
        final IBlockState aboveState = worldIn.func_180495_p(blockpos.func_177984_a());
        if (aboveState.getLightOpacity((IBlockAccess)worldIn, pos.func_177984_a()) > 2) {
            return spread;
        }
        int decay = 16;
        for (final BlockPos.MutableBlockPos p : BlockPos.func_177975_b(blockpos.func_177982_a(-1, -1, -1), blockpos.func_177982_a(1, 1, 1))) {
            final IBlockState blockState = world.func_180495_p((BlockPos)p);
            if (blockState.func_177230_c() == this) {
                decay = Math.min(decay, (int)blockState.func_177229_b((IProperty)BlockCursedEarth.DECAY) + 1);
            }
        }
        if (rand.nextBoolean()) {
            ++decay;
        }
        if (decay > 15) {
            return spread;
        }
        worldIn.func_175656_a(blockpos, this.func_176223_P().func_177226_a((IProperty)BlockCursedEarth.DECAY, (Comparable)decay));
        if (fastSpreading) {
            world.func_175718_b(2001, blockpos, Block.func_149682_b((Block)this));
            world.func_175684_a(blockpos, (Block)this, 2 + rand.nextInt(8));
        }
        return true;
    }
    
    protected void trySpawnMob(final WorldServer world, final BlockPos pos) {
        final EnumCreatureType type = EnumCreatureType.MONSTER;
        final Biome.SpawnListEntry entry = world.func_175734_a(type, pos);
        if (entry == null || !world.func_175732_a(type, entry, pos)) {
            return;
        }
        final EntityLiving mob = CompatHelper112.getMobForSpawning(world, entry);
        if (mob == null) {
            return;
        }
        trySpawnMob(world, pos, mob);
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return new XUBlockStateCreator.Builder(this).addWorldPropertyWithDefault((net.minecraft.block.properties.IProperty<Integer>)BlockCursedEarth.DECAY, 0).build();
    }
    
    @Override
    public boolean func_149662_c(final IBlockState state) {
        return true;
    }
    
    @Override
    public ISolidWorldTexture getConnectedTexture(final IBlockState state, final EnumFacing side) {
        if (side == EnumFacing.UP) {
            return this.tex;
        }
        if (side == EnumFacing.DOWN) {
            return this.bottom;
        }
        return this.side;
    }
    
    @Override
    public void registerTextures() {
        this.tex = new ConnectedTexture("evil_earth", this.func_176223_P(), this) {
            @Override
            protected boolean matches(final IBlockAccess world, final BlockPos pos, final EnumFacing side, final BlockPos originalPos) {
                final IBlockState b1 = world.func_180495_p(pos);
                final boolean matches = b1.func_177230_c() == XU2Entries.cursedEarth.value && b1.func_185894_c(world, pos, side);
                if (!matches) {
                    return false;
                }
                final int d1 = (int)b1.func_177229_b((IProperty)BlockCursedEarth.DECAY);
                final int d2 = (int)world.func_180495_p(originalPos).func_177229_b((IProperty)BlockCursedEarth.DECAY);
                if (d1 == 15 && d2 == 15) {
                    return true;
                }
                if (d1 == 15 || d2 == 15) {
                    return false;
                }
                final long a = MathHelper.func_180186_a((Vec3i)pos) >> 16;
                final long b2 = MathHelper.func_180186_a((Vec3i)originalPos) >> 16;
                return (a & 0x1L) == (b2 & 0x1L);
            }
        };
        this.side = new SimpleWorldTexture("cursedearthside");
        this.bottom = new SimpleWorldTexture("cursedearthbottom");
    }
    
    static {
        DECAY = PropertyInteger.func_177719_a("decay", 0, 15);
        cursedClient = new WeakLinkedSet<Entity>();
        uuid = UUID.fromString("E53E0344-EA5E-4F71-98F6-40791198D8FE");
        BlockCursedEarth.entity_blacklist = new HashSet<String>();
    }
    
    public enum Type
    {
        CURSED_NORMAL;
    }
    
    public static class EventHandler
    {
        @SubscribeEvent
        public void preventReinforcements(final ZombieEvent.SummonAidEvent event) {
            final EntityZombie summoner = event.getSummoner();
            final NBTTagCompound nbt = summoner.getEntityData();
            if (nbt.func_150297_b("CursedEarth", 3)) {
                event.setResult(Event.Result.DENY);
            }
        }
        
        @SubscribeEvent
        public void cureCurse(final PlayerInteractEvent.EntityInteract event) {
            final Entity entity = event.getTarget();
            final ItemStack heldItem = event.getEntityPlayer().func_184586_b(event.getHand());
            if (StackHelper.isNull(heldItem) || heldItem.func_77973_b() != Items.field_151117_aB) {
                return;
            }
            if (entity instanceof EntityLiving) {
                final NBTTagCompound nbt = entity.getEntityData();
                if (nbt.func_150297_b("CursedEarth", 3)) {
                    final EntityLiving living = (EntityLiving)entity;
                    for (final EntityAITasks.EntityAITaskEntry taskEntry : living.field_70714_bg.field_75782_a) {
                        if (taskEntry.field_75733_a instanceof AICursed) {
                            ((AICursed)taskEntry.field_75733_a).cursedEarth = -1;
                            living.field_70714_bg.func_85156_a(taskEntry.field_75733_a);
                            break;
                        }
                    }
                    for (final IAttributeInstance attributeInstance : living.func_110140_aT().func_111146_a()) {
                        attributeInstance.func_188479_b(BlockCursedEarth.uuid);
                    }
                    nbt.func_82580_o("CursedEarth");
                    event.setCanceled(true);
                    event.getEntityPlayer().func_184611_a(event.getHand(), heldItem.func_77973_b().getContainerItem(heldItem));
                    NetworkHandler.sendToAllAround(new PacketEntityIsEvil(living.func_145782_y(), false), new NetworkRegistry.TargetPoint(living.field_71093_bK, living.field_70165_t, living.field_70163_u, living.field_70161_v, 64.0));
                }
            }
        }
        
        @SubscribeEvent
        @SideOnly(Side.CLIENT)
        public void spawnParticle(final TickEvent.ClientTickEvent event) {
            if (event.phase == TickEvent.Phase.END || Minecraft.func_71410_x().func_147113_T()) {
                return;
            }
            final Iterator<Entity> iterator = BlockCursedEarth.cursedClient.iterator();
            while (iterator.hasNext()) {
                final Entity entity = iterator.next();
                if (entity.field_70128_L) {
                    iterator.remove();
                }
                else {
                    final Random rand = entity.field_70170_p.field_73012_v;
                    entity.field_70170_p.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, entity.field_70165_t + (rand.nextDouble() - 0.5) * entity.field_70130_N, entity.field_70163_u + rand.nextDouble() * entity.field_70131_O, entity.field_70161_v + (rand.nextDouble() - 0.5) * entity.field_70130_N, 0.0, 0.0, 0.0, new int[0]);
                }
            }
        }
        
        @SideOnly(Side.CLIENT)
        @SubscribeEvent
        public void render(final RenderLivingEvent.Pre event) {
            if (BlockCursedEarth.cursedClient.contains(event.getEntity())) {
                final float v = 0.1f;
                GlStateManager.func_179131_c(v, v, v, 1.0f);
            }
        }
        
        @SideOnly(Side.CLIENT)
        @SubscribeEvent
        public void render(final RenderLivingEvent.Post event) {
            if (BlockCursedEarth.cursedClient.contains(event.getEntity())) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            }
        }
        
        @SubscribeEvent
        public void onStartTrack(final PlayerEvent.StartTracking event) {
            final Entity target = event.getTarget();
            if (!target.field_70128_L && target instanceof EntityLiving) {
                final NBTTagCompound nbt = target.getEntityData();
                if (nbt.func_150297_b("CursedEarth", 3)) {
                    NetworkHandler.sendPacketToPlayer(new PacketEntityIsEvil(target.func_145782_y(), true), event.getEntityPlayer());
                }
            }
        }
        
        @SubscribeEvent
        public void spawnInWorld(final EntityJoinWorldEvent event) {
            final Entity entity = event.getEntity();
            if (entity instanceof EntityLiving) {
                final NBTTagCompound nbt = entity.getEntityData();
                if (nbt.func_150297_b("CursedEarth", 3)) {
                    final int cursedEarth = nbt.func_74762_e("CursedEarth");
                    if (cursedEarth <= 0) {
                        entity.func_70106_y();
                        event.setCanceled(true);
                    }
                    else {
                        final EntityLiving living = (EntityLiving)entity;
                        living.field_70714_bg.func_75776_a(0, (EntityAIBase)new AICursed(living, cursedEarth));
                    }
                }
            }
        }
    }
    
    @NetworkHandler.XUPacket
    public static class PacketEntityIsEvil extends XUPacketServerToClient
    {
        private int entityId;
        private boolean isEvil;
        
        public PacketEntityIsEvil() {
        }
        
        public PacketEntityIsEvil(final int entityId, final boolean isEvil) {
            this.entityId = entityId;
            this.isEvil = isEvil;
        }
        
        @Override
        public void writeData() throws Exception {
            this.writeInt(this.entityId);
            this.writeBoolean(this.isEvil);
        }
        
        @Override
        public void readData(final EntityPlayer player) {
            this.entityId = this.readInt();
            this.isEvil = this.readBoolean();
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public Runnable doStuffClient() {
            return new Runnable() {
                @SideOnly(Side.CLIENT)
                @Override
                public void run() {
                    final Entity entity = Minecraft.func_71410_x().field_71441_e.func_73045_a(PacketEntityIsEvil.this.entityId);
                    if (entity != null) {
                        if (PacketEntityIsEvil.this.isEvil) {
                            BlockCursedEarth.cursedClient.add(entity);
                        }
                        else {
                            BlockCursedEarth.cursedClient.remove(entity);
                        }
                    }
                    else {
                        LogHelper.debug("No findy entity", new Object[0]);
                    }
                }
            };
        }
    }
    
    public static class AICursed extends EntityAIBase
    {
        final EntityLiving living;
        int cursedEarth;
        
        public AICursed(final EntityLiving living, final int cursedEarth) {
            this.living = living;
            this.cursedEarth = cursedEarth;
        }
        
        public boolean func_75250_a() {
            return true;
        }
        
        public boolean func_75253_b() {
            return true;
        }
        
        public void func_75246_d() {
            if (this.living.field_70170_p.func_82737_E() % 20L != 0L) {
                return;
            }
            if (this.cursedEarth < 0) {
                return;
            }
            if (this.cursedEarth == 0) {
                for (int k = 0; k < 20; ++k) {
                    final Random rand = this.living.field_70170_p.field_73012_v;
                    final double d2 = rand.nextGaussian() * 0.02;
                    final double d3 = rand.nextGaussian() * 0.02;
                    final double d4 = rand.nextGaussian() * 0.02;
                    this.living.field_70170_p.func_175688_a(EnumParticleTypes.EXPLOSION_NORMAL, this.living.field_70165_t + rand.nextFloat() * this.living.field_70130_N * 2.0f - this.living.field_70130_N, this.living.field_70163_u + rand.nextFloat() * this.living.field_70131_O, this.living.field_70161_v + rand.nextFloat() * this.living.field_70130_N * 2.0f - this.living.field_70130_N, d2, d3, d4, new int[0]);
                }
                this.living.func_70106_y();
            }
            else {
                --this.cursedEarth;
                this.living.getEntityData().func_74768_a("CursedEarth", this.cursedEarth);
            }
        }
    }
}
