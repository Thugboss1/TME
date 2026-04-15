// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture;

import java.util.HashMap;
import com.google.common.base.Preconditions;
import forestry.arboriculture.blocks.PropertyWoodType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Items;
import net.minecraft.block.BlockWoodSlab;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockNewLog;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockOldLog;
import net.minecraft.item.ItemStack;
import java.util.Arrays;
import forestry.api.arboriculture.EnumVanillaWoodType;
import net.minecraft.init.Blocks;
import forestry.arboriculture.blocks.BlockArbDoor;
import forestry.arboriculture.blocks.BlockForestryStairs;
import forestry.arboriculture.blocks.BlockForestryFenceGate;
import forestry.arboriculture.blocks.BlockForestryFence;
import forestry.arboriculture.blocks.BlockForestrySlab;
import forestry.arboriculture.blocks.BlockForestryPlanks;
import java.util.Iterator;
import forestry.arboriculture.blocks.BlockForestryLog;
import java.util.ArrayList;
import java.util.EnumMap;
import forestry.api.arboriculture.IWoodType;
import java.util.List;
import forestry.api.arboriculture.WoodBlockKind;
import java.util.Map;
import javax.annotation.Nullable;
import forestry.api.arboriculture.IWoodAccess;

public class WoodAccess implements IWoodAccess
{
    @Nullable
    private static WoodAccess INSTANCE;
    private final Map<WoodBlockKind, WoodMap> woodMaps;
    private final List<IWoodType> registeredWoodTypes;
    
    public static WoodAccess getInstance() {
        if (WoodAccess.INSTANCE == null) {
            WoodAccess.INSTANCE = new WoodAccess();
        }
        return WoodAccess.INSTANCE;
    }
    
    private WoodAccess() {
        this.woodMaps = new EnumMap<WoodBlockKind, WoodMap>(WoodBlockKind.class);
        this.registeredWoodTypes = new ArrayList<IWoodType>();
        for (final WoodBlockKind woodBlockKind : WoodBlockKind.values()) {
            this.woodMaps.put(woodBlockKind, new WoodMap(woodBlockKind));
        }
        this.registerVanilla();
    }
    
    public void registerLogs(final List<? extends BlockForestryLog> blocks) {
        for (final BlockForestryLog block : blocks) {
            this.registerWithVariants(block, WoodBlockKind.LOG, block.getVariant());
        }
    }
    
    public void registerPlanks(final List<? extends BlockForestryPlanks> blocks) {
        for (final BlockForestryPlanks block : blocks) {
            this.registerWithVariants(block, WoodBlockKind.PLANKS, block.getVariant());
        }
    }
    
    public void registerSlabs(final List<? extends BlockForestrySlab> blocks) {
        for (final BlockForestrySlab block : blocks) {
            this.registerWithVariants(block, WoodBlockKind.SLAB, block.getVariant());
        }
    }
    
    public void registerFences(final List<? extends BlockForestryFence> blocks) {
        for (final BlockForestryFence block : blocks) {
            this.registerWithVariants(block, WoodBlockKind.FENCE, block.getVariant());
        }
    }
    
    public void registerFenceGates(final List<BlockForestryFenceGate> blocks) {
        for (final BlockForestryFenceGate block : blocks) {
            this.registerWithoutVariants(block, WoodBlockKind.FENCE_GATE);
        }
    }
    
    public void registerStairs(final List<? extends BlockForestryStairs> blocks) {
        for (final BlockForestryStairs block : blocks) {
            this.registerWithoutVariants(block, WoodBlockKind.STAIRS);
        }
    }
    
    public void registerDoors(final List<BlockArbDoor> blocks) {
        for (final BlockArbDoor block : blocks) {
            this.registerWithoutVariants(block, WoodBlockKind.DOOR);
        }
    }
    
