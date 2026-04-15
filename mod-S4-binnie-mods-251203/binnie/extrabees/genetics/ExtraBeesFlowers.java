// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.genetics;

import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import java.util.Collection;
import net.minecraft.util.NonNullList;
import forestry.api.genetics.IIndividual;
import net.minecraftforge.common.EnumPlantType;
import forestry.api.genetics.ICheckPollinatable;
import forestry.api.genetics.IFruitBearer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import binnie.extrabees.utils.Utils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import net.minecraft.init.Blocks;
import java.util.List;
import java.util.Iterator;
import forestry.api.genetics.IFlowerRegistry;
import forestry.api.genetics.IAllele;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.AlleleManager;
import net.minecraft.block.Block;
import forestry.api.apiculture.FlowerManager;
import binnie.core.util.I18N;
import forestry.api.genetics.IAlleleFlowers;
import forestry.api.genetics.IFlowerProvider;

public enum ExtraBeesFlowers implements IFlowerProvider, IAlleleFlowers
{
    WATER, 
    SUGAR, 
    ROCK, 
    BOOK, 
    DEAD, 
    REDSTONE, 
    WOOD, 
    LEAVES, 
    SAPLING, 
    FRUIT, 
    MYSTICAL;
    
    private final boolean dominant;
    
    private ExtraBeesFlowers() {
        this.dominant = true;
    }
    
    public static void doInit() {
        for (final ExtraBeesFlowers effect : values()) {
            effect.register();
        }
    }
    
    public String getUID() {
        return "extrabees.flower." + this.toString().toLowerCase();
    }
    
    public boolean isDominant() {
        return this.dominant;
    }
    
    public IFlowerProvider getProvider() {
        return (IFlowerProvider)this;
    }
    
    public String getDescription() {
        return I18N.localise("extrabees.flowers." + this.name().toLowerCase() + ".name");
    }
    
    public void register() {
        final IFlowerRegistry flowerRegistry = FlowerManager.flowerRegistry;
        for (final Block block : this.getAcceptableBlocks()) {
            flowerRegistry.registerAcceptableFlower(block, new String[] { this.getUID() });
        }
        switch (this) {
            case ROCK: {
                flowerRegistry.registerAcceptableFlowerRule((blockState, world, pos, flowerType) -> blockState.func_185904_a() == Material.field_151576_e, new String[] { this.getUID() });
                break;
            }
            case LEAVES: {
                flowerRegistry.registerAcceptableFlowerRule((blockState, world, pos, flowerType) -> blockState.func_177230_c().isLeaves(blockState, (IBlockAccess)world, pos), new String[] { this.getUID() });
                break;
            }
            case WOOD: {
                flowerRegistry.registerAcceptableFlowerRule((blockState, world, pos, flowerType) -> blockState.func_177230_c().isWood((IBlockAccess)world, pos), new String[] { this.getUID() });
                break;
            }
        }
        AlleleManager.alleleRegistry.registerAllele((IAllele)this, new IChromosomeType[] { (IChromosomeType)EnumBeeChromosome.FLOWER_PROVIDER });
    }
    
    public List<Block> getAcceptableBlocks() {
        switch (this) {
            case WATER: {
                return Collections.singletonList(Blocks.field_150392_bi);
            }
            case SUGAR: {
                return Collections.singletonList((Block)Blocks.field_150436_aH);
            }
            case ROCK: {
                return (List<Block>)ImmutableList.of((Object)Blocks.field_150347_e, (Object)Blocks.field_150348_b);
            }
            case BOOK: {
                return Collections.singletonList(Blocks.field_150342_X);
            }
            case REDSTONE: {
                return (List<Block>)ImmutableList.of((Object)Blocks.field_150429_aA, (Object)Blocks.field_150451_bX, (Object)Blocks.field_150450_ax, (Object)Blocks.field_150439_ay);
            }
            case DEAD: {
                return Collections.singletonList((Block)Blocks.field_150330_I);
            }
            case FRUIT: {
                return Collections.emptyList();
            }
            case SAPLING: {
                final ArrayList<Block> saplingBlocks = new ArrayList<Block>();
                for (final ItemStack itemStack : OreDictionary.getOres("treeSapling")) {
                    saplingBlocks.add(Block.func_149634_a(itemStack.func_77973_b()));
                }
                return saplingBlocks;
            }
            case MYSTICAL: {
                final Block flower = Utils.getBotaniaBlock("flower");
                return (flower == null) ? Collections.emptyList() : Collections.singletonList(flower);
            }
            default: {
                return Collections.emptyList();
            }
        }
    }
    
    public boolean isAcceptedFlower(final World world, final BlockPos pos) {
        final Block block = world.func_180495_p(pos).func_177230_c();
        switch (this) {
            case WATER: {
                return block == Blocks.field_150392_bi;
            }
            case ROCK: {
                return world.func_180495_p(pos).func_185904_a() == Material.field_151576_e;
            }
            case SUGAR: {
                return block == Blocks.field_150436_aH;
            }
            case BOOK: {
                return block == Blocks.field_150342_X;
            }
            case REDSTONE: {
                return block == Blocks.field_150429_aA;
            }
            case DEAD: {
                return block == Blocks.field_150330_I;
            }
            case WOOD: {
                return block.isWood((IBlockAccess)world, pos);
            }
            case FRUIT: {
                return world.func_175625_s(pos) instanceof IFruitBearer;
            }
            case LEAVES: {
                return block.isLeaves(world.func_180495_p(pos), (IBlockAccess)world, pos);
            }
            case SAPLING: {
                return block.getClass().getName().toLowerCase().contains("sapling");
            }
            case MYSTICAL: {
                return block == Utils.getBotaniaBlock("flower");
            }
            default: {
                return false;
            }
        }
    }
    
    public String getName() {
        return this.getDescription();
    }
    
    public String getUnlocalizedName() {
        return this.getUID();
    }
    
    public String getFlowerType() {
        return this.getUID();
    }
    
    public boolean isAcceptedPollinatable(final World world, final ICheckPollinatable pollinatable) {
        return pollinatable.getPlantType() != EnumPlantType.Nether;
    }
    
    public NonNullList<ItemStack> affectProducts(final World world, final IIndividual individual, final BlockPos pos, final NonNullList<ItemStack> products) {
        if (this == ExtraBeesFlowers.MYSTICAL) {
            final NonNullList<ItemStack> prods = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            prods.addAll((Collection)products);
            for (int k = 0; k < 50; ++k) {
                final int tX = 7;
                final int tY = 7;
                final int tZ = 3;
                final int x2 = pos.func_177958_n() - 7 + world.field_73012_v.nextInt(15);
                final int y2 = pos.func_177956_o() - 7 + world.field_73012_v.nextInt(15);
                final int z2 = pos.func_177952_p() - 3 + world.field_73012_v.nextInt(7);
                final BlockPos pos2 = new BlockPos(x2, y2, z2);
                final Block block = world.func_180495_p(pos2).func_177230_c();
                if (block == Utils.getBotaniaBlock("flower")) {
                    final int meta = world.func_180495_p(pos2).func_177230_c().func_176201_c(world.func_180495_p(pos2));
                    final Item item = Utils.getBotaniaItem("petal");
                    if (item != null) {
                        prods.add((Object)new ItemStack(item, 1, meta));
                    }
                }
            }
            return prods;
        }
        return products;
    }
}
