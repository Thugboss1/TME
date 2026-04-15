// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import thecodex6824.thaumicaugmentation.client.renderer.item.RenderItemBlockRiftJar;
import javax.annotation.Nullable;
import net.minecraft.entity.item.EntityItem;
import thecodex6824.thaumicaugmentation.common.entity.EntityItemBlockRiftJar;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import thecodex6824.thaumicaugmentation.api.util.FluxRiftReconstructor;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.tile.CapabilityRiftJar;
import thecodex6824.thaumicaugmentation.api.tile.IRiftJar;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraft.item.Item;
import thecodex6824.thaumicaugmentation.common.util.IModelProvider;
import net.minecraft.item.ItemBlock;

public class ItemBlockRiftJar extends ItemBlock implements IModelProvider<Item>
{
    public ItemBlockRiftJar() {
        super(TABlocks.RIFT_JAR);
        this.func_77625_d(1);
        this.func_77627_a(true);
    }
    
    public IRarity getForgeRarity(final ItemStack stack) {
        return TAMaterials.RARITY_ELDRITCH;
    }
    
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        final boolean placed = super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState);
        if (placed && !world.field_72995_K) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile != null && stack.func_77942_o()) {
                final IRiftJar rift = (IRiftJar)tile.getCapability((Capability)CapabilityRiftJar.RIFT_JAR, (EnumFacing)null);
                if (rift != null) {
                    rift.setRift(new FluxRiftReconstructor(stack.func_77978_p().func_74762_e("seed"), stack.func_77978_p().func_74762_e("size")));
                }
            }
        }
        return placed;
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return stack.func_77942_o() && stack.func_77978_p().func_150297_b("seed", 3) && stack.func_77978_p().func_74762_e("size") > 0;
    }
    
    @Nullable
    public Entity createEntity(final World world, final Entity location, final ItemStack stack) {
        final EntityItemBlockRiftJar item = new EntityItemBlockRiftJar(world, location.field_70165_t, location.field_70163_u, location.field_70161_v, stack);
        item.func_174869_p();
        item.func_174873_u();
        item.field_70159_w = location.field_70159_w;
        item.field_70181_x = location.field_70181_x;
        item.field_70179_y = location.field_70179_y;
        if (location instanceof EntityItem) {
            item.func_145799_b(((EntityItem)location).func_145800_j());
            item.func_145797_a(((EntityItem)location).func_145798_i());
        }
        return (Entity)item;
    }
    
    public String func_77667_c(final ItemStack stack) {
        return this.hasCustomEntity(stack) ? super.func_77667_c(stack) : "tile.thaumicaugmentation.rift_jar_empty";
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        this.setTileEntityItemStackRenderer((TileEntityItemStackRenderer)new RenderItemBlockRiftJar());
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("ta_special:renderer_builtin:thaumicaugmentation:rift_jar", "inventory"));
    }
}
