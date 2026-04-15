// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import net.minecraft.block.Block;
import thecodex6824.thaumicaugmentation.common.util.IModelProvider;
import net.minecraft.block.BlockButton;

public class BlockTAButton extends BlockButton implements IModelProvider<Block>, IItemBlockProvider
{
    protected final int tick;
    
    public BlockTAButton(final SoundType sound, final int tickRate, final boolean woodBehavior) {
        super(woodBehavior);
        this.func_149672_a(sound);
        this.tick = tickRate;
    }
    
    public int func_149738_a(final World world) {
        return this.tick;
    }
    
    protected void func_185615_a(@Nullable final EntityPlayer player, final World world, final BlockPos pos) {
        if (this.field_150047_a) {
            world.func_184133_a(player, pos, SoundEvents.field_187885_gS, SoundCategory.BLOCKS, 0.3f, 0.6f);
        }
        else {
            world.func_184133_a(player, pos, SoundEvents.field_187839_fV, SoundCategory.BLOCKS, 0.3f, 0.6f);
        }
    }
    
    protected void func_185617_b(final World world, final BlockPos pos) {
        if (this.field_150047_a) {
            world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187883_gR, SoundCategory.BLOCKS, 0.3f, 0.5f);
        }
        else {
            world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187837_fU, SoundCategory.BLOCKS, 0.3f, 0.5f);
        }
    }
    
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), 0, new ModelResourceLocation(this.getRegistryName().toString(), "inventory"));
    }
}