    private void registerVanilla() {
        final IBlockState defaultLogState = Blocks.field_150364_r.func_176223_P();
        final List<EnumVanillaWoodType> oldLogTypes = Arrays.asList(EnumVanillaWoodType.OAK, EnumVanillaWoodType.SPRUCE, EnumVanillaWoodType.BIRCH, EnumVanillaWoodType.JUNGLE);
        for (final EnumVanillaWoodType woodType : oldLogTypes) {
            final BlockPlanks.EnumType vanillaType = woodType.getVanillaType();
            final ItemStack itemStack = new ItemStack(Blocks.field_150364_r, 1, vanillaType.func_176839_a());
            final IBlockState blockState = defaultLogState.func_177226_a((IProperty)BlockOldLog.field_176301_b, (Comparable)vanillaType);
            this.register(woodType, WoodBlockKind.LOG, false, blockState, itemStack);
        }
        final IBlockState defaultLog2State = Blocks.field_150363_s.func_176223_P();
        final List<EnumVanillaWoodType> newLogTypes = Arrays.asList(EnumVanillaWoodType.ACACIA, EnumVanillaWoodType.DARK_OAK);
        for (final EnumVanillaWoodType woodType2 : newLogTypes) {
            final BlockPlanks.EnumType vanillaType2 = woodType2.getVanillaType();
            final ItemStack itemStack2 = new ItemStack(Blocks.field_150363_s, 1, vanillaType2.func_176839_a() - 4);
            final IBlockState blockState2 = defaultLog2State.func_177226_a((IProperty)BlockNewLog.field_176300_b, (Comparable)vanillaType2);
            this.register(woodType2, WoodBlockKind.LOG, false, blockState2, itemStack2);
        }
        final IBlockState defaultPlanksState = Blocks.field_150344_f.func_176223_P();
        final IBlockState defaultSlabState = Blocks.field_150376_bx.func_176223_P();
        for (final EnumVanillaWoodType woodType3 : EnumVanillaWoodType.VALUES) {
            final BlockPlanks.EnumType vanillaType3 = woodType3.getVanillaType();
            final ItemStack plankStack = new ItemStack(Blocks.field_150344_f, 1, vanillaType3.func_176839_a());
            final IBlockState plankState = defaultPlanksState.func_177226_a((IProperty)BlockPlanks.field_176383_a, (Comparable)vanillaType3);
            this.register(woodType3, WoodBlockKind.PLANKS, false, plankState, plankStack);
            final ItemStack slabStack = new ItemStack((Block)Blocks.field_150376_bx, 1, vanillaType3.func_176839_a());
            final IBlockState slabState = defaultSlabState.func_177226_a((IProperty)BlockWoodSlab.field_176557_b, (Comparable)vanillaType3);
            this.register(woodType3, WoodBlockKind.SLAB, false, slabState, slabStack);
        }
        this.register(EnumVanillaWoodType.OAK, WoodBlockKind.FENCE, false, Blocks.field_180407_aO.func_176223_P(), new ItemStack(Blocks.field_180407_aO));
        this.register(EnumVanillaWoodType.SPRUCE, WoodBlockKind.FENCE, false, Blocks.field_180408_aP.func_176223_P(), new ItemStack(Blocks.field_180408_aP));
        this.register(EnumVanillaWoodType.BIRCH, WoodBlockKind.FENCE, false, Blocks.field_180404_aQ.func_176223_P(), new ItemStack(Blocks.field_180404_aQ));
        this.register(EnumVanillaWoodType.JUNGLE, WoodBlockKind.FENCE, false, Blocks.field_180403_aR.func_176223_P(), new ItemStack(Blocks.field_180403_aR));
        this.register(EnumVanillaWoodType.ACACIA, WoodBlockKind.FENCE, false, Blocks.field_180405_aT.func_176223_P(), new ItemStack(Blocks.field_180405_aT));
        this.register(EnumVanillaWoodType.DARK_OAK, WoodBlockKind.FENCE, false, Blocks.field_180406_aS.func_176223_P(), new ItemStack(Blocks.field_180406_aS));
        this.register(EnumVanillaWoodType.OAK, WoodBlockKind.FENCE_GATE, false, Blocks.field_180390_bo.func_176223_P(), new ItemStack(Blocks.field_180390_bo));
        this.register(EnumVanillaWoodType.SPRUCE, WoodBlockKind.FENCE_GATE, false, Blocks.field_180391_bp.func_176223_P(), new ItemStack(Blocks.field_180391_bp));
        this.register(EnumVanillaWoodType.BIRCH, WoodBlockKind.FENCE_GATE, false, Blocks.field_180392_bq.func_176223_P(), new ItemStack(Blocks.field_180392_bq));
        this.register(EnumVanillaWoodType.JUNGLE, WoodBlockKind.FENCE_GATE, false, Blocks.field_180386_br.func_176223_P(), new ItemStack(Blocks.field_180386_br));
        this.register(EnumVanillaWoodType.ACACIA, WoodBlockKind.FENCE_GATE, false, Blocks.field_180387_bt.func_176223_P(), new ItemStack(Blocks.field_180387_bt));
        this.register(EnumVanillaWoodType.DARK_OAK, WoodBlockKind.FENCE_GATE, false, Blocks.field_180385_bs.func_176223_P(), new ItemStack(Blocks.field_180385_bs));
        this.register(EnumVanillaWoodType.OAK, WoodBlockKind.STAIRS, false, Blocks.field_150476_ad.func_176223_P(), new ItemStack(Blocks.field_150476_ad));
        this.register(EnumVanillaWoodType.SPRUCE, WoodBlockKind.STAIRS, false, Blocks.field_150485_bF.func_176223_P(), new ItemStack(Blocks.field_150485_bF));
        this.register(EnumVanillaWoodType.BIRCH, WoodBlockKind.STAIRS, false, Blocks.field_150487_bG.func_176223_P(), new ItemStack(Blocks.field_150487_bG));
        this.register(EnumVanillaWoodType.JUNGLE, WoodBlockKind.STAIRS, false, Blocks.field_150481_bH.func_176223_P(), new ItemStack(Blocks.field_150481_bH));
        this.register(EnumVanillaWoodType.ACACIA, WoodBlockKind.STAIRS, false, Blocks.field_150400_ck.func_176223_P(), new ItemStack(Blocks.field_150400_ck));
        this.register(EnumVanillaWoodType.DARK_OAK, WoodBlockKind.STAIRS, false, Blocks.field_150401_cl.func_176223_P(), new ItemStack(Blocks.field_150401_cl));
        this.register(EnumVanillaWoodType.OAK, WoodBlockKind.DOOR, false, Blocks.field_180413_ao.func_176223_P(), new ItemStack(Items.field_179570_aq));
        this.register(EnumVanillaWoodType.SPRUCE, WoodBlockKind.DOOR, false, Blocks.field_180414_ap.func_176223_P(), new ItemStack(Items.field_179569_ar));
        this.register(EnumVanillaWoodType.BIRCH, WoodBlockKind.DOOR, false, Blocks.field_180412_aq.func_176223_P(), new ItemStack(Items.field_179568_as));
        this.register(EnumVanillaWoodType.JUNGLE, WoodBlockKind.DOOR, false, Blocks.field_180411_ar.func_176223_P(), new ItemStack(Items.field_179567_at));
        this.register(EnumVanillaWoodType.ACACIA, WoodBlockKind.DOOR, false, Blocks.field_180410_as.func_176223_P(), new ItemStack(Items.field_179572_au));
        this.register(EnumVanillaWoodType.DARK_OAK, WoodBlockKind.DOOR, false, Blocks.field_180409_at.func_176223_P(), new ItemStack(Items.field_179571_av));
    }
    
