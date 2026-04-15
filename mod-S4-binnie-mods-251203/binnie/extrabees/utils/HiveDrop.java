// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.utils;

import forestry.api.apiculture.IBee;
import java.util.Iterator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.apiculture.IAlleleBeeSpecies;
import forestry.apiculture.genetics.IBeeDefinition;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import forestry.api.genetics.IAllele;
import forestry.api.apiculture.IHiveDrop;

public class HiveDrop implements IHiveDrop
{
    private final IAllele[] template;
    private final NonNullList<ItemStack> extra;
    private final double chance;
    private double ignobleShare;
    
    public HiveDrop(final IBeeDefinition species, final double chance) {
        this(species.getTemplate(), (NonNullList<ItemStack>)NonNullList.func_191196_a(), chance);
    }
    
    public HiveDrop(final IAlleleBeeSpecies species, final double chance) {
        this(Utils.getBeeRoot().getTemplate((IAlleleSpecies)species), (NonNullList<ItemStack>)NonNullList.func_191196_a(), chance);
    }
    
    public HiveDrop(final IAllele[] template, final NonNullList<ItemStack> extra, final double chance) {
        this.ignobleShare = 0.0;
        this.extra = extra;
        this.template = template;
        this.chance = chance;
    }
    
    public HiveDrop setIgnobleShare(final double share) {
        this.ignobleShare = share;
        return this;
    }
    
    public NonNullList<ItemStack> getExtraItems(final IBlockAccess world, final BlockPos pos, final int fortune) {
        final NonNullList<ItemStack> ret = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final ItemStack stack : this.extra) {
            ret.add((Object)stack.func_77946_l());
        }
        return ret;
    }
    
    public double getChance(final IBlockAccess world, final BlockPos pos, final int fortune) {
        return this.chance;
    }
    
    public double getIgnobleChance(final IBlockAccess world, final BlockPos pos, final int fortune) {
        return this.ignobleShare;
    }
    
    public IBee getBeeType(final IBlockAccess world, final BlockPos pos) {
        return Utils.getBeeRoot().getBee(Utils.getBeeRoot().templateAsGenome(this.template));
    }
}
