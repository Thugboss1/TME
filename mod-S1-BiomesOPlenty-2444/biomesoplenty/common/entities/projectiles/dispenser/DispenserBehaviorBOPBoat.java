// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.entities.projectiles.dispenser;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDispenser;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IBlockSource;
import biomesoplenty.common.entities.item.EntityBOPBoat;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;

public class DispenserBehaviorBOPBoat extends BehaviorDefaultDispenseItem
{
    private final BehaviorDefaultDispenseItem dispenseBehavior;
    private final EntityBOPBoat.Type boatType;
    
    public DispenserBehaviorBOPBoat(final EntityBOPBoat.Type boatTypeIn) {
        this.dispenseBehavior = new BehaviorDefaultDispenseItem();
        this.boatType = boatTypeIn;
    }
    
    public ItemStack func_82487_b(final IBlockSource source, final ItemStack stack) {
        final EnumFacing enumfacing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
        final World world = source.func_82618_k();
        final double d0 = source.func_82615_a() + enumfacing.func_82601_c() * 1.125f;
        final double d2 = source.func_82617_b() + enumfacing.func_96559_d() * 1.125f;
        final double d3 = source.func_82616_c() + enumfacing.func_82599_e() * 1.125f;
        final BlockPos blockpos = source.func_180699_d().func_177972_a(enumfacing);
        final Material material = world.func_180495_p(blockpos).func_185904_a();
        double d4;
        if (Material.field_151586_h.equals(material)) {
            d4 = 1.0;
        }
        else {
            if (!Material.field_151579_a.equals(material) || !Material.field_151586_h.equals(world.func_180495_p(blockpos.func_177977_b()).func_185904_a())) {
                return this.dispenseBehavior.func_82482_a(source, stack);
            }
            d4 = 0.0;
        }
        final EntityBOPBoat entitybopboat = new EntityBOPBoat(world, d0, d2 + d4, d3);
        entitybopboat.setBoatType(this.boatType);
        entitybopboat.field_70177_z = enumfacing.func_185119_l();
        world.func_72838_d((Entity)entitybopboat);
        stack.func_190918_g(1);
        return stack;
    }
    
    protected void func_82485_a(final IBlockSource source) {
        source.func_82618_k().func_175718_b(1000, source.func_180699_d(), 0);
    }
}
