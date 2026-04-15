// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.item.Item;
import de.teamlapen.vampirism.entity.DamageHandler;
import de.teamlapen.vampirism.api.EnumStrength;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.block.properties.IProperty;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.BlockCrops;

public class BlockGarlic extends BlockCrops
{
    public static final String regName = "garlic";
    
    public BlockGarlic() {
        this.func_149647_a((CreativeTabs)null);
        this.setRegistryName("vampirism", "garlic");
        this.func_149663_c("vampirism.garlic");
    }
    
    public List<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        return super.getDrops(world, pos, state, fortune - 1);
    }
    
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        if ((int)state.func_177229_b((IProperty)BlockGarlic.field_176488_a) > 5 && Helper.isVampire(entityIn)) {
            DamageHandler.affectVampireGarlicDirect((entityIn instanceof EntityPlayer) ? ((IVampire)VReference.VAMPIRE_FACTION.getPlayerCapability((EntityPlayer)entityIn)) : ((IVampire)entityIn), EnumStrength.WEAK);
        }
    }
    
    protected Item func_149865_P() {
        return ModItems.item_garlic;
    }
    
    protected Item func_149866_i() {
        return ModItems.item_garlic;
    }
}
