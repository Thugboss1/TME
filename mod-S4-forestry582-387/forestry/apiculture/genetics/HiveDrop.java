// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import java.util.Iterator;
import forestry.api.apiculture.IBee;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import java.util.Collection;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import forestry.api.apiculture.IHiveDrop;

public class HiveDrop implements IHiveDrop
{
    private final IBeeDefinition beeTemplate;
    private final NonNullList<ItemStack> additional;
    private final double chance;
    private double ignobleShare;
    
    public HiveDrop(final double chance, final IBeeDefinition beeTemplate, final ItemStack... bonus) {
        this.additional = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        this.ignobleShare = 0.0;
        this.beeTemplate = beeTemplate;
        this.chance = chance;
        Collections.addAll((Collection<? super ItemStack>)this.additional, bonus);
    }
    
    public HiveDrop setIgnobleShare(final double share) {
        this.ignobleShare = share;
        return this;
    }
    
    @Override
    public IBee getBeeType(final IBlockAccess world, final BlockPos pos) {
        return this.beeTemplate.getIndividual();
    }
    
    @Override
    public NonNullList<ItemStack> getExtraItems(final IBlockAccess world, final BlockPos pos, final int fortune) {
        final NonNullList<ItemStack> ret = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final ItemStack stack : this.additional) {
            ret.add((Object)stack.func_77946_l());
        }
        return ret;
    }
    
    @Override
    public double getChance(final IBlockAccess world, final BlockPos pos, final int fortune) {
        return this.chance;
    }
    
    @Override
    public double getIgnobleChance(final IBlockAccess world, final BlockPos pos, final int fortune) {
        return this.ignobleShare;
    }
}
