// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world.gen.structure;

import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.block.BlockChest;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import java.util.List;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import javax.annotation.Nullable;
import net.minecraft.world.gen.structure.template.ITemplateProcessor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.gen.structure.template.Template;

public class VampirismTemplate extends Template
{
    private ResourceLocation lootTable;
    
    public void func_189960_a(final World worldIn, final BlockPos p_189960_2_, @Nullable final ITemplateProcessor templateProcessor, final PlacementSettings placementIn, final int flags) {
        super.func_189960_a(worldIn, p_189960_2_, templateProcessor, placementIn, flags);
        if (this.lootTable != null) {
            boolean flag = false;
            final List<Template.BlockInfo> blocks = (List<Template.BlockInfo>)ReflectionHelper.getPrivateValue((Class)Template.class, (Object)this, new String[] { "blocks", "field_186270_a" });
            for (final Template.BlockInfo b : blocks) {
                if (b.field_186243_b.func_177230_c() instanceof BlockChest) {
                    final TileEntity t = worldIn.func_175625_s(b.field_186242_a);
                    if (!(t instanceof TileEntityChest)) {
                        continue;
                    }
                    ((TileEntityChest)t).func_189404_a(this.lootTable, worldIn.func_72905_C());
                    flag = true;
                }
            }
            if (!flag) {
                VampirismMod.log.w("VampirismTemplate", "Loot Table (%s) specified but no chest found", this.lootTable);
            }
        }
    }
    
    public void setLootTable(final ResourceLocation lootTable) {
        this.lootTable = lootTable;
    }
}
