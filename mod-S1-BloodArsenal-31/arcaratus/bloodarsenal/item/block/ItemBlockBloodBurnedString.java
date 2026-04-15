// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.block;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import arcaratus.bloodarsenal.BloodArsenal;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalBlocks;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.ItemBlockSpecial;

public class ItemBlockBloodBurnedString extends ItemBlockSpecial implements IVariantProvider
{
    public ItemBlockBloodBurnedString(final String name) {
        super(RegistrarBloodArsenalBlocks.BLOCK_BLOOD_BURNED_STRING);
        this.func_77655_b("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=normal");
    }
}
