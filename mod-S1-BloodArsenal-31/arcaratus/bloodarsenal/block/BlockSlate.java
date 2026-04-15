// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.block;

import net.minecraft.block.SoundType;
import arcaratus.bloodarsenal.BloodArsenal;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.client.IVariantProvider;
import arcaratus.bloodarsenal.block.enums.EnumSlate;
import WayofTime.bloodmagic.block.base.BlockEnum;

public class BlockSlate extends BlockEnum<EnumSlate> implements IVariantProvider, IBABlock
{
    public BlockSlate(final String name) {
        super(Material.field_151576_e, (Class)EnumSlate.class);
        this.func_149663_c("bloodarsenal." + name + ".");
        this.setRegistryName(name);
        this.func_149647_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.setHarvestLevel("pickaxe", 2);
    }
}
