// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import vazkii.botania.client.core.handler.ModelHandler;
import vazkii.botania.common.block.subtile.generating.SubTileNarslimmus;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemSlimeBottle extends ItemMod
{
    public ItemSlimeBottle() {
        super("slimeBottle");
        this.func_77625_d(1);
        this.func_77627_a(true);
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int something, final boolean somethingelse) {
        if (!world.field_72995_K) {
            final int x = MathHelper.func_76128_c(entity.field_70165_t);
            final int z = MathHelper.func_76128_c(entity.field_70161_v);
            final boolean slime = SubTileNarslimmus.isSlimeChunk(world, x, z);
            final int meta = stack.func_77952_i();
            final int newMeta = slime ? 1 : 0;
            if (meta != newMeta) {
                stack.func_77964_b(newMeta);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerItemAppendMeta(this, 2, "slimeBottle");
    }
}
