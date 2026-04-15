// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import thaumcraft.api.aura.AuraHelper;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import thaumcraft.common.entities.EntityFluxRift;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import thaumcraft.common.config.ModConfig;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemRiftSeed extends ItemTABase
{
    public ItemRiftSeed() {
        super(new String[] { "flux", "flux_aura" });
        this.func_77625_d(1);
        this.func_77627_a(true);
        this.func_185043_a(new ResourceLocation("size"), (IItemPropertyGetter)new IItemPropertyGetter() {
            public float func_185085_a(final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                if (!stack.func_77942_o()) {
                    return 0.2f;
                }
                if (stack.func_77960_j() == 0) {
                    return stack.func_77978_p().func_74762_e("riftSize") / 100.0f;
                }
                return stack.func_77978_p().func_74762_e("flux") / 1000.0f;
            }
        });
    }
    
    protected <T extends Entity> List<T> getEntitiesInRange(final Class<T> entityClass, final World world, final Vec3d pos, final double radius) {
        final List<T> toReturn = world.func_72872_a((Class)entityClass, new AxisAlignedBB(pos.field_72450_a, pos.field_72448_b, pos.field_72449_c, pos.field_72450_a, pos.field_72448_b, pos.field_72449_c).func_186662_g(radius));
        return toReturn;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K && player.func_175151_a(pos.func_177972_a(facing), facing, player.func_184586_b(hand))) {
            final BlockPos offset = pos.func_177972_a(facing);
            final Vec3d position = new Vec3d(offset.func_177958_n() + 0.5, offset.func_177956_o() + 0.5, offset.func_177952_p() + 0.5);
            final ItemStack stack = player.func_184586_b(hand);
            if (stack.func_77960_j() == 0 && (!ModConfig.CONFIG_MISC.wussMode || TAConfig.allowWussRiftSeed.getValue()) && this.getEntitiesInRange(EntityFluxRift.class, world, position, 32.0).isEmpty()) {
                final EntityFluxRift rift = new EntityFluxRift(world);
                rift.setRiftSeed(world.field_73012_v.nextInt());
                rift.func_70012_b(position.field_72450_a, position.field_72448_b, position.field_72449_c, (float)world.field_73012_v.nextInt(360), 0.0f);
                rift.setRiftStability(0.0f);
                rift.setRiftSize(stack.func_77978_p().func_74762_e("riftSize"));
                world.func_72838_d((Entity)rift);
                if (!player.field_71075_bZ.field_75098_d) {
                    player.func_184586_b(hand).func_190918_g(1);
                }
            }
            else if (stack.func_77960_j() == 0) {
                if (ModConfig.CONFIG_MISC.wussMode && !TAConfig.allowWussRiftSeed.getValue()) {
                    player.func_146105_b(new TextComponentTranslation("thaumicaugmentation.text.rift_not_allowed", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)), true);
                }
                else {
                    player.func_146105_b(new TextComponentTranslation("thaumicaugmentation.text.rift_too_close", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)), true);
                }
            }
            else {
                for (int i = 0; i < stack.func_77978_p().func_74762_e("flux") / 100; ++i) {
                    AuraHelper.polluteAura(world, offset.func_177963_a(world.field_73012_v.nextGaussian(), (double)world.field_73012_v.nextInt(2), world.field_73012_v.nextGaussian()), 100.0f, true);
                }
                if (stack.func_77978_p().func_74762_e("flux") % 100 != 0) {
                    AuraHelper.polluteAura(world, offset, (float)(stack.func_77978_p().func_74762_e("flux") % 100), true);
                }
                if (!player.field_71075_bZ.field_75098_d) {
                    player.func_184586_b(hand).func_190918_g(1);
                }
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (tab == TAItems.CREATIVE_TAB || tab == CreativeTabs.field_78027_g) {
            ItemStack fluxSeed = new ItemStack((Item)this, 1, 0);
            fluxSeed.func_77982_d(new NBTTagCompound());
            fluxSeed.func_77978_p().func_74768_a("riftSize", 10);
            items.add((Object)fluxSeed);
            ItemStack maxSeed = fluxSeed.func_77946_l();
            maxSeed.func_77978_p().func_74768_a("riftSize", 100);
            maxSeed.func_77978_p().func_74757_a("grown", true);
            items.add((Object)maxSeed);
            fluxSeed = new ItemStack((Item)this, 1, 1);
            fluxSeed.func_77982_d(new NBTTagCompound());
            fluxSeed.func_77978_p().func_74768_a("flux", 100);
            items.add((Object)fluxSeed);
            maxSeed = fluxSeed.func_77946_l();
            maxSeed.func_77978_p().func_74768_a("flux", 1000);
            maxSeed.func_77978_p().func_74757_a("grown", true);
            items.add((Object)maxSeed);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (stack.func_77942_o()) {
            if (stack.func_77960_j() == 0) {
                if (!TAConfig.disableCreativeOnlyText.getValue()) {
                    tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.creative_only", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)).func_150254_d());
                }
                tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.rift_seed_size", new Object[] { stack.func_77978_p().func_74762_e("riftSize") }).func_150254_d());
            }
            else {
                tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.flux_seed_amount", new Object[] { stack.func_77978_p().func_74762_e("flux") }).func_150254_d());
            }
            if (stack.func_77978_p().func_74767_n("grown")) {
                tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.rift_seed_grown", new Object[0]).func_150254_d());
            }
        }
    }
}
