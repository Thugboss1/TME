// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.gui.backend.WidgetEnergyStorage;
import com.mojang.realmsclient.gui.ChatFormatting;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import com.rwtema.extrautils2.gui.backend.WidgetTextDataScroll;
import com.rwtema.extrautils2.gui.backend.WidgetBackground;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.gui.backend.WidgetScrollBarServer;
import net.minecraft.init.Biomes;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.rwtema.extrautils2.gui.backend.WidgetTextData;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nullable;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.utils.TEHelper;
import com.rwtema.extrautils2.power.PowerManager;
import java.util.Random;
import com.rwtema.extrautils2.biome.BiomeManip;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraftforge.common.BiomeDictionary;
import gnu.trove.map.hash.TObjectIntHashMap;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import java.util.List;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.world.biome.Biome;
import java.util.EnumSet;
import com.rwtema.extrautils2.blocks.BlockTerraformer;
import com.rwtema.extrautils2.items.ItemBiomeMarker;
import com.rwtema.extrautils2.power.energy.XUEnergyStorage;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import net.minecraft.util.ITickable;

public class TileTerraformer extends TilePower implements ITickable, IDynamicHandler
{
    static final int MAX_CONTAINER_RANGE = 4;
    static final int MAX_TRANSFORMATION_RANGE = 64;
    static final int POWER_PER_TICK = 80;
    private static final int TRANSFORM_TIME = 20;
    final NBTSerializable.NBTMutableBlockPos targetPosition;
    public XUEnergyStorage energy;
    ItemBiomeMarker.ItemBiomeHandler targetBiome;
    NBTSerializable.Int range;
    NBTSerializable.Int transformTime;
    int findingCooldown;
    NBTSerializable.NBTEnumIntMap<BlockTerraformer.Type> currentStoredEnergy;
    EnumSet<BlockTerraformer.Type> present_set;
    
    public TileTerraformer() {
        this.targetPosition = this.registerNBT("targetpos", new NBTSerializable.NBTMutableBlockPos());
        this.energy = this.registerNBT("energy", new XUEnergyStorage(1600));
        this.targetBiome = this.registerNBT("biome", new ItemBiomeMarker.ItemBiomeHandler() {
            @Override
            protected void onContentsChanged() {
                TileTerraformer.this.func_70296_d();
            }
        });
        this.range = this.registerNBT("scantime", new NBTSerializable.Int());
        this.transformTime = this.registerNBT("transformtime", new NBTSerializable.Int());
        this.findingCooldown = 0;
        this.currentStoredEnergy = this.registerNBT("loadedEnergy", new NBTSerializable.NBTEnumIntMap<BlockTerraformer.Type>(BlockTerraformer.Type.class));
        this.present_set = EnumSet.noneOf(BlockTerraformer.Type.class);
    }
    
    public static boolean isHostile(final Biome biome) {
        final List<Biome.SpawnListEntry> spawnableList = biome.func_76747_a(EnumCreatureType.MONSTER);
        return !spawnableList.isEmpty();
    }
    
    @Nonnull
    public static String getName(final BlockTerraformer.Type type) {
        return getStack(type).func_82833_r();
    }
    
    @Nonnull
    public static ItemStack getStack(final BlockTerraformer.Type type) {
        return XU2Entries.terraformer.newStack(1, XU2Entries.terraformer.value.func_176223_P().func_177226_a((IProperty)BlockTerraformer.TYPE, (Comparable)type));
    }
    
