// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;
import vazkii.botania.api.state.enums.AltGrassVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModBlocks;
import java.util.HashSet;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.common.Botania;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDirt;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.common.MinecraftForge;
import vazkii.botania.api.item.IFloatingFlower;
import java.util.Set;
import gnu.trove.map.hash.TIntObjectHashMap;

public class ItemGrassSeeds extends ItemMod implements IFloatingFlowerVariant
{
    private static final TIntObjectHashMap<Set<BlockSwapper>> blockSwappers;
    private static final IFloatingFlower.IslandType[] ISLAND_TYPES;
    private static final int SUBTYPES = 9;
    
    public ItemGrassSeeds() {
        super("grassSeeds");
        this.func_77627_a(true);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 9; ++i) {
                list.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + stack.func_77952_i();
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float par8, final float par9, final float par10) {
        final IBlockState state = world.func_180495_p(pos);
        final ItemStack stack = player.func_184586_b(hand);
        if ((state.func_177230_c() == Blocks.field_150346_d && state.func_177229_b((IProperty)BlockDirt.field_176386_a) == BlockDirt.DirtType.DIRT) || (state.func_177230_c() == Blocks.field_150349_c && stack.func_77952_i() != 0)) {
            final int meta = stack.func_77952_i();
            if (!world.field_72995_K) {
                final BlockSwapper swapper = addBlockSwapper(world, pos, meta);
                world.func_180501_a(pos, swapper.stateToSet, 3);
                stack.func_190918_g(1);
            }
            else {
                for (int i = 0; i < 50; ++i) {
                    final double x = (Math.random() - 0.5) * 3.0;
                    final double y = Math.random() - 0.5 + 1.0;
                    final double z = (Math.random() - 0.5) * 3.0;
                    float r = 0.0f;
                    float g = 0.4f;
                    float b = 0.0f;
                    switch (meta) {
                        case 1: {
                            r = 0.5f;
                            g = 0.37f;
                            b = 0.0f;
                            break;
                        }
                        case 2: {
                            r = 0.27f;
                            g = 0.0f;
                            b = 0.33f;
                            break;
                        }
                        case 3: {
                            r = 0.4f;
                            g = 0.5f;
                            b = 0.05f;
                            break;
                        }
                        case 4: {
                            r = 0.75f;
                            g = 0.7f;
                            b = 0.0f;
                            break;
                        }
                        case 5: {
                            r = 0.0f;
                            g = 0.5f;
                            b = 0.1f;
                            break;
                        }
                        case 6: {
                            r = 0.75f;
                            g = 0.0f;
                            b = 0.0f;
                            break;
                        }
                        case 7: {
                            r = 0.0f;
                            g = 0.55f;
                            b = 0.55f;
                            break;
                        }
                        case 8: {
                            r = 0.4f;
                            g = 0.1f;
                            b = 0.4f;
                            break;
                        }
                    }
                    final float velMul = 0.025f;
                    Botania.proxy.wispFX(pos.func_177958_n() + 0.5 + x, pos.func_177956_o() + 0.5 + y, pos.func_177952_p() + 0.5 + z, r, g, b, (float)Math.random() * 0.15f + 0.15f, (float)(-x) * velMul, (float)(-y) * velMul, (float)(-z) * velMul);
                }
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerItemAppendMeta(this, 9, "grassSeeds");
    }
    
    @SubscribeEvent
    public void onTickEnd(final TickEvent.WorldTickEvent event) {
        if (event.world.field_72995_K) {
            return;
        }
        if (event.phase == TickEvent.Phase.END) {
            final int dim = event.world.field_73011_w.getDimension();
            if (ItemGrassSeeds.blockSwappers.containsKey(dim)) {
                final Set<BlockSwapper> swappers = (Set<BlockSwapper>)ItemGrassSeeds.blockSwappers.get(dim);
                final Iterator<BlockSwapper> iter = swappers.iterator();
                while (iter.hasNext()) {
                    final BlockSwapper next = iter.next();
                    if (next == null || !next.tick()) {
                        iter.remove();
                    }
                }
            }
        }
    }
    
    private static BlockSwapper addBlockSwapper(final World world, final BlockPos pos, final int meta) {
        final BlockSwapper swapper = swapperFromMeta(world, pos, meta);
        final int dim = world.field_73011_w.getDimension();
        if (!ItemGrassSeeds.blockSwappers.containsKey(dim)) {
            ItemGrassSeeds.blockSwappers.put(dim, (Object)new HashSet());
        }
        ((Set)ItemGrassSeeds.blockSwappers.get(dim)).add(swapper);
        return swapper;
    }
    
    private static BlockSwapper swapperFromMeta(final World world, final BlockPos pos, final int meta) {
        switch (meta) {
            case 1: {
                return new BlockSwapper(world, pos, Blocks.field_150346_d.func_176223_P().func_177226_a((IProperty)BlockDirt.field_176386_a, (Comparable)BlockDirt.DirtType.PODZOL));
            }
            case 2: {
                return new BlockSwapper(world, pos, Blocks.field_150391_bh.func_176223_P());
            }
            case 3: {
                return new BlockSwapper(world, pos, ModBlocks.altGrass.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.ALTGRASS_VARIANT, (Comparable)AltGrassVariant.DRY));
            }
            case 4: {
                return new BlockSwapper(world, pos, ModBlocks.altGrass.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.ALTGRASS_VARIANT, (Comparable)AltGrassVariant.GOLDEN));
            }
            case 5: {
                return new BlockSwapper(world, pos, ModBlocks.altGrass.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.ALTGRASS_VARIANT, (Comparable)AltGrassVariant.VIVID));
            }
            case 6: {
                return new BlockSwapper(world, pos, ModBlocks.altGrass.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.ALTGRASS_VARIANT, (Comparable)AltGrassVariant.SCORCHED));
            }
            case 7: {
                return new BlockSwapper(world, pos, ModBlocks.altGrass.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.ALTGRASS_VARIANT, (Comparable)AltGrassVariant.INFUSED));
            }
            case 8: {
                return new BlockSwapper(world, pos, ModBlocks.altGrass.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.ALTGRASS_VARIANT, (Comparable)AltGrassVariant.MUTATED));
            }
            default: {
                return new BlockSwapper(world, pos, Blocks.field_150349_c.func_176223_P());
            }
        }
    }
    
    @Override
    public IFloatingFlower.IslandType getIslandType(final ItemStack stack) {
        return ItemGrassSeeds.ISLAND_TYPES[Math.min(stack.func_77952_i(), ItemGrassSeeds.ISLAND_TYPES.length - 1)];
    }
    
    static {
        blockSwappers = new TIntObjectHashMap();
        ISLAND_TYPES = new IFloatingFlower.IslandType[] { IFloatingFlower.IslandType.GRASS, IFloatingFlower.IslandType.PODZOL, IFloatingFlower.IslandType.MYCEL, IFloatingFlower.IslandType.DRY, IFloatingFlower.IslandType.GOLDEN, IFloatingFlower.IslandType.VIVID, IFloatingFlower.IslandType.SCORCHED, IFloatingFlower.IslandType.INFUSED, IFloatingFlower.IslandType.MUTATED };
    }
    
    private static class BlockSwapper
    {
        public static final int RANGE = 3;
        public static final int TICK_RANGE = 1;
        private final World world;
        private final Random rand;
        private final IBlockState stateToSet;
        private final BlockPos startCoords;
        private int ticksExisted;
        
        public BlockSwapper(final World world, final BlockPos coords, final IBlockState state) {
            this.ticksExisted = 0;
            this.world = world;
            this.stateToSet = state;
            this.rand = new Random(coords.hashCode());
            this.startCoords = coords;
        }
        
        public boolean tick() {
            if (++this.ticksExisted % 20 == 0) {
                for (final BlockPos pos : BlockPos.func_177980_a(this.startCoords.func_177982_a(-3, 0, -3), this.startCoords.func_177982_a(3, 0, 3))) {
                    if (this.world.func_180495_p(pos) == this.stateToSet) {
                        this.tickBlock(pos);
                    }
                }
            }
            return this.ticksExisted < 80;
        }
        
        public void tickBlock(final BlockPos pos) {
            final List<BlockPos> validCoords = new ArrayList<BlockPos>();
            for (int xOffset = -1; xOffset <= 1; ++xOffset) {
                for (int zOffset = -1; zOffset <= 1; ++zOffset) {
                    if (xOffset != 0 || zOffset != 0) {
                        if (this.isValidSwapPosition(pos.func_177982_a(xOffset, 0, zOffset))) {
                            validCoords.add(pos.func_177982_a(xOffset, 0, zOffset));
                        }
                    }
                }
            }
            if (!validCoords.isEmpty()) {
                final BlockPos toSwap = validCoords.get(this.rand.nextInt(validCoords.size()));
                this.world.func_175656_a(toSwap, this.stateToSet);
            }
        }
        
        public boolean isValidSwapPosition(final BlockPos pos) {
            final IBlockState state = this.world.func_180495_p(pos);
            final Block block = state.func_177230_c();
            return (block == Blocks.field_150346_d || block == Blocks.field_150349_c) && (block != Blocks.field_150346_d || state.func_177229_b((IProperty)BlockDirt.field_176386_a) == BlockDirt.DirtType.DIRT) && this.world.func_180495_p(pos.func_177984_a()).getLightOpacity((IBlockAccess)this.world, pos.func_177984_a()) <= 1;
        }
    }
}
