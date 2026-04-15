// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.text.TextFormatting;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.tool.IDrillHead;

public class ItemDrillhead extends ItemIEBase implements IDrillHead
{
    public DrillHeadPerm[] perms;
    
    public ItemDrillhead() {
        super("drillhead", 1, new String[] { "steel", "iron" });
        this.perms = new DrillHeadPerm[this.subNames.length];
        this.addPerm(0, new DrillHeadPerm("ingotSteel", 3, 1, 3, 10.0f, 7, 10000, "immersiveengineering:items/drill_diesel"));
        this.addPerm(1, new DrillHeadPerm("ingotIron", 2, 1, 2, 9.0f, 6, 6000, "immersiveengineering:items/drill_iron"));
    }
    
    private void addPerm(final int i, final DrillHeadPerm perm) {
        if (i < this.perms.length) {
            this.perms[i] = perm;
        }
    }
    
    private DrillHeadPerm getHeadPerm(final ItemStack stack) {
        if (stack.func_77952_i() >= 0 && stack.func_77952_i() < this.perms.length) {
            return this.perms[stack.func_77952_i()];
        }
        return new DrillHeadPerm("", 0, 0, 0, 0.0f, 0, 0, "immersiveengineering:items/drill_diesel");
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        if (stack.func_77952_i() < this.getSubNames().length) {
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.drillhead.size", new Object[] { this.getHeadPerm(stack).drillSize, this.getHeadPerm(stack).drillDepth }));
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.drillhead.level", new Object[] { Utils.getHarvestLevelName(this.getMiningLevel(stack)) }));
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.drillhead.speed", new Object[] { Utils.formatDouble(this.getMiningSpeed(stack), "0.###") }));
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.drillhead.damage", new Object[] { Utils.formatDouble(this.getAttackDamage(stack), "0.###") }));
            final int maxDmg = this.getMaximumHeadDamage(stack);
            final int dmg = maxDmg - this.getHeadDamage(stack);
            final float quote = dmg / (float)maxDmg;
            final String status = "" + ((quote < 0.1) ? TextFormatting.RED : ((quote < 0.3) ? TextFormatting.GOLD : ((quote < 0.6) ? TextFormatting.YELLOW : TextFormatting.GREEN)));
            final String s = status + (this.getMaximumHeadDamage(stack) - this.getHeadDamage(stack)) + "/" + this.getMaximumHeadDamage(stack);
            list.add(I18n.func_135052_a("desc.immersiveengineering.info.durability", new Object[] { s }));
        }
    }
    
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < this.getSubNames().length; ++i) {
                final ItemStack s = new ItemStack((Item)this, 1, i);
                if (ApiUtils.isExistingOreName(this.getHeadPerm(s).repairMaterial)) {
                    list.add((Object)s);
                }
            }
        }
    }
    
    public boolean func_82789_a(final ItemStack stack, final ItemStack material) {
        return Utils.compareToOreName(material, this.getHeadPerm(stack).repairMaterial);
    }
    
    @Override
    public boolean beforeBlockbreak(final ItemStack drill, final ItemStack head, final EntityPlayer player) {
        return false;
    }
    
    @Override
    public void afterBlockbreak(final ItemStack drill, final ItemStack head, final EntityPlayer player) {
    }
    
    @Override
    public int getMiningLevel(final ItemStack head) {
        return this.getHeadPerm(head).drillLevel;
    }
    
    @Override
    public float getMiningSpeed(final ItemStack head) {
        return this.getHeadPerm(head).drillSpeed;
    }
    
    @Override
    public float getAttackDamage(final ItemStack head) {
        return this.getHeadPerm(head).drillAttack;
    }
    
    @Override
    public int getHeadDamage(final ItemStack head) {
        return ItemNBTHelper.getInt(head, "headDamage");
    }
    
    @Override
    public int getMaximumHeadDamage(final ItemStack head) {
        return this.getHeadPerm(head).maxDamage;
    }
    
    @Override
    public void damageHead(final ItemStack head, final int dmg) {
        ItemNBTHelper.setInt(head, "headDamage", ItemNBTHelper.getInt(head, "headDamage") + dmg);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getDrillTexture(final ItemStack drill, final ItemStack head) {
        return this.getHeadPerm(head).sprite;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "headDamage") / (double)this.getMaximumHeadDamage(stack);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "headDamage") > 0;
    }
    
    @Override
    public ImmutableList<BlockPos> getExtraBlocksDug(final ItemStack head, final World world, final EntityPlayer player, final RayTraceResult mop) {
        final EnumFacing side = mop.field_178784_b;
        final int diameter = this.getHeadPerm(head).drillSize;
        final int depth = this.getHeadPerm(head).drillDepth;
        BlockPos startPos = mop.func_178782_a();
        IBlockState state = world.func_180495_p(startPos);
        Block block = state.func_177230_c();
        float maxHardness = 1.0f;
        if (block != null && !block.isAir(state, (IBlockAccess)world, startPos)) {
            maxHardness = state.func_185903_a(player, world, startPos) * 0.6f;
        }
        if (maxHardness < 0.0f) {
            maxHardness = 0.0f;
        }
        if (diameter % 2 == 0) {
            final float hx = (float)mop.field_72307_f.field_72450_a - mop.func_178782_a().func_177958_n();
            final float hy = (float)mop.field_72307_f.field_72448_b - mop.func_178782_a().func_177956_o();
            final float hz = (float)mop.field_72307_f.field_72449_c - mop.func_178782_a().func_177952_p();
            if ((side.func_176740_k() == EnumFacing.Axis.Y && hx < 0.5) || (side.func_176740_k() == EnumFacing.Axis.Z && hx < 0.5)) {
                startPos = startPos.func_177982_a(-diameter / 2, 0, 0);
            }
            if (side.func_176740_k() != EnumFacing.Axis.Y && hy < 0.5) {
                startPos = startPos.func_177982_a(0, -diameter / 2, 0);
            }
            if ((side.func_176740_k() == EnumFacing.Axis.Y && hz < 0.5) || (side.func_176740_k() == EnumFacing.Axis.X && hz < 0.5)) {
                startPos = startPos.func_177982_a(0, 0, -diameter / 2);
            }
        }
        else {
            startPos = startPos.func_177982_a(-((side.func_176740_k() == EnumFacing.Axis.X) ? 0 : (diameter / 2)), -((side.func_176740_k() == EnumFacing.Axis.Y) ? 0 : (diameter / 2)), -((side.func_176740_k() == EnumFacing.Axis.Z) ? 0 : (diameter / 2)));
        }
        final ImmutableList.Builder<BlockPos> b = (ImmutableList.Builder<BlockPos>)ImmutableList.builder();
        for (int dd = 0; dd < depth; ++dd) {
            for (int dw = 0; dw < diameter; ++dw) {
                for (int dh = 0; dh < diameter; ++dh) {
                    final BlockPos pos = startPos.func_177982_a((side.func_176740_k() == EnumFacing.Axis.X) ? dd : dw, (side.func_176740_k() == EnumFacing.Axis.Y) ? dd : dh, (side.func_176740_k() == EnumFacing.Axis.Y) ? dh : ((side.func_176740_k() == EnumFacing.Axis.X) ? dw : dd));
                    if (!pos.equals((Object)mop.func_178782_a())) {
                        state = world.func_180495_p(pos);
                        block = state.func_177230_c();
                        final float h = state.func_185903_a(player, world, pos);
                        final boolean canHarvest = block.canHarvestBlock((IBlockAccess)world, pos, player);
                        final boolean drillMat = ((ItemDrill)IEContent.itemDrill).isEffective(state.func_185904_a());
                        final boolean hardness = h > maxHardness;
                        if (canHarvest && drillMat && hardness) {
                            b.add((Object)pos);
                        }
                    }
                }
            }
        }
        return (ImmutableList<BlockPos>)b.build();
    }
    
    public static class DrillHeadPerm
    {
        final String repairMaterial;
        final int drillSize;
        final int drillDepth;
        final int drillLevel;
        final float drillSpeed;
        final float drillAttack;
        final int maxDamage;
        public final String texture;
        @SideOnly(Side.CLIENT)
        public TextureAtlasSprite sprite;
        
        public DrillHeadPerm(final String repairMaterial, final int drillSize, final int drillDepth, final int drillLevel, final float drillSpeed, final int drillAttack, final int maxDamage, final String texture) {
            this.repairMaterial = repairMaterial;
            this.drillSize = drillSize;
            this.drillDepth = drillDepth;
            this.drillLevel = drillLevel;
            this.drillSpeed = drillSpeed;
            this.drillAttack = (float)drillAttack;
            this.maxDamage = maxDamage;
            this.texture = texture;
        }
    }
}
