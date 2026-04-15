// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.gui.backend.WidgetEnergyStorage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.utils.Lang;
import com.mojang.realmsclient.gui.ChatFormatting;
import com.rwtema.extrautils2.gui.backend.WidgetText;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import com.rwtema.extrautils2.gui.backend.WidgetTextData;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.WidgetProgressArrowBase;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import net.minecraft.init.Items;
import com.rwtema.extrautils2.utils.datastructures.ItemRef;
import net.minecraft.init.Blocks;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import java.util.Random;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.util.EnumParticleTypes;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import com.rwtema.extrautils2.utils.helpers.CollectionHelper;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.block.properties.IProperty;
import javax.annotation.Nullable;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.itemhandler.SingleStackHandler;
import com.rwtema.extrautils2.itemhandler.ItemHandlerFilterInsertion;
import com.rwtema.extrautils2.power.energy.XUEnergyStorage;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import net.minecraft.item.ItemStack;
import java.util.function.Consumer;
import com.rwtema.extrautils2.items.itemmatching.IMatcherMaker;
import org.apache.commons.lang3.tuple.Pair;
import com.rwtema.extrautils2.blocks.BlockTerraformer;
import com.google.common.collect.HashMultimap;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import net.minecraft.util.ITickable;

public class TileTerraformerClimograph extends TilePower implements ITickable, IDynamicHandler
{
    public static final HashMultimap<BlockTerraformer.Type, Pair<IMatcherMaker, Integer>> inputTypes;
    public static final int INCREASE_MULTIPLIER = 40;
    static final int POWER_PER_OPERATION = 1000;
    public static Consumer<ItemStack> lookUpRecipes;
    public Boolean hasAntenna;
    public NBTSerializable.Int level;
    public XUEnergyStorage energy;
    int sprinkerActive;
    private BlockTerraformer.Type type;
    ItemHandlerFilterInsertion<SingleStackHandler> handler;
    
    public TileTerraformerClimograph() {
        this.level = this.registerNBT("level", new NBTSerializable.Int());
        this.energy = this.registerNBT("energy", new XUEnergyStorage(20000));
        this.sprinkerActive = 0;
        this.handler = new ItemHandlerFilterInsertion<SingleStackHandler>((SingleStackHandler)this.registerNBT("contents", new SingleStackHandler() {
            @Override
            protected int getStackLimit(@Nonnull final ItemStack stack) {
                if (stack.func_77973_b().hasContainerItem(stack)) {
                    return 1;
                }
                return super.getStackLimit(stack);
            }
            
            @Override
            protected void onContentsChanged() {
                TileTerraformerClimograph.this.func_70296_d();
            }
        })) {
            @Override
            public boolean isValid(@Nonnull final ItemStack stack) {
                for (final Pair<IMatcherMaker, Integer> pair : TileTerraformerClimograph.inputTypes.get((Object)TileTerraformerClimograph.this.getType())) {
                    if (((IMatcherMaker)pair.getKey()).matchesItemStack(stack)) {
                        return true;
                    }
                }
                return false;
            }
        };
    }
    
    public static void register(final BlockTerraformer.Type type, final IMatcherMaker matcher, final int amount) {
        TileTerraformerClimograph.inputTypes.put((Object)type, (Object)Pair.of((Object)matcher, (Object)amount));
    }
    
    private static void registerEntry(final BlockTerraformer.Type heater, final Pair<IMatcherMaker, Integer> of) {
        TileTerraformerClimograph.inputTypes.put((Object)heater, (Object)of);
    }
    
    @Nullable
    public IEnergyStorage getEnergyHandler(final EnumFacing facing) {
        return (IEnergyStorage)this.energy;
    }
    
    public BlockTerraformer.Type getType() {
        if (this.type == null) {
            this.type = (BlockTerraformer.Type)this.getBlockState().func_177229_b((IProperty)BlockTerraformer.TYPE);
        }
        return this.type;
    }
    
    public IItemHandler getItemHandler(final EnumFacing facing) {
        return (IItemHandler)this.handler;
    }
    