    public static TObjectIntHashMap<BlockTerraformer.Type> getTransformationRequirements(final Biome current, final Biome target) {
        final TObjectIntHashMap<BlockTerraformer.Type> map = (TObjectIntHashMap<BlockTerraformer.Type>)new TObjectIntHashMap(10, 0.5f, 0);
        final float tempDiff = target.func_185353_n() - current.func_185353_n();
        final float rainDiff = target.func_76727_i() - current.func_76727_i();
        if (tempDiff > 0.0f) {
            final int v = (int)Math.floor(tempDiff * 15.0f);
            map.adjustOrPutValue((Object)BlockTerraformer.Type.HEATER, v, v);
        }
        else if (tempDiff < 0.0f) {
            final int v = (int)Math.floor(-tempDiff * 15.0f);
            map.adjustOrPutValue((Object)BlockTerraformer.Type.COOLER, v, v);
        }
        if (rainDiff > 0.0f) {
            final int v = (int)Math.floor(rainDiff * 20.0f);
            map.adjustOrPutValue((Object)BlockTerraformer.Type.HUMIDIFIER, v, v);
        }
        else if (rainDiff < 0.0f) {
            final int v = (int)Math.floor(-rainDiff * 20.0f);
            map.adjustOrPutValue((Object)BlockTerraformer.Type.DEHUMIDIFIER, v, v);
        }
        final Set<BiomeDictionary.Type> removedTraits = getTraitsDiff(target, current);
        final Set<BiomeDictionary.Type> addedTraits = getTraitsDiff(current, target);
        alter(map, addedTraits, removedTraits, BlockTerraformer.Type.HUMIDIFIER, BlockTerraformer.Type.DEHUMIDIFIER, 4, 4, BiomeDictionary.Type.JUNGLE, BiomeDictionary.Type.WET, BiomeDictionary.Type.LUSH);
        alter(map, addedTraits, removedTraits, BlockTerraformer.Type.DEHUMIDIFIER, BlockTerraformer.Type.HUMIDIFIER, 4, 4, BiomeDictionary.Type.DEAD, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SAVANNA);
        alter(map, addedTraits, removedTraits, BlockTerraformer.Type.MAGIC_INFUSER, BlockTerraformer.Type.MAGIC_INFUSER, 10, 10, BiomeDictionary.Type.MAGICAL, BiomeDictionary.Type.END, BiomeDictionary.Type.NETHER);
        for (final Pair<BlockTerraformer.Type, BlockTerraformer.Type> opposite : BlockTerraformer.OPPOSITES) {
            final int l = map.get(opposite.getLeft());
            final int r = map.get(opposite.getRight());
            if (l == 0 && r == 0) {
                continue;
            }
            if (l == r) {
                map.remove(opposite.getLeft());
            }
            else if (l < r) {
                map.remove(opposite.getLeft());
            }
            else {
                if (r >= l) {
                    continue;
                }
                map.remove(opposite.getRight());
            }
        }
        if (!isHostile(target) && isHostile(current)) {
            map.adjustOrPutValue((Object)BlockTerraformer.Type.DEHOSTILIFIER, 10, 10);
        }
        return map;
    }
    
    public static void alter(final TObjectIntHashMap<BlockTerraformer.Type> map, final Set<BiomeDictionary.Type> addedTraits, final Set<BiomeDictionary.Type> removedTraits, final BlockTerraformer.Type plusType, final BlockTerraformer.Type removeType, final int addAmount, final int remove_amount, final BiomeDictionary.Type... biomeTypes) {
        for (final BiomeDictionary.Type type : biomeTypes) {
            if (addedTraits.contains(type)) {
                map.adjustOrPutValue((Object)plusType, addAmount, addAmount);
            }
            if (removedTraits.contains(type)) {
                map.adjustOrPutValue((Object)removeType, remove_amount, remove_amount);
            }
        }
    }
    
    public static Set<BiomeDictionary.Type> getTraitsDiff(final Biome a, final Biome b) {
        final HashSet<BiomeDictionary.Type> set = new HashSet<BiomeDictionary.Type>();
        for (final BiomeDictionary.Type type : CompatHelper.getTypesForBiome(b)) {
            set.add(type);
        }
        for (final BiomeDictionary.Type type : CompatHelper.getTypesForBiome(a)) {
            set.remove(type);
        }
        return set;
    }
    
