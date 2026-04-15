// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.block;

import arcaratus.bloodarsenal.BloodArsenal;
import net.minecraft.block.BlockSlab;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalBlocks;
import net.minecraft.item.ItemSlab;

public class ItemBlockBloodInfusedWoodenSlab extends ItemSlab
{
    public ItemBlockBloodInfusedWoodenSlab() {
        super(RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_SLAB, (BlockSlab)RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_SLAB, (BlockSlab)RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_DOUBLE_SLAB);
        this.func_77655_b("bloodarsenal.blood_infused_wooden_slab");
        this.setRegistryName(RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_SLAB.getRegistryName());
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
    }
}
