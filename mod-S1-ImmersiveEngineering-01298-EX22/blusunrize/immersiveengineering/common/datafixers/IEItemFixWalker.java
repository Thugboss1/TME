// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.datafixers;

import net.minecraft.util.datafix.DataFixesManager;
import blusunrize.immersiveengineering.common.blocks.wooden.BlockTypes_WoodenDevice0;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.util.datafix.IDataFixer;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.util.datafix.IDataWalker;

public class IEItemFixWalker implements IDataWalker
{
    private final String CRATE_ID;
    private final String TOOLBOX_ID;
    
    public IEItemFixWalker() {
        this.CRATE_ID = IEContent.blockWoodenDevice0.getRegistryName().toString();
        this.TOOLBOX_ID = IEContent.itemToolbox.getRegistryName().toString();
    }
    
    @Nonnull
    public NBTTagCompound func_188266_a(@Nonnull final IDataFixer fixer, @Nonnull final NBTTagCompound compound, final int versionIn) {
        final String type = compound.func_74779_i("id");
        if (type.equals(this.CRATE_ID)) {
            final int meta = compound.func_74762_e("Damage");
            if (meta == BlockTypes_WoodenDevice0.CRATE.getMeta() || meta == BlockTypes_WoodenDevice0.REINFORCED_CRATE.getMeta()) {
                final NBTTagCompound stackTag = compound.func_74775_l("tag");
                DataFixesManager.func_188278_b(fixer, stackTag, versionIn, "inventory");
            }
        }
        else if (type.equals(this.TOOLBOX_ID)) {
            final NBTTagCompound stackTag2 = compound.func_74775_l("ForgeCaps").func_74775_l("Parent");
            DataFixesManager.func_188278_b(fixer, stackTag2, versionIn, "Items");
        }
        return compound;
    }
}
