// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.mutations;

import forestry.core.utils.Translator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.climate.IClimateProvider;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IAllele;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Collections;
import net.minecraft.item.Item;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import java.util.HashSet;
import net.minecraft.block.state.IBlockState;
import java.util.Set;
import forestry.api.genetics.IMutationCondition;

public class MutationConditionRequiresResource implements IMutationCondition
{
    private final Set<IBlockState> acceptedBlockStates;
    private final String displayName;
    
    public MutationConditionRequiresResource(final String oreDictName) {
        this.acceptedBlockStates = new HashSet<IBlockState>();
        this.displayName = oreDictName;
        for (final ItemStack ore : OreDictionary.getOres(oreDictName)) {
            if (!ore.func_190926_b()) {
                final Item oreItem = ore.func_77973_b();
                final Block oreBlock = Block.func_149634_a(oreItem);
                if (oreBlock == Blocks.field_150350_a) {
                    continue;
                }
                this.acceptedBlockStates.addAll((Collection<? extends IBlockState>)oreBlock.func_176194_O().func_177619_a());
            }
        }
    }
    
    public MutationConditionRequiresResource(final IBlockState... acceptedBlockStates) {
        Collections.addAll(this.acceptedBlockStates = new HashSet<IBlockState>(), acceptedBlockStates);
        this.displayName = acceptedBlockStates[0].func_177230_c().func_149732_F();
    }
    
    @Override
    public float getChance(final World world, BlockPos pos, final IAllele allele0, final IAllele allele1, final IGenome genome0, final IGenome genome1, final IClimateProvider climate) {
        TileEntity tile;
        do {
            pos = pos.func_177977_b();
            tile = TileUtil.getTile((IBlockAccess)world, pos);
        } while (tile instanceof IBeeHousing);
        final IBlockState blockState = world.func_180495_p(pos);
        return this.acceptedBlockStates.contains(blockState) ? 1.0f : 0.0f;
    }
    
    @Override
    public String getDescription() {
        return Translator.translateToLocalFormatted("for.mutation.condition.resource", this.displayName);
    }
}