    protected Iterable<ItemStack> getDropHandler() {
        return InventoryHelper.getItemHandlerIterator((IItemHandler)this.targetBiome);
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final Biome target = this.targetBiome.getBiome();
        if (target == null) {
            return;
        }
        if (this.range.value < 0) {
            return;
        }
        if (this.targetPosition.equals(BlockPos.field_177992_a)) {
            if (this.findingCooldown > 0) {
                --this.findingCooldown;
                return;
            }
            final BlockPos.MutableBlockPos temp_pos = new BlockPos.MutableBlockPos();
            final int range = MathHelper.func_76125_a(this.range.value, 0, 64);
            final Random rand = this.field_145850_b.field_73012_v;
            if (range == 0) {
                final Biome biome1 = this.field_145850_b.getBiomeForCoordsBody(this.field_174879_c);
                if (biome1 != target) {
                    this.targetPosition.func_181079_c(this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p());
                }
            }
            else {
                int curBest = Integer.MAX_VALUE;
                for (int i = 0; i < 100; ++i) {
                    final int x = rand.nextInt(range * 2 + 1) - range;
                    final int z = rand.nextInt(range * 2 + 1) - range;
                    temp_pos.func_181079_c(this.field_174879_c.func_177958_n() + x, this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p() + z);
                    if (this.field_145850_b.func_175667_e((BlockPos)temp_pos)) {
                        final Biome biome2 = this.field_145850_b.getBiomeForCoordsBody((BlockPos)temp_pos);
                        if (biome2 != target) {
                            final int d = x * x + z * z;
                            if (d < curBest) {
                                curBest = d;
                                this.targetPosition.func_189533_g((Vec3i)temp_pos);
                            }
                        }
                    }
                }
            }
            if (this.targetPosition.equals(BlockPos.field_177992_a)) {
                this.findingCooldown = 20;
                return;
            }
        }
        if (this.targetPosition.equals(BlockPos.field_177992_a)) {
            return;
        }
        if (!this.field_145850_b.func_175667_e((BlockPos)this.targetPosition)) {
            this.targetPosition.func_189533_g((Vec3i)BlockPos.field_177992_a);
            this.transformTime.value = 0;
            return;
        }
        final Biome curBiome = this.field_145850_b.getBiomeForCoordsBody((BlockPos)this.targetPosition);
        if (curBiome == target) {
            this.targetPosition.func_189533_g((Vec3i)BlockPos.field_177992_a);
            this.transformTime.value = 0;
            return;
        }
        final TObjectIntHashMap<BlockTerraformer.Type> map = getTransformationRequirements(curBiome, target);
        if (this.transformTime.value <= 0) {
            boolean needsEnergy = false;
            for (final BlockTerraformer.Type type : map.keySet()) {
                if (this.currentStoredEnergy.map.get((Object)type) < map.get((Object)type)) {
                    needsEnergy = true;
                    break;
                }
            }
            if (!needsEnergy) {
                this.transformTime.value = 20;
            }
            else {
                final List<TileTerraformerClimograph> containers = this.getTileTerraformerContainers();
                this.present_set.clear();
                for (final TileTerraformerClimograph container : containers) {
                    final BlockTerraformer.Type type2 = container.getType();
                    this.present_set.add(type2);
                    if (container.hasAntenna == Boolean.TRUE) {
                        if (container.level.value <= 0) {
                            continue;
                        }
                        final int toAdd = map.get((Object)type2) - this.currentStoredEnergy.map.get((Object)type2);
                        if (toAdd <= 0) {
                            continue;
                        }
                        final NBTSerializable.Int level = container.level;
                        level.value -= toAdd;
                        this.currentStoredEnergy.map.adjustOrPutValue((Object)type2, toAdd, toAdd);
                    }
                }
            }
            return;
        }
        final List<TileTerraformerClimograph> containers2 = this.getTileTerraformerContainers();
        this.present_set.clear();
        for (final TileTerraformerClimograph container2 : containers2) {
            final BlockTerraformer.Type type3 = container2.getType();
            if (map.containsKey((Object)type3)) {
                this.present_set.add(type3);
                if (this.present_set.size() >= map.size()) {
                    break;
                }
                continue;
            }
        }
        if (this.present_set.size() < map.size()) {
            return;
        }
        for (final TileTerraformerClimograph container2 : containers2) {
            if (map.containsKey((Object)container2.getType())) {
                if (container2.sprinkerActive == 0) {
                    container2.markForUpdate();
                }
                container2.sprinkerActive = 200;
            }
        }
        if (this.energy.extractEnergy(80, true) < 80) {
            return;
        }
        this.energy.extractEnergy(80, false);
        final NBTSerializable.Int transformTime = this.transformTime;
        --transformTime.value;
        if (this.transformTime.value == 0) {
            BiomeManip.setBiome(this.field_145850_b, target, this.targetPosition.func_185334_h());
            this.targetPosition.func_189533_g((Vec3i)BlockPos.field_177992_a);
            this.transformTime.value = 0;
            this.currentStoredEnergy.map.clear();
            this.func_73660_a();
        }
    }
    
