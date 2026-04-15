// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.structure;

import thecodex6824.thaumicaugmentation.api.block.property.ITAStoneType;
import javax.annotation.Nullable;
import net.minecraft.tileentity.MobSpawnerBaseLogic;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.EnumDifficulty;
import thecodex6824.thaumicaugmentation.common.entity.EntityFocusShield;
import net.minecraft.util.text.TextComponentTranslation;
import thecodex6824.thaumicaugmentation.common.tile.TileAltar;
import thecodex6824.thaumicaugmentation.api.block.property.IAltarBlock;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.init.Blocks;
import thaumcraft.common.entities.monster.EntityWisp;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import thaumcraft.common.entities.monster.EntityMindSpider;
import thecodex6824.thaumicaugmentation.api.block.property.IEldritchLockType;
import thecodex6824.thaumicaugmentation.api.block.property.IHorizontallyDirectionalBlock;
import thecodex6824.thaumicaugmentation.common.tile.TileObelisk;
import thecodex6824.thaumicaugmentation.api.block.property.IObeliskPart;
import thecodex6824.thaumicaugmentation.api.block.property.IObeliskType;
import thecodex6824.thaumicaugmentation.api.block.property.IDirectionalBlock;
import thaumcraft.common.entities.monster.EntityEldritchCrab;
import thaumcraft.common.entities.monster.EntityInhabitedZombie;
import thecodex6824.thaumicaugmentation.common.entity.EntityTAEldritchGuardian;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IEntityLivingData;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraft.entity.EntityLiving;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.world.IBlockAccess;
import thecodex6824.thaumicaugmentation.common.entity.EntityAutocasterEldritch;
import net.minecraft.item.ItemStack;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.WorldServer;
import thecodex6824.thaumicaugmentation.api.TALootTables;
import thaumcraft.common.tiles.crafting.TilePedestal;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IUrnType;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorageServer;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.ward.storage.CapabilityWardStorage;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorage;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.world.gen.structure.template.TemplateManager;
import java.util.UUID;
import net.minecraft.world.gen.structure.StructureComponentTemplate;

public class EldritchSpireComponent extends StructureComponentTemplate
{
    protected String name;
    protected boolean fillBlocks;
    protected UUID ward;
    
    public EldritchSpireComponent() {
        super(0);
    }
    
    public EldritchSpireComponent(final TemplateManager templateManager, final Template template, final String templateName, final boolean fillBelow, final BlockPos position, final Rotation rot, final Mirror mi, final UUID wardOwner) {
        super(0);
        if (template == null) {
            throw new NullPointerException("Structure template is null (removed template?): " + templateName);
        }
        this.name = templateName;
        this.fillBlocks = fillBelow;
        this.ward = wardOwner;
        this.field_186178_c = position;
        final PlacementSettings settings = new PlacementSettings().func_186222_a(true).func_186220_a(rot).func_186214_a(mi);
        this.func_186173_a((Template)new EldritchSpireTemplate(template), this.field_186178_c, settings);
    }
    