    private <T extends Block & IWoodTyped, V extends Enum<V> & IWoodType> void registerWithVariants(final T woodTyped, final WoodBlockKind woodBlockKind, final PropertyWoodType<V> property) {
        final boolean fireproof = woodTyped.isFireproof();
        for (final V value : property.func_177700_c()) {
            final IBlockState blockState = woodTyped.func_176223_P().func_177226_a((IProperty)property, (Comparable)value);
            final int meta = woodTyped.func_176201_c(blockState);
            final IWoodType woodType = woodTyped.getWoodType(meta);
            final ItemStack itemStack = new ItemStack((Block)woodTyped, 1, meta);
            if (!(woodType instanceof EnumVanillaWoodType)) {
                ModuleArboriculture.proxy.registerWoodModel(woodTyped, true);
            }
            this.register(woodType, woodBlockKind, fireproof, blockState, itemStack);
        }
    }
    
    private <T extends Block & IWoodTyped> void registerWithoutVariants(final T woodTyped, final WoodBlockKind woodBlockKind) {
        final boolean fireproof = woodTyped.isFireproof();
        final IBlockState blockState = woodTyped.func_176223_P();
        final IWoodType woodType = woodTyped.getWoodType(0);
        final ItemStack itemStack = new ItemStack((Block)woodTyped);
        if (!(woodType instanceof EnumVanillaWoodType)) {
            ModuleArboriculture.proxy.registerWoodModel(woodTyped, false);
        }
        this.register(woodType, woodBlockKind, fireproof, blockState, itemStack);
    }
    