    private List<TileTerraformerClimograph> getTileTerraformerContainers() {
        return TEHelper.get(this.field_145850_b, this.field_174879_c, 4, value -> value instanceof TileTerraformerClimograph && PowerManager.areFreqOnSameGrid(this.frequency(), ((TileTerraformerClimograph)value).frequency()));
    }
    
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new ContainerTerraformer(this, player);
    }
    
    public float getPower() {
        return Float.NaN;
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    @Nullable
    public IEnergyStorage getEnergyHandler(final EnumFacing facing) {
        return (IEnergyStorage)this.energy;
    }
    
    public static class ContainerTerraformer extends DynamicContainerTile
    {
        public ContainerTerraformer(final TileTerraformer tile, final EntityPlayer player) {
            super(tile);
            this.addTitle(TileTerraformer.getName(BlockTerraformer.Type.CONTROLLER));
            this.addWidget(tile.targetBiome.getSlot(4, 15));
            this.addWidget(new WidgetTextData(28, 18, 90) {
                @Override
                public void addToDescription(final XUPacketBuffer packet) {
                    final Biome biome = tile.targetBiome.getBiome();
                    if (biome == null || tile.targetPosition.equals(BlockPos.field_177992_a)) {
                        packet.writeBoolean(false);
                        return;
                    }
                    packet.writeBoolean(true);
                    final Biome current = tile.field_145850_b.func_180494_b((BlockPos)tile.targetPosition);
                    packet.writeInt(Biome.field_185377_q.func_148757_b((Object)biome));
                    packet.writeInt(Biome.field_185377_q.func_148757_b((Object)current));
                }
                
                @Override
                protected String constructText(final XUPacketBuffer packet) {
                    if (!packet.readBoolean()) {
                        return "";
                    }
                    Biome biome = Biome.func_150568_d(packet.readInt());
                    Biome current = Biome.func_150568_d(packet.readInt());
                    biome = ((biome == null) ? Biomes.field_76772_c : biome);
                    current = ((current == null) ? Biomes.field_76772_c : current);
                    return current.func_185359_l() + " -> " + biome.func_185359_l();
                }
            });
            final WidgetScrollBarServer scrollBar = new WidgetScrollBarServer(4, 35, 70, 0, 64) {
                @Override
                public int getValueServer() {
                    return tile.range.value;
                }
                
                @Override
                public void setValueServer(final int level) {
                    if (tile.range.value > level) {
                        final BlockPos subtract = tile.targetPosition.func_177973_b((Vec3i)tile.field_174879_c);
                        if (Math.abs(subtract.func_177958_n()) > level || Math.abs(subtract.func_177952_p()) > level) {
                            tile.targetPosition.func_189533_g((Vec3i)BlockPos.field_177992_a);
                        }
                    }
                    tile.range.value = level;
                }
                
                @Override
                public List<String> getToolTip() {
                    return (List<String>)ImmutableList.of((Object)Lang.translateArgs("Range: %s", this.scrollValue));
                }
            };
            this.addWidget(scrollBar);
            final int widthtemp = 160;
            this.addWidget(new WidgetBackground(22, 35, 142, 70, DynamicContainer.texBackgroundBorder));
            final int border = 2;
            final WidgetTextDataScroll textData = new WidgetTextDataScroll(22 + border, 35 + border, 142 - border * 2, 70 - border * 2) {
                @Override
                public void addToDescription(final XUPacketBuffer packet) {
                    packet.writeInt(tile.range.value);
                    final Biome biome = tile.targetBiome.getBiome();
                    packet.writeBoolean(biome != null);
                    if (biome == null) {
                        packet.writeBlockPos(BlockPos.field_177992_a);
                        return;
                    }
                    packet.writeBlockPos((BlockPos)tile.targetPosition);
                    if (tile.targetPosition.equals(BlockPos.field_177992_a)) {
                        return;
                    }
                    final Biome current = tile.field_145850_b.func_180494_b((BlockPos)tile.targetPosition);
                    packet.writeInt(Biome.field_185377_q.func_148757_b((Object)biome));
                    packet.writeInt(Biome.field_185377_q.func_148757_b((Object)current));
                    packet.writeInt(tile.transformTime.value);
                    final TObjectIntHashMap<BlockTerraformer.Type> transformationRequirements = TileTerraformer.getTransformationRequirements(current, biome);
                    packet.writeShort(transformationRequirements.size());
                    final HashSet<BlockTerraformer.Type> missingTypes = new HashSet<BlockTerraformer.Type>();
                    for (final BlockTerraformer.Type type : transformationRequirements.keySet()) {
                        packet.writeByte(type.ordinal());
                        packet.writeInt(tile.currentStoredEnergy.map.get((Object)type));
                        packet.writeInt(transformationRequirements.get((Object)type));
                        if (!tile.present_set.contains(type)) {
                            missingTypes.add(type);
                        }
                    }
                    packet.writeShort(missingTypes.size());
                    for (final BlockTerraformer.Type missingType : missingTypes) {
                        packet.writeByte(missingType.ordinal());
                    }
                }
                
                @Override
                protected String constructText(final XUPacketBuffer packet) {
                    final int range = packet.readInt();
                    packet.readBoolean();
                    final BlockPos pos = packet.readBlockPos();
                    if (!pos.equals((Object)BlockPos.field_177992_a)) {
                        final StringBuilder builder = new StringBuilder();
                        builder.append(Lang.translateArgs("Processing %s, %s, %s", pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p())).append('\n');
                        final Biome biome = Biome.func_150568_d(packet.readInt());
                        final Biome current = Biome.func_150568_d(packet.readInt());
                        final int time = packet.readInt();
                        builder.append(Lang.translateArgs("Transform Time: %s", time)).append("\n\n");
                        for (int n = packet.readShort(), i = 0; i < n; ++i) {
                            final BlockTerraformer.Type type = BlockTerraformer.Type.values()[packet.readUnsignedByte()];
                            builder.append(TileTerraformer.getName(type));
                            builder.append(" (").append(StringHelper.format(packet.readInt())).append("/").append(StringHelper.format(packet.readInt())).append(")\n");
                        }
                        final int n = packet.readShort();
                        if (n > 0) {
                            builder.append("\n").append(ChatFormatting.RED).append(Lang.translate("Missing Climographs:")).append('\n');
                            for (int i = 0; i < n; ++i) {
                                final BlockTerraformer.Type type = BlockTerraformer.Type.values()[packet.readUnsignedByte()];
                                builder.append("    - ").append(TileTerraformer.getName(type)).append("\n");
                            }
                            builder.append(Lang.translateArgs("Place Climographs within %s blocks of Terraformer", 4));
                        }
                        return builder.toString();
                    }
                    if (tile.targetBiome.isEmpty()) {
                        return Lang.translate("No biome marker.");
                    }
                    return Lang.translate("Searching...");
                }
            };
            this.addWidget(textData);
            this.crop();
            this.addWidget(new WidgetEnergyStorage(this.width, (this.height - 54) / 2, (IEnergyStorage)tile.energy));
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
    }
}
