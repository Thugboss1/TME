// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.datafixers;

import blusunrize.immersiveengineering.common.IEContent;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.datafix.IFixableData;

public class DataFixerHammerCutterDamage implements IFixableData
{
    public int func_188216_a() {
        return 1;
    }
    
    @Nonnull
    public NBTTagCompound func_188217_a(@Nonnull final NBTTagCompound compound) {
        if (IEContent.itemTool.getRegistryName().toString().equals(compound.func_74779_i("id"))) {
            final int meta = compound.func_74762_e("Damage");
            if (meta == 1 || meta == 0) {
                final NBTTagCompound stackTag = compound.func_74775_l("tag");
                int damage;
                if (meta == 1) {
                    damage = stackTag.func_74762_e("cutterDmg");
                    stackTag.func_82580_o("cutterDmg");
                }
                else {
                    damage = stackTag.func_74762_e("hammerDmg");
                    stackTag.func_82580_o("hammerDmg");
                }
                stackTag.func_74768_a("Damage", damage);
            }
        }
        return compound;
    }
}
