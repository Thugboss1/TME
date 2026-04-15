// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item.block;

import thecodex6824.thaumicaugmentation.api.graph.INode;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.block.SoundType;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.Entity;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.nbt.NBTTagCompound;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusGraph;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import thecodex6824.thaumicaugmentation.api.impetus.node.CapabilityImpetusNode;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusMirror;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraft.item.Item;
import thecodex6824.thaumicaugmentation.common.util.IModelProvider;

public class ItemBlockImpetusMirror extends ItemBlockNoImpetusNodeNBT implements IModelProvider<Item>
{
    public ItemBlockImpetusMirror() {
        super(TABlocks.IMPETUS_MIRROR);
        this.func_77627_a(true);
        this.func_185043_a(new ResourceLocation("thaumicaugmentation", "linked"), (IItemPropertyGetter)new IItemPropertyGetter() {
            public float func_185085_a(final ItemStack stack, @Nullable final World worldIn, @Nullable final EntityLivingBase entityIn) {
                return (stack.func_77942_o() && stack.func_77978_p().func_150297_b("link", 11)) ? 1.0f : 0.0f;
            }
        });
    }
    
    public IRarity getForgeRarity(final ItemStack stack) {
        return TAMaterials.RARITY_ELDRITCH;
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (world.field_72995_K) {
            player.func_184609_a(hand);
            return EnumActionResult.SUCCESS;
        }
        if (world.func_175660_a(player, pos)) {
            final TileEntity target = world.func_175625_s(pos);
            if (target instanceof TileImpetusMirror) {
                final TileImpetusMirror mirror = (TileImpetusMirror)target;
                final IImpetusNode node = mirror.getCapability(CapabilityImpetusNode.IMPETUS_NODE, null);
                final DimensionalBlockPos ourPos = new DimensionalBlockPos(mirror.func_174877_v(), mirror.func_145831_w().field_73011_w.getDimension());
                if (mirror.getLink().isInvalid() || ((INode<IImpetusGraph, Self>)node).getGraph().findNodeByPosition(mirror.getLink()) == null) {
                    final ItemStack copy = player.func_184586_b(hand).func_77946_l();
                    copy.func_190920_e(1);
                    final NBTTagCompound tag = new NBTTagCompound();
                    tag.func_74783_a("link", ourPos.toArray());
                    copy.func_77982_d(tag);
                    world.func_184133_a((EntityPlayer)null, pos, SoundsTC.jar, SoundCategory.BLOCKS, 1.0f, 2.0f);
                    if (!player.func_184812_l_()) {
                        player.func_184586_b(hand).func_190918_g(1);
                    }
                    if (!player.field_71071_by.func_70441_a(copy)) {
                        world.func_72838_d(copy.func_77973_b().createEntity(world, (Entity)player, copy));
                    }
                    return EnumActionResult.SUCCESS;
                }
                player.func_146105_b((ITextComponent)new TextComponentTranslation("thaumicaugmentation.text.mirror_already_linked", new Object[0]), true);
                return EnumActionResult.FAIL;
            }
        }
        return super.onItemUseFirst(player, world, pos, side, hitX, hitY, hitZ, hand);
    }
    
    @Override
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        final boolean placed = super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState);
        if (placed && !world.field_72995_K) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileImpetusMirror && stack.func_77942_o() && stack.func_77978_p().func_150297_b("link", 11)) {
                ((TileImpetusMirror)tile).setLink(new DimensionalBlockPos(stack.func_77978_p().func_74759_k("link")));
            }
        }
        return placed;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (!block.func_176200_f((IBlockAccess)world, pos)) {
            pos = pos.func_177972_a(facing);
        }
        final ItemStack stack = player.func_184586_b(hand);
        if (!stack.func_190926_b() && player.func_175151_a(pos, facing, stack) && world.func_190527_a(this.field_150939_a, pos, false, facing, (Entity)player)) {
            final int meta = this.func_77647_b(stack.func_77960_j());
            IBlockState placedState = this.field_150939_a.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, meta, (EntityLivingBase)player, hand);
            if (this.placeBlockAt(stack, player, world, pos, facing, hitX, hitY, hitZ, placedState)) {
                placedState = world.func_180495_p(pos);
                final SoundType soundtype = placedState.func_177230_c().getSoundType(placedState, world, pos, (Entity)player);
                world.func_184133_a((EntityPlayer)null, pos, soundtype.func_185841_e(), SoundCategory.BLOCKS, (soundtype.func_185843_a() + 1.0f) / 2.0f, soundtype.func_185847_b() * 0.8f);
                stack.func_190918_g(1);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (stack.func_77942_o() && stack.func_77978_p().func_150297_b("link", 11)) {
            final int[] data = stack.func_77978_p().func_74759_k("link");
            if (data.length == 4) {
                String dimName;
                try {
                    dimName = DimensionManager.getProviderType(data[3]).func_186065_b();
                }
                catch (final IllegalArgumentException ex) {
                    dimName = "Unknown";
                }
                tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.mirror_link", new Object[] { data[0], data[1], data[2], dimName }).func_150254_d());
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName().toString(), "inventory"));
    }
}