    public void onNeighborBlockChange(final World worldIn, final BlockPos pos, final IBlockState state, final Block neighborBlock) {
        this.hasAntenna = null;
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        super.addToDescriptionPacket(packet);
        packet.writeInt(this.sprinkerActive);
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        super.handleDescriptionPacket(packet);
        this.sprinkerActive = packet.readInt();
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            if (this.sprinkerActive > 0 && this.hasAntennaAbove()) {
                final int[] colors = this.getType().colors;
                if (colors == null || colors.length == 0) {
                    return;
                }
                for (int i = 0; i < 10; ++i) {
                    final Random rand = this.field_145850_b.field_73012_v;
                    final EnumFacing facing = CollectionHelper.getRandomElementArray(EnumFacing.field_176754_o);
                    final double x = this.field_174879_c.func_177958_n() + 0.5 + (facing.func_82601_c() * 5 + rand.nextFloat() * 2.0f - 1.0f) / 16.0;
                    final double y = this.field_174879_c.func_177956_o() + 1 + (5.0 + rand.nextFloat() * 11.5) / 16.0;
                    final double z = this.field_174879_c.func_177952_p() + 0.5 + (facing.func_82599_e() * 5 + rand.nextFloat() * 2.0f - 1.0f) / 16.0;
                    final int color = colors[rand.nextInt(colors.length)];
                    double r = ColorHelper.getRF(color);
                    final double g = ColorHelper.getGF(color);
                    final double b = ColorHelper.getBF(color);
                    if (r == 0.0) {
                        r = 1.0E-4;
                    }
                    this.field_145850_b.func_175688_a(EnumParticleTypes.REDSTONE, x, y, z, r, g, b, new int[0]);
                }
            }
            return;
        }
        if (this.sprinkerActive > 0) {
            --this.sprinkerActive;
            this.markForUpdate();
        }
        if (this.hasAntenna == null) {
            this.hasAntenna = this.hasAntennaAbove();
        }
        if (this.hasAntenna == Boolean.FALSE) {
            return;
        }
        final ItemStack stack = this.handler.original.extractItem(0, 1, true);
        if (StackHelper.isNonNull(stack)) {
            int increase = 0;
            for (final Pair<IMatcherMaker, Integer> pair : TileTerraformerClimograph.inputTypes.get((Object)this.getType())) {
                if (((IMatcherMaker)pair.getKey()).matchesItemStack(stack)) {
                    increase = Math.max(increase, (int)pair.getValue());
                }
            }
            if (increase > 0) {
                increase *= 40;
                if (this.level.value > increase / 2) {
                    return;
                }
                if (this.energy.extractEnergy(1000, true) != 1000) {
                    return;
                }
                this.energy.extractEnergy(1000, false);
                if (stack.func_77973_b().hasContainerItem(stack)) {
                    this.handler.original.setStack(stack.func_77973_b().getContainerItem(stack));
                }
                else {
                    this.handler.original.extractItem(0, 1, false);
                }
                final NBTSerializable.Int level = this.level;
                level.value += increase;
            }
        }
    }
    
    private boolean hasAntennaAbove() {
        return this.field_145850_b.func_180495_p(this.field_174879_c.func_177984_a()) == XU2Entries.terraformer.value.func_176223_P().func_177226_a((IProperty)BlockTerraformer.TYPE, (Comparable)BlockTerraformer.Type.ANTENNA);
    }
    
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new Container(this, player);
    }
    
    public float getPower() {
        return Float.NaN;
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    static {
        inputTypes = HashMultimap.create();
        TileTerraformerClimograph.lookUpRecipes = null;
        register(BlockTerraformer.Type.COOLER, ItemRef.wrap(Blocks.field_150432_aD), 8);
        register(BlockTerraformer.Type.COOLER, ItemRef.wrap(Blocks.field_150403_cj), 8);
        register(BlockTerraformer.Type.COOLER, ItemRef.wrap(Items.field_151131_as), 1);
        register(BlockTerraformer.Type.HEATER, ItemRef.wrap(Items.field_151129_at), 4);
        register(BlockTerraformer.Type.HEATER, ItemRef.wrap(Items.field_151072_bj), 8);
        registerEntry(BlockTerraformer.Type.HEATER, (Pair<IMatcherMaker, Integer>)Pair.of((Object)ItemRef.wrap(Items.field_151065_br), (Object)1));
        register(BlockTerraformer.Type.HUMIDIFIER, ItemRef.wrap(Items.field_151131_as), 1);
        register(BlockTerraformer.Type.HUMIDIFIER, new IMatcherMaker.MatcherMakerOreDic("sugarcane"), 4);
        register(BlockTerraformer.Type.HUMIDIFIER, ItemRef.wrap(Blocks.field_150392_bi), 8);
        register(BlockTerraformer.Type.DEHUMIDIFIER, new IMatcherMaker.MatcherMakerOreDic("sand"), 1);
        register(BlockTerraformer.Type.DEHUMIDIFIER, new IMatcherMaker.MatcherMakerOreDic("blockCactus"), 4);
        register(BlockTerraformer.Type.MAGIC_INFUSER, ItemRef.wrap(Items.field_151062_by), 4);
        register(BlockTerraformer.Type.MAGIC_INFUSER, ItemRef.wrap(Items.field_151134_bR), 16);
        register(BlockTerraformer.Type.MAGIC_INFUSER, new IMatcherMaker.MatcherMakerOreDic("gemLapis"), 1);
        register(BlockTerraformer.Type.MAGIC_INFUSER, ItemRef.wrap(XU2Entries.magical_wood.get()), 16);
        register(BlockTerraformer.Type.MAGIC_ABSORBTION, ItemRef.wrap(Items.field_151122_aG), 2);
        register(BlockTerraformer.Type.MAGIC_ABSORBTION, new IMatcherMaker.MatcherMakerOreDic("ingotGold"), 2);
        register(BlockTerraformer.Type.DEHOSTILIFIER, ItemRef.wrap(Items.field_151156_bN), 16);
    }
    
    public static class Container extends DynamicContainerTile
    {
        public Container(final TileTerraformerClimograph tile, final EntityPlayer player) {
            super(tile);
            this.addTitle(XU2Entries.terraformer.newStack(1, XU2Entries.terraformer.value.func_176223_P().func_177226_a((IProperty)BlockTerraformer.TYPE, (Comparable)tile.getType())).func_82833_r());
            final int y = 29;
            final WidgetProgressArrowBase w = new WidgetProgressArrowBase(74, 30, (byte)0);
            this.addWidget(w);
            this.addWidget(WidgetProgressArrowBase.getJEIWidget((TileTerraformerClimograph.lookUpRecipes != null) ? (() -> TileTerraformerClimograph.lookUpRecipes.accept(TileTerraformer.getStack(tile.getType()))) : null, w));
            this.addWidget(new WidgetSlotItemHandler((IItemHandler)tile.handler.getGUIVariant(), 0, w.getX() - 18 - 4, 29));
            this.addWidget(new WidgetTextData(w.getX() + w.getW() + 6, 34, 60, 9, 1, 4210752) {
                @Override
                public void addToDescription(final XUPacketBuffer packet) {
                    packet.writeInt(tile.level.value);
                }
                
                @Override
                protected String constructText(final XUPacketBuffer packet) {
                    return StringHelper.format(packet.readInt()) + " TF";
                }
            });
            this.addWidget(new WidgetText(55, 55, 60, 9, 0, 6291456, "") {
                @SideOnly(Side.CLIENT)
                @Override
                public String getMsgClient() {
                    if (!tile.hasAntennaAbove()) {
                        return ChatFormatting.RED + Lang.translate("Missing antenna");
                    }
                    return "";
                }
            });
            this.addWidget(new WidgetEnergyStorage(this.width - 4 - 18, 17, (IEnergyStorage)tile.energy));
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
    }
}