    @Override
    public void register(final IWoodType woodType, final WoodBlockKind woodBlockKind, boolean fireproof, final IBlockState blockState, final ItemStack itemStack) {
        if (woodBlockKind == WoodBlockKind.DOOR) {
            fireproof = true;
        }
        Preconditions.checkArgument(!itemStack.func_190926_b(), (Object)"Empty Itemstack");
        final WoodMap woodMap = this.woodMaps.get(woodBlockKind);
        if (!this.registeredWoodTypes.contains(woodType)) {
            this.registeredWoodTypes.add(woodType);
        }
        woodMap.getItem(fireproof).put(woodType, itemStack);
        woodMap.getBlock(fireproof).put(woodType, blockState);
    }
    
    @Override
    public ItemStack getStack(final IWoodType woodType, final WoodBlockKind woodBlockKind, boolean fireproof) {
        if (woodBlockKind == WoodBlockKind.DOOR) {
            fireproof = true;
        }
        final WoodMap woodMap = this.woodMaps.get(woodBlockKind);
        final ItemStack itemStack = woodMap.getItem(fireproof).get(woodType);
        if (itemStack == null) {
            final String errMessage = String.format("No stack found for %s %s %s", woodType, woodMap.getName(), fireproof ? "fireproof" : "non-fireproof");
            throw new IllegalStateException(errMessage);
        }
        return itemStack.func_77946_l();
    }
    
    @Override
    public IBlockState getBlock(final IWoodType woodType, final WoodBlockKind woodBlockKind, boolean fireproof) {
        if (woodBlockKind == WoodBlockKind.DOOR) {
            fireproof = true;
        }
        final WoodMap woodMap = this.woodMaps.get(woodBlockKind);
        final IBlockState blockState = woodMap.getBlock(fireproof).get(woodType);
        if (blockState == null) {
            final String errMessage = String.format("No block found for %s %s %s", woodType, woodMap.getName(), fireproof ? "fireproof" : "non-fireproof");
            throw new IllegalStateException(errMessage);
        }
        return blockState;
    }
    
    @Override
    public List<IWoodType> getRegisteredWoodTypes() {
        return this.registeredWoodTypes;
    }
    
    private static class WoodMap
    {
        private final Map<IWoodType, ItemStack> normalItems;
        private final Map<IWoodType, ItemStack> fireproofItems;
        private final Map<IWoodType, IBlockState> normalBlocks;
        private final Map<IWoodType, IBlockState> fireproofBlocks;
        private final WoodBlockKind woodBlockKind;
        
        public WoodMap(final WoodBlockKind woodBlockKind) {
            this.normalItems = new HashMap<IWoodType, ItemStack>();
            this.fireproofItems = new HashMap<IWoodType, ItemStack>();
            this.normalBlocks = new HashMap<IWoodType, IBlockState>();
            this.fireproofBlocks = new HashMap<IWoodType, IBlockState>();
            this.woodBlockKind = woodBlockKind;
        }
        
        public String getName() {
            return this.woodBlockKind.name();
        }
        
        public Map<IWoodType, ItemStack> getItem(final boolean fireproof) {
            return fireproof ? this.fireproofItems : this.normalItems;
        }
        
        public Map<IWoodType, IBlockState> getBlock(final boolean fireproof) {
            return fireproof ? this.fireproofBlocks : this.normalBlocks;
        }
    }
}