    public EldritchSpireComponent(final TemplateManager templateManager, final String templateName, final boolean fillBelow, final BlockPos position, final Rotation rot, final Mirror mi, final UUID wardOwner) {
        this(templateManager, templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", templateName)), templateName, fillBelow, position, rot, mi, wardOwner);
    }
    
    public boolean func_74875_a(final World world, final Random random, final StructureBoundingBox bb) {
        this.field_186177_b.func_186223_a(bb);
        ((EldritchSpireTemplate)this.field_186176_a).addBlocksToWorld(world, this.field_186178_c, new TemplateProcessor(this.field_186178_c, this.field_186177_b), this.field_186177_b, 18, this.ward);
        final Map<BlockPos, String> map = this.field_186176_a.func_186258_a(this.field_186178_c, this.field_186177_b);
        for (final Map.Entry<BlockPos, String> entry : map.entrySet()) {
            final String s = entry.getValue();
            this.func_186175_a(s, entry.getKey(), world, random, bb);
        }
        return true;
    }
    
    public Template getTemplate() {
        return this.field_186176_a;
    }
    
    public boolean shouldFillBlocksBelow() {
        return this.fillBlocks;
    }
    
    protected void func_143012_a(final NBTTagCompound tag) {
        super.func_143012_a(tag);
        tag.func_74778_a("tn", this.name);
        tag.func_74778_a("rot", this.field_186177_b.func_186215_c().name());
        tag.func_74778_a("mi", this.field_186177_b.func_186212_b().name());
        tag.func_186854_a("w", this.ward);
    }
    
    protected void func_143011_b(final NBTTagCompound tag, final TemplateManager templateManager) {
        super.func_143011_b(tag, templateManager);
        this.ward = tag.func_186857_a("w");
        this.name = tag.func_74779_i("tn");
        final Rotation rot = Rotation.valueOf(tag.func_74779_i("rot"));
        final Mirror mi = Mirror.valueOf(tag.func_74779_i("mi"));
        final Template template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", this.name));
        final PlacementSettings settings = new PlacementSettings().func_186222_a(true).func_186220_a(rot).func_186214_a(mi);
        this.func_186173_a((Template)new EldritchSpireTemplate(template), this.field_186178_c, settings);
    }
    
    protected void setBlockStateClearWard(final World world, final BlockPos pos, final IBlockState toPlace, final int flags) {
        world.func_180501_a(pos, toPlace, flags);
        final IWardStorage storage = (IWardStorage)world.func_175726_f(pos).getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
        if (storage instanceof IWardStorageServer) {
            ((IWardStorageServer)storage).clearWard(pos, world);
        }
    }
    
    protected void func_186175_a(final String function, final BlockPos pos, final World world, final Random rand, final StructureBoundingBox sbb) {
        if (function.startsWith("loot_")) {
            IBlockState toPlace = TABlocks.URN.func_176223_P();
            final String id = function.substring(5);
            if (id.equals("2")) {
                toPlace = toPlace.func_177226_a((IProperty)IUrnType.URN_TYPE, (Comparable)IUrnType.UrnType.URN_RARE);
            }
            else if (id.equals("1")) {
                toPlace = toPlace.func_177226_a((IProperty)IUrnType.URN_TYPE, (Comparable)IUrnType.UrnType.URN_UNCOMMON);
            }
            else {
                toPlace = toPlace.func_177226_a((IProperty)IUrnType.URN_TYPE, (Comparable)IUrnType.UrnType.URN_COMMON);
            }
            this.setBlockStateClearWard(world, pos, toPlace, 2);
        }
        else if (function.startsWith("pedestal_")) {
            IBlockState toPlace = null;
            String type = function.substring(9, 10);
            if (type.equals("e")) {
                toPlace = BlocksTC.pedestalEldritch.func_176223_P();
            }
            else if (type.equals("a")) {
                toPlace = BlocksTC.pedestalAncient.func_176223_P();
            }
            else {
                toPlace = BlocksTC.pedestalArcane.func_176223_P();
            }
            int tableNum = 0;
            type = function.substring(11);
            if (type.equals("2")) {
                tableNum = 2;
            }
            else if (type.equals("1")) {
                tableNum = 1;
            }
            this.setBlockStateClearWard(world, pos, toPlace, 2);
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TilePedestal) {
                LootTable table = null;
                switch (tableNum) {
                    case 1: {
                        table = world.func_184146_ak().func_186521_a(TALootTables.PEDESTAL_UNCOMMON);
                        break;
                    }
                    case 2: {
                        table = world.func_184146_ak().func_186521_a(TALootTables.PEDESTAL_RARE);
                        break;
                    }
                    default: {
                        table = world.func_184146_ak().func_186521_a(TALootTables.PEDESTAL_COMMON);
                        break;
                    }
                }
                final LootContext context = new LootContext.Builder((WorldServer)world).func_186471_a();
                ((TilePedestal)tile).func_70299_a(0, (ItemStack)table.func_186462_a(rand, context).get(0));
            }
        }
        else if (function.startsWith("autocaster")) {
            if (!function.equals("autocaster_random") || rand.nextBoolean()) {
                final EntityAutocasterEldritch autocaster = new EntityAutocasterEldritch(world);
                autocaster.func_70107_b(Math.floor(pos.func_177958_n()) + 0.5, Math.floor(pos.func_177956_o()), Math.floor(pos.func_177952_p()) + 0.5);
                for (final EnumFacing facing : EnumFacing.field_82609_l) {
                    final BlockPos checkPos = pos.func_177972_a(facing.func_176734_d());
                    if (world.func_180495_p(checkPos).isSideSolid((IBlockAccess)world, checkPos, facing)) {
                        autocaster.setFacing(facing);
                        break;
                    }
                }
                if (!MinecraftForge.EVENT_BUS.post((Event)new LivingSpawnEvent((EntityLiving)autocaster, world, (float)autocaster.field_70165_t, (float)autocaster.field_70163_u, (float)autocaster.field_70161_v))) {
                    autocaster.func_180482_a(world.func_175649_E(pos), null);
                    world.func_72838_d((Entity)autocaster);
                }
            }
        }
        else if (function.equals("eg")) {
            final EntityTAEldritchGuardian entity = new EntityTAEldritchGuardian(world);
            entity.func_70012_b(pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), pos.func_177952_p() + 0.5, (float)rand.nextInt(360), 0.0f);
            entity.func_110163_bv();
            if (!MinecraftForge.EVENT_BUS.post((Event)new LivingSpawnEvent((EntityLiving)entity, world, (float)entity.field_70165_t, (float)entity.field_70163_u, (float)entity.field_70161_v))) {
                entity.func_180482_a(world.func_175649_E(pos), null);
                world.func_72838_d((Entity)entity);
            }
        }
        else if (function.equals("inz")) {
            final EntityInhabitedZombie entity2 = new EntityInhabitedZombie(world);
            entity2.func_70012_b(pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), pos.func_177952_p() + 0.5, (float)rand.nextInt(360), 0.0f);
            entity2.func_110163_bv();
            if (!MinecraftForge.EVENT_BUS.post((Event)new LivingSpawnEvent((EntityLiving)entity2, world, (float)entity2.field_70165_t, (float)entity2.field_70163_u, (float)entity2.field_70161_v))) {
                entity2.func_180482_a(world.func_175649_E(pos), (IEntityLivingData)null);
                entity2.func_82227_f(false);
                world.func_72838_d((Entity)entity2);
            }
        }
        else if (function.equals("crab")) {
            final EntityEldritchCrab entity3 = new EntityEldritchCrab(world);
            entity3.func_70012_b(pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), pos.func_177952_p() + 0.5, (float)rand.nextInt(360), 0.0f);
            entity3.func_110163_bv();
            if (!MinecraftForge.EVENT_BUS.post((Event)new LivingSpawnEvent((EntityLiving)entity3, world, (float)entity3.field_70165_t, (float)entity3.field_70163_u, (float)entity3.field_70161_v))) {
                entity3.func_180482_a(world.func_175649_E(pos), (IEntityLivingData)null);
                world.func_72838_d((Entity)entity3);
            }
        }
        else if (function.equals("vent")) {
            IBlockState vent = TABlocks.CRAB_VENT.func_176223_P();
            for (final EnumFacing facing : EnumFacing.field_82609_l) {
                final BlockPos checkPos = pos.func_177972_a(facing.func_176734_d());
                if (world.func_180495_p(checkPos).isSideSolid((IBlockAccess)world, checkPos, facing)) {
                    vent = vent.func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)facing);
                    break;
                }
            }
            this.setBlockStateClearWard(world, pos, vent, 2);
        }
        else if (function.startsWith("obelisk_")) {
            final String type2 = function.substring(8);
            IObeliskType.ObeliskType oType = null;
            if (type2.equals("e")) {
                oType = IObeliskType.ObeliskType.ELDRITCH;
            }
            else {
                oType = IObeliskType.ObeliskType.ANCIENT;
            }
            this.setBlockStateClearWard(world, pos, TABlocks.OBELISK.func_176223_P().func_177226_a((IProperty)IObeliskPart.OBELISK_PART, (Comparable)IObeliskPart.ObeliskPart.CAP).func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)oType), 2);
            this.setBlockStateClearWard(world, pos.func_177984_a(), TABlocks.OBELISK.func_176223_P().func_177226_a((IProperty)IObeliskPart.OBELISK_PART, (Comparable)IObeliskPart.ObeliskPart.INNER).func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)oType), 2);
            this.setBlockStateClearWard(world, pos.func_177981_b(2), TABlocks.OBELISK.func_176223_P().func_177226_a((IProperty)IObeliskPart.OBELISK_PART, (Comparable)IObeliskPart.ObeliskPart.MIDDLE).func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)oType), 2);
            this.setBlockStateClearWard(world, pos.func_177981_b(3), TABlocks.OBELISK.func_176223_P().func_177226_a((IProperty)IObeliskPart.OBELISK_PART, (Comparable)IObeliskPart.ObeliskPart.INNER).func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)oType), 2);
            this.setBlockStateClearWard(world, pos.func_177981_b(4), TABlocks.OBELISK.func_176223_P().func_177226_a((IProperty)IObeliskPart.OBELISK_PART, (Comparable)IObeliskPart.ObeliskPart.CAP).func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)oType), 2);
            final TileEntity tile2 = world.func_175625_s(pos.func_177981_b(2));
            if (tile2 instanceof TileObelisk) {
                ((TileObelisk)tile2).setBoundWard(this.ward);
            }
        }
        else if (function.startsWith("lock_front_")) {
            EnumFacing face = null;
            final String dir = function.substring(11, 12);
            if (dir.equals("e")) {
                face = this.field_186177_b.func_186215_c().func_185831_a(this.field_186177_b.func_186212_b().func_185803_b(EnumFacing.EAST));
            }
            else if (dir.equals("s")) {
                face = this.field_186177_b.func_186215_c().func_185831_a(this.field_186177_b.func_186212_b().func_185803_b(EnumFacing.SOUTH));
            }
            else if (dir.equals("w")) {
                face = this.field_186177_b.func_186215_c().func_185831_a(this.field_186177_b.func_186212_b().func_185803_b(EnumFacing.WEST));
            }
            else {
                face = this.field_186177_b.func_186215_c().func_185831_a(this.field_186177_b.func_186212_b().func_185803_b(EnumFacing.NORTH));
            }
            IBlockState state = TABlocks.ELDRITCH_LOCK_IMPETUS.func_176223_P();
            state = state.func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)face);
            this.setBlockStateClearWard(world, pos, state, 2);
        }
        else if (function.startsWith("lock_")) {
            EnumFacing face = null;
            String type = function.substring(5, 6);
            if (type.equals("e")) {
                face = this.field_186177_b.func_186215_c().func_185831_a(this.field_186177_b.func_186212_b().func_185803_b(EnumFacing.EAST));
            }
            else if (type.equals("s")) {
                face = this.field_186177_b.func_186215_c().func_185831_a(this.field_186177_b.func_186212_b().func_185803_b(EnumFacing.SOUTH));
            }
            else if (type.equals("w")) {
                face = this.field_186177_b.func_186215_c().func_185831_a(this.field_186177_b.func_186212_b().func_185803_b(EnumFacing.WEST));
            }
            else {
                face = this.field_186177_b.func_186215_c().func_185831_a(this.field_186177_b.func_186212_b().func_185803_b(EnumFacing.NORTH));
            }
            IEldritchLockType.LockType lock = null;
            type = function.substring(7);
            if (type.equals("maze")) {
                lock = IEldritchLockType.LockType.LABYRINTH;
            }
            else if (type.equals("prison")) {
                lock = IEldritchLockType.LockType.PRISON;
            }
            else if (type.equals("library")) {
                lock = IEldritchLockType.LockType.LIBRARY;
            }
            else {
                lock = IEldritchLockType.LockType.BOSS;
            }
            IBlockState state2 = TABlocks.ELDRITCH_LOCK.func_176223_P();
            state2 = state2.func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)face);
            state2 = state2.func_177226_a((IProperty)IEldritchLockType.LOCK_TYPE, (Comparable)lock);
            this.setBlockStateClearWard(world, pos, state2, 2);
        }
        else if (function.startsWith("key_")) {
            IBlockState toPlace = null;
            String type = function.substring(4, 5);
            if (type.equals("e")) {
                toPlace = BlocksTC.pedestalEldritch.func_176223_P();
            }
            else if (type.equals("a")) {
                toPlace = BlocksTC.pedestalAncient.func_176223_P();
            }
            else {
                toPlace = BlocksTC.pedestalArcane.func_176223_P();
            }
            IEldritchLockType.LockType lock = null;
            type = function.substring(6);
            if (type.equals("maze")) {
                lock = IEldritchLockType.LockType.LABYRINTH;
            }
            else if (type.equals("prison")) {
                lock = IEldritchLockType.LockType.PRISON;
            }
            else if (type.equals("library")) {
                lock = IEldritchLockType.LockType.LIBRARY;
            }
            else {
                lock = IEldritchLockType.LockType.BOSS;
            }
            this.setBlockStateClearWard(world, pos, toPlace, 2);
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TilePedestal) {
                ((TilePedestal)tile).func_70299_a(0, lock.getKey());
            }
        }
        else if (function.startsWith("spawner_")) {
            final String type2 = function.substring(8);
            ResourceLocation spawn = null;
            if (type2.equals("mspider")) {
                spawn = EntityRegistry.getEntry((Class)EntityMindSpider.class).getRegistryName();
            }
            else if (type2.equals("crab")) {
                spawn = EntityRegistry.getEntry((Class)EntityEldritchCrab.class).getRegistryName();
            }
            else {
                spawn = EntityRegistry.getEntry((Class)EntityWisp.class).getRegistryName();
            }
            this.setBlockStateClearWard(world, pos, Blocks.field_150474_ac.func_176223_P(), 2);
            final TileEntity tile2 = world.func_175625_s(pos);
            if (tile2 instanceof TileEntityMobSpawner) {
                final MobSpawnerBaseLogic logic = ((TileEntityMobSpawner)tile2).func_145881_a();
                logic.field_98285_e.clear();
                logic.func_190894_a(spawn);
            }
        }
        else if (function.startsWith("altar_")) {
            final String type2 = function.substring(6);
            final IBlockState toPlace2 = TABlocks.CAPSTONE.func_176223_P().func_177226_a((IProperty)IAltarBlock.ALTAR, (Comparable)true);
            IObeliskType.ObeliskType obeliskType = null;
            if (type2.equals("e")) {
                obeliskType = IObeliskType.ObeliskType.ELDRITCH;
            }
            else {
                obeliskType = IObeliskType.ObeliskType.ANCIENT;
            }
            this.setBlockStateClearWard(world, pos, toPlace2.func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)obeliskType), 2);
            this.setBlockStateClearWard(world, pos.func_177981_b(2), TABlocks.OBELISK.func_176223_P().func_177226_a((IProperty)IObeliskPart.OBELISK_PART, (Comparable)IObeliskPart.ObeliskPart.CAP).func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)obeliskType), 2);
            this.setBlockStateClearWard(world, pos.func_177981_b(3), TABlocks.OBELISK.func_176223_P().func_177226_a((IProperty)IObeliskPart.OBELISK_PART, (Comparable)IObeliskPart.ObeliskPart.INNER).func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)obeliskType), 2);
            this.setBlockStateClearWard(world, pos.func_177981_b(4), TABlocks.OBELISK.func_176223_P().func_177226_a((IProperty)IObeliskPart.OBELISK_PART, (Comparable)IObeliskPart.ObeliskPart.MIDDLE).func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)obeliskType), 2);
            this.setBlockStateClearWard(world, pos.func_177981_b(5), TABlocks.OBELISK.func_176223_P().func_177226_a((IProperty)IObeliskPart.OBELISK_PART, (Comparable)IObeliskPart.ObeliskPart.INNER).func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)obeliskType), 2);
            this.setBlockStateClearWard(world, pos.func_177981_b(6), TABlocks.OBELISK.func_176223_P().func_177226_a((IProperty)IObeliskPart.OBELISK_PART, (Comparable)IObeliskPart.ObeliskPart.CAP).func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)obeliskType), 2);
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileAltar) {
                ((TileAltar)tile).setStructureAltar(true);
            }
        }
        else if (function.equals("eg_mb")) {
            final EntityTAEldritchGuardian entity = new EntityTAEldritchGuardian(world);
            entity.func_70012_b(pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), pos.func_177952_p() + 0.5, (float)rand.nextInt(360), 0.0f);
            entity.func_110163_bv();
            entity.func_96094_a(new TextComponentTranslation("thaumicaugmentation.text.entity.eldritch_guardian_mb", new Object[0]).func_150254_d());
            if (!MinecraftForge.EVENT_BUS.post((Event)new LivingSpawnEvent((EntityLiving)entity, world, (float)entity.field_70165_t, (float)entity.field_70163_u, (float)entity.field_70161_v))) {
                entity.func_180482_a(world.func_175649_E(pos), null);
                entity.func_110149_m(entity.func_110139_bj() * 2.0f);
                if (world.func_72838_d((Entity)entity)) {
                    final EntityFocusShield shield = new EntityFocusShield(world);
                    shield.setOwner((Entity)entity);
                    shield.setCasterID(entity.getPersistentID());
                    shield.setColor(6316128);
                    shield.setInfiniteLifespan();
                    if (world.func_175659_aa() == EnumDifficulty.HARD) {
                        shield.setMaxHealth(100.0f, false);
                        shield.setReflect(true);
                    }
                    else if (world.func_175659_aa() == EnumDifficulty.NORMAL) {
                        shield.setMaxHealth(50.0f, false);
                    }
                    else {
                        shield.setMaxHealth(20.0f, false);
                    }
                    shield.func_70606_j(shield.func_110138_aP());
                    world.func_72838_d((Entity)shield);
                }
            }
        }
    }
    
    public void onPostGeneration(final World world, final StructureBoundingBox structurebb) {
    }
    
    public static class TemplateProcessor implements IAdvancedTemplateProcessor
    {
        protected float chance;
        protected Random rand;
        
        public TemplateProcessor(final BlockPos pos, final PlacementSettings settings) {
            this.chance = settings.func_189948_f();
            this.rand = settings.func_189947_a(pos);
        }
        
        @Nullable
        public Template.BlockInfo func_189943_a(final World world, final BlockPos pos, final Template.BlockInfo blockInfo) {
            return (this.chance < 1.0f && this.rand.nextFloat() > this.chance) ? null : blockInfo;
        }
        
        protected boolean isStateWardable(final IBlockState state) {
            if (state.func_177230_c() == TABlocks.STONE) {
                final ITAStoneType.StoneType stone = (ITAStoneType.StoneType)state.func_177229_b((IProperty)ITAStoneType.STONE_TYPE);
                if (stone == ITAStoneType.StoneType.STONE_CRUSTED || stone == ITAStoneType.StoneType.STONE_CRUSTED_GLOWING) {
                    return false;
                }
            }
            else {
                if (state.func_177230_c() == BlocksTC.stonePorous) {
                    return false;
                }
                if (state.func_177230_c() == TABlocks.STRANGE_CRYSTAL) {
                    return false;
                }
                if (state.func_177230_c() == Blocks.field_150321_G) {
                    return false;
                }
                if (state.func_185904_a().func_76224_d()) {
                    return false;
                }
            }
            return true;
        }
        
        @Override
        public boolean shouldBlockBeWarded(final World world, final BlockPos pos, final Template.BlockInfo blockInfo) {
            return blockInfo.field_186244_c == null && this.isStateWardable(blockInfo.field_186243_b);
        }
    }
}
