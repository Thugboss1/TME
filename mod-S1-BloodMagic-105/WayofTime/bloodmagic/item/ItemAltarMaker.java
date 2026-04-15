// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import WayofTime.bloodmagic.altar.AltarUtil;
import java.util.Iterator;
import WayofTime.bloodmagic.altar.IBloodAltar;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import net.minecraft.init.Blocks;
import WayofTime.bloodmagic.altar.ComponentType;
import net.minecraft.util.math.Vec3i;
import WayofTime.bloodmagic.altar.AltarComponent;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.block.BlockAltar;
import net.minecraft.util.math.RayTraceResult;
import WayofTime.bloodmagic.util.helper.NumeralHelper;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.altar.AltarTier;
import WayofTime.bloodmagic.client.IVariantProvider;
import WayofTime.bloodmagic.altar.IAltarManipulator;
import net.minecraft.item.Item;

public class ItemAltarMaker extends Item implements IAltarManipulator, IVariantProvider
{
    private AltarTier tierToBuild;
    
    public ItemAltarMaker() {
        this.tierToBuild = AltarTier.ONE;
        this.func_77655_b("bloodmagic.altarMaker");
        this.func_77637_a(BloodMagic.TAB_BM);
        this.func_77625_d(1);
        this.func_77664_n();
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (!stack.func_77942_o()) {
            return;
        }
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.currentTier", stack.func_77978_p().func_74762_e("currentTier") + 1));
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        if (world.field_72995_K) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        if (!player.field_71075_bZ.field_75098_d) {
            player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.altarMaker.creativeOnly", new Object[0]), true);
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        stack = NBTHelper.checkNBT(stack);
        if (player.func_70093_af()) {
            if (stack.func_77978_p().func_74762_e("currentTier") >= AltarTier.MAXTIERS - 1) {
                stack.func_77978_p().func_74768_a("currentTier", 0);
            }
            else {
                stack.func_77978_p().func_74768_a("currentTier", stack.func_77978_p().func_74762_e("currentTier") + 1);
            }
            this.setTierToBuild(AltarTier.values()[stack.func_77978_p().func_74762_e("currentTier")]);
            player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.altarMaker.setTier", new Object[] { NumeralHelper.toRoman(stack.func_77978_p().func_74762_e("currentTier") + 1) }), true);
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        final RayTraceResult rayTrace = this.func_77621_a(world, player, false);
        if (rayTrace == null || rayTrace.field_72313_a != RayTraceResult.Type.BLOCK) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        final IBlockState state = world.func_180495_p(rayTrace.func_178782_a());
        if (state.func_177230_c() instanceof BlockAltar) {
            player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.altarMaker.building", new Object[] { NumeralHelper.toRoman(this.tierToBuild.toInt()) }), true);
            this.buildAltar(world, rayTrace.func_178782_a());
            world.func_184138_a(rayTrace.func_178782_a(), state, state, 3);
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=altarmaker");
    }
    
    public void setTierToBuild(final AltarTier tierToBuild) {
        this.tierToBuild = tierToBuild;
    }
    
    public void buildAltar(final World world, final BlockPos pos) {
        if (world.field_72995_K) {
            return;
        }
        if (this.tierToBuild == AltarTier.ONE) {
            return;
        }
        for (final AltarComponent altarComponent : this.tierToBuild.getAltarComponents()) {
            final BlockPos componentPos = pos.func_177971_a((Vec3i)altarComponent.getOffset());
            if (altarComponent.getComponent() == ComponentType.NOTAIR) {
                world.func_175656_a(componentPos, Blocks.field_150417_aV.func_176223_P());
            }
            else {
                world.func_175656_a(componentPos, (IBlockState)BloodMagicAPI.INSTANCE.getComponentStates(altarComponent.getComponent()).get(0));
            }
        }
        ((IBloodAltar)world.func_175625_s(pos)).checkTier();
    }
    
    public String destroyAltar(final EntityPlayer player) {
        final World world = player.func_130014_f_();
        if (world.field_72995_K) {
            return "";
        }
        final RayTraceResult rayTrace = this.func_77621_a(world, player, false);
        final BlockPos pos = rayTrace.func_178782_a();
        final IBlockState state = world.func_180495_p(pos);
        final AltarTier altarTier = AltarUtil.getTier(world, pos);
        if (altarTier.equals(AltarTier.ONE)) {
            return "" + altarTier.toInt();
        }
        for (final AltarComponent altarComponent : altarTier.getAltarComponents()) {
            final BlockPos componentPos = pos.func_177971_a((Vec3i)altarComponent.getOffset());
            world.func_175698_g(componentPos);
        }
        world.func_184138_a(pos, state, state, 3);
        return String.valueOf(altarTier.toInt());
    }
}
